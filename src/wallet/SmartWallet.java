package wallet;

public class SmartWallet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] expenses = {300, -150, 500, 0, -20};
		int limit = 1000;
		
		System.out.println("Financial data scrubbing...");
		
		for (int i = 0; i < expenses.length; i++) {
			if (expenses[i] < 0) {
				expenses[i] = 0;
			}
		}
		
		int total = 0;
		for (int i = 0; i < expenses.length; i++) {
			total += expenses[i];
		}
		
		System.out.println("Total amount spent: " + total + "$");
		
		if (total > limit) {
			System.out.println("Limit exceeded! Need to save.");
		} else if (total == 0) {
			System.out.println("Zero spending - you are a legend of saving!");
		} else {
			System.out.println("Great! You are within budget!");
		}

	}

}