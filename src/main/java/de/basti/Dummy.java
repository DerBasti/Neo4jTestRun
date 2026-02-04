package de.basti;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Node("Dummy")
public class Dummy {

	@Id @GeneratedValue
	private String id = "";
	
	private String datum = "";
	
	public Dummy() {
		
	}
	
	public Dummy(String id, String datum) {
		this.setDatum(datum);
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getDatum() {
		return datum;
	}

	public void setDatum(String datum) {
		this.datum = datum;
	}
	
}
