package library;

public class Library {
	
	private Book books[];
	private int count;
	
	public Library(int size) {
		books = new Book[size];
		count =0;
	}
	
	public void addBook(Book book) {                         //addBook
		if(count < books.length) {
			books[count] = book;
			count++;
			System.out.println(book.gettitle() + " Book added .");
		} 
		else {
			System.out.println("Library is full ! can't add more book.");
		}
	}
	
	public void displayAllBook() {                        //show all books
		System.out.println("Library Books :");
		for(int i=0;i<count;i++) {
			books[i].displayInfo();
		}
	}
	
	public void borrowbook(String id) {                   //borrow book
		for(int i=0;i<count;i++) {
			if(books[i].getid().equals(id) && !books[i].isborrowed()) {
				books[i].borrowItem();
		      System.out.println("you borrowed :" + books[i].gettitle());
		      return;
			}
		
		}
	 System.out.println("your book not found or already borrowed");
   }
	
	public void returnbook(String id) {                   //return1 book
		for(int i=0;i<count;i++) {
			if(books[i].getid().equals(id) && !books[i].isborrowed()) {
				books[i].returnItem();
		      System.out.println("you returned :" + books[i].gettitle());
		      return;
			}
		}
	 System.out.println("your book not found or nor borrowed");
   }
	
	
	
	
	
}
