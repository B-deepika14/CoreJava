package account;

class Library {
    String title;
    String author;
    String isbn;
    
public Library() {
	
}
public Library(String title, String author, String isbn) {
		this.title = title;
		this.author = author;
		this.isbn = isbn;
	}

public String toString() {
    return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn;
}

}


