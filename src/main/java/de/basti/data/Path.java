package de.basti.data;

import java.util.ArrayList;
import java.util.List;


public class Path {

	private List<PathSegment> segments = new ArrayList<>();
	
	public Path() {
		
	}
	
	public Path(org.neo4j.driver.types.Path path) {
		path.iterator().forEachRemaining(seg -> segments.add(new PathSegment(seg)));	
	}
	
	public List<PathSegment> getSegments() {
		return segments;
	}

	public void setPathSegments(List<PathSegment> segments) {
		this.segments = segments;
	}
	
	public void addPathSegment(PathSegment pathSegment) {
		segments.add(pathSegment);
	}
}
