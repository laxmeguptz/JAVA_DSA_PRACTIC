package Array;

public class Maximum_consecutive_one {
	
	 public int findMaxConsecutiveOnes(int[] nums) {
	        int maxi=0;
	        int count=0;
	        for(int i=0;i<nums.length;i++){
	            if(nums[i]==1){
	                count++;
	                maxi=Math.max(maxi,count);
	            }
	            else{
	                count=0;
	            }
	        }
	        return maxi;
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums = new int[]{1, 1, 0, 1, 1, 1};
		Maximum_consecutive_one obj=new Maximum_consecutive_one();
		System.out.println(obj.findMaxConsecutiveOnes(nums));
	}

}
