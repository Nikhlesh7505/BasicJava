import java.util.Scanner;

class new_stack
{

	int top;
	int max_sz=5;
	int a[]=new int[max_sz];

	
	
	new_stack()
	{
		top=-1;
	}
	
	

	
	 void push(Scanner sc)
	{
		if(top==max_sz-1)
		{
			System.out.println("overflow & exit");

		}
		else
		{
			System.out.println("enter your value");
			int val=sc.nextInt();
			top++;
			a[top]=val;
			System.out.println("element is inserted");
		}
	}

	void pop()
	{
		if(top==-1)
		{
			System.out.println("underflow & exit");
		}
		else
		{

			top--;
			System.out.println("element deleted successfully");

		}
	}

	

	void display()
	{
		System.out.println("the final stack is------........");
		for(int i=top;i>=0;i--)
		
		{
			System.out.println(a[i]);
		}
	}
	
	public static void main(String args[])
	{
		int choice=0;
		
		new_stack s=new new_stack();
		Scanner sc=new Scanner(System.in);

		while(choice!=4)
		{
			
			System.out.println("1.push\n 2.pop \n 3.display \n exit\n");
			System.out.println("enter your choice");
			choice=sc.nextInt();
			
			switch(choice)
			{
		 	  	case 1:
				{
					s.push(sc);
					break;
				}
		 	  	case 2:
				{
					s.pop();
					break;
				}
		 	  	case 3:
				{
					s.display();
					break;
				}

				case 4:
				{
					System.out.println("exiting-------------");
					System.exit(0);	
				
				}
				
				default:
				{
					System.out.println("invalid value entered");
				}
				
								
			
			};	
		}
	}	



}