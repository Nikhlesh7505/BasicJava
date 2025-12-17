class A extends Thread
{
	public void run()
	{
		for(int i=0;i<3;i++)
		{
			
			System.out.println("hello world");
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
	}
}