package atomikierg;

import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;


public class firstframe extends frames {
	
	protected JButton btninfected;
	private ArrayList<User>allusers;
	
	public firstframe(ArrayList<User>users)
	{
		
		super("Είσοδος Χρήστη",300,400,"Enter User Page","Please enter your name...","");

		this.allusers=users;
		btninfected=new JButton("Show Potential Infections");

		panel.add(btninfected);
		
		txt2.setVisible(false);
		this.setVisible(true);
	
	
	ButtonListener listener=new ButtonListener();
	btn.addActionListener(listener);
	btninfected.addActionListener(listener);

	
	}
	
	public User finduser(String name)
	{
		
		
		
		for(User u:allusers) {
			if(u.getName().equals(name)) 
		
				return u;
		}
				return null;
		
	}
	
	

	
	
	public class ButtonListener implements ActionListener 
	
	{

		public void  actionPerformed(ActionEvent e)
		{
			String name=txt.getText();

			User current=finduser(name);
				
				
						if(e.getSource().equals(btn))
						{
							if(current!=null) {
							secondframe s2=new secondframe(firstframe.this,allusers,current,firstframe.this);
							s2.setVisible(true);
							firstframe.this.setVisible(false);
							}
							
							
							
							else 
			
								JOptionPane.showMessageDialog(null, "User "+name+" not found");
						}
			
								
						else if(e.getSource().equals(btninfected))
						{
							
							if(current!=null)
							new thirdframe(allusers,current,firstframe.this);
							
							
							else
								
								JOptionPane.showMessageDialog(null, "User "+name+" not found");

						}
		}	

	}

}




