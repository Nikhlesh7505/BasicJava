class Table
{
	public synchronized void show(int n)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(n*i);
		}
	}
}

class thread1 extends Thread
{
	Table t;
	thread1(Table t)
	{
		this.t=t;
	}
	public void run()
	{
		t.show(5);
	}

}
class thread2 extends Thread
{
	Table t;
	thread2(Table t)
	{
		this.t=t;
	}
	public void run()
	{
		System.out.println("\n");
		t.show(7);
	}

}

class thetable
{
	public static void main(String args[])
	{
		Table lock=new Table();
		
		thread1 t1=new thread1(lock);
		
		thread2 t2=new thread2(lock);
		t1.start();
		
		t2.start();

	}
}