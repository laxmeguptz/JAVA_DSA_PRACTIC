package DSA;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Hashing_using_MAP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		int[] arr= {1,1,2,3,4,4,2,3,1};
		Map<Integer,Integer> m=new HashMap<>();
		for(int i=0;i<arr.length;i++) {
			if(m.containsKey(arr[i])) {
				m.put(arr[i],m.get(arr[i])+1);
			}
			else {
				m.put( arr[i],1);
			}
		}
		 
	      
	        	System.out.println("Enter the number to se its frequency:");
	        	
	            int number = sc.nextInt();
	            
	            System.out.println("The frequency of "+number+" is "+m.get(number));

	           
	        }
	}


