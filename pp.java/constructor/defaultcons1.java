class cons
{
	int a;
	String s;
	boolean n;
	
	void show()
	{
		System.out.println(a+" \n"+s+"\n"+n);
	}	
}
class defaultcons1
{
	public static void main(String args[])
	{
		
		cons r=new cons();
		r.show();
	}
}