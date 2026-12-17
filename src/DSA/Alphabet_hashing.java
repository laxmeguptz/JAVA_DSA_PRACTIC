package DSA;

import java.util.Scanner;

public class Alphabet_hashing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s="abcdcdfe";
		int[] has=new int[26];
		for(int i=0;i<s.length();i++) {
			has[s.charAt(i)-'a' ]++;
			
		}
		
		int c= sc.nextInt();
		
		System.out.println("The frequency of character at "+c+" is "+has[c]);

	}

}
