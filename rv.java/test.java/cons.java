class cons
{
	private cons()
	{
		System.out.println("hello everyone:");
	}
	
	cons(String msg)
	{
		this();
		System.out.println(msg);
	}
	
	public static void main(String args[])
	{
		cons r=new cons("goodmorning:");
	}
}
