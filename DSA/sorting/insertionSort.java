class insertionSort
{
	static void insertionSort(int a[])
	{

		int n=a.length;
		
		for(int i=1;i<n;i++)
		{
			int j=i;
	
			while (j>0 && a[j]<a[j-1])
			{
				int temp=a[j];
				a[j]=a[j-1];
				a[j-1]=temp;

				j--;
			}
			
		}

	}

	public static void main(String args[])
	{
		int a[]={4,6,2,5,3,8,1};
		for(int k:a)
		{
			System.out.print(k +" ");
		}
		System.out.println("\n\n");
		insertionSort(a);
		for(int i:a)
		{
			System.out.print(i +" ");
		}
	}

}