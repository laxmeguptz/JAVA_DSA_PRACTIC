package java_8;

interface Calculator {
    int calculate(int a, int b);
}
interface sayhello{
	 void sayhello();
}
public class lambda  {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sayhello h=()->System.out.println("hello");
		h.sayhello();

        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        Calculator subtract = (a, b) -> a - b;

        System.out.println("Addition: " + add.calculate(10, 5));
        System.out.println("Multiplication: " + multiply.calculate(10, 5));
        System.out.println("Subtraction: " + subtract.calculate(10, 5));
	}

}
