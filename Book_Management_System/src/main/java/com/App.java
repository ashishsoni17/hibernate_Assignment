package com;
import java.util.List;
import java.util.Scanner;

import dao.BookDAO;
import dao.MyBookDAO;
import model.Book;

public class App {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		BookDAO dao = new MyBookDAO();

		while (true) {

			System.out.println("===== BOOK MANAGEMENT SYSTEM =====");
			System.out.println("1. Add New Book");
			System.out.println("2. View All Books");
			System.out.println("3. Update Book Price");
			System.out.println("4. Delete Book");
			System.out.println("5. Display Book By Title");
			System.out.println("6. Exit");

			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:

				System.out.println("Enter Book Title:");
				String title = sc.nextLine();

				System.out.println("Enter Author Name:");
				String author = sc.nextLine();

				System.out.println("Enter Book Price:");
				double price = sc.nextDouble();

				Book newBook = new Book(title, author, price);

				boolean result = dao.addBook(newBook);

				if (result)
					System.out.println("Book Added Successfully");
				else
					System.out.println("Failed to Add Book");

				break;

			case 2:

				List<Book> books = dao.viewAllBooks();

				if (books.isEmpty()) {
					System.out.println("No Books Found");
				} else {
					for (Book b : books) {
						System.out.println(b);
					}
				}

				break;

			case 3:

				System.out.println("Enter Book ID:");
				int bookId = sc.nextInt();

				System.out.println("Enter Author Name:");
				String authorName = sc.next();
				
				System.out.println("Enter New Price :");
				double nprice = sc.nextDouble();
				

				boolean updated = dao.updateBookPrice(bookId, authorName,nprice);

				if (updated)
					System.out.println("Book Updated Successfully");
				else
					System.out.println("Book Not Found");

				break;

			case 4:

				System.out.println("Enter Book ID to Delete:");
				int deleteId = sc.nextInt();

				boolean deleted = dao.deleteBook(deleteId);

				if (deleted)
					System.out.println("Deletion Successfull....");
				else
					System.out.println("Book Not Found !");

				break;

			case 5:

				System.out.println("Enter Book Title:");
				String bookTitle = sc.nextLine();

				List<Book> bookList = dao.displayBookDetails(bookTitle);

				if (bookList.isEmpty()) {
					System.out.println("No matches Found !");
				} else {
					for (Book b : bookList) {
						System.out.println(b);
					}
				}

				break;

			case 6:
				System.out.println("Exiting....");
				System.exit(0);
				
			default:
				System.out.println("Invalid !");
			}
		}
	}
}