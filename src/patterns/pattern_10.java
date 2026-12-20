package patterns;

public class pattern_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		for(int i=1;i<=2*n-1;i++) {
			int star=i;
			if(i>n) {
				star=2*n-i;
			}
			for(int j=1;j<=star;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
	}

}
