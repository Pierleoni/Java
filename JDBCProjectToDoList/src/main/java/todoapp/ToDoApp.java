package todoapp;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import todoapp.DAO.TaskDAO;
import todoapp.DTO.Task;

public class ToDoApp {
	
	public static void stampaTasks() {
		try {
			List<Task> listaTasks = TaskDAO.findAll(); 
			System.out.println("===========TASKS===============");
			if(listaTasks.isEmpty()) {
				System.out.println("Lista vuota");
			}else {
				for (Task t : listaTasks) {
					System.out.println("ID: " + t.getId() + ".\nTask: " + t.getTask());
				}
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =  new Scanner(System.in); 
		int contatore = 0; 

		while (true) {
			System.out.println("=========Menu============");
			System.out.println("1 - Inserisci task");
			System.out.println("2 - Visualizza tasks");
			System.out.println("0 - Esci");
			
			String scelta = sc.nextLine().trim(); 
			
			switch (scelta) {
			case "1":
				while (true) {
					
					System.out.println("Inserisci il task");
					String insertTask = sc.nextLine().trim(); 
					Task t = new Task(insertTask);
					TaskDAO.insert(t);
					contatore++; 
					System.out.println("Vuoi inserire un altro task? [Y/N]");
					String risposta = sc.nextLine().trim().toLowerCase(); 
					if (!risposta.equals("y")) {
						break; 
					}
				}
				System.out.println("Hai inserito " + contatore + " task in questa sessione.");
			case "2": 
				stampaTasks(); 
				break; 
			case "0": 
				System.out.println("Chiusura applicazione...");
				break; 
			default: 
				System.out.println("Scelta non valida");
			}
			
			
//			if(newTask.equals("1")) {
//				
//
//				System.out.println("Inserisci il task");
//
//				String insertTask = sc.nextLine().trim(); 
//				Task t = new Task(insertTask); 
//				TaskDAO.insert(t); 
//				System.out.println("Vuoi continuare ad inserire task?[Y/N]");
//				String response = sc.nextLine().trim(); 
//				if(response.equals("y")) {
//					System.out.println("Inserisci il task");
//
//					String anotherTask = sc.nextLine().trim(); 
//					Task task = new Task(anotherTask); 
//					TaskDAO.insert(task); 
//				}else {
//					System.out.println("Buona giornata");
//					break; 
//				}
				
				
//			}else if(newTask.equals("2")) {
//				stampaTasks(); 
//				break; 
//				
//			}
			
			
		}
		

	}

}
