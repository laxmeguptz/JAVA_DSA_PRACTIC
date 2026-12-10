package basic;

import java.util.Scanner;

public class taking_input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        String s=sc.nextLine();
	        int n =sc.nextInt();
	        float f=sc.nextFloat();
	        int ff=(int) Math.floor(f); // To Store floor of float variable f
		       sc.close(); 

	        // code here
	        

	        System.out.println(s);
	        System.out.println(n);
	        System.out.println(ff);
	}

}
