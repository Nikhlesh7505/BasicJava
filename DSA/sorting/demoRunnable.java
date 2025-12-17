public class demoRunnable
{
	public static void main(String args[])
	{
		Mt r1=new Mt("t1");
		//Thread t=new Thread(r);
		
		r1.start();
		Mt r2=new Mt("t2");
			r2.start();
	}
}

class Mt implements Runnable
{
	private Thread t;
	private String name;
	
	Mt(String name)
	{
		this.name=name;
		System.out.println("creating  " + name);
	}
	
	public void run()
	{
	 	System.out.println("Running " +name);
		try{
		for(int i=0;i<5;i++)
		{
			System.out.println(" Thread"+name + "-"+i);
			Thread.sleep(1000);
		}
		  }
		catch(Exception e)
		{

		}
		System.out.println("exit "+name);
	}

	public void start()
	{
	 	System.out.println("Starting" +name);
		if(t==null)
		{
			t=new Thread(this,name);
			t.start();
		}
	}	

	

}