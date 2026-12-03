package com.tka;

public class Book {
	private int bookId;
	private String bookName;
	private String authorName;
	private boolean isStatus;

	public Book(int bookId, String bookName, String authorName, boolean isStatus) {

		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.isStatus = isStatus;
	}

	public void issueBook() {
		if (isStatus) {
			System.out.println("Booked already issued ");
		} else {
			isStatus = true;
			System.out.println("Book issued succefully!!");
		}

	}

	public void returnBook() {
		if (!isStatus) {
			System.out.println("Fistr issue book then return!!");
		} else {
			isStatus = false;
			System.out.println("Book return succefully!!");
		}

	}
}
