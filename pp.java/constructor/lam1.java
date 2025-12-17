@FunctionalInterface

interface A
{
	static void f1()
	{
		System.out.println("goodmorning");
	}
	static void f2()
	{
		System.out.println("goodnight");
	}
	public void show();

	/* int hashcode();
	String toString();//object class methods
	*/

	default void s1()
	{
		System.out.println("java robust");
	
	}
}
class lam1 implements A
{

	public void show()
	{
		System.out.println("hello everyone , my name is nikhilesh");
	}
	
	public static void main(String args[])
	{
		lam1 r=new lam1();
		r.show();
		A.f1();
		A.f2();
		r.s1();	
	}
}