package inheritence;

class A
{	
	int a;
	int b;
	void show()
	{
		System.out.println("hello everyone");
	}
	
}

class B extends A
{
	void display()
	{

		a=29;b=45;
		
		System.out.println("sum= "+(a+b));
	
	}
	
}
class c extends A 
{
	void say()
	{
		System.out.println("ye run nhi hoga");
	}
}

class inherit3
{

	public static void main(String args[])
	{
		B r=new B();
		c r1=new c();
		r.show();
		r.display();
		r1.say();
	}
}