package String;

public class Find_the_Difference {
	
	    public  String FindDifference(String s, String t) {
	        String res="";
	        int i=0;
	        int j=0;
	        while(i<s.length()&&j<t.length()){
	            if(s.charAt(i)==t.charAt(j)){
	                i++;
	                j++;
	            }
	            else{
	                res=res+t.charAt(j);
	            }
	        }

	        return res;
	    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "abcd", t = "abcde";
		Find_the_Difference obj = new Find_the_Difference();
		System.out.println(obj.FindDifference(s, t));

	}

}
