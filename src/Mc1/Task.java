package Mc1;

public class Task {
	
	private String title;
	private String priority;
	private boolean isDone;
	
	public Task(String title, String priority) {
		
	this.title=title;
	this.priority=priority;
	this.isDone = false;	
		
	}

	public String gettitle() {
		
		return title;
		
	}
	public void  settitle(String title) {
		
this.title=title;		
	}
	public String getpriority() {
		
		return priority;
	}
public  void setpriority(String priority) {
		
		this. priority= priority;
	}
public  boolean isDone() {
	return isDone;	
}
public  void setisDone(boolean isDone) {
	this.isDone=isDone;
}
}
