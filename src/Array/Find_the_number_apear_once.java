package Array;

public class Find_the_number_apear_once{
	int Brute(int[] nums){
		
		for(int i=0;i<nums.length;i++) {
			int count=0;
			for(int j=0;j<nums.length;j++) {
				if(nums[i]==nums[j]) {
					count++;
				}
				
			}
			if(count==1) {
				return nums[i];
			}
		}
		return -1;
	}
	int Better(int[] mums) {
		
		return 0;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = new int[]{1, 1, 2, 3, 3, 4, 4};
		Find_the_number_apear_once obj=new Find_the_number_apear_once();
		
		System.out.println(obj.Brute(nums));
	}

}
