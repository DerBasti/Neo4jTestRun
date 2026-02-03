package de.basti.data;

import java.util.LinkedHashMap;
import java.util.Map;

import tools.jackson.databind.ObjectMapper;

public class Node {

	private String id = "";
	private Map<String, Object> values = new LinkedHashMap<>();
	
	public Node(String id, Map<String, Object> values) {
		this.id = id;
		this.values = values;
	}
	
	public Node(org.neo4j.driver.types.Node neo4jNode) {
		neo4jNode.asMap().forEach(values::put);
		id = neo4jNode.elementId();
	}
	
	public Map<String, Object> getValues() {
		return values;
	}
	
	public Object get(String key) {
		return values.get(key);
	}
	
	@Override
	public String toString() {
		return id;
	}
	
	public <T> T as(Class<T> convertingClass) {
		ObjectMapper mapper = new ObjectMapper();
		return mapper.convertValue(values, convertingClass);
	}
}
