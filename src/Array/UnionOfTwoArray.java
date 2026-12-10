package Array;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class UnionOfTwoArray {
	
	int[] Brute(int[] a,int[] b) {
		
	
		Set<Integer> s=new LinkedHashSet<>();
		for(int i=0;i<a.length;i++) {
			s.add(a[i]);
		}
		for(int i=0;i<b.length;i++) {
			s.add(b[i]);
		}
		int[] union=new int[s.size()];
		int j=0;
		for(int i:s) {
			union[j++]=i;
		}
		return union;
		
	}
	
	
	int[] Optimal(int[] a,int[] b) {
		
		ArrayList<Integer> s=new ArrayList<>();
		int i=0;
		int j=0;
		while(i<a.length&&j<b.length) {
			if(a[i]<=b[j]) {
				if(s.size()==0 || s.get(i-1!=a[i]) ) {
				s.add(a[i]);
				}
			}
			i++;
		}
		return union;
	}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,4,5,6,2,1,8,5};
		int[] arr2= {4,4,7,5};
		UnionOfTwoArray obj=new UnionOfTwoArray();
		int[] res=obj.Brute(arr, arr2);
		for(int i:res) {
			System.out.print(i+",");
		}

	}

}
