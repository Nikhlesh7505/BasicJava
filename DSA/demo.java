class demo extends Thread
{
	public void run()
	{

		try
		{

		String n=Thread.currentThread().getName();
		for(int i=1;i<=3;i++)
		{
		System.out.println(n);
				Thread.sleep(1000);
		}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	
	public static void main(String args[])
	{
		demo t=new demo();
		//demo t1=new demo();

		t.setName("shani");
		//t1.setName("NIkhilesh");
		t.start();
		//t1.start();
	
}
}