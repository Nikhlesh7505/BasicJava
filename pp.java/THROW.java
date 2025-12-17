class THROW
{
	
	void show()
		
			{
			int a=4;
			int b=0;
			int c;
		
			if(b==0)
			{
				throw new ArithmeticException("something wrong");
		
			}
			else
			{
				c=a/b;
				System.out.println(c);
			}
			

	}

	
	public static void main(String args[]) 
	{

		THROW r=new THROW();
		
	
		r.show();
		
	}
}