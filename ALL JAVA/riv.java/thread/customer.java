class Bus implements Runnable 
{		
	int available=1;
	int passenger;

	Bus(int passenger)
	{
		this.passenger=passenger;
	}
	public synchronized void run()
	{
		String n=Thread.currentThread().getName();
		if(available>=passenger)
		{
			System.out.println(n + "  reserved seat");
			available=available-passenger;
		}
		else
		{
		System.out.println(n + "  not reserved a seat");
		}
	}
}

class customer
{
	public static void main(String args[])
	{
	Bus r=new Bus(1);
	
	Thread t1=new Thread(r);
	Thread t2=new Thread(r);
	Thread t3=new Thread(r);


	t1.setName("nikhilesh");
	t2.setName("shani");
	t3.setName("zuber");

	t1.start();
	t2.start();
	t3.start();
	}
}