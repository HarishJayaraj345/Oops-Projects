package library;

import java.util.Scanner;

public class LMS {  //Library Management system
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Library library = new Library(5); //  5 books
     int choice;

     do {
         System.out.println("=====  LIBRARY MANAGEMENT SYSTEM =====");
         System.out.println("1. Add Book");
         System.out.println("2. Display All Books");
         System.out.println("3. Borrow Book");
         System.out.println("4. Return Book");
         System.out.println("5. Exit");
         System.out.print("Enter your choice: ");
         choice = sc.nextInt();
         sc.nextLine(); 

         switch (choice) {
             case 1:
                 System.out.print("Enter Book ID: ");
                 String id = sc.nextLine();
                 System.out.print("Enter Book Title: ");
                 String title = sc.nextLine();
                 System.out.print("Enter Author: ");
                 String author = sc.nextLine();
                 library.addBook(new Book(id, title, author));
                 break;

             case 2:
                 library.displayAllBook();
                 break;

             case 3:
                 System.out.print("Enter Book ID to borrow: ");
                 String borrowId = sc.nextLine();
                 library.borrowbook(borrowId);
                 break;

             case 4:
                 System.out.print("Enter Book ID to return: ");
                 String returnId = sc.nextLine();
                 library.returnbook(returnId);
                 break;

             case 5:
                 System.out.println(" Exiting... Thank you for using LMS!");
                 break;

             default:
                 System.out.println(" Invalid choice! Try again.");
         }
     } while (choice != 5);

     sc.close();
 }
}


