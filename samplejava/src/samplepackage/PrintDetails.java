package samplepackage;

public class PrintDetails {
	
	   static int age;
	   static String name;
	public static void getDetails()
	{
	age=10;
	name="Yash";
	}
	public static void display()
	{
		System.out.println("Name is"+name+"Age is"+age);
	}
	public static void main(String[] args) {
	
		PrintDetails.getDetails();
		PrintDetails.display();
		
	}

}
