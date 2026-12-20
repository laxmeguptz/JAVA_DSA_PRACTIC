package patterns;

public class pattern_9_BY_adding_7AND8 {
	
	void pattern7(int n) {
		for(int i=0;i<n;i++){
			for(int j=0;j<n-i-1;j++){
				System.out.print(" ");
			}
			for(int j=0;j<2*i+1;j++){
				System.out.print("*");
			}
			for(int j=0;j<n-i-1;j++){
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	void pattern8(int n) {
		for(int i=0;i<n;i++){
			for(int j=0;j<i;j++){
				System.out.print(" ");
			}
			for(int j=0;j<n*2-(2*i+1);j++){
				System.out.print("*");
			}
			for(int j=0;j<i;j++){
				System.out.print(" ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pattern_9_BY_adding_7AND8 obj=new pattern_9_BY_adding_7AND8();
		obj.pattern7(5);
		obj.pattern8(5);
	}

}
