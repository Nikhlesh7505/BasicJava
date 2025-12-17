class finnaal1
{
	public static void main(String args[])
	{
	String a=null;
	
	
	try
	{
		
		
		try
		{
			try
			{
				int ar[]={3,4};
				System.out.println(ar[8]);
			}
			catch(ArrayIndexOutOfBoundsException i)
			{
				System.out.println(i);
			}
			
			int ar[]={3,4};
			System.out.println(ar[8]);

		}
		catch(ArrayIndexOutOfBoundsException i)
		{
			System.out.println(i);
		}
		
		
		try
		{
			System.out.println("a="+a.toLowerCase());
		}
		catch(NullPointerException h)
		{
			System.out.println("cann't be lower "+h);
		}
			System.out.println("a= "+a.toUpperCase());
	}
	catch(NullPointerException e)
	{
		System.out.println(e);
	}
	
	

	
	finally
	{	
		System.out.println("\n");
		System.out.println("hello everone whole program is excuted with in given period of time");
	}

		finnaal1 r=new finnaal1();	
	}
	
	
		
	

}
