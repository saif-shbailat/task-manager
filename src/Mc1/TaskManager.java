package Mc1;

import java.util.ArrayList;

public class TaskManager {


	private ArrayList<Task>tasks =new ArrayList<>();
	
	public void addtask(Task t) {
		
		tasks.add(t);
	}
	public void deleteTask(int index) {
		
		if(index >=0 && index <tasks.size()) {
			
			tasks.remove(index);
		}
	}
	public ArrayList<Task>  getTask(){
		
		return(tasks);
	}
	public ArrayList<Task> getFilterTasks(String filter){
	
		
		ArrayList<Task>filtered=new ArrayList<>();
		
		for(int i=0;i<tasks.size();i++) {
			
			Task t=tasks.get(i);
			
			if(filter.equals("مكتمله")&& t.isDone()==true ) {
				
			filtered.add(t);	
				
			}
			else if(filter.equals("غير مكتمله")&& t.isDone()==false) {
				
				filtered.add(t);
			}
		}
			return(filtered);
		}
	}
		



