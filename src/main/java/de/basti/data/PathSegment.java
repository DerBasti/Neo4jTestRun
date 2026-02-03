package de.basti.data;

import org.neo4j.driver.types.Path.Segment;

public class PathSegment {

	private Node startNode = null;
	private Relationship relationship = null;
	private Node endNode = null;
	
	public PathSegment(Node startNode, Relationship relationship, Node endNode) {
		this.startNode = startNode;
		this.relationship = relationship;
		this.endNode = endNode;
	}
	
	public PathSegment(Segment neo4jSegment) {
		startNode = new Node(neo4jSegment.start());
		endNode = new Node(neo4jSegment.end());
		Relationship.Direction direction = neo4jSegment.relationship().startNodeElementId().contentEquals(neo4jSegment.start().elementId()) ? Relationship.Direction.OUTGOING_FROM_START : Relationship.Direction.INCOMING_TO_START;
		relationship = new Relationship(neo4jSegment.relationship().type(), direction);
	}
	
	public Node getStartNode() {
		return startNode;
	}
	public void setStartNode(Node startNode) {
		this.startNode = startNode;
	}
	public Relationship getRelationship() {
		return relationship;
	}
	public void setRelationship(Relationship relationship) {
		this.relationship = relationship;
	}
	public Node getEndNode() {
		return endNode;
	}
	public void setEndNode(Node endNode) {
		this.endNode = endNode;
	}
	
	@Override
	public String toString() {
		return "[" + startNode.toString() + relationship.toString() + endNode.toString() + "]"; 
	}
	
}
