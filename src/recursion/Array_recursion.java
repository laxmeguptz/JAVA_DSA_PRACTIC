package recursion;

public class Array_recursion {
	static void itrate_decending(int n,int[] arr) {
		if(n>=arr.length) {
			return;
		}
		itrate_decending(n+1,arr);
		System.out.println(arr[n]);
	}
	static void itrate_ascending(int n,int[] arr) {
		if(n<0) {
			return;
		}
		itrate_ascending(n-1,arr);
		System.out.println(arr[n]);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {10,20,30};
		Array_recursion.itrate_decending(0, arr);
		System.out.println();
		Array_recursion.itrate_ascending(arr.length-1, arr);

	}

}
