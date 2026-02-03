package de.basti.query;

import java.util.List;
import java.util.function.Function;

import org.neo4j.driver.Record;

public interface QueryExecutedCallback {

	<ResultType> List<ResultType> onTransformRecord(Function<Record, ResultType> transformMapper);
}
