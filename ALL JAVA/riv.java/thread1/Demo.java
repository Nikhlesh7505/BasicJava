class A extends Thread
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


class Demo
{
	public static void main(String args[])
	{	
		A t=new A();
		A t1=new A();
		A t2=new A();
		
		//t.setName("nikhil");
	//	t1.setName("shani");
	//	t2.setName("rohit");
		
		System.out.println(t.isAlive());
		t.start();
		System.out.println(t.isAlive());
		System.out.println(t1.isAlive());
		t1.start();
		System.out.println(t1.isAlive());

		//t1.join();

		//t1.suspend();

		System.out.println(t2.isAlive());
		t2.start();
		System.out.println(t2.isAlive());
		System.out.println(t1.isAlive());

		//t1.resume();

		//t2.stop();

		

	}
}