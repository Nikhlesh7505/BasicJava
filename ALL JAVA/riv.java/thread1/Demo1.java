class A extends Thread
{
	public void run()
	{
		String n=Thread.currentThread().getName();
		for(int i=0;i<4;i++)
		{
			System.out.println(n);
			Thread.yield();
		}
	}
}

class B extends Thread
{
	public void run()
	{
		String n=Thread.currentThread().getName();
		for(int i=0;i<4;i++)
		{
			System.out.println(n);
		}
	}
}
class Demo1
{
	public static void main(String argsf[])throws InterruptedException
	{	
		A t=new A();
		B t1=new B();
		B t2=new B();
		
		
		t.setName("nikhil");
		t1.setName("shani");
		t2.setName("rohit");
		
		

		t.start();
		t1.start();
		t2.start();

	}
}