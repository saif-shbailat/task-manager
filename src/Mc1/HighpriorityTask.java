package Mc1;

public class HighpriorityTask extends Task {

private String alertMessage;

	public  HighpriorityTask(String title,String priority) {
		
	super(title,priority);	
	this.alertMessage=" تنبيه هذه المهمة عاجلهه ";
	}
}
