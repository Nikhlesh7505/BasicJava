package thread;


class current
{
	public static void main(String args[])throws InterruptedException
	{
		Thread t=Thread.currentThread();
		System.out.println("current thread"+t);
		
		
		t.setName("nikhil");
		

	
		System.out.println("After name change "+t);
		
		Thread t1=Thread.currentThread();
		System.out.println("current thread"+t1);
		
		
		t1.setName("shani");
		

	
		System.out.println("After name change "+t1);

		String n=Thread.currentThread().getName();
		for(int i=0;i<4;i++)
		{
		System.out.println(i);
		
		Thread.sleep(1000);
		}
		

	}
} 