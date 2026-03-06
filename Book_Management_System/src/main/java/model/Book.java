package model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Book")
public class Book {
	
	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int BookId;
	
	private double BookPrice;
	private String BookTitle;
	private String BookAuthor;
	
	public Book() {
    }

    public Book(String bookTitle, String bookAuthor,double bookPrice) {
        this.BookPrice = bookPrice;
        this.BookTitle = bookTitle;
        this.BookAuthor = bookAuthor;
    }
	
	public int getBookId() {
		return BookId;
	}
	public void setBookId(int bookId) {
		BookId = bookId;
	}
	public double getBookPrice() {
		return BookPrice;
	}
	public void setBookPrice(double bookPrice) {
		BookPrice = bookPrice;
	}
	public String getBookTitle() {
		return BookTitle;
	}
	public void setBookTitle(String bookTitle) {
		BookTitle = bookTitle;
	}
	public String getBookAuthor() {
		return BookAuthor;
	}
	public void setBookAuthor(String bookAuthor) {
		BookAuthor = bookAuthor;
	}

	@Override
	public String toString() {
		return "Book {BookId=" + BookId + ", BookPrice=" + BookPrice + ", BookTitle=" + BookTitle + ", BookAuthor="
				+ BookAuthor + "}";
	}
}
