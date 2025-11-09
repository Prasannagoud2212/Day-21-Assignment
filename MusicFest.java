package com.codegnan.oopexamples;

import java.util.Scanner;

public class MusicFest {
		    // Static method to compute total discount for all tickets
	    static int computeTotalDiscount(int[] prices) {
	        if (prices == null || prices.length == 0) return 0;
	        
	        int sum = 0;
	        for (int price : prices) {
	            if (price < 0) return 0; // validation
	            sum += price;
	        }
	        
	        int discount = (int)(sum * 0.10); // 10% discount
	        return Math.min(discount, 1000);  // cap at 1000
	    }

	    // Non-static method to compute discount for a specific ticket
	    int computeTicketDiscount(int price, String type) {
	        if (price < 0 || type == null) return 0;
	        double discount = 0;
	        
	        if (type.equalsIgnoreCase("early")) {
	            discount = price * 0.20; // 20% for early
	        } else if (type.equalsIgnoreCase("regular")) {
	            discount = price * 0.05; // 5% for regular
	        } else {
	            return 0; // invalid type
	        }
	        
	        return (int)Math.min(discount, 1000); // rounded down and capped
	    }

	    // Main method
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        int n = sc.nextInt();
	        int[] prices = new int[n];
	        for (int i = 0; i < n; i++) {
	            prices[i] = sc.nextInt();
	        }
	        
	        int index = sc.nextInt();
	        String type = sc.next();
	        
	        int totalDiscount = computeTotalDiscount(prices);
	        
	        MusicFest fest = new MusicFest();
	        int ticketDiscount = fest.computeTicketDiscount(prices[index], type);
	        
	        System.out.println(totalDiscount + " " + ticketDiscount);
	        sc.close();
	    }
	}


