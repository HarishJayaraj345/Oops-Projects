package UserManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Service {
	
	Scanner sc = new Scanner(System.in);
	ArrayList<User> list = new ArrayList<>();
	
	//add user
	public void AddUser(User user) {
		list.add(user);
		System.out.println("   Successfully user Added ☑️  ");
	}
	
	//update user
	public void updateUser(int id,int password) {
		boolean correct =false;
	    for (int i = 0; i < list.size(); i++) {
	        if (list.get(i).getId() == id && list.get(i).getpassword()==password) {
	            correct = true;
	            
	            System.out.println("what you want to change :");
	            System.out.println("1.password");
	            System.out.println("2.location");
	            System.out.println("3.email");
	            System.out.println("Enter your choice :");
	            int choice = sc.nextInt();
	            
	            switch(choice) {
	            case 1:
	            	System.out.println("Enter new Password :");
	            	int newpassword = sc.nextInt();
	            	list.get(i).setpassword(newpassword);
	            	System.out.println("new password updated...");
	            	break;
	            case 2:
	            	System.out.println("Enter new location :");
	            	String newlocation = sc.next();
	            	list.get(i).setLocation(newlocation);
	            	System.out.println("new location updated...");
	            	break;
	            case 3:
	            	System.out.println("Enter new email :");
	            	String newemail = sc.next();
	            	list.get(i).setEmail(newemail);
	            	System.out.println("new email updated...");
	            	break;
	            default :
	            	System.out.println("Choice invalid !");
	            	break;
	            }
	            
	        }
	    }
	    if(!correct) {
	    	System.out.println("Inavlid id or password !");
	    }
	}

	
	//show users
	public void ShowUser() {
		System.out.println("---All User Details 👲 ---");
		int count=1;
		for(User u : list) {
			System.out.printf("%d. id: %s Name: %s Password: %s Location: %s Email: %s%n",
	        count++, u.getId(), u.getName(), u.getpassword(), u.getLocation(), u.getEmail());
		}
	}
	
	//delete user
	public void DeleteUser(int id) {
		for(int i=0;i<list.size();i++) {
			if(list.get(i).getId()==id) {
				list.remove(i);
				System.out.println("  User Successfully Deleted ☑️");
				return;
			}
		
		}
		System.out.println("User not Found ⚠️");
	}

}
