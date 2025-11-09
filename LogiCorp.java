package com.codegnan.oopexamples;

import java.util.Scanner;

public class LogiCorp {
	    // Static method: computes total weight of all packages
	    static int computeTotalWeight(int[] weights) {
	        if (weights == null || weights.length == 0) return 0;
	        int sum = 0;
	        for (int w : weights) {
	            if (w < 0) return 0; // invalid input
	            sum += w;
	        }
	        return Math.min(sum, 10000); // cap at 10000
	    }

	    // Non-static method: adjusts a specific package’s weight
	    int adjustWeight(int weight, String type) {
	        if (weight < 0 || type == null) return 0;

	        double adjusted = 0;

	        if (type.equalsIgnoreCase("standard")) {
	            adjusted = weight * 1.5;
	        } else if (type.equalsIgnoreCase("heavy")) {
	            adjusted = weight * 2.0;
	        } else {
	            return 0; // invalid type
	        }

	        // If adjusted weight exceeds 10000, return 0 as per rule
	        if (adjusted > 10000) return 0;

	        return (int) adjusted; // rounded down
	    }

	    // main method
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int[] weights = new int[n];
	        for (int i = 0; i < n; i++) {
	            weights[i] = sc.nextInt();
	        }

	        int index = sc.nextInt();
	        String type = sc.next();

	        int totalWeight = computeTotalWeight(weights);

	        LogiCorp pkg = new LogiCorp();
	        int adjustedWeight = pkg.adjustWeight(weights[index], type);

	        System.out.println(totalWeight + " " + adjustedWeight);
	        sc.close();
	    }
	}


