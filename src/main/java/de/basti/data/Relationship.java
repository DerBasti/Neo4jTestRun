package de.basti.data;

public class Relationship {

	private String name;
	private Direction direction;
	
	public Relationship(String name, Direction direction) {
		this.name = name;
		this.direction = direction;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Direction getDirection() {
		return direction;
	}

	public void setDirection(Direction direction) {
		this.direction = direction;
	}
	
	
	public String toString() {
		String result = "";
		if(direction == Direction.OUTGOING_FROM_START) {
			result = "[" + name + "]->";
		} else {
			result = "<-[" + name + "]";
		}
		return result;
	}

	public enum Direction {
		OUTGOING_FROM_START,
		INCOMING_TO_START;
		
		@Override
		public String toString() {
			return this.ordinal() == 0 ? "Outgoing" : "Incoming";
		}
	}
}
