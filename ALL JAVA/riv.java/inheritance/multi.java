package multi;

class A
{
	int a;
	String b;
	int c;
	int d;
	void show()
	{
		System.out.println(" enter the values");
	}

}
class B extends A
{
	
	void ko()
	{
	c=3;
	d=3;
		System.out.println(c+d);

	}
}
class multi extends B
{
	void disp()
	{
		a=64;
		b="hell0";
		System.out.println(a+"  " +b);
	}

	public static void main(String args[])
	{
		multi r=new multi();
		r.show();
		r.disp();
		r.ko();
	}

}