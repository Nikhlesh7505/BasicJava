class Bank implements Runnable
{
	static int withraw;
	static int balance=5000;
	Bank(int withraw)
	{
		this.withraw=withraw;
	}

	public static synchronized void show()
	{
		String name=Thread.currentThread().getName();
		if(balance>=withraw)
		{
			System.out.println(name+" withrawn money succesfully");
			balance=balance-withraw;
		}
		else
		{
			System.out.println(name+" counter no 5 par jayiye");
		}
		
	}
	public void run()
	{
		show();
	}
}
class banking 
{

	public static void main(String args[])
	{
		Bank r=new Bank(5000);

		Thread t1=new Thread(r);
		Thread t2=new Thread(r);
		
		Bank s=new Bank(5000);

		Thread t3=new Thread(s);
		Thread t4=new Thread(s);

			
		t1.setName("Nikhilesh");
		t2.setName("Shani");
		t3.setName("rohit");
		t4.setName("zuber");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}
}