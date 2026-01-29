package de.basti;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.GraphDatabase;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootConfiguration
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
	public Neo4JHandler neo4jHandler(Neo4jCredentials credentials) {
		return new Neo4JHandler(credentials);
	}
}
