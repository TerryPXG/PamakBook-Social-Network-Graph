package atomikierg;

import javax.swing.*;
import java.time.LocalDateTime;
import java.awt.Dimension;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Date;

public class secondframe extends frames {
	
	private JButton postbtn;
	private JTextField postfield;
	private ArrayList<User>users;
	private User currentuser;
	private JTextArea allposts,suggested;
	private JLabel label,label2;
	private ArrayList<User> currsuggested=new ArrayList<>();
	private JFrame previous;

	public secondframe(firstframe f1,ArrayList<User>allusers,User u,firstframe previous)
	{
		super("Σελίδα Χρήστη",350,400,"Back to Login Screen",u.getName(),u.getEmail());
		
		users=allusers;
		this.currentuser=u;
		currsuggested=currentuser.Suggested();
		this.previous=previous;
		
		postbtn=new JButton("Post");
		label=new JLabel("Recent Posts by Friends");
		label2=new JLabel("Suggested friends");
		suggested=new JTextArea();
		
		
		
		allposts=new JTextArea(20,20);
		allposts.setRows(10);
		allposts.setColumns(25);
		allposts.setLineWrap(true);
		allposts.setWrapStyleWord(true);
		
		
		for(Posts p:u.Allposts()) 
			allposts.append(p+"\n");
		
	
		
		for(User U:currsuggested)
			suggested.append(U.getName()+"\n");

		postfield=new JTextField(15);
		postfield.setPreferredSize(new Dimension(250, 100));

		panel.add(postfield);
		panel.add(postbtn);
		panel.add(label);
		panel.add(allposts);
		panel.add(label2);
		panel.add(suggested);
		
		
		
		
		this.setVisible(true);
	
	
		ButtonListener listener=new ButtonListener();
		postbtn.addActionListener(listener);
		btn.addActionListener(listener);
	}
	
	public class ButtonListener implements ActionListener
	
	{
		
		public void  actionPerformed(ActionEvent e)
		{
			if(e.getSource().equals(btn))
				
			{
				previous.setVisible(true);
				dispose();			

			}
			
			
			else if(e.getSource().equals(postbtn))
				
			{
				String posttxt=postfield.getText();
				Date CurrentDate=new Date();
			
				Posts p =new Posts(currentuser.getName(),CurrentDate,posttxt);
				currentuser.addpost(p);
				allposts.setText(p+"\n"+allposts.getText());
				

				
				

					
				
				
			}
		}
		
	}

	

	
}