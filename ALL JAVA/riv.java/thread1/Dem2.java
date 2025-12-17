class A extends Thread
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName());
	System.out.println(Thread.currentThread().getPriority());
	}
}

class Dem2
{
	public static void main(String args[])
	{	
		A t=new A();
		A t1=new A();
		A t2=new A();
		
		t.start();
		t1.start();
		t2.start();
		
		t.setName("nikhil");
		t1.setName("shani");
		t2.setName("deepak");

		t.setPriority(10 );
		t1.setPriority(4 );
		t2.setPriority( 6);
}
}