package atomikierg;
import java.util.*;


public class Posts implements Comparable<Posts> {
	
	
	private Date date;
	private String text;
	private String username;
	
	
	
	
	
	public  Posts(String username,Date date,String text)

	{
		this.date=date;
		this.text=text;
		this.username=username;

	}

	
	public int compareTo (Posts other)
	{
		return date.compareTo(other.date);
		
	}
	
   
	@Override
	
	public String toString()
	
	{
		return  username+",  "+date+",  " +text+"";
	}
	
	



	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}

	public String getUsername() {
		return username;
	}

	public void setU(String username) {
		this.username = username;
	}
	
	
	
	
	
	

}
