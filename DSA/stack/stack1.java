import java.util.Scanner;

class stack1
{
		int n=5;
		int [] stack = new int[ n ]; 
		int top=-1;
		int choice,item;

	static void push(int item)
	{
		
		if(top==n-1)
		{
			System.out.println("overflow & exit");
		}
		else
		{
			stack[++top]=item;
			System.out.println( item +"item is inserted");
		}
	
	}



	static void pop()
	{
		 
		if(top==-1)
		{
			System.out.println("onderflow & exit");
		}
		else
		{
			int item =stack[top--];
			System.out.println( item +"item deleted");
		}
	
	}
	


	static void Display()
	{
		
		if(top==-1)
		{
			System.out.println("The stack is empty.");
		}
		else
		{
			int [] stack = new int[ n ]; 
			System.out.println( "stack elements:");
			for(int i=0;i<=top;i++)
			{
				System.out.print( stack[i]);
			}
			System.out.println( );
		}
	
	}
	
	public static int main(String  args[])
	{
		
		System.out.println("1.Push\n 2.Pop \n 3.Display\n 4.Exit\n");
		
		
		
		while(1)
		{
		System.out.println("enter your choice");
		Scanner s=new Scanner(System.in);
		choice=s.nextInt();
		
		switch(choice)
		{
			case 1:
		        	System.out.println("Enter value to push");
				Scanner sc=new Scanner(System.in);
				item=sc.nextInt();
				push(item);
				break;
			
			case 2:
				pop();
				break;
		
			case 3:
				Display();
				break;
			case 4:
				return 0;
			default:
				System.out.println("invalid choice");

		}
		
	}
	return 0;
      }
	

}