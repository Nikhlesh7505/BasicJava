class sbi implements Runnable
{
	static int balance=5000;
	static int withdraw;
	sbi(int withdraw)
	{
		this.withdraw=withdraw;
	}
	
	public static synchronized void withdrawn()
	{
		String n=Thread.currentThread().getName();
		if(balance>=withdraw)
		{
			System.out.println(n+"  successfully withdrawn");
			balance=balance-withdraw;
		}
		else
		{
			System.out.println("insufficient balance");
		}
	}
	public void run()
	{
		withdrawn();
	}
}

class union
{

	public static void main(String args[])
	{
		sbi r=new sbi(5000);
		Thread t1=new Thread(r);
		Thread t2=new Thread(r);
		
		sbi s=new sbi(5000);
		Thread t3=new Thread(s);
		Thread t4=new Thread(s);
		
			
		t1.setName("Nikhilesh");
		t2.setName("Shani");
		t3.setName("rohit");
		t4.setName("zuber");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}



}