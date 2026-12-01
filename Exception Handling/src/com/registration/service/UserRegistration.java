package com.registration.service;

import com.registration.exception.InvalidUserException;

public class UserRegistration {
	private String username;
	private String email;
	private int age;
	private String password;

	public UserRegistration(String username, String email, int age, String password) {

		this.username = username;
		this.email = email;
		this.age = age;
		this.password = password;

	}

	public void registerUser() throws InvalidUserException {
		if (username.isBlank() || username == null) {
			throw new InvalidUserException("Username cannot be empty");
		}
		if (!(email.contains("@") || email == null)) {
			throw new InvalidUserException("Invalid email address");
		}

		if (age < 18) {
			throw new InvalidUserException("Age must be 18 or above");
		}

		if (password.length() < 8 || password == null) {
			throw new InvalidUserException("Password must contain at least 8 characters");
		}

		System.out.println("User registration successful!");
		System.out.println("Welcome, "+ username);
	}

}
