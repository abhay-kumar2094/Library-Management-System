package com.nit.entity;

import java.time.LocalDate;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="BorrowRecords")
public class BorrowRecord {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long borrowId;
	
	//BorrowRecord && User ManyToOne Relationship
	@ManyToOne
	@JoinColumn(name="userId")
	@JsonIgnore
	private User user;
	
	
	//BorrowRecord && Book ManyToOne Relationship
	@ManyToOne
	@JoinColumn(name="bookId")
	@JsonIgnore
	private Book book;
	
	private LocalDate issueDate;
	private LocalDate dueDate;
	private LocalDate returnDate;

	
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="fineId")
	private Fine fine;
	
	public Long getBorrowId() {
		return borrowId;
	}

	public void setBorrowId(Long borrowId) {
		this.borrowId = borrowId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public LocalDate getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(LocalDate issueDate) {
		this.issueDate = issueDate;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDate returnDate) {
		this.returnDate = returnDate;
	}

	public Fine getFine() {
		return fine;
	}

	public void setFine(Fine fine) {
		this.fine = fine;
	}
	
	public BorrowRecord() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "BorrowRecord [borrowId=" + borrowId + ", issueDate=" + issueDate + ", dueDate=" + dueDate
				+ ", returnDate=" + returnDate + "]";
	}
	
	
	
	
}
