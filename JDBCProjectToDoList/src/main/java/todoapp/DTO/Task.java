package todoapp.DTO;

public class Task {
	private Integer id; 
	private String task; 
	private boolean done; 
	public Task(Integer id, String task) {
		
		this.id = id;
		this.task = task;
		done = false;
		
	}
	
	
	
	
	public Task(String task) {
		
		this.task = task;
		this.done = false;
	}




	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getTask() {
		return task;
	}
	public void setTask(String task) {
		this.task = task;
	}
	public boolean isDone() {
		return done;
	}
	public void setDone(boolean done) {
		this.done = done;
	}




	
	
	
	
}
