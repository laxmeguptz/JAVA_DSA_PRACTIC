package Enumeration;
enum week{
	MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY;
	
}
public class eNUM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(week x:week.values()) {
			System.out.println(x);
		}
		System.out.println(week.SATURDAY.ordinal());
		System.out.println(week.valueOf("MONDAY"));
	}

}
