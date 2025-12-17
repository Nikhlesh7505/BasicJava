package inheritance;

class A
{
	int a;
	String b;
	void show()
	{
		System.out.println(" enter the values");
	}

}
class simple extends A
{
	void disp()
	{
		a=64;
		b="hell0";
		System.out.println(a+"  " +b);
	}

	public static void main(String args[])
	{
		simple r=new simple();
		r.show();
		r.disp();
	}

}