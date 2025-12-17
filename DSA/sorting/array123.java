public class array123
{
	public static void arr(int a[][])
	{
		int n=a.length;
		System.out.print( " array =>"+"");
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
			System.out.print( "  "+a[i][j]);
			
			}
	
		}
	}
	
	public static void main(String args[])
	{
		int a[][]={{2,3,4,5,6,7},{3,4,5,6,77,9}}; 
		
		arr(a);
	}

}