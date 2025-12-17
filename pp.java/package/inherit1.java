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
class inherit2 extends B 
{
	void say()
	{
		System.out.println("ye run nhi hoga");
	}

	public static void main(String args[])
	{
		inherit2 r=new inherit2();
		r.show();
		r.display();
		r.say();
	}
}