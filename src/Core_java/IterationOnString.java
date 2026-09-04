package Core_java;

import java.util.Arrays;
import java.util.Scanner;

public class IterationOnString {
	
	public void Itrationusingloop(String s) {
		System.out.println("***Using traditional loop**");
		for(int i=0;i<s.length();i++) {
			System.out.println(s.charAt(i));
		}
	}
	public void ItrationusingEnhanceLoop(String s) {
		System.out.println("***Using enchance loop**");
		for(char i:s.toCharArray()) {
			System.out.println(i);
		}
	}
	public void printStringUsingSplit(String s) {
		System.out.println("******using split method*****");
		String []output=s.split("");
		
		for(String x:output) {
			System.out.println(x);
		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * Scanner sc=new Scanner(System.in); String s= sc.nextLine();
		 * System.out.println("Myself "+s);
		 */
		 
		
		  String str="hello i am laxmi" ; System.out.println(str);
		  
			/*
			 * char c[]={'a','b','c'}; System.out.println(c); int i[]= {10,20,30};
			 * System.out.println(Arrays.toString(i));
			 */
		 
		  IterationOnString  obj=new IterationOnString ();
		obj.Itrationusingloop(str);
		obj.ItrationusingEnhanceLoop(str);
		obj.printStringUsingSplit(str);
	}

}
