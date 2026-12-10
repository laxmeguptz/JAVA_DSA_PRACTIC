package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Alternates_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {4,6,8,2,0,2,3,4,5,6,6,8};
		ArrayList<Integer> A1=new ArrayList<>();
		for(int i=0;i<arr.length;i++){
            if(i%2!=0){
                A1.add(arr[i]);
            }
		}
		System.out.println(A1);
		System.out.println(A1.get(3));
		Iterator<Integer> itr=A1.iterator();
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}

	}

}
