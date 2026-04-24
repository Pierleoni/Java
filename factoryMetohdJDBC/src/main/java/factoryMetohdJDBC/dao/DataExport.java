package factoryMetohdJDBC.dao;

import java.util.List;

public interface DataExport {
	public void export(List<String> data, String fileName); 
	public String getMime(); 
	

}
