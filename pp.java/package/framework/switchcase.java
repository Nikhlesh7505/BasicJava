import java.util.*;
class switchcase
{
	public static void main(String args[])
	{
	int ch;
	int a=2,b=5;
	System.out.println("enter your choice");
	Scanner r=new Scanner(System.in);
	ch=r.nextInt();
	
	switch(ch)
	{
		case 1:System.out.println("sum = "+(a+b));
		break;
		case 2:System.out.println("sub = "+(a-b));
		break;
		case 3:System.out.println("mul = "+(a*b));
		break;
		case 4:System.out.println("div = "+(a/b));
		break;
		default:System.out.println("please enter valid choice");
	}	

	
	}

}