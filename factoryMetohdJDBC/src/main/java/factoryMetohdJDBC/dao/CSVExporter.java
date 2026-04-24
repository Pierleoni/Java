package factoryMetohdJDBC.dao;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVExporter implements DataExport {
	
	private static CSVExporter instanceCsvExporter;
	
	private CSVExporter() {
		
	}
	
	public static CSVExporter getInstance() {
		if(instanceCsvExporter == null) {
			instanceCsvExporter = new CSVExporter(); 
			
		}
		return instanceCsvExporter; 
	}
	
	

	@Override
	public void export(List<String> data, String fileName) {
		// 1. Unisce le stringhe separate da virgola + ritorno a capo finale
        String content = String.join(",", data) + "\n";

        try {
        	BufferedWriter bf = 
        	new BufferedWriter(new FileWriter(fileName, true));
        	bf.write(content);
        	 bf.close();
        } catch (IOException e) {
        	e.printStackTrace();
        }
		
	}

	@Override
	public String getMime() {
		
		return "text/cvs";
	}
	

}
