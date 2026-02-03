package de.basti.query;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Record;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.neo4j.driver.TransactionCallback;
import org.neo4j.driver.TransactionConfig;
import org.neo4j.driver.TransactionContext;
import org.neo4j.driver.summary.ResultSummary;
import org.neo4j.driver.summary.SummaryCounters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import de.basti.data.Path;

public class Neo4JQueryHandler {
	
	private static final Logger logger = LoggerFactory.getLogger(Neo4JQueryHandler.class);

	private Neo4jCredentials credentials;
	private Driver databaseConnection;
	
	public Neo4JQueryHandler(Neo4jCredentials creds) {
		credentials = creds;
		databaseConnection = GraphDatabase.driver(credentials.getNeo4jUrl(), AuthTokens.basic(credentials.getUserName(), credentials.getUserPassword()));
	}
	
	public <ResultType> List<ResultType> executeRead(Neo4jQueryTemplate queryTemplate, Function<Record, ResultType> mapperFunction) {
		List<ResultType> res = new ArrayList<>();
		try(Session session = databaseConnection.session()) {
			res = session.executeRead(new TransactionCallback<List<ResultType>>() {
				@Override
				public List<ResultType> execute(TransactionContext context) {
					logger.debug("Executing read query: {}", queryTemplate.getQuery());
					Result result = context.run(queryTemplate.getQuery(), queryTemplate.getQueryParameter());
					List<ResultType> returnResult = result.stream().map(record -> mapperFunction.apply(record)).collect(Collectors.toList());
					logger.debug("Found a total of {} matching nodes", returnResult.size());
					return returnResult;
				}
			});
		}
		return res;
	}
	
	public List<Path> executeReadPath(Neo4jQueryTemplate queryTemplate, String pathQueryVariableName) {
		List<Path> res = new ArrayList<>();
		try(Session session = databaseConnection.session()) {
			res = session.executeRead(new TransactionCallback<List<Path>>() {
				@Override
				public List<Path> execute(TransactionContext context) {
					logger.debug("Executing path-read query: {}", queryTemplate.getQuery());
					Result result = context.run(queryTemplate.getQuery(), queryTemplate.getQueryParameter());
					List<Path> foundPaths = result.stream().map(record -> new Path(record.get(pathQueryVariableName).asPath())).collect(Collectors.toList());
					logger.debug("Found a total of total of {} matching paths", foundPaths.size());
					return foundPaths;
				}
			});
		}
		return res;
	}
	
	public void importData(String creationQueryForRow, boolean containsHeader) {
		String query = "LOAD CSV " + (containsHeader ? "WITH HEADERS " : "") 
				+ "FROM $csvFilePath AS row FIELDTERMINATOR ';' " 
				+ creationQueryForRow;
		try(Session session = databaseConnection.session()) {
			logger.debug("Executing csv-import query: {}", query);
			session.executeWriteWithoutResult(ctx -> {
				Result result = ctx.run(query, Map.of("csvFilePath", "http://localhost:8080/csv"));
				ResultSummary resultSummary = result.consume();
				SummaryCounters resultCounter = resultSummary.counters();
				long duration = resultSummary.resultAvailableAfter(TimeUnit.MILLISECONDS);
				logger.debug("Importing {} nodes with {} relationships took {}ms", resultCounter.nodesCreated(), resultCounter.relationshipsCreated(), duration);
			}, TransactionConfig.builder().withTimeout(Duration.ZERO).build());
		}
	}
	
	public QueryPerformanceSummary executeWrite(Neo4jQueryTemplate queryTemplate) {
		QueryPerformanceSummary performance = new QueryPerformanceSummary();
		try(Session session = databaseConnection.session()) {
			performance = session.executeWrite(new TransactionCallback<QueryPerformanceSummary>() {
				@Override
				public QueryPerformanceSummary execute(TransactionContext context) {
					logger.debug("Executing write query: {}", queryTemplate.getQuery());
					Result result = context.run(queryTemplate.getQuery(), queryTemplate.getQueryParameter());
					QueryPerformanceSummary summary = new QueryPerformanceSummary(result.consume());
					return summary;
				}
			});
		}
		logger.debug("A total of {} nodes (+{}/-{}) and {} relationships (+{}/-{}) were changed in {}ms", performance.getNodesChanged(),
				performance.getNodesCreated(), performance.getNodesDeleted(), performance.getRelationshipsChanged(), performance.getRelationshipsCreated(), performance.getRelationshipsDeleted(),
				performance.getTimeTakenInMilliseconds());
		return performance;
	}
}
