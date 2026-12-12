package atomikierg;
import java.util.ArrayList;
public class ClosedGroup extends Groups {
	
	
	
	
	
	
	
	//constructor

	public ClosedGroup(String name, String description)
	
	{
		super(name, description);
	}
	
	
	
	
	
	public void AddUser_inGroup(User u)
	
	
	
	{
		ArrayList <User>members_closed=super.getMembers();

			
			if(members_closed.isEmpty()) 
			{
			
				members_closed.add(u);
				u.getOmades().add(this);
	
				System.out.println(u.getName()+" has been successfully enrolled in group "+this.getName());
	
			    return ;
			}
		
		
			
	
				
			for(User member:members_closed) {
				for(User v:u.getFriends()) {
				
				if(member.getEmail().equals(v.getEmail()))
				{
					members_closed.add(u);
					u.getOmades().add(this);
	
					System.out.println(u.getName()+" has been successfully enrolled in group "+this.getName());
					return ;
				}	
				
			}
				
		}
				
				System.out.println("FAILED: "+u.getName()+" cannot be enrolled in group"+this.getName());
	}
	
}
