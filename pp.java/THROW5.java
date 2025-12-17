class THROW5 extends Exception
{
	
	public static void main(String args[])
	{
		int age=17;
			try
			{
			if(age<=18)
			{
				throw new InvalidException("something wrong");
		
			}
			
			else
			{
				System.out.println(" iligible for vote");
			}
			}

			catch(Exception e)
			{
				System.out.println(e);
			}			

	}

	

}



