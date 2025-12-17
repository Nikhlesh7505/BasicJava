 class Const
{

	private Const()
	{
	System.out.println("private consss");
	}
	private Const(String a)
	{
	this();
		System.out.println("hello " + a);
	}

	public void show()
	{
	
	System.out.println("assistant");
	}
	public static void main(String args[])
	{
		Const r=new Const("rohit");
		r.show();
	}
}

class hum impliments Const
{


}