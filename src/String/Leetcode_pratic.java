package String;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Leetcode_pratic {
	
	
	 public void merge(int[] nums1, int m, int[] nums2, int n) {
	        ArrayList<Integer> a= new ArrayList<>();
	        for(int i=0;i<m;i++){
	            a.add(nums1[i]);
	        }
	        for(int i=0;i<n;i++){
	            a.add(nums2[i]);
	        }
	        Collections.sort(a);
	         for(int i=0;i<a.size();i++) {
	        	 System.out.print(a.get(i)+" ");
	         }
	        
	    }
	
	
   public static void main(String[] args) {
	   Leetcode_pratic obj=new Leetcode_pratic();
	   int []nums1= {1,2,3,0,0,0};
	   int []nums2= {2,5,6};
	   int m=3;
	   int n=3;
	  obj.merge(nums1, m, nums2, n);
   }
}
