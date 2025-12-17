package Interface;
import java.util.*;
class A
{
	default void show()
	{
		int size;
		int i;
		System.out.println("enter the numeric value");
		Scanner r=new Scanner(System.in);
		size=r.nextInt();
		int a[]=new int[size];
		System.out.println("enter array elts \n");
		for(i=0;i<size;i++)
		{
			a[i]=r.nextInt();
		}
		
		System.out.println("the array is \n");
		
		for(int m:a)
		{
		System.out.println(m);

		}
	}
}

class tutorial
{
	public static void main(String args[])
	{
		A s=new A();
		s.show();
	}

}


