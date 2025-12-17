class A extends Thread
{

	public synchronized void run()
	{
		String n=Thread.currentThread().getName();
		
		for(int i=0;i<3;i++)
		{
			System.out.println(n);
		}
	}
}
class prioritythread
 { 
	public static void main(String args[])
	{
		A t1=new A();
		A t2=new A();
		A t3=new A();
		
		t1.setName("nikhilesh");
		t2.setName("shani");
		t3.setName("rohit");
		
		
		t1.start();
		t2.start();
		t3.start();
	}
}


