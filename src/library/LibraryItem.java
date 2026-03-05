package library;

abstract class LibraryItem {
	
	protected String id;
	protected String title;
	protected String author;
	protected boolean isborrowed;
	
	public LibraryItem(String id,String title,String author) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isborrowed = false;
	}

	
	public String getid() {
		return id;
	}
	public String gettitle() {
		return title;
	}
	public String getauthor() {
		return author;
	}
	public boolean isborrowed() {
		return isborrowed;
	}
	
	public void borrowItem() {
		isborrowed = true;
	}
    public void returnItem() { 
    	isborrowed = false; 
    }
	
	public abstract void displayInfo();
}

class Book  extends LibraryItem{
	
	
	public Book(String id,String title,String author) {
		super(id,title,author);
	}
	
	//override
	public void displayInfo() {
		System.out.println("book id :" + id + "  title :"+title+"  author :"+author+"  borrow :"+(isborrowed ? "yes":"no"));
	}

}

