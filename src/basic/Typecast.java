package basic;

public class Typecast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String a="345";
//		int x=(int)a;//not passible because string is not a data type its a object
		int x= Integer.parseInt(a);
		int y=Integer.valueOf(a);
		System.out.println(y);
		System.out.println(x);
	}

}
