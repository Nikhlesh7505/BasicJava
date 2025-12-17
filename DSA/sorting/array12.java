public class array12
{
	public static void arr(int a[])
	{
		int n=a.length;
		System.out.print( " array =>"+"");
		for(int val:a)
		{
			System.out.print( " "+val);
		}
		
	}
	public static void main(String args[])
	{
		int a[]={2,3,4,5,6,7}; 
		
		arr(a);
	}

}