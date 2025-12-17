class bubbleSort
{
	static void bubblesort(int[] a)
	{
		int n=a.length;

		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<n-i-1;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp= a[j];
					    a[j]=a[j+1];
					    a[j+1]=temp;
						
				}
			}
		}
	}


	static void Bisearch(int a[],int f,int l,int key)
	{
		int mid=(f+l)/2;
		
		while(f<=l)
		{
			

			if(a[mid]<key)
			{

				f=mid+1;
			}
			else if(a[mid]==key)
			{
				System.out.println(key + " is found  "+mid);
				break;
				
			}
			else
			{
				l=mid-1;
			}

			mid=(f+l)/2;
		}
			if(f>l)
			{
				System.out.println(key +" is not found");
			}
			
		
			
	}

	public static void main(String args[])
	{
		int a[]={534,25,38,664,90,70};
		bubblesort(a);
		
		for(int i:a)
		{
			System.out.print(i + " \t");
		}

		for(int k=0;k<n;k++)
		{
		int b[]= a[];
		}

		System.out.println( " enter the element which do you want to be search ");
		Scanner sc=new Scanner(System.in);
		int key=sc.nextInt();
		
		int l=a.length-1;
		
		
		
		Bisearch(a,0,l,key);


	}
}