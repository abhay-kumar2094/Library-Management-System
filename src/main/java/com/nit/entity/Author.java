package com.nit.entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name="Authors")
public class Author {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long authorId;
	private String authorName;
	private String authorBio;
	
	@ManyToMany(mappedBy="authors")
	@JsonIgnore
	private List<Book> books;


	public Long getAuthorId() {
		return authorId;
	}

	public void setAuthorId(Long authorId) {
		this.authorId = authorId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public String getAuthorBio() {
		return authorBio;
	}
	
	public void setAuthorBio(String authorBio) {
		this.authorBio = authorBio;
	}

	public List<Book> getBooks() {
		return books;
	}

	public void setBooks(List<Book> books) {
		this.books = books;
	}
	
	
	public Author() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
        return "Author [authorId=" + authorId + ", authorName=" + authorName + ", authorBio=" + authorBio + "]";
    }
	
	
}
