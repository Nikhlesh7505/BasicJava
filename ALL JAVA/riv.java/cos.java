package cons;

class cos
{

int a;
String b;
	
private cos()
{
a=54;
b="nikhilesh";

System.out.println("hello");
}
int l;int m;
public cos(int x,int y)
{

	this();
	l=x;
	m=y;
	int c;
	c=l+m;
}

	


}

class cric
{

public static void main(String args[])
	{
		cos r=new cos();
		cos t=new cos(5,6);
	

		System.out.println("a=   "+r.a+"     b=  "+r.b);
		System.out.println(" the sum of two  digits is = "+ t.c);

	}
}
