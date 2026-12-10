package Array;

import java.util.Arrays;

public class find_2nd_largestElement {
	
	int  BruteMethod(int[] a) {
		Arrays.sort(a);
		return a[a.length-2];
	}
	
	int BetterMethod(int[] a) {
		int largest=a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i]>largest) {
				largest=a[i];
			}
		}
		int secondL=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>secondL && a[i]!=largest ) {
				secondL=a[i];
			}
		}
		return (secondL);
		
	}
	
	int optimized(int[] b) {
		int largest=b[0];int secondlargest=-1;
		for(int i=1;i<b.length;i++) {
			if(b[i]>largest) {
				secondlargest=largest;
				largest=b[i];
			}
			
			else if(b[i] > secondlargest && b[i] < largest) {
				
				secondlargest = b[i];
			}
	
		}
		return secondlargest;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {2,5,1,8,0,3,6};
		
		find_2nd_largestElement obj=new find_2nd_largestElement();
		
		//System.out.println(obj.BruteMethod(arr));
		
	    //System.out.println(obj.BetterMethod(arr));
		
		System.out.println(obj.optimized(arr));
		
		

	}

}
