class cons1
{
	cons1(String msg)
	{
		System.out.println(msg);
	}
}

class cons3 extends cons1
{
	cons3(int time)
	{	
		super("shani mourya");
		System.out.println("the time is " + time+" am");
	}
	
}

class cons2
{
public static void main(String args[])
	{
		
		cons3 f=new cons3(9);
	}
}