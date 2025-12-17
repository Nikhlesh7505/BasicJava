package thread;
class S extends Thread
{
	public void run()
	{  
		try
		{
		for(int i=0;i<5;i++)
		{
		    	System.out.println(" hello world");
		 	   Thread.sleep(1000);
		}
		}
		catch(InterruptedException e)
		{
		System.out.println(e);
		}
		
	}
}


class ext
{
	public static void main(String args[])throws InterruptedException
	{
		S t=new S();
		t.start();

		
		for(int i=0;i<3;i++)
		{
		System.out.println(" social");
		Thread.sleep(1000);
		}
		

	}
} 