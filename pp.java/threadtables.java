class tab1
{
	public  void show(int n)
	{
		synchronized(this)
		{
			for(int i=1;i<=10;i++)
			{
				System.out.println(n*i);
			}
		}
	}
}

class A extends Thread
{
	tab1 t;
	A(tab1 t)
	{
		this.t=t;
	}
	public void run()
	{
		t.show(5);
	}
}
class B extends Thread
{
	tab1 t;
	B(tab1 t)
	{
		this.t=t;
	}
	public void run()
	{
		t.show(8);
	}
}

class threadtables 
{
	public static void main(String args[])
	{
		tab1 lock=new tab1();
		
		A t1=new A(lock);
		B t2=new B(lock);

		t1.start();
		t2.start();
	}
	
}
