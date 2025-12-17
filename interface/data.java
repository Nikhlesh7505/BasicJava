class data
{
	int a;
	short b;
	byte c;
	long d;
	
	float e;
	double f;
	
	String g;
	boolean h;
	void show()
	{
		
		System.out.println(a+"\n"+b+"\n"+c+"\n"+d+"\n"+e+"\n"+f+"\n"+g+"\n"+h);
		
	}

	public static void main(String args[])
	{
		data r=new data();
		r.show();
	}
}