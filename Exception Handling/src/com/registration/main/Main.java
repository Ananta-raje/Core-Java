package com.registration.main;

import com.registration.exception.InvalidUserException;
import com.registration.service.UserRegistration;

public class Main {
	public static void main(String[] args) {
		UserRegistration user = new UserRegistration("Ananta", "abc@123456", 23, "abc123456");

		try {
			user.registerUser();
		} catch (InvalidUserException e) {
			System.out.println(e.getMessage());
		}

	}
}
