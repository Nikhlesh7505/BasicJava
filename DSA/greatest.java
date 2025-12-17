class greatest
{

	public static void main(String args[])
	{
		int temp=-1;
		int a[]={15,20,4,9};
		int n=a.length;
		for(int i=0;i<n;i++)
		{
			 //temp=-1;
			for(int j=i+1;j<n;j++)
			{
				if(a[j]>a[i])
				{

					temp=a[j];
					 break;
				}
			}

		
		}
		if(temp!=-1)
			System.out.println("greatest element is found"+temp);
		else
			System.out.println("greatest element is not found");
	}

}