class polymor2
{

	void show(int a,int b)
		{
		System.out.println("hellO guys");
		System.out.println("sum = \t"+(a+b));
		}
	public static void main(String args[])
	{
		data r=new data();
		r.show(2,3);

		
		
	}

}

class data extends polymor2
{
	
	void show(int a,int b)
	{
	super.show(1,3);	
	System.out.println("sum = \t"+(a+b));
	}

}