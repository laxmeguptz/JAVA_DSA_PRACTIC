package exception;

public class try_catch_block {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {34,56,78,90};
		try {
			System.out.println(arr[4]);
			
		}
		catch(Exception e) {
			System.out.println(e);
			System.out.println("max length");
		}
		/*
		 * catch(ArithmeticException e) { System.out.println(e); }
		 */
		finally{
			System.out.println("done");
		}
		
		try {
			System.out.println(5/0);
		}
		catch(ArithmeticException e){
			System.out.println(e);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		catch(Exception e) {
			
		}
	}

}
