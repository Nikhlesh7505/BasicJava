import java.util.Scanner;

public class dem0123
{
	
	public static void main(String args[])
	{
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter 1 for addition \n enter 2 for subtractioin \n enter 3 for division \n enter 4 for multiplication");
		int n=sc.nextInt();
			
	System.out.println("enter the value of a and b");
			int a=sc.nextInt();
			int b=sc.nextInt();
		
		switch(n)
		{
			case 1:System.out.println("sum = \t"+(a+b));
			break;
			case 2:System.out.println("sub = \t"+(a-b));
			break;
			case 3:System.out.println("div = \t"+(a/b));
			break;
			case 4:System.out.println("mult = \t"+(a*b));
			break;
			default:System.out.println("you have not entered proper value");
		}
	 
	}

}