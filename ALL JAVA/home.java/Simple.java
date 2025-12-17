class A
{
	int a,b;
	void show()
	{

	System.out.println("Enter the value ");
	}


}

class Simple extends A
{
	void disp()
	{
	a=30;
	b=89;
	System.out.println("a = "+a+"    b =  "+b);
	}
	public static void main(String args[])
	{
	Simple r=new Simple();
	r.show();
	r.disp();
	}
}