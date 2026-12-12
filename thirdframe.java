package atomikierg;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;


public class thirdframe  extends frames{

	private JLabel label1,label2;
	private JTextArea context;
	private JButton backtologin;
	private ArrayList<User>allusers;
	private User currentuser;
	private ArrayList<User> infected;
	private JFrame previous;
	
	
	
	
	public thirdframe(ArrayList<User>allusers,User u,JFrame previous)
	
	{
		super("Potential infections",380,300,"","","");
		
		
		this.allusers=allusers;
		currentuser=u;
		this.previous=previous;
		
		
		context=new JTextArea(20,20);
		backtologin=new JButton("Back To Login Screen");
		infected=currentuser.virus();
		
		
	
		context.setWrapStyleWord(true);
		context.setEditable(false);
		context.setRows(10);
		context.setColumns(5);

		context.append("*****************************************************************************\n"+
		currentuser.getName()+" has been infected.The following users have to be tested\n"+
				"*****************************************************************************\n");
		
		
		for(User U:infected)
			context.append(U.getName()+"\n");
		
		panel.add(context);
		panel.add(backtologin);

		txt.setVisible(false);
		txt2.setVisible(false);
		btn.setVisible(false);
		this.setVisible(true);
		
		
		
			ButtonListener listener=new ButtonListener();
			backtologin.addActionListener(listener);
	}
			public  class ButtonListener implements ActionListener
			{
				
				public void actionPerformed(ActionEvent e)
				{
					
					if(e.getSource().equals(backtologin))
					{
							
					previous.setVisible(true);
						dispose();
					}

					
				}
	
		
			}
}
	
	
	
	

