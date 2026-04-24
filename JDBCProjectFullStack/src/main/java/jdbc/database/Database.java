package jdbc.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

			// creo l'url per connettermi al database
			 private static final String URL = "jdbc:postgresql://localhost:5432/biblioteca";
			 // creo costante USER 
			 private static final String USER = "postgres"; 
			 // dichiaro costante Password
			 private static final String PSW = "postgres";
			 
			 
			 public static Connection getConnection() throws SQLException{
				return DriverManager.getConnection(URL, USER, PSW);  
			 }
	
}
