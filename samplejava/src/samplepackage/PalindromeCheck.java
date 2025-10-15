package samplepackage;

public class PalindromeCheck {

	static int a =121;
	
	public static int palindromeCheck(int z)
	{
		int temp=0;
		int digits=0;
		int n=a;
		while(n!=0) 
		{
			n=n/10;
			digits++;
		}
		for(int i=0;i<digits;i++) {
			temp=temp*10+a%10;
			a=a/10;			
		}
		System.out.println("reverse of the number"+temp);
		return temp;
	}
	public static void palidrome()
	{
		if(a==PalindromeCheck.palindromeCheck(a))
		{
		System.out.println("TRUE");	
		}
		else
		{
			System.out.println("FALSE");
		}
	}
	public static void main(String[] args) {
		
		PalindromeCheck.palidrome();
		//PalindromeCheck.palindromeCheck(121);
	}

}
