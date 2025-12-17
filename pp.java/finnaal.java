class finnaal
{
	public static void main(String args[])
	{
	String a=null;
	
	
	try
	{
		
		
		System.out.println("a= "+a.toUpperCase());
	}
	catch(NullPointerException e)
	{
		System.out.println(e);
	}
	
	try
	{
		int d=3;
		int b=0;
		int c=d/b;
		
	}
	catch(ArithmeticException n)
	{
		System.out.println("the exception is = "+n);	
	}


	
	try
	{
		int m=Integer.parseInt(a);
		System.out.println(m);
	}
	catch(NumberFormatException g)
	{
		System.out.println("string = "+a+" "+g);
	}

	try
	{
		System.out.println("a="+a.toLowerCase());
	}
	catch(NullPointerException h)
	{
		System.out.println("cann't be lower "+h);
	}


	try
	{
		int ar[]={3,4};
		System.out.println(ar[8]);
	}
	catch(ArrayIndexOutOfBoundsException i)
	{
		System.out.println(i);
	}
	finally
	{	
		System.out.println("\n");
		System.out.println("hello everone whole program is excuted with in given period of time");
	}

		finnaal r=new finnaal();	
	}
	
	
		
	

}
