package de.basti;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.ExecutableQuery;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.Result;
import org.neo4j.driver.Session;
import org.neo4j.driver.TransactionCallback;
import org.neo4j.driver.TransactionContext;
import org.neo4j.driver.types.Path;

public class Neo4JHandler {

	private Neo4jCredentials credentials;
	private Driver databaseConnection;
	
	public Neo4JHandler(Neo4jCredentials creds) {
		credentials = creds;
		databaseConnection = GraphDatabase.driver(credentials.getNeo4jUrl(), AuthTokens.basic(credentials.getUserName(), credentials.getUserPassword()));
	}

	public final DataChangedResults run(Neo4jQueryTemplate template) {
		DataChangedResults res = null;
		try(Session session = databaseConnection.session()) {
			res = session.executeWrite(new TransactionCallback<DataChangedResults>() {
				@Override
				public DataChangedResults execute(TransactionContext context) {
					Result result = context.run(template.getQuery(), template.getQueryParameter());
					return new DataChangedResults(result.consume());
				}
			});
		}
		return res;
	}
	
	public final <ResultType> List<ResultType> runWithResult(Neo4jQueryTemplate template, Function<org.neo4j.driver.Record, ResultType> mapper) {
		List<ResultType> res = new ArrayList<>();
		try(Session session = databaseConnection.session()) {
			PerformanceClock clock = new PerformanceClock();
			res = session.executeRead(new TransactionCallback<List<ResultType>>() {
				@Override
				public List<ResultType> execute(TransactionContext context) {
					Result result = context.run(template.getQuery());
					List<ResultType> resList = result.stream()
							.map(r -> mapper.apply(r))
							.collect(Collectors.toList());
					return resList;
				}
			});
			System.out.println("Duration: " + clock.getDuration() + "ms");
		}
		return res;
	}
	
	public final List<Path> runWithPathResult(Neo4jQueryTemplate template) {
		List<Path> path = new ArrayList<>();
		try(Session session = databaseConnection.session()) {
			path = session.executeRead(new TransactionCallback<List<Path>>() {

				@Override
				public List<Path> execute(TransactionContext context) {
					Result result = context.run("MATCH path=" + template.getQuery() + " return path;", template.getQueryParameter());
					List<Path> pathList = result.stream()
							.map(r -> r.get("path").as(Path.class))
							.collect(Collectors.toList());
					return pathList;
				}
			});
		}
		return path;
	}
}
