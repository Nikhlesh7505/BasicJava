class pattern
{
	public static void main(String args[])
	{
	int i,j,k;

	/*	
		for( i=1;i<=5;i++)//raws 
		{
			for(j=1;j<=i;j++)//columns
			{
				System.out.print("#");
			}

			System.out.println();
		}



		for( i=1;i<=5;i++)//raws 
		{
			for(j=5;j>=i;j--)//columns
			{
				System.out.print("#");
			}

			System.out.println();
		}
*/



	/*	for( i=1;i<=5;i++)//rows 
		{
			for(j=i;j<5;j++)//space
			{
				
				System.out.print(" ");
			}
			for(k=1;k<=i;k++)//columns
			{
				
				System.out.print("*");
			}

			
			System.out.println();
			
		}
*/
/*	for( i=1;i<=5;i++)//rows 
		{

	
			for(j=1;j<i;j++)//space
			{
				
				System.out.print(" ");
			}
			for(k=5;k>=i;k--)//columns
			{
				
				System.out.print("*");
			}

			
			System.out.println();
			
		}

*/

	/*	for( i=1;i<=5;i++)//raws 
		{
			for(j=1;j<i;j++)//columns
			{
				System.out.print("");
			}
			for(k=5;k>=i;k--)
			{
				System.out.print("*");
			}

			System.out.println();
		}

		*/



	/*	for( i=1;i<=5;i++)//raws 
		{
			for(j=1;j<=5;j++)//columns
			{
				if(i==1||i==5||j==1||j==5)
				{
				System.out.print("#");
				}
				else
				{
				System.out.print(" ");
				}

			}

			System.out.println();
		}

	*/


		for( i=1;i<=5;i++)//rows 
		{
			for(j=5;j>i;j--)//space
			{
				
				System.out.print(" ");
			}
			for(k=1;k<=i;k++)//columns
			{
				
				System.out.print("*");
			}

			
			System.out.println();
			
		}

	}

}