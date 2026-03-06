package dao;

import java.util.List;

import model.Book;

public interface BookDAO {
	
	public boolean addBook(Book newBook);
	public List<Book> viewAllBooks();
	public boolean updateBookPrice(int bookId, String Author, double price);
	public boolean deleteBook(int bookId);
	public List<Book> displayBookDetails(String bookTitle);
}
