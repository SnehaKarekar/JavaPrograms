package collection;

public class Book {
	int id, quantity;    
	String name,author,publisher;
	
	public Book(int id, String name, String author, String publisher, int quantity) {
		super();
		this.id = id;
		this.quantity = quantity;
		this.name = name;
		this.author = author;
		this.publisher = publisher;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", quantity=" + quantity + ", name=" + name + ", author=" + author + ", publisher="
				+ publisher + "]";
	}
	
}
