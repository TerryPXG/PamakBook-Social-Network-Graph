package atomikierg;
import java.util.ArrayList;
public class User {
	
	
	private String name;
	private String email;
	private ArrayList<Groups>omades=new ArrayList<>();
	private ArrayList<User>friends=new ArrayList<>();
	private ArrayList<Posts>post=new ArrayList<>();

	
	

	
//constructor
	public User(String name, String email) 
	
	{
		
		
		
		//if(checkEmail(email,name)) 
		//{
		this.name = name;
		this.email = email;
		//}

	}
	
	
	
	public boolean checkEmail(String email,String name)
	{
		int index=-1;
		boolean found1=true;
		boolean found2=true;
		
				index=email.indexOf('@');
			
					if(!email.substring(0,3).equals("ics")&&!email.substring(0,3).equals("iss")&&!email.substring(0,3).equals("dai"))
						found1=false;
					
					
					if(index==-1||!email.substring(index+1).equals("uom.edu.gr"))
						found2=false;
						
						
					if(found1 && found2)
						return true;
					
					else 
						{
							
							System.out.println("User "+name+" has not been created. Email format is not acceptable");
							return false;
						}
			
	}


	
	public boolean found_User(User U)
	{
		
		
		if(this.equals(U))
			return true;
		
		
		for(User u:friends) {
			
			if(u.equals(U)) 
				return true;
			
			
			}
		
	return false;
			
		
	}
	
	public void AddUser(User U)
	{
		

		
		if(!found_User(U)) {
			friends.add(U);
			U.getFriends().add(this);
			System.out.println(name+" and "+U.name+" are now friends !");


		}
	}
	
	
	public ArrayList<User> mutual_friends(User U)
	{
		
		
		System.out.println("************************");
		System.out.println("common friends of "+this.getName()+" and "+U.getName());
		System.out.println("************************");

	ArrayList<User>mutuals=new ArrayList<>();
	
		for(User u:friends) {
			for(User v :U.friends) {
				if(u.getEmail().equals(v.getEmail())) {
					mutuals.add(v);
						break;
					}	
				}
			}

		return mutuals;
	}
	
		public void printfriends(int counter)
		
		{
			System.out.println("*********************");
			System.out.println("friends of " +this.getName());
			System.out.println("*********************");

			for(User u:friends)
			{
					System.out.println(counter+": "+u.getName());
					counter++;	
			}
				
				System.out.println("--------------------------");

			
		}
		
		
		
		public void printMutuals(ArrayList<User>m,int counter)
		
		{

			
			
			for(User u:m)
			{
				System.out.println(counter+"."+u.name);
				counter++;
			}
			
		}
		
	
		public void printGroups(int counter)
		
		{
			System.out.println("*********************** ");
			System.out.println("Groups that "+name+" has been enrolled in");
			System.out.println("*********************** ");

			
			
			for(Groups group :omades)
			{
				
				System.out.println(counter+":"+group.getName());
				counter++;
				
			}
			System.out.println("------------------------");

			
		}
		
		public ArrayList<User> virus()
		
		{
			
		ArrayList<User> infected=new ArrayList<>();
		
		 
				for(User u:this.getFriends())
					
				{
					
					 if (!u.getEmail().equals(this.getEmail())) {

			              if(!infected.contains(u)) 
			            	  
			                	infected.add(u);
					 }
					 
					 
					 
					for(User friendsof:u.getFriends()) {
						
						  if (!friendsof.getEmail().equals(this.getEmail())) {
	
				                	if(!infected.contains(friendsof)) 
				                		
				                		infected.add(friendsof);
				                
				             }    
			
						  }
			          }
			return infected;
	}
		
		
		public void print_infected(ArrayList<User>infected)
		
		{
			
			System.out.println(name+" has been infected. The following users have to be tested");
			
			for(User u:infected)
				
				System.out.println(u.name);

			
		}
		
		public void addpost(Posts p)
		
		{
			post.add(p);
			
			
		}

		
		
		public ArrayList<Posts> Allposts()
		{
			ArrayList<Posts>setofposts=new ArrayList<>();
			
			for(Posts p : post)
				
				setofposts.add(p);
			
			for(User friends : this.getFriends())
				for(Posts p2:friends.post)
					setofposts.add(p2);

			
			return setofposts;
		}
		
		public ArrayList<User> Suggested()
		{
			
			ArrayList<User> suggested=new ArrayList<>();
			
			
			
			
				for(User u:this.getFriends()) {
					for(User v:u.getFriends()) {
						
						if(!this.getFriends().contains(v)&&!v.equals(this)&&!suggested.contains(v))
						{
							suggested.add(v);
						}
					
					}
					
				}
		
			return suggested;
		}
		
	@Override
	
	public String toString()
	
	{
		return " name "+name+" email "+email;
	}
		
		
		
		
		
		
		
		//getters and setter

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public ArrayList<Groups> getOmades() {
			return omades;
		}

		public void setOmades(ArrayList<Groups> omades) {
			this.omades = omades;
		}

		public ArrayList<User> getFriends() {
			return friends;
		}

		public void setFriends(ArrayList<User> friends) {
			this.friends = friends;
		}
		public ArrayList<Posts> getPost() 
		{
			return post;
		}
		
		
	}

