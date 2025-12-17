import java.util.Scanner;
class Binary
{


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
		int a[]={3,4,33,55,77,88,99};

		System.out.println( " enter the element which do you want to be search ");
		Scanner sc=new Scanner(System.in);
		int key=sc.nextInt();
		
		int l=a.length-1;
		
		
		
		Bisearch(a,0,l,key);
		
		
	}
}