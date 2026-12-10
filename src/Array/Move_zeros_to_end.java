package Array;

import java.util.ArrayList;

public class Move_zeros_to_end {
	int[] brute(int[] nums) {
		
		  ArrayList<Integer> temp=new ArrayList<>();
	        
	        for(int i=0;i<nums.length;i++){
	            if(nums[i]!=0){
	                temp.add(nums[i]);
	            }
	        }
	        for(int i=0;i<temp.size();i++){
	            nums[i]=temp.get(i);
	        }
	        for(int i=temp.size();i<nums.length;i++){
	            nums[i]=0;
	        }

		return nums;
		
	}
	int[] optimal(int[] nums) {
		int j = -1;
		for(int i=0;i<nums.length;i++) {
		 if(nums[i]==0) {
			j=i;
			break;
		 }
		}
		for(int i=j+1;i<nums.length;i++) {
			if(nums[i]!=0) {
				int temp=nums[i];
				nums[i]=nums[j];
				nums[j]=temp;
				j++;
			}
			
		}
		return nums;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] Arr= {2,3,0,4,5,6,0,0,1};
		Move_zeros_to_end obj=new Move_zeros_to_end();
		//int[] a=obj.brute(Arr);
		/*
		 * for(int res:a) { System.out.print(res+","); }
		 */
		int[] b=obj.optimal(Arr);
		
		 for(int res:b) { System.out.print(res+","); }
		

	}

}
