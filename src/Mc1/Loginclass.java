package Mc1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Loginclass extends JFrame implements ActionListener {

	JTextField textuser;
	JTextField textpass;
	JLabel labelerror;
	JLabel labelpass;
	JLabel labeluser;
	JButton	buttonlog;
	JButton	buttoncan;
	JButton	buttonadd;
	JPanel panel1 =new JPanel();
	JPanel panel2 =new JPanel();
	JPanel panel3 =new JPanel();
	

	
	public  Loginclass(){
	
		setTitle(" Login Frame ");
	setSize(500,300);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
	
	JLabel labeltit =new JLabel(" Task Manager ");
	
	labeltit.setFont(new Font("Arial",Font.BOLD,30));
	
	
	 labeluser =new JLabel(" User Name ");
	
	 textuser =new JTextField(10);
	
	 labelpass =new JLabel(" Password ");
	 textpass =new JTextField(10);
	
	
	 labelerror =new JLabel();
	labelerror.setForeground(Color.RED);
	
		buttonlog =new JButton("log in");
		buttoncan =new JButton("cancel");	
	
		
	
		
	panel1.add(labeltit);
	panel2.add(labeluser);
	panel2.add(textuser);
	
	panel2.add(labelpass);
	panel2.add(textpass);
	
	 panel3.add(buttonlog);
	panel3.add(buttoncan);
	panel3.add(labelerror);	
		
		add(panel1,BorderLayout.NORTH);
		
		add(panel2,BorderLayout.CENTER);
		add(panel3,BorderLayout.SOUTH);
		
		setVisible(true);
	
	
	buttonlog.addActionListener(this);
	
	
	
	}
	
	
public static void main (String [] args) {
	
	new Loginclass();
}

public void actionPerformed(ActionEvent e) {

	if(e.getSource()==buttonlog) {
	String user = textuser.getText();
	String pass = textpass.getText();
	
	if(user.equals("saif") && pass.equals("55555")) {
		
		new TaskBordclass();
		
		dispose();
	}
	else {
		
		labelerror.setText("Error , not correct");
		
	}
	
	}
	
			  }
		
		

		
}










