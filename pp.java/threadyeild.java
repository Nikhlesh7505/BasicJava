class A extends Thread
{
	public void run()
	{
	String n=Thread.currentThread().getName();
	int n2=Thread.currentThread().getPriority();
	
		for(int i=0;i<3;i++)
		{
			System.out.println(n);
			System.out.println(n2);
			Thread.yield();
		}

	
	}
}

class B extends Thread
{
	public  void run()
	{
	String n=Thread.currentThread().getName();
	
		for(int i=0;i<3;i++)
		{
			System.out.println(n);
		}

	
	}
}

class d extends Thread
{
	public  void run()
	{
	String n=Thread.currentThread().getName();
	
		for(int i=0;i<3;i++)
		{
			System.out.println(n);
		}

	
	}
}
class threadyeild
{

	public static void main(String args[])
	{
		A t1=new A();
		B t2=new B();
		d t3=new d();

		t1.setName("NIKhilesh");
		t2.setName("shani");
		
		t3.setName("rohit");
		
		t1.setPriority(3);
		t2.setPriority(3);
		t3.setPriority(3);
		
		System.out.println(t1.isAlive());
		t1.start();


		System.out.println(t1.isAlive());
		t2.start();
		System.out.println(t2.isAlive());
		t3.start();
		System.out.println(t1.isAlive());
	}

}