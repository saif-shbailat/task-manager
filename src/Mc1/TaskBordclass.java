package Mc1;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class TaskBordclass extends JFrame implements ActionListener {

	JTextField text;
	JButton buttonadd,buttonDelete,buttonDeleteAll,buttondone;
	 String[]priorits;
	JComboBox combo,combo2;
	JLabel labeltit,labeltotal,space;
	TaskManager task =new TaskManager();
	JTable table;
	DefaultTableModel model;
	
public TaskBordclass() {
	
	setTitle(" Task Board frame ");
setSize(550,350);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


 labeltit =new JLabel("Task Title");
 text =new JTextField(10);
 buttonadd =new JButton(" Add");
 String[]priorits= {"High","Medium","Low"};
combo =new JComboBox(priorits);
JPanel panel1 =new JPanel();


panel1.add(labeltit);
panel1.add(text);
panel1.add(combo);
panel1.add(buttonadd);

add(panel1,BorderLayout.NORTH);



String[]column= {"###","TaskTitle","priority","status"};
model=new DefaultTableModel (column,0);
table = new JTable(model);
JScrollPane scroll = new JScrollPane(table);
 
buttonDeleteAll =new JButton("Delete All");
buttonDelete  =new JButton("Delete Task");
buttondone =new JButton("مكتمله");

String[]combofilter= {"غير مكتمله","مكتمله","الكل"};
combo2 =new JComboBox(combofilter);

labeltotal =new JLabel("اجمالي المهام = 0  المكتمله = 0");
space =new JLabel("   ");

 JPanel paneldelet =new JPanel();
 paneldelet.add(buttonDelete);
 paneldelet.add(buttonDeleteAll);
 paneldelet.add(buttondone);
 paneldelet.add(combo2);
 paneldelet.add(space);
 paneldelet.add(labeltotal);
 add(scroll,BorderLayout.CENTER);
 
 add(paneldelet,BorderLayout.SOUTH);

 buttondone.addActionListener(this);
 buttonDelete.addActionListener(this);
buttonadd.addActionListener(this);
buttonDeleteAll.addActionListener(this);

combo2.addActionListener(this);

setVisible(true);
}


public void refreshTable() {
	
   model.setRowCount(0); 
   String selected = combo2.getSelectedItem().toString();
   
   int total=task.getTask().size();
   int complete=0;
   
   
   for (int i = 0; i < task.getTask().size(); i++) {
       Task t = task.getTask().get(i);
       
       String status2;
       if (t.isDone() == true) {
           status2 = "مكتملة";
           complete++;
       } else {
           status2 = "غير مكتمله";
       }
       
       if (selected.equals("الكل")) {
    	   
    Object[] row = {(i + 1), t.gettitle(), t.getpriority(), status2};
           model.addRow(row);
           } 
       else if (selected.equals("مكتملة") && t.isDone() == true) {
    	   
     Object[] row = {(i + 1), t.gettitle(), t.getpriority(), status2};
           model.addRow(row);
       } 
       else if (selected.equals("غير مكتمله") && t.isDone() == false) {
           Object[] row = {(i + 1), t.gettitle(), t.getpriority(), status2};
           
            model.addRow(row);
   }
   }
   
  labeltotal.setText(" اجمالي المهام "+total+" المكتمله "+complete);
   }

public void actionPerformed(ActionEvent e) {
	
	if(e.getSource()==buttonadd) {
		
		String title =text.getText().trim();
		
		String selectpriorty =(String) combo.getSelectedItem().toString();
		
		if(title.isEmpty()) {
			
			JOptionPane.showMessageDialog(this,"يرجى ادخال  المهمه ");
			return;
		}
		else  {
			if(selectpriorty.equals("High")) {
				
			HighpriorityTask a =new  HighpriorityTask(title,selectpriorty);
	
	task.addtask(a);
			
     JOptionPane.showMessageDialog(this, "تنبيه هذه  المهمة عاجلة");
    }
else {
            Task a = new Task(title, selectpriorty);
      task.addtask(a);
 }

   text.setText("");
        refreshTable();
    }
			
			}

			if (e.getSource() == buttonDelete) {
	            int row = table.getSelectedRow();
	            
	            if (row != -1) {
	            	 JOptionPane.showMessageDialog(this, "سيتم حذف هذه المهمه");
	                task.deleteTask(row);
	                refreshTable();
	            }
		}
			if (e.getSource() == buttonDeleteAll) {
				
				for(int i=0;i<task.getTask().size();i++) {
					
					Task t =task.getTask().get(i);
					
					if(t.isDone()==true) {
						task.deleteTask(i);
						i--;
						
					}
				}
				
			refreshTable();
			}
			if (e.getSource() == combo2) {
			
				refreshTable();
			}
			
			if (e.getSource() == buttondone) {
			    int row = table.getSelectedRow();
			    if (row == -1) {
			        JOptionPane.showMessageDialog(this, "اختر مهمة تم اكمالها!");
			        return;
			    }
			
			    task.getTask().get(row).setisDone(true);
			    refreshTable();
}
}
	
			}

