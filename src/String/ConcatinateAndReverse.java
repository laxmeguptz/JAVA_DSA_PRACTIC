package String;

import java.util.Iterator;

public class ConcatinateAndReverse {
	static String conRevstr(String s1, String s2) {
       String s=s1.concat(s2);
       String r="";
       for(int i=s.length()-1;i>=0;i--) {
    	   r=r+s.charAt(i);
       }
       return r;
        
    }
     public static void main(String[] args) {
    	String result = ConcatinateAndReverse.conRevstr("Geeks", "forGeeks");
    	 System.out.println(result);
   }
}
