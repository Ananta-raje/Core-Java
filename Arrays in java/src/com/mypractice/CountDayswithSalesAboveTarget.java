package com.mypractice;

public class CountDayswithSalesAboveTarget {

	public static int countDays(int [] sales, int target) {
		int days = 0;
		
		for (int i : sales) {
			if (i > 1000) {
				days++;
			}
		}
		
		return days;
	}

	public static void main(String[] args) {
		int[] sales = { 1200, 800, 1500, 900, 2000 };
		int target = 1000;

		System.out.println(countDays(sales, target));
	}
}
