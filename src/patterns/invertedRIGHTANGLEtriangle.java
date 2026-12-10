package patterns;

import java.util.Scanner;

public class invertedRIGHTANGLEtriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int y=0;
		for(int r=1;r<=n;r++) {
        	for(int c=1;c<=n-y;c++) {
        		
        			System.out.print("* ");
        		
        	}
        	y++;
        	System.out.println();
        }
	}

}
