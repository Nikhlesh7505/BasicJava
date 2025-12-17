class addition 
{
	public static void main(String args[])
	{
		calcy r=new calcy();
		//r.sum();
		//r.sub();


		r.sum(10,10);
	}

}

class calcy
{

		//Non parameterized functions

/*
		public void sum()
		{
			int a=30;
			int b=20;
			int sum1=a+b;
			System.out.println("addition = "+sum1);
		}

		public void sub()
		{
			int a=30;
			int b=20;
			int sub2=a-b;
			System.out.println("sub = "+sub);
		}

*/

	//parameterized functions

		public void sump(int a,int b)
		{
			
			System.out.println("int = "+(a+b));
		}

		public void sump(int a,double b)
		{
			
			
			System.out.println("double = "+(a+b));
		}



}