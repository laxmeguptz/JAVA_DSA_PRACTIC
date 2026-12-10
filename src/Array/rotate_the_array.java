package Array;

public class rotate_the_array {
	int[] Left_rotate_brute(int[] arr,int n) {
		for(int x=1;x<=n%arr.length;x++) {
		int temp=arr[0];
		for(int i=1;i<arr.length;i++) {
			arr[i-1]=arr[i];
		}
		arr[arr.length-1]=temp;
		}
		return arr;
	}
	int[] Left_rotate_optimal(int[] arr,int n) {
		
		int[] temp=new int[n];
		for()
		for(int i=2;i<arr.length;i++) {
			arr[i-n]=arr[i];
		}
		
		
		
		return arr;
	}
	
	int[] Right_rotate_by_D(int[] arr ,int n) {
		for(int x=1;x<=n%arr.length;x++) {
		int temp=arr[arr.length-1];
		for(int i=arr.length-2;i>=0;i--) {
			arr[i+1]=arr[i];
		}
		arr[0]=temp;
		}
		return arr;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {2,4,6,8,1,2,3};
		rotate_the_array obj=new rotate_the_array();
		int []a=obj.Left_rotate_brute(arr,6);
		//int []b=obj.Right_rotate_by_D(arr,3);
		
		  for(int x:a) { System.out.print(x+","); } System.out.println();
		 
		
		  //for(int x:b) { System.out.print(x+","); }
		 
		 
	}

}
