package samplepackage;

public class FactorialStatic {
	static int n;
	static int c;
	static int fact=1;
	public static void getNumber()
	{
		n=5;
		c=n;
	}
	public static void outputFactorial()
	{
		
		for (int i=0;i<c;i++) {
		
			fact*=n;
			n--;
		}
		System.out.println("Factorial of the number is"+fact);
	}
	public static void main(String[] args) {
		
		FactorialStatic.getNumber();
		FactorialStatic.outputFactorial();
	}

}
