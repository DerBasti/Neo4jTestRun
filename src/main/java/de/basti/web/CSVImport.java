package de.basti.web;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import de.basti.query.Neo4JQueryHandler;

@Profile("DEV")
@RestController
public class CSVImport {
	
	private static final Logger logger = LoggerFactory.getLogger(CSVImport.class);

	@Autowired
	private Neo4JQueryHandler neo4jHandler;	
	private File lastCsvFile;
	
	@RequestMapping(
		produces = MediaType.TEXT_PLAIN_VALUE,
		path = "/csv"
	)
	public String getCsv() {
		String fileContent = "";
		if(lastCsvFile != null) {
			try(BufferedInputStream bos = new BufferedInputStream(new FileInputStream(lastCsvFile))) {
				fileContent = new String(bos.readAllBytes());
			} catch(IOException ex) {
				
			}
		}
		return fileContent.isBlank() ? "[NO CSV SET]" : fileContent;
	}
	
	@RequestMapping(
		path = "/csv/reset"
	)
	public String resetCsv() {
		if(lastCsvFile != null) {
			logger.debug("CSV file {} exists. Deleting...", lastCsvFile.getName());
			boolean deletionSuccess = lastCsvFile.delete();
			logger.debug("Delete was {}", (deletionSuccess ? "successful" : "not successful"));
			lastCsvFile = null;
		}
		return "Last set CSV was successfully reset.";
	}

	@PostMapping(
		consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
		produces = MediaType.TEXT_PLAIN_VALUE,
		path = "/csv"
	)
	public String readCsv(@RequestParam("file") MultipartFile csv, @RequestParam("creationQueryForRow") String creationQueryForRow, @RequestParam(name ="hasCsvHeaderRow", required=false, defaultValue = "TRUE") Boolean hasCsvHeaderRow) {
		lastCsvFile = cloneFile(csv);
		boolean successfullyCloned = (lastCsvFile != null);
		if(successfullyCloned) {
			boolean containsHeader = hasCsvHeaderRow != null && Boolean.TRUE.equals(hasCsvHeaderRow);
			neo4jHandler.importData(creationQueryForRow, containsHeader);
		}
		return (successfullyCloned ? "Reading file " + csv.getOriginalFilename() + "(" + csv.getSize() + " bytes) was successful" : "Reading file failed. See logs for more information.");
	}
	
	private File cloneFile(MultipartFile csv) {
		try {
			if(lastCsvFile != null) {
				lastCsvFile.delete();
				lastCsvFile = null;
			}
			lastCsvFile = File.createTempFile("temp_csv", "csv");
			Files.copy(csv.getInputStream(), lastCsvFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
			lastCsvFile.deleteOnExit();
		} catch (IOException ex) {
			ex.printStackTrace();
		}
		return lastCsvFile;
	}
}
