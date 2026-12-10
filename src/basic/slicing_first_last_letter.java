package basic;

import java.util.Iterator;

public class slicing_first_last_letter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		String r="";
		for(int i=0;i<s.length();i++) {
			if(i>0&&i<s.length()-1) {
				r=r+s.charAt(i);
			}
		}
		System.out.println(r);

	}

}
