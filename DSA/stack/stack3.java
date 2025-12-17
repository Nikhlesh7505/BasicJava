import java.util.Scanner;

public class stack3
{
	int top;
	int max_sz=5;
	int ar[]=new int[max_sz];

	stack3()
	{
		top=-1;
	}

	void push(Scanner sc)
	{
		if(top==max_sz-1)
		{
			System.out.println("overflow");
			
		}
		else
		{
			System.out.println("Enter the value");
			int val=sc.nextInt();
			top++;
			ar[top]=val;
			System.out.println("item pushed");
			
		}
	}

	void pop()
	{
		if(top==-1)
		{
			System.out.println("underflow");
		}
		else
		{
			top--;
			System.out.println("item poped");
		}
	}
	
	void display()
	{
		for(int i=top;i>=0;i--)
		{

		System.out.println(ar[i]);
		}
		
	}
	

	public static void main(String args[])
	{
		int choice=0;
	
		Scanner sc=new Scanner(System.in);
		stack3 s=new stack3();	

		while(choice!=4)
		{
			 System.out.println("\n1.Push\n2.Pop\n3.Show\n4.Exit");  
        		 System.out.println("\n Enter your choice \n"); 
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
                			System.out.println("Exiting....");  
                			System.exit(0);  
                			break;   
           			} 
				  default:  
            			{  
               			 System.out.println("Please Enter valid choice ");  
           			 }   
       			 };			

		 } 
		
		}	
	}

