package patterns;

import java.util.Scanner;

public class triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int r=1;r<=n;r++) {
        	for(int c=1;c<=r;c++) {
        		
        			System.out.print("*");
        		
        	}
        	System.out.println();
        }
	}

}
