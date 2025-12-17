package inheritence;
class A
{

	void show()
	{
	
	System.out.println("hello");
	}
}

class B extends A
{
	int a;
	
	void show()
	{
	super.show();
	System.out.println("done= ");
	}
		
	void show(int a,int b)
	{
	
	System.out.println("sum= "+(a+b));
	}
	
	
}


class inherit5
{

	public static void main(String args[])
	{
		B r=new B();
	
		r.show();
		r.show(3,4);
		
	}
}