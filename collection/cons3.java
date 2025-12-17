class cons3
{
	int x;int y;
	cons3(int a,int b)
	{
		x=a;
		y=b;	
	}
	void show()
	{
		System.out.println(x+y);
	}
	public static void main(String args[])
	{
		cons3 r=new cons3(4,5);
		r.show();
	}
}