package String;

import java.util.Scanner;

public class SkipAlternateLetters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String r="";
		for(int x=0;x<s.length();x++){
	           if(x%2==0){
	               r=r+s.charAt(x);
	           }
	        }
		System.out.println(r);
	}

}
