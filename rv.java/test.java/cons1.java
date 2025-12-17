class cons1
{
	
	
	cons1(String msg)
	{
		System.out.println(msg);
	}
	
	
}

class cons2 extends cons1
{
	cons1(int time)
	{
		System.out.println("the time is " + time+" am");
	}
	
	public static void main(String args[])
	{
		
		cons1 r=new cons1("shani mourya");
		cons1 f=new cons1(9);
	}

}