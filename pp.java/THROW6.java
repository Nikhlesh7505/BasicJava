class THROW6 
{
	
	public static void show(int age)throws Exception
	{
			if(age<=18)
			{
				throw new InvalidageException("something wrong");
		
			}
			else
			{
				System.out.println("iligible for vote");
			}
			

	}

	
	public static void main(String args[])throws Exception
	{
		THROW6 r=new THROW6();
		THROW6.show(16);
		
	}
}

class InvalidageException extends Exception
{
	InvalidageException(String msg)
	{
		System.out.println(msg);
	}

}