package account;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.Scanner;

public class Librarymain {

	public static void main(String[] args) {
				Scanner scanner = new Scanner(System.in);
		        ArrayList<Library> books = new ArrayList<>();
		        
		        while (true) {
		            // Menu
		            System.out.println("\n--- Library Menu ---");
		            System.out.println("1. Add Book");
		            System.out.println("2. Remove Book (by ISBN)");
		            System.out.println("3. Search Book");
		            System.out.println("4. Display All Books");
		            System.out.println("5. Exit");
		            System.out.print("Enter your choice: ");
		            int choice = scanner.nextInt();
		            scanner.nextLine(); // consume newline
		            
		            // Handle choices
		            if (choice == 1) {
		                // Add book
		                System.out.print("Enter title: ");
		                String title = scanner.nextLine();
		                System.out.print("Enter author: ");
		                String author = scanner.nextLine();
		                System.out.print("Enter ISBN: ");
		                String isbn = scanner.nextLine();

		                Library l = new Library(title, author,isbn);
		                books.add(l);
		                System.out.println("Book added!");
		                
		            } else if (choice == 2) {
		                // Remove book
		                System.out.print("Enter ISBN to remove: ");
		                String isbnToRemove = scanner.nextLine();

		                boolean found = false;
		                for (int i = 0; i < books.size(); i++) {
		                    if (books.get(i).isbn.equals(isbnToRemove)) {
		                        books.remove(i);
		                        found = true;
		                        System.out.println("Book removed.");
		                        break;
		                    }
		                    
		                }

		                if (!found) {
		                    System.out.println("Book not found.");
		                }

		            } else if (choice == 3) {
		                // Search book
		                System.out.print("Enter title, author or ISBN to search: ");
		                String keyword = scanner.nextLine().toLowerCase();
		                
		                for (Library b :books) {
		                    if(keyword.equals(b.isbn)){                	
		                        System.out.println(b.author+" "+b.isbn +" "+b.title);
		                    }
		                    else{
		                    	System.out.println("not found");
		                    }
		                }

		              
		            } else if (choice == 4) {
		                // Display all books
		                if (books.isEmpty()) {
		                    System.out.println("No books in the library.");
		                } else {
		                    for (Library b : books) {
		                        System.out.println(b);
		                    }
		                }
		                
		            } else if (choice == 5) {
		                // Exit
		                System.out.println("Exiting program. Goodbye!");
		                break;

		            } else {
		                System.out.println("Invalid choice. Try again.");
		            }
		        }

		        scanner.close();
				

	}

}
