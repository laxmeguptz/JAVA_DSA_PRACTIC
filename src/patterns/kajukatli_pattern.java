package patterns;

import java.util.Scanner;

public class kajukatli_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int r=0;r<n;r++) {
        	for(int c=0;c<n-r;c++) {
        		
        			System.out.print(" ");
        		
        	}
        	for(int c=0;c<2*r+1;c++) {
        		
    			System.out.print("*");
    		
    	    }
        	for(int c=0;c<n-r;c++) {
        		
    			System.out.print(" ");
    		
         	}
			
        	System.out.println();
        }
        for(int r=0;r<n;r++) {
        	for(int c=0;c<=r;c++) {
        		
        			System.out.print(" ");
        		
        	}
        	
            for(int c=0;c<n*2-(2*r+1);c++) {
        		
    			System.out.print("*");
    		
         	}
        	
        	for(int c=0;c<=r;c++) {
        		
    			System.out.print(" ");
    		
         	}
			
        	System.out.println();
        }
	}

}
