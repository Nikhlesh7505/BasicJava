package Interface;
import java.util.*;

class table
{
	void show()
	{
		int size;int i;
		System.out.println("enter the numeric value");
		Scanner r=new Scanner(System.in);
		size=r.nextInt();
		int a[]=new int(size);
		
		for(i=1;i<=size;i++)
		{
			a[i]=r.nextInt();
		}
		
		System.out.println("the array is \n");
		
		for(int s:a)
		{
			System.out.println(s);

		}

	}
}
class tutorial
{
	public static void main(String args[])
	{
		table r=new table();
		r.show();

	}

}


