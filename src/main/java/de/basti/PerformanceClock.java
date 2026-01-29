package de.basti;

public class PerformanceClock {

	private long startDuration = System.currentTimeMillis();
	
	public PerformanceClock() {
		
	}
	
	public void reset() {
		startDuration = System.currentTimeMillis();
	}
	
	public long getDuration() {
		return System.currentTimeMillis() - startDuration;
	}
}
