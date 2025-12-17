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
	
	public static void main(String args[])
		{
			intro ob=new intro();
			ob.show(4,5);
		}
	
	
}

