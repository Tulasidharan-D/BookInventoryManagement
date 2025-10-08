package com.inventory.BookInventoryManagement.entity;

import jakarta.persistence.*;
@Entity
@Table(name="author")
public class Author {
   @Id
   @Column(name="authorID")
   private Long authorId;
   @Column(name="LastName",nullable=false,length=50)
   private String lastName;
   @Column(name="FirstName",nullable=false,length=50)
   private String firstName;
   @Column(name="Photo",length=5)
   private String photo;
   
   public Long getAuthorId() {
	return authorId;
   }
   public void setAuthorId(Long authorId) {
	this.authorId = authorId;
   }
   public String getLastName() {
	return lastName;
   }
   public void setLastName(String lastName) {
	this.lastName = lastName;
   }
   public String getFirstName() {
	return firstName;
   }
   public void setFirstName(String firstName) {
	this.firstName = firstName;
   }
   public String getPhoto() {
	return photo;
   }
   public void setPhoto(String photo) {
	this.photo = photo;
   }
   public Author() {
	super();
   }
   public Author(Long authorId, String lastName, String firstName, String photo) {
	super();
	this.authorId = authorId;
	this.lastName = lastName;
	this.firstName = firstName;
	this.photo = photo;
   }
   @Override
   public String toString() {
	return "Author [authorId=" + authorId + ", firstName=" + firstName + ", lastName=" + lastName +", photo=" + photo
			+ "]";
   }
   
}
