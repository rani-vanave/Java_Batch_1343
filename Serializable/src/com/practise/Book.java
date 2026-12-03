package com.practise;

public class Book {
	int bookId;
	String bookName;
	String authorName;
	boolean available=true;
	public Book(int bookId, String bookName, String authorName, boolean available) {
		
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.available = available;
	}
	public Book(int i, String string, String string2) {
		// TODO Auto-generated constructor stub
	}
	void issueBook() {
		if(available) {
			available=false;
			System.out.println("Book Issued Successfully");
		}else {
			System.out.println("Book is Already Issued");
		}
	}
	void returnBook() {
		if(!available) {
			available=true;
			System.out.println("Book Return Successfully");
		}else {
			System.out.println("Book is Already Available"); 
			
	}
	}
	void displayBookDetails() {
		System.out.println("Book ID : " + bookId);
		System.out.println("Book Name : " + bookName);
		System.out.println("Author Name : " + authorName);
		if(available) {
			System.out.println("Status : Available");
		}else {
			System.out.println("Status : Issued");
		}
	}
}

