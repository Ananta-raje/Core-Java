package com.tcs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindFactorsOfANumber {
	public static void main(String[] args) {

		List<Integer> list = new ArrayList<>();
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				list.add(i);
			}
		}
		
		System.out.println(list);

	}
}
