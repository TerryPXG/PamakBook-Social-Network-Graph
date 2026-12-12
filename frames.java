package atomikierg;
import javax.swing.*;
import javax.swing.JFrame;

 public  abstract class  frames extends JFrame{
	
	protected JButton btn;
	protected JTextField txt,txt2;
	protected JPanel panel;
	
	
	public frames (String title,int height,int width,String btnmessage,String txtmessage,String txtmessage2)
	{
		
		this.setVisible(true);
		this.setTitle(title);
		this.setSize(height,width);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		panel=new JPanel();
		txt=new JTextField(txtmessage);
		txt2=new JTextField(txtmessage2);
		btn=new JButton(btnmessage);


		panel.add(txt);
		panel.add(txt2);
		panel.add(btn);
		this.setContentPane(panel);
		
		
		}

}
