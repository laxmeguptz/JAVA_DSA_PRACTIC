package Array;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicate {
	
	int Brute(int[] arr) {
		Set<Integer> s=new HashSet<Integer>();
		for(int i=0;i<arr.length;i++) {
			s.add(arr[i]);
		}
		return s.size();
		
	}
	int optimize_by2pointer(int[] arr) {
		int i=0;
			for(int j=1;j<arr.length;j++) {
				if(arr[j]!=arr[i]) {
					arr[i+1]=arr[j];
					i++;
				}
				
			}
		
		return i+1;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {2,2,3,3,5,5};
		RemoveDuplicate obj=new RemoveDuplicate();
		System.out.println(obj.optimize_by2pointer(a));

	}

}
