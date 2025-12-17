class A extends Thread
{
	int total=0;
	
		public void run()
		{
			synchronized(this)
			{
				for(int  i=1;i<=5;i++)
				{
					total=total+100;
				
				}
			}
			this.notify();
		}
}
class earning
{
	public static void main(String args[])throws Exception
	{
		A r=new A();
		
		r.start();
		
		synchronized(r)
		{
			r.wait();
			System.out.println("total earning = "+r.total);
		}
	}


}