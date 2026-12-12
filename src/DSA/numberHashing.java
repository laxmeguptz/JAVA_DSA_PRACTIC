package DSA;

public class numberHashing {
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] arr = {1, 2, 1, 3, 2, 1};

	        int[] hash = new int[4];

	        // Pre-computation
	        for(int i = 0; i < arr.length; i++) {
	            hash[arr[i]]++;
	        }

	        // Fetching frequency
	        System.out.println("Frequency of 1: " + hash[1]);
	        System.out.println("Frequency of 2: " + hash[2]);
	        System.out.println("Frequency of 3: " + hash[3]);
	}

}
