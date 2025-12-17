import java.util.Scanner;

class exep
{
	public static void main(String args[]) throws Exception
	{

	/*	try
		{
			//String a="nikh";
			int a=29;
			int b=0;
			System.out.println(a/b);
		}
		catch(Exception e)
		{
			System.out.println(e + "cann't divided by zer0  !!!!");
		}
	*/

			
		System.out.println("enter the first number");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();

		System.out.println("enter the second number");
		int b=sc.nextInt();

		System.out.println("sum = \t"+a/b);

				
	}

}