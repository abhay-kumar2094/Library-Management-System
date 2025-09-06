package com.nit.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name="Fines")
public class Fine {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long fineId;
	
	@OneToOne(mappedBy="fine")
	@JsonIgnore
	private BorrowRecord borrowRecord;
	
	private double amount;
	private boolean paid;
	
	public Long getFineId() {
		return fineId;
	}
	public void setFineId(Long fineId) {
		this.fineId = fineId;
	}
	public BorrowRecord getBorrowRecord() {
		return borrowRecord;
	}
	public void setBorrowRecord(BorrowRecord borrowRecord) {
		this.borrowRecord = borrowRecord;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public boolean isPaid() {
		return paid;
	}
	public void setPaid(boolean paid) {
		this.paid = paid;
	}
	public Fine() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
	    return "Fine [fineId=" + fineId + ", amount=" + amount + ", paid=" + paid + "]";
	}
	
	
	
	
}
