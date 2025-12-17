package superky;
class A
{
	int a=35;
	
	A(String a)
	{
		System.out.println(a);
	}
	void show()
	{
		System.out.println("hello worl");
	} 
	
}

class su extends A
{
	
	int a=66;

	su()
	{	
		super("India");
		System.out.println("namaste");
	}
	
	void show()
	{
		super.show();
		System.out.println(a +"  " +super.a);
	} 
	
	public static void main(String args[])
	{
		su r=new su();
		r.show(); 
	}
}