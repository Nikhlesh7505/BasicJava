class polymor1
{
	public static void main(String args[])
	{
		data r=new data();
		r.show(4,5);
		r.show(20,"NIKHILESH");
	}

}

class data
{
	void show(int a,int b)
	{

	System.out.println("sum = \t"+(a+b));
	}

	void show(int age,String name)
	{
		System.out.println(" name = \t"+name +"\n"+"age = \t"+age);

	}
}