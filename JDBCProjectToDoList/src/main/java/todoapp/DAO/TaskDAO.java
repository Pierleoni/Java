package todoapp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import todoapp.DTO.Task;
import todoapp.database.Database;

public class TaskDAO {
	
	
	
	public static List<Task> findAll() throws SQLException{
		String sqlSelect = "select id, task,done from tasks ORDER BY id";
		List<Task> tasks = new ArrayList<Task>(); 
		try (Connection conn = Database.getConnection();
				PreparedStatement psSelect = conn.prepareStatement(sqlSelect);
				ResultSet rs = psSelect.executeQuery()){
			while(rs.next()) {
				Task task = new Task(rs.getInt("id"), rs.getString("task")); 
				task.setDone(rs.getBoolean("done"));
				tasks.add(task); 
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tasks; 
		}
	
	
	public static boolean insert(Task t) {
		int chiave = -1; 
		String sqlInsert = "Insert into tasks(task) values(?)"; 
		try (Connection conn = Database.getConnection(); 
				PreparedStatement psInsert = conn.prepareStatement(sqlInsert,Statement.RETURN_GENERATED_KEYS)) {
			psInsert.setString(1, t.getTask());
			int righe = psInsert.executeUpdate(); 
			if(righe == 0) {
				throw new SQLException("Non è stata inserita nessuna riga"); 
			}
			try(ResultSet keys = psInsert.getGeneratedKeys()) {
				if (keys.next()) {
					chiave = keys.getInt(1);
					System.out.println("id task: " + chiave);
					t.setId(chiave); 
					return true; 
				}
			}
			return false; 
		} catch (SQLException e) {
			System.out.println("Errore nell'inserimento: " + e.getMessage());
			return false; 
		}
	}

}
