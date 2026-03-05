package UserManagementSystem;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Service service = new Service();
		
     while(true) {
    	 System.out.println("---------User Management System--------------");
    	 System.out.println("1.Add User");
    	 System.out.println("2.Update User");
    	 System.out.println("3.Show allUser");
    	 System.out.println("4.Delete User");
    	 System.out.println("5.Exit");
    	 
    	 System.out.println("Enter your choice :");
    	 int choice = sc.nextInt();
    	 
    	 switch(choice) {
    	 case 1:
    		 System.out.println("Enter id :");
    		 int id = sc.nextInt();
    		 sc.nextLine(); 
    		 System.out.println("Enter Name :");
    		 String name = sc.nextLine();
    		 System.out.println("Enter password :");
    		 int password = sc.nextInt();
    		 sc.nextLine();
    		 System.out.println("Enter Location :");
    		 String location =sc.nextLine();
    		 System.out.println("Enter email :");
    		 String email =sc.nextLine();
    		 
    		 User u = new User(id,name,password,location,email);
    		 service.AddUser(u);
    		 break;
    	 case 2:
    		    System.out.println("Enter User ID to Update:");
    		    int oldid = sc.nextInt();
    		    sc.nextLine(); 
    		    System.out.println("Enter password :");
       		    int oldpwd = sc.nextInt();
                service.updateUser(oldid,oldpwd);
                break;
    	 case 3:
    		  service.ShowUser();
    		 break;
    	 case 4:
    		 System.out.println("Enter a id to Delete");
				int stu_id = sc.nextInt();
				service.DeleteUser(stu_id);
    		 break;
    	 case 5:
    		 System.out.println("Thank you...");
    		 System.exit(0);
    		 
    	 default :
    		 System.out.println("Invalid choice !");
    	 }
     }

	}

}
