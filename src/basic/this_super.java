package basic;

class practic_this{
	int i;
	practic_this(int i) {
		this.i=i;
		System.out.println(i);
	}
	void show() {
		System.out.println("trying to asses variable in method "+i);
	}
}
class parent{
	int x=89;
}

class child extends parent{
	int x=456;
	void show() {
		System.out.println("child "+x);
		System.out.println("parent "+super.x);
	}
}
public class this_super extends parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child c1=new child();
		c1.show();
		practic_this p=new practic_this(56);
		p.show();
	}

}
