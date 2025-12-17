abstract class momo
{

	private momo(int s)
	{
		System.out.println("hello"+s);
	}
	momo()
	{
		this(6);
		System.out.println("value  =  ");
	}
	
abstract void show();
	
}
class mom extends momo
{	
	/*mom()
	{
		super(6);
		
	}
	*/
	public void show()
	{
		System.out.println("goodmorning");
	}
	public static void main(String args[])
	{
	 	mom r=new mom();
		r.show();
	}
}