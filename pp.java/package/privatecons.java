package inheritence;

abstract class animal
{

	private animal(String a)
	{
		System.out.println("hello "+ a);
	}
	public animal()
	{
		this("rohit");
	}
}

class privatecons extends animal
{

	public static void main(String args[])
	{
		
		A r=new A();
		
	}

}