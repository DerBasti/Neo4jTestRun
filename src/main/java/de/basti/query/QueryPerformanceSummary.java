package de.basti.query;

import java.util.concurrent.TimeUnit;

import org.neo4j.driver.summary.ResultSummary;

public class QueryPerformanceSummary {

	private long timeTakenInMilliseconds = 0;
	private long nodesCreated = 0;
	private long nodesDeleted = 0;
	private long relationshipsCreated = 0;
	private long relationshipsDeleted = 0;
	
	public QueryPerformanceSummary() { 
		
	}
	
	public QueryPerformanceSummary(ResultSummary neo4jResultSummary) {
		setTimeTakenInMilliseconds(neo4jResultSummary.resultAvailableAfter(TimeUnit.MILLISECONDS));
		setNodesCreated(neo4jResultSummary.counters().nodesCreated());
		setNodesDeleted(neo4jResultSummary.counters().nodesDeleted());
		setRelationshipsCreated(neo4jResultSummary.counters().relationshipsCreated());
		setRelationshipsDeleted(neo4jResultSummary.counters().relationshipsDeleted());
	}
	
	public long getTimeTakenInMilliseconds() {
		return timeTakenInMilliseconds;
	}
	public void setTimeTakenInMilliseconds(long timeTakenInMilliseconds) {
		this.timeTakenInMilliseconds = timeTakenInMilliseconds;
	}
	public long getNodesCreated() {
		return nodesCreated;
	}
	public void setNodesCreated(long nodesCreated) {
		this.nodesCreated = nodesCreated;
	}
	public long getNodesDeleted() {
		return nodesDeleted;
	}
	public void setNodesDeleted(long nodesDeleted) {
		this.nodesDeleted = nodesDeleted;
	}
	public long getNodesChanged() {
		return getNodesCreated() + getNodesDeleted();
	}
	public long getRelationshipsCreated() {
		return relationshipsCreated;
	}
	public void setRelationshipsCreated(long relationshipsCreated) {
		this.relationshipsCreated = relationshipsCreated;
	}
	public long getRelationshipsDeleted() {
		return relationshipsDeleted;
	}
	public void setRelationshipsDeleted(long relationshipsDeleted) {
		this.relationshipsDeleted = relationshipsDeleted;
	}
	public long getRelationshipsChanged() {
		return getRelationshipsCreated() + getRelationshipsDeleted();
	}
}
