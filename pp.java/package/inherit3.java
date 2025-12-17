package inheritence;

class A
{	
	int a=10;
	
	
}

class B extends A
{
	int a=345;
	void display()
	{

		
		
		System.out.println("superclass = "+super.a+"subclass = "+a);
	
	}
	
}


class inherit3
{

	public static void main(String args[])
	{
		B r=new B();
	
		r.display();
		
	}
}