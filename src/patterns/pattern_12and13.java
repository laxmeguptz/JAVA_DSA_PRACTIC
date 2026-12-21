package patterns;

public class pattern_12and13 {
	void pattern12(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			for(int j=1;j<=n*2-(2*i);j++) {
				System.out.print(" ");
			}
			for(int j=i;j>=1;j--) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
	void pattern13(int n) {
		int start=1;
		for(int i=0;i<n;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print(start);
				start=start+1;
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		pattern_12and13 onj=new pattern_12and13();
		onj.pattern12(4);
		onj.pattern13(4);
	}

}
