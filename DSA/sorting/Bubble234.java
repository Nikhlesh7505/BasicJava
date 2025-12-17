class Bubble234
{

	static void bublesort(int a[])
	{
		int n=a.length;
		for(int i=0;i<n-1;i++)
		{
			for(int j=1;j<n-i-1;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp =a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
	}

	public static void main(String args[])				
	{
		
		int a[]={4,5,62,4,2,33,43,12,33};
		System.out.print("before sorting = \t");
		for(int val1:a)
		{
			System.out.print(" "+val1);
		}	
			System.out.println();
		
			bublesort(a);
			System.out.print("after sorting = \t");
		for(int val2:a)
		{
			System.out.print(" "+val2);
		}
			
	}
}