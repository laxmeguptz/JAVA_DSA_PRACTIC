package recursion;

public class print_somthing {
	
        static void function(int i,int n) {
		if(i>n) {
			return;
		}
		System.out.println(i);
		print_somthing.function(i+1,n);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		print_somthing.function(1,10);
	}

}
S