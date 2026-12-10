package Array;

import java.util.Arrays;

public class Median {
//	public double findMedian(int[] arr) {
//        
//        Arrays.sort(arr);
//        
//        Arrays.stream(arr);
//        int res=0;
//        int m=arr.length;
//        if(m%2==0){
//            res=res+(arr[m+1]+arr[m+2])/2;
//        }
//        else{
//            res=res+arr[m+1];
//        }
//       return (double) res;
//    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Median obj=new Median();
		int[] arr= {23,56,34,8,1,23,45,9};
//		obj.findMedian(ar);
		 Arrays.sort(arr);
	      for(int i=0;i<arr.length;i++) {
	    	  System.out.print(arr[i]+",");
	      } 
	      System.out.println();
	      int mid=arr.length/2;
	      System.out.println(mid);
	      
	      if(mid%2!=0) {
	    	  System.out.println("odd");
	    	  System.out.println(arr[mid-1]);
	      }
	      else {
	    	  System.out.println("even");
	    	  System.out.println((double)(arr[mid-1]+arr[mid])/2);
	      }
	}

}
