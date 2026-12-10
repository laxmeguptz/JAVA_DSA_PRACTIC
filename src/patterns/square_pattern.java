package patterns;

import java.util.Scanner;

public class square_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int r=1;r<=n;r++) {
        	for(int c=1;c<=n;c++) {
        		if((r==1||r==n)||(c==1||c==n)) {
        			System.out.print("*");
        		}
        		else {
        			System.out.print(" ");
        		
        		}
        		System.out.print(" ");
        	}
        	System.out.println();
        }
        
	}

}
