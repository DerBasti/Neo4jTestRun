package de.basti;

import java.util.Date;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.schema.Relationship.Direction;

@Node
public class Aktie {

	@Id @GeneratedValue
	private String id;
	
	@Property("datum")
	private java.util.Date datum = null;
	
	@Property("hoch")
	private String hoch = "";
	
	@Property("tief")
	private String tief = "";
	
	private String eroeffnung = "";
	
	private String ende = "";
	
	private String volumen = "";
	
	@Relationship(direction = Direction.OUTGOING, type = "KNOWS")
	private Dummy dummy = null;
	
	public Aktie() {
		
	}
	
	public Aktie(String id, Date datum, String hoch, String tief, String eroeffnung, String ende, String volumen, Dummy dummy) {
		this.id = id;
		this.datum = datum;
		this.hoch = hoch;
		this.tief = tief;
		this.eroeffnung = eroeffnung;
		this.ende = ende;
		this.volumen = volumen;
		this.dummy = dummy;
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getDatum() {
		return datum;
	}

	public void setDatum(Date datum) {
		this.datum = datum;
	}

	public String getHoch() {
		return hoch;
	}

	public void setHoch(String hoch) {
		this.hoch = hoch;
	}

	public String getTief() {
		return tief;
	}

	public void setTief(String tief) {
		this.tief = tief;
	}

	public String getEroeffnung() {
		return eroeffnung;
	}

	public void setEroeffnung(String eroeffnung) {
		this.eroeffnung = eroeffnung;
	}

	public String getEnde() {
		return ende;
	}

	public void setEnde(String ende) {
		this.ende = ende;
	}

	public String getVolumen() {
		return volumen;
	}

	public void setVolumen(String volumen) {
		this.volumen = volumen;
	}

	public Dummy getDummy() {
		return dummy;
	}

	public void setDummy(Dummy dummy) {
		this.dummy = dummy;
	}

	@Override
	public final String toString() {
		return "[Datum: " + datum + ", Eröffnung: " +  eroeffnung + ", Hoch: " + hoch + ", Tief: " + tief + ", Ende: " +  ende + ", Volumen: " + volumen + "]";
	}
}
