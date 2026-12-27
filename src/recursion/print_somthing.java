package recursion;

public class print_somthing {
	
        static void function(int i,int n) {
		if(i>n) {
			return;
		}
		System.out.println(i);
		print_somthing.function(i+1,n);
	   }
        static void sum(int sum,int n) {
        	if(n==0) {
        		System.out.println(sum);
        		return;
        	}
        	 sum=sum+n;
    		print_somthing.sum(sum,n-1);
    	}
        static int sum_by_single_veriable(int n) {
        	if(n==0) {
        		
        		return 0 ;
        	}
        	return n + print_somthing.sum_by_single_veriable(n-1);
    		
    	}
        static int factorial(int n) {
        	if(n==0) {
        		
        		return 1;
        	}
        	return n * factorial(n-1);
    		
    	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		print_somthing.function(1,10);
		print_somthing.sum(0, 3);
		int res=print_somthing.sum_by_single_veriable(4);
		System.out.println(res);
		int r=print_somthing.factorial(4);
		System.out.println(r);
		
	}

}
