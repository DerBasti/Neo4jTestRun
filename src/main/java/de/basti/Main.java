package de.basti;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.neo4j.driver.types.Path;
import org.neo4j.driver.types.Path.Segment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication(scanBasePackageClasses = Main.class)
public class Main {

	@Autowired
	private Neo4JHandler neo4jHandler;
	
	public static void main(String... args) {
		SpringApplication.run(Main.class, args);
	}
	

	@RequestMapping("/")
	public String home() {
		DataChangedResults perf = neo4jHandler.run(new Neo4jQueryTemplate("""
            	CREATE (a:Person {name: $keoName})
            	CREATE (b:Person {name: $bastiName})
            	CREATE (a)-[:KNOWS]->(b)
            """, Map.of("keoName", "Keo", "bastiName", "Basti")));
		String result = String.format("%d Nodes created, %d Relationships created. Duration: %d milliseconds", perf.getNodesCreated(), perf.getRelationshipsCreated(), perf.getTimeTakenInMilliseconds());
		return result;
	}
	
	@RequestMapping("/query")
	public String query() {
		//List<Person> personsList = neo4jHandler.runWithResult(new Neo4jQueryTemplate("MATCH (a:Person)-[:KNOWS]->(b:Person) return a;"), t -> t.get("a").as(Person.class));
		//String persons = String.format("Person amount: %d [%s]", personsList.size(), personsList.stream().map(p -> p.name()).collect(Collectors.joining(",")));
		List<Path> pathLists = neo4jHandler.runWithPathResult(new Neo4jQueryTemplate("(a:Person)-[:KNOWS]->(b:Person)"));
		String pathStr = "";
		for(Path path : pathLists) {
			Iterator<Segment> seg = path.iterator();
			while(seg.hasNext()) {
				Segment segment = seg.next();
				System.out.println("Start(): " + segment.start().toString() + ", End: " + segment.end().toString());
			}
			String currentPath = String.format("[%s-[:KNOWS]->%s]<br/>", path.start().get("name"), path.end().get("name"));
			System.out.println(currentPath);
			pathStr += currentPath;
		}
		return pathStr;
	}
	
	/*
	DataChangedResults perf = handler.run("""
            	CREATE (a:Person {name: $keoName})
            	CREATE (b:Person {name: $bastiName})
            	CREATE (a)-[:KNOWS]->(b)
            """, Map.of("keoName", "Keo", "bastiName", "Basti"));
	 */		
}
