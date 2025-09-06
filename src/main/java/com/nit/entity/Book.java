package com.nit.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name="Books")
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long bookId;
	private String bookName;
	private int totalCopies;
	private int availableCopies;
	
	
	//Book && Author ManyToMany Relationship
	@ManyToMany(cascade=CascadeType.ALL)
	@JoinTable(
		    name = "book_author",
		    joinColumns = @JoinColumn(name = "bookId"),
		    inverseJoinColumns = @JoinColumn(name = "authorId")
		)
	@JsonIgnore
	private List<Author> authors;
	
	//Book && Category ManyToOne Relationship
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="categoryId")
	@JsonIgnore
	private Category category;
	
	
	
	//Book && Publisher ManyToMany Relationship
	@ManyToMany
	@JoinTable(
			name="book_publisher",
	joinColumns=@JoinColumn(name="bookId"),
	inverseJoinColumns=@JoinColumn(name="publisherId")
	)
	@JsonIgnore
	private List<Publisher> publishers;
	
	
	//Book && BorrowRecord OneToMany Relationship
	@OneToMany(mappedBy="book",cascade = CascadeType.ALL)
	@JsonIgnore
	List<BorrowRecord> borrowRecord;
	
	//Book && Reservation ManyToMany Relationship
	@ManyToMany
	@JoinTable(
			name="book_reservation",
			joinColumns=@JoinColumn(name="bookId"),
			inverseJoinColumns=@JoinColumn(name="reservationId")
			)
	@JsonIgnore
	List<Reservation> reservations;

	
	
	public long getBookId() {
		return bookId;
	}

	public void setBookId(long bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}
	
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public int getTotalCopies() {
		return totalCopies;
	}

	public void setTotalCopies(int totalCopies) {
		this.totalCopies = totalCopies;
	}

	public int getAvailableCopies() {
		return availableCopies;
	}

	public void setAvailableCopies(int availableCopies) {
		this.availableCopies = availableCopies;
	}

	public List<Author> getAuthors() {
		return authors;
	}

	public void setAuthors(List<Author> authors) {
		this.authors = authors;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public List<Publisher> getPublishers() {
		return publishers;
	}

	public void setPublishers(List<Publisher> publishers) {
		this.publishers = publishers;
	}

	public List<BorrowRecord> getBorrowRecord() {
		return borrowRecord;
	}

	public void setBorrowRecord(List<BorrowRecord> borrowRecord) {
		this.borrowRecord = borrowRecord;
	}

	public List<Reservation> getReservations() {
		return reservations;
	}

	public void setReservations(List<Reservation> reservations) {
		this.reservations = reservations;
	}
	
	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
	    return "Book [bookId=" + bookId + ", bookName=" + bookName + "]";
	}
}
