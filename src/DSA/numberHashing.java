package DSA;

import java.util.Scanner;

public class numberHashing {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the length of string: ");
	        int n = sc.nextInt();

	        int[] arr = new int[n];

	        // Input array
	        System.out.println("Enter the array elements:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Pre-compute
	        int[] hash = new int[13];

	        for (int i = 0; i < n; i++) {
	            hash[arr[i]] += 1;
	        }

	        // Fetch
	        System.out.println("Enter the number of time you want to check:");
	        int q = sc.nextInt();
	        

	        while (q > 0) {
	        	System.out.println("Enter the number to se its frequency:");
	        	
	            int number = sc.nextInt();
	            
	            System.out.println("The frequency of "+number+" is "+hash[number]);

	            q--;
	        }

	        sc.close();
	}

}
