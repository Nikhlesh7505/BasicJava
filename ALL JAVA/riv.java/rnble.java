package thread1;
class k implements Runnable
{
	public void run()
	{  
		try
		{
		for(int i=0;i<5;i++)
		{
		    	System.out.println(" hello world");
			Thread.sleep(2000);	 	 
		}
		}
		catch(InterruptedException e)
		{
		}
		
		
	}
}


class rnble
{
	public static void main(String args[])throws InterruptedException
	{
		k r=new k();
		Thread t=new Thread(r);
		t.start();

		
		for(int i=0;i<3;i++)
		{
		System.out.println(" social");
		 Thread.sleep(2000);
		}
		

	}
} 