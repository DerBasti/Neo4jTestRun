package de.basti.query;

import java.util.HashMap;
import java.util.Map;

public class Neo4jQueryTemplate {

	private String query = "";
	private Map<String, Object> queryParameter = new HashMap<>();

	public Neo4jQueryTemplate() {

	}
	
	public Neo4jQueryTemplate(String query) {
		this.query = query;
	}
	
	public Neo4jQueryTemplate(String query, Map<String, Object> queryParams) {
		this.query = query;
		this.queryParameter = queryParams;
	}	

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	public Map<String, Object> getQueryParameter() {
		return queryParameter;
	}

	public void setQueryParameter(Map<String, Object> queryParameter) {
		this.queryParameter = queryParameter;
	}
	
}
