package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import model.Book;

public class MyBookDAO implements BookDAO {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();

	@Override
	public boolean addBook(Book newBook) {

		try {
			et.begin();
			em.persist(newBook);
			et.commit();
			return true;
		} catch (Exception e) {
			et.rollback();
			System.out.println(e.getMessage());
			return false;
		}
	}

	@Override
	public List<Book> viewAllBooks() {

		String jpql = "SELECT b FROM Book b";
		return em.createQuery(jpql, Book.class).getResultList();
	}

	@Override
	public boolean updateBookPrice(int bookId,String author, double price) {
	    Book book = em.find(Book.class, bookId);

	    if (book == null)
	        return false;

	    et.begin();
	    book.setBookPrice(price);
	    em.merge(book);
	    et.commit();
	    
	    return true;
	}

	@Override
	public boolean deleteBook(int bookId) {
		Book book = em.find(Book.class, bookId);

		if (book != null) {
			et.begin();
			em.remove(book);
			et.commit();
			return true;
		}

		return false;
	}

	@Override
	public List<Book> displayBookDetails(String bookTitle) {
		String jpql = "SELECT b FROM Book b WHERE b.title = :title";

		return em.createQuery(jpql, Book.class).setParameter("title", bookTitle).getResultList();
	}

}
