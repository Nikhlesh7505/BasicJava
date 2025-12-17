@FunctionalInterface

interface A
{
	void show(int x,int y);
}

class intro implements A
{
	
	
	public void show(int x,int y)
	{
		
		System.out.println(" the sum of two digits = "+(x+y));		
	}
	
	
	
}
class intro1 extends intro
{

	public void show(int x,int y)
	{
		super.show(3,3);
		
		System.out.println(" the sum of two digits = "+(x+y));		
	}
	public static void main(String args[])
		{
			intro ob=new intro1();
			ob.show(4,5);

		}
	

}
