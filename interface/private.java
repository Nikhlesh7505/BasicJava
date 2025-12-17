class private
{
	private A()
	{
		system.out.println("hello ");
	}

	public show()
	{
	this();	
	system.out.println("assistant");
	}
	public static void main(String args[])
	{
		A r=new A();
		r.show();
	}
}