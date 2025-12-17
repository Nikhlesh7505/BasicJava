class multi implements Runnable
{

	
	public void run()
	{
		for(int i=1;i<4;i++)
		{
			
			String n=Thread.currentThread().getName();
			try
			{
				System.out.println("hello "+n);
				Thread.sleep(1500);
			}
			catch(InterruptedException e)
			{
				System.out.println(e);
			}	
		}		
	}
	
}
class simple_multi
{
	public static void main(String args[])throws Exception
	{
		multi  r=new multi();
		Thread t1=new Thread(r);
		Thread t2=new Thread(r);
		Thread t3=new Thread(r);

		t1.setName("Nikhilesh kumar mourya");
		t2.setName("shani");
		t3.setName("rohit");
	
		t1.start();

		try
		{
			t1.join();
		}
		catch(InterruptedException e)
		{
			
		}
		
		
		t2.start();
		
		try
		{
			t2.join();
		}
		catch(InterruptedException e)
		{
			
		}
		t3.start();
		t3.interrupt();
		

		for(int i=1;i<4;i++)
		{
			
			String n=Thread.currentThread().getName();
			
				System.out.println(n);
				Thread.sleep(3000);
				
		}	


		

	}

		
}