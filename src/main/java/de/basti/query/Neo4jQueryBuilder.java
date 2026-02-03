package de.basti.query;

import java.util.HashMap;
import java.util.Map;

public class Neo4jQueryBuilder {
	
	private String query = "";
	private Map<String, Object> parameters = new HashMap<>();
	private int limit = 0;

	private Neo4jQueryBuilder(String query) {
		this.query = query.trim();
	}
	
	public static Neo4jQueryBuilder withQuery(String query) {
		Neo4jQueryBuilder builder = new Neo4jQueryBuilder(query);
		return builder;
	}
	
	public Neo4jQueryBuilder withResultLimit(int limit) {
		this.limit = limit;
		return this;
	}
	
	public Neo4jQueryBuilder withParameter(String key, String value) {
		parameters.put(key, value);
		return this;
	}
	
	public Neo4jQueryBuilder withParameterMap(Map<String, Object> parameters) {
		this.parameters = parameters;
		return this;
	}

	public Neo4jQueryTemplate build() {
		String actualQuery = query;
		if(limit > 0) {
			boolean isFinishedQuery = query.charAt(query.length()-1) == ';';
			if(isFinishedQuery) {
				actualQuery = query.substring(0, query.length()-2) + " LIMIT " + String.valueOf(limit) + ";";
			} else {
				actualQuery = query + " LIMIT " + String.valueOf(limit);
			}
		}
		return new Neo4jQueryTemplate(actualQuery, parameters);
	}
}
