package de.basti;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.neo4j.repository.config.EnableNeo4jRepositories;

import de.basti.query.Neo4JQueryHandler;
import de.basti.query.Neo4jCredentials;

@SpringBootConfiguration
@EnableNeo4jRepositories(basePackages = "de.basti.repository")
public class TestConfig {

	@Bean
	public Neo4jCredentials neo4jCredentials() {
		Neo4jCredentials creds = new Neo4jCredentials();
		creds.setNeo4jUrl("neo4j://localhost");
		creds.setUserName("neo4j");
		creds.setUserPassword("bla12345");
		
		return creds;
	}
	
	@Bean
	public Neo4JQueryHandler neo4jHandler(Neo4jCredentials credentials) {
		return new Neo4JQueryHandler(credentials);
	}
}
