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
		int d=n%arr.length;
		
		int[] temp=new int[d];
		for(int i=0;i<d;i++) { 
			temp[i]=arr[i];
		}
		
		for(int i=d;i<arr.length;i++) {
			arr[i-d]=arr[i];
		}
		int j=0;
		for(int i=arr.length-d;i<arr.length;i++) {
			arr[i]=temp[i-(arr.length-d)];
			j++;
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
		//int []a=obj.Left_rotate_brute(arr,6);
		//int []b=obj.Right_rotate_by_D(arr,3);
		int []c=obj.Left_rotate_optimal(arr, 2);
		
		  for(int x:c) { System.out.print(x+","); } System.out.println();
		 
		
		  //for(int x:b) { System.out.print(x+","); }
		 
		 
	}

}
