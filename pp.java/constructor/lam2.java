interface A
{
	 message show(String n);
}
class lam2
{
	lam2(String n)
	{
		System.out.println(n);
	}
	public static void main(String args[])
	{
		
		A s=lam2::new;
		s.show("nikhil");
	}	
}