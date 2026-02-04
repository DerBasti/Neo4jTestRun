package de.basti;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.basti.data.Path;
import de.basti.query.Neo4JQueryHandler;
import de.basti.query.Neo4jQueryBuilder;
import de.basti.query.Neo4jQueryTemplate;
import de.basti.repository.AktieRepository;

@RestController
@SpringBootApplication(scanBasePackageClasses = Main.class)
public class Main {
	
	private static final Logger logger = LoggerFactory.getLogger(Neo4JQueryHandler.class);

	@Autowired
	private Neo4JQueryHandler neo4jHandler;
	
	@Autowired
	private AktieRepository aktieRepository;
	
	public static void main(String... args) {
		SpringApplication.run(Main.class, args);
	}
	
	@RequestMapping("/aktie")
	public String readAktie() {
		Neo4jQueryTemplate template = Neo4jQueryBuilder.withQuery("MATCH (a:Aktie) return a;").build();
		List<Aktie> aktienEntries = neo4jHandler.executeRead(template, (record) -> { return record.get("a").as(Aktie.class); });
		return aktienEntries.stream().map(Aktie::toString).collect(Collectors.joining("<br/>"));
	}
	
	@RequestMapping("/suche")
	public String suche() throws ParseException {
		var format = new SimpleDateFormat("dd.MM.yyyy");
		var monoAktie = aktieRepository.findByDatumBetween(format.parse("01.12.2020"), format.parse("30.12.2020"));
		return "";
	}
	
	@RequestMapping("/path") 
	public String readPath() {
		Neo4jQueryTemplate template = Neo4jQueryBuilder.withQuery("MATCH path=(:Aktie)-[:KNOWS]->(:Dummy) return path;").build();
		List<Path> paths = neo4jHandler.executeReadPath(template, "path");
		paths.forEach(path -> path.getSegments().forEach(seg -> {
			Aktie aktie = seg.getStartNode().as(Aktie.class);
			logger.info("Aktie: {}", aktie.toString());
		}));
		return ":)";
	}
}
