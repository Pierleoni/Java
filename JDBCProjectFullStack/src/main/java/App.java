import java.sql.Connection;

//import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import jdbcFullStack.dao.LibroDAO;
import jdbcFullStack.dto.LibroDTO;

public class App {
	static void getLibri(Connection c) throws SQLException {
		
		String selectLibri = "select * from Libro"; 
		try(PreparedStatement psSelect = c.prepareStatement(selectLibri)) {
			ResultSet rs = psSelect.executeQuery(); 
			while(rs.next()) {
				
				// siccome il "select *" non garantisce l'ordine bisogna estrarre tutti i campi della tabella
				int id = rs.getInt("id");
				String titolo = rs.getString("titolo"); 
				String autore = rs.getString("autore"); 
				double prezzo = rs.getDouble("prezzo"); 
				System.out.println(id+ " - " + titolo + " - " + autore+" - " +prezzo);
				
				
			}
		} catch (SQLException e) {
			// TODO: handle exception
			System.out.println("Errore JDBC: " + e.getMessage());
		}finally {
			c.close();
		}
	}
	
	
	static int insertBook(Connection c, String titolo, String autore, double prezzo) throws SQLException {
		String insertSql = "insert into libro(titolo, autore,prezzo) values (?,?,?)";
		int key = -1;
		try(PreparedStatement psInsert = c.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
			psInsert.setString(1, "Harry Porter"); 
			psInsert.setString(2, "J.K. Rowling");
			psInsert.setDouble(3, 20.00);
			int righe = psInsert.executeUpdate(); 
			if(righe==1) {
				try (ResultSet keys = psInsert.getGeneratedKeys()) {
					if(keys.next()) {
						System.out.println("id libro " + keys.getInt(1));
						key = keys.getInt(1);
					}
				}
			}
			System.out.println("Ho inserito " + righe + " righe" );
		} 
		return key;
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// fare la connessione a postgresql 
		// andare su questo sito : https://mvnrepository.com/
		// cercare postgresl jdbc 
		// cliccare su postgresql driver realese 2026 
		// cliccare sull'ultima realese 
		// scendere in basso e copiare le dipendenze 
		// incollare le dipendenze su pom.xml 
		
		
		
		// creo l'url per connettermi al database
//		 final String URL = "jdbc:postgresql://localhost:5432/biblioteca";
//		 // creo costante USER 
//		 final String USER = "postgres"; 
//		 // dichiaro costante Password
//		 final String PSW = "postgres";
		 
//		 try {
			 
			 LibroDAO libroDao = new LibroDAO(); 
			 LibroDTO libro1 = new LibroDTO("Informatica per tutti", "Rob del", 9.9); 
			 LibroDTO libro2 = new LibroDTO("Fluent FratemScript", "Ciro Gates", 6.66); 
			 
//			 int chiave = libroDao.insert("Informatica per tutti", "Rob del", 9.9);
			 boolean ok = libroDao.insert(libro1) ; 
			 boolean ok2 = libroDao.insert(libro2); 
			 
//			 int chiave2 = libroDao.insert("Fluent FratemScript", "Ciro Gates", 6.66);
			 if(ok && ok2) {
				System.out.println("Libro inserito con id: " + libro1.getId()+"." + "\nLibro inserito con id: " + libro2.getId()); 
			 }else {
				 System.out.println("Libro non inserito");
			 }
			 
			 
			 StampaLibri();
//			 System.out.println(chiave);
//			 System.out.println(chiave2);
			 
//			 // Dichiaro la connessione al server 
//			Connection conn = DriverManager.getConnection(URL, USER, PSW); 
//			getLibri(conn);
//			// Dichiaro query
//			String insertSql= "Insert into libro(titolo,autore, prezzo) values(?,?,?)";
//			try (PreparedStatement psInsert = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)){
//				psInsert.setString(1, "La Bibbia"); 
//				psInsert.setString(2, "Sconosciuto");
//				psInsert.setDouble(3, 40.00);
//				// esegue l'insert 
//				int righe = 0;//psInsert.executeUpdate(); 
//				if(righe==1) {
//					try(ResultSet keys = psInsert.getGeneratedKeys()){
//						if(keys.next()) {
//							System.out.println("id libro " + keys.getInt(1));
//						}
//					}
//				}
//				System.out.println("Ho inserito " + righe + " righe" );
//				
//				
//			}
//			
//			// facciamo la select 
//			String selectSql = "Select id, titolo, autore, prezzo from libro"; 
//			// prepara la query per essere eseguita
//			try(PreparedStatement psSelect = conn.prepareStatement(selectSql)){
//				ResultSet rs = psSelect.executeQuery(); 
//				System.out.println("------------------Lista libri---------------------");
//				while(rs.next()) {
//					int id  = rs.getInt("id"); 
//					String titolo = rs.getString("titolo"); 
//					String autore = rs.getString("autore"); 
//					double prezzo = rs.getDouble("prezzo"); 
//					
//					System.out.println(id + " - " + titolo+ " - "+autore+" - "+prezzo);
//				}
//			}
			
			
			 
//		} catch (SQLException e) {
//			// TODO: handle exception
//			System.out.println("Errore JDBC " + e.getMessage());
//		}
		
		
		 
		 
		 
		 
		 
		 
		 
	
	}
	public static void StampaLibri()  {
		try {
			List<LibroDTO> libri = LibroDAO.findAll();
			System.out.println("=========TODO LIST============");
			if(libri.isEmpty()) {
				System.out.println("Lista vuota");
			}else {
				for (LibroDTO l : libri) {
					System.out.println("Libro con id: " + l.getId() + " titolo: " + l.getTitolo() + " autore: " + l.getAutore() + " prezzo: " + l.getPrezzo());
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}
}
