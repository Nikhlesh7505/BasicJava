class Bus implements Runnable
{
	int seat_available=1;
	int psngr;
	Bus(int psngr)
	{
		this.psngr=psngr;	
	}
	public synchronized void run()
	{
		String name=Thread.currentThread().getName();
		if(seat_available>=psngr)
		{
			System.out.println(name+"seat reserved");
			seat_available =seat_available-psngr;
		}
		else
		{
			System.out.println(name+"  any seat doesn't found empty"); 
		}
	}	
}
class seatchecking
{
	public static void main(String args[])
	{
		Bus r=new Bus(1);
		
		Thread t1=new Thread(r);
		Thread t2=new Thread(r);
		Thread t3=new Thread(r);


		t1.setName("NIKHILESH");
		t2.setName("Shani");
		t3.setName("Rohit");

		t1.start();
		t2.start();
		t3.start();
		
	}

}