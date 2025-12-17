class Aa 
{
	public synchronized void tab(int n)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(n*i);
		}
		System.out.println(" ");
	}
}



class th1 extends Thread
{
	Aa t;
	th1(Aa t)
	{
	this.t=t;	
	}
	
	public void run()
	{
	t.tab(5);
	}									
}

class th2 extends Thread
{
	Aa t;
	th2(Aa t)
	{
	this.t=t;	
	}
	
	public void run()
	{
	t.tab(7);
	}									
}
class table
{

	public static void main(String args[])
	{
		Aa r=new Aa();
		
		
		th1 t=new th1(r);
		th2 t1=new th2(r);
		
		t.start();
		t1.start();
	}
}