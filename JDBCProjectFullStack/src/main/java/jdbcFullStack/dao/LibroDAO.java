package jdbcFullStack.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import jdbc.database.Database;
import jdbcFullStack.dto.LibroDTO;

public class LibroDAO {
	
	// metodo statico che restituisce una lista di LibriDTO
	// corrisponde a una select
	public  static List<LibroDTO> findAll() throws SQLException{
		String sql = "Select id, titolo, autore, prezzo from libro order by id"; 
		List<LibroDTO> libri = new ArrayList<LibroDTO>();
		Connection conn = null; 
		try{
			conn = Database.getConnection();
			 PreparedStatement psSelect = conn.prepareStatement(sql); 
			 ResultSet rs = psSelect.executeQuery(); 
			 while(rs.next()) {
				 LibroDTO l = new LibroDTO(rs.getInt("id"), rs.getString("titolo"), rs.getString("autore"), rs.getDouble("prezzo")); 
				 libri.add(l); 
			 }
		} catch (Exception e) {
			System.out.println("Errore: " +e.getMessage());
		}finally {
			if (conn!=null) {
				conn.close();
			}
		}
		return libri; 
		
	}
	
	public boolean insert (LibroDTO l ) {
		int chiave = -1; 
		String insertSql= "Insert into libro(titolo,autore, prezzo) values(?,?,?)";
		// creo la connession con il database e la assegno a una reference Connection
		try ( Connection conn = Database.getConnection(); 
				// preparo la query ad esesere eseguita andando a popolare i marcatori 
				// tramite reference conn invoco metodo prepareStatement e come argomento passo la stringa della query 
				// come secondo argomento faccio generare gli id come se fossero serial 
				PreparedStatement psInsert = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)){
			
			psInsert.setString(1, l.getTitolo()); 
			psInsert.setString(2, l.getAutore());
			psInsert.setDouble(3, l.getPrezzo());
			// esegue l'insert 
			int righe = psInsert.executeUpdate(); 
			if (righe == 0) {
				throw new SQLException("Non è stata inserita nessuna riga"); 
			}
			
				try(ResultSet keys = psInsert.getGeneratedKeys()){
					if(keys.next()) {
						System.out.println("id libro " + keys.getInt(1));
						chiave = keys.getInt(1);
						l.setId(chiave);
						return true; 
					}
				}
			//throw new SQLException("Non ha recuperato l'id");  
			return false; 
			
			
		}catch (SQLException e) {
			System.out.println("Errore nell'inserimento: " + e.getMessage());
			return false; 
		}
	}
	
}
