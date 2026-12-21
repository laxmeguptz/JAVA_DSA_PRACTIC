package patterns;

public class pattern_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int start=1;

		for(int i=0;i<5;i++) {
			if(i%2==0) {
				start=1;
			}
			else {
				start=0;
			}
			for(int j=0;j<=i;j++) {
				System.out.print(start);
				start=1-start;
			}
			System.out.println();
		}
	}

}
