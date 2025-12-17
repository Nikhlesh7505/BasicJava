package thread;


class current
{
	public static void main(String args[])throws InterruptedException
	{
		Thread t=Thread.currentThread();
		System.out.println("current thread"+t);
		
		
		t.setName("nikhil");
		

	
		System.out.println("After name change "+t);
		
		
		String n=Thread.currentThread().getName();
		for(int i=0;i<5;i++)
		{
		System.out.println("");
		
		Thread.sleep(1000);
		}
		

	}
} 