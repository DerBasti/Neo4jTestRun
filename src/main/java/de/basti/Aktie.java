package de.basti;

public record Aktie(String datum, String eroeffnung, String hoch, String tief, String ende, String volumen) {

	@Override
	public final String toString() {
		return "[Datum: " + datum + ", Eröffnung: " +  eroeffnung + ", Hoch: " + hoch + ", Tief: " + tief + ", Ende: " +  ende + ", Volumen: " + volumen + "]";
	}
}
