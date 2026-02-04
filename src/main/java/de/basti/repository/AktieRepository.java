package de.basti.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

import de.basti.Aktie;

@Repository
public interface AktieRepository extends Neo4jRepository<Aktie, String> {

	Optional<Aktie> findByDatum(String datum);
	
	List<Aktie> findByDatumBetween(Date start, Date ende);
}
