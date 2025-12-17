package inheritence;

class A
{
	A(String a)
	{
	System.out.println("Hello "+a);

	}
	void display(String a)
	{
	
		
		System.out.println("Hello "+a);
	}
		
}

class B extends A
{
	int a=345;
	B()
	{
	super("shani");
	System.out.println("checked it");

	}
	void display()
	{
	
	super.display("NIKHILESH");
	System.out.println("What about you?");
	}
	
	
}


class inherit4
{

	public static void main(String args[])
	{
		B r=new B();
	
		r.display();
		
	}
}