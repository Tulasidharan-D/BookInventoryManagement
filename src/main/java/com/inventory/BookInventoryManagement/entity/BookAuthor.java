package com.inventory.BookInventoryManagement.entity;
import jakarta.persistence.*;
@Entity
@Table(name="book_author")
public class BookAuthor {
   @Id
   @Column(name="ID")
   private Long id;
   @Column(name="ISBN",nullable=false,length=13)
   private String isbn;
   @Column(name="AuthorName",nullable=false,length=100)
   private String authorName;
   public BookAuthor() {
	super();
   }
   public Long getId() {
	return id;
   }
   public void setId(Long id) {
	this.id = id;
   }
   public String getIsbn() {
	return isbn;
   }
   public void setIsbn(String isbn) {
	this.isbn = isbn;
   }
   public String getAuthorName() {
	return authorName;
   }
   public void setAuthorName(String authorName) {
	this.authorName = authorName;
   }
   public BookAuthor(Long id, String isbn, String authorName) {
	super();
	this.id = id;
	this.isbn = isbn;
	this.authorName = authorName;
   }
   @Override
   public String toString() {
	return "BookAuthor [id=" + id + ", isbn=" + isbn + ", authorName=" + authorName + "]";
   }
   
}
