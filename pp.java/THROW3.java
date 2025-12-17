class THROW3
{
	
	

	
	public static void main(String args[]) 
	{
		
			
			try{
			int a=4;
			int b=0;
			int c;
		
			if (b==0)
			{
				throw new ArithmeticException("something wrong");
			}
			else
			{
				c=a/b;
				System.out.println(c);
			}
			}
			catch(Exception e)
			{
				System.out.println(e);
			}

		THROW3 r=new THROW3();
		
	}
}