import java.util.Scanner;

class exep2
{
	public static void main(String args[]) throws Exception
	{

	
		 Scanner sc=new Scanner(System.in);

		System.out.println("enter age");
		
		int age=sc.nextInt();
		


		if(age>18)
		{
			throw new Exception("eligible for vote");

		}
		else
		{
			throw new Exception("not eligible for vote");
		}
			
	}

}

class InvalidAgeException  extends Exception  
{  
    public InvalidAgeException (String str)  
    {  
        // calling the constructor of parent Exception  
        super(str);  
    }  
}  

