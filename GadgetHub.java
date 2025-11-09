package com.codegnan.oopexamples;

import java.util.Scanner;

public class GadgetHub {
	public static int calculateTotalPrice(int[] prices) {
		int sum=0;
		for(int price:prices) {
			sum+=price;
		}
		if(sum<=10000) {
			return sum;
		}else {
			return 0;//else return zero (invalid total)
		}
	}
		
	//non static methos to update price based on category
	public int updateItemPrice(int[] prices, int index, String category) {
		double multiplier=1.0;//default multipler
		if(category.equalsIgnoreCase("electronics")) {
			multiplier=1.1;
		}else {
			if(category.equalsIgnoreCase("appliences")) {
				multiplier=1.2;
			}
		}
		//calculate updated price using multiplier
		int updated=(int)(prices[index]*multiplier);
		if(updated<=10000) {
			return updated;
		}else {
			return 0;
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();// step1 array size
		int[] prices=new int[n]; // create an array w.r.t to size
		for(int i=0; i<n; i++) {
			prices[i]=sc.nextInt();//insert an elements into prices array
		}
		int index = sc.nextInt();//take index from user
		String category = sc.next();//category from end user
		//call static method to calculate total price
		int total = GadgetHub.calculateTotalPrice(prices);
		GadgetHub hub = new GadgetHub();
		int upadtedPrices = hub.updateItemPrice(prices, index, category);
        System.out.println(total+" "+upadtedPrices);
        sc.close();
	}

}
