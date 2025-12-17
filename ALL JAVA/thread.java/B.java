class A extends Thread
{
	public void run()
	{
		String n=Thread.currentThread().getName();
		for(int i=0;i<3;i++)
		{
			
			System.out.println(n);
		}
	}

}

class B
{
	public static void main(String args[])
	{
		A t1=new A();
		A t2=new A();
		A t3=new A();

		t1.start();
		t2.start();
		t3.start();
		
		t1.setName("thread 1");
		t1.setName("thread 2");
		t1.setName("thread 3");
		
	}
}