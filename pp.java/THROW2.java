class THROW2
{
	
	

	
	public static void main(String args[]) 
	{
		
			void show()
			{
			try{
			int a=4;
			int b=0;
			int c;
		
			if (b==0)
			{
				throw new ArithmeticException("something wwong");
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

		THROW2 r=new THROW2();
		
	
		r.show();
		
	}
}