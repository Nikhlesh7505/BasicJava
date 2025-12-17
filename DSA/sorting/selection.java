class selection
{
	static void SelectSort(int a[])
	{
		int n=a.length;
		for(int i=0;i<n-1;i++)
		{
			int min=i;
			for(int j=i+1;j<n;j++)
			{
				if(a[j]<a[min])
				{
					min=j;
				}
			}
			
			int temp;

			temp=a[min];
			a[min]=a[i];
			a[i]=temp;
		}
	}

	public static void main(String args[])
	{
		int a[]={4,5,22,5,4,3,2,45,33,324,33};
		
		System.out.print("before sorting =   ");
		
		for(int val:a)
		{
			System.out.print(" "+val);
		}
			System.out.println();
		System.out.print("after sorting =   ");
	
		SelectSort(a);
		for(int val:a)
		{
			System.out.print(" "+val);
		}
	}

}