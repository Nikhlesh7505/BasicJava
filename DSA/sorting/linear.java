import java.util.Scanner;
class linear
{


	static void lisearch(int a[],int key)
	{
		int n=a.length;
		for(int i=0;i<n;i++)
		{
			if(a[i]==key)
			{
				System.out.println(key + " is found at "+ i);
				
			}
			
		
		}	
	}
	public static void main(String args[])
	{
		int a[]={3,22,5,12,6,77,23};

		System.out.println( " enter the element which do you want to be search ");
		Scanner sc=new Scanner(System.in);
		int key=sc.nextInt();
	
		
		lisearch(a,key);
		
		
	}
}