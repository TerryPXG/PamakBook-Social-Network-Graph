package atomikierg;
import java.util.ArrayList;


public class Groups {
	private String name;
	private String description;
    private ArrayList<User>members=new ArrayList<>();


    
    //constructor
    
	public Groups(String name,String description)
	
	{
		this.name=name;
		this.description=description;
		
	}
	
	
	
	public Boolean belongs(User U)
	{
		
	
		
		for(User u:members)
		{
			if(u==U)
				
			return true;
			
		}
		return false;
		
		
		
	}

	public void AddUser_inGroup(User u)
	
		{
			
			if(!belongs(u))
			members.add(u);
			u.getOmades().add(this);
			System.out.println(u.getName()+" has been successfully enrolled in group "+name);
			
		}




	public void printGroup(int counter)
	{
		
		System.out.println("*********************");

		System.out.println("members of group "+name);

		System.out.println("*********************");

		for(User mem : members)
		{
			
			System.out.println(counter+": "+mem.getName());
			counter++;
			
		}
		System.out.println("------------------------");

		
		
		
		
	}
	
	//getters and setters

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public ArrayList<User> getMembers() {
			return members;
		}

		public void setMembers(ArrayList<User> members) {
			this.members = members;
		}
		
}
