package Array;

import java.util.ArrayList;

public class Intersection_of_two_array {
	
	ArrayList<Integer> intersection(int[] a,int[] b){
		ArrayList<Integer> arr=new ArrayList<>();
		int i=0;
		int j=0;
		
		while(i<a.length&&j<b.length) {
		     if(a[i]<b[j]) {
				i++;
			}
		    else if(b[j]<a[i]) {
					j++;
				}
			else {
				arr.add(a[i]);
				i++;
				j++;
			}
				
		}
		
		
		return arr;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,4,5,6,8};
		int[] arr2= {4,4,5,9};
		Intersection_of_two_array obj= new Intersection_of_two_array();
		ArrayList<Integer> res=obj.intersection(arr, arr2);
		for(int i:res) {
			System.out.print(i+",");
		}

		

	}

}
