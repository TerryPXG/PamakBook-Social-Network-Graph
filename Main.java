package atomikierg;

import java.util.*;
public class Main {

	public static void main(String[] args) {

		
		User u1=new User("Makis", "iis2598@uom.edu.gr");
		User u2 = new User("Petros", "ics2524@uom.edu.gr");
		User u3 = new User("Maria", "iis2512@uom.edu.gr");
		User u4 = new User("Gianna", "iis25133@uom.edu.gr");
		User u5 = new User("Nikos", "dai1758@uom.edu.gr");
		User u6 = new User("Babis", "ics25104@uom.edu.gr");
		User u7 = new User("Stella", "dai1827@uom.edu.gr");
		User u8 = new User("Eleni", "ics2586@gmail.com");
		
		
		u1.AddUser(u2);
		u1.AddUser(u5);
		u5.AddUser(u6);
		u3.AddUser(u4);
		u3.AddUser(u2);
		u4.AddUser(u6);
		u5.AddUser(u3);
		u1.AddUser(u6);
		u5.AddUser(u2);
		u7.AddUser(u1);
		
		
		
		ArrayList <User>mutuals=new ArrayList<>();
		mutuals=u5.mutual_friends(u4);
		
		

		u5.printMutuals(mutuals,1);
		
		System.out.println("------------------------");

		mutuals=u5.mutual_friends(u1);

		u1.printMutuals(mutuals,1);

		System.out.println("------------------------");
		
		u1.printfriends(1);
		u3.printfriends(1);


		Groups g1 = new Groups("WebGurus","A group for web passionates");
		ClosedGroup g2 = new ClosedGroup("ExamSolutions","Solutions to common exam	questions"); 

		g1.AddUser_inGroup(u4);
		g1.AddUser_inGroup(u3);
		g1.AddUser_inGroup(u2);
	
		
		g2.AddUser_inGroup(u4);
		g2.AddUser_inGroup(u5);
		g2.AddUser_inGroup(u6);
		g2.AddUser_inGroup(u5);

		
		
		u4.printGroups(1);
		
		g1.printGroup(1);
		g2.printGroup(1);

		
		ArrayList <User>infected=u4.virus();
		
		u4.print_infected(infected);


		
		
		
		ArrayList<User>allusers =new ArrayList<>();
		
		allusers.add(u1);
		allusers.add(u2);
		allusers.add(u3);
		allusers.add(u4);
		allusers.add(u5);
		allusers.add(u6);
		allusers.add(u7);
		


	

		
		new firstframe(allusers);
	
		
	}

}
