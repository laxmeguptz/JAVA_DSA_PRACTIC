package patterns;

public class piramid {
	void perimid(int n) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<5-i-1;j++) {
				System.out.print(" ");
			}
			for(int j=0;j<2*i+1;j++) {
				System.out.print("*");
			}
			for(int j=0;j<5-i-1;j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
	void invertedperimid(int n) {
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=0;i<5;i++) {
			for(int j=0;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=5+2;j>0;j=j-2) {
				System.out.print("*");
			}
			for(int j=0;j<i;j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}

}
