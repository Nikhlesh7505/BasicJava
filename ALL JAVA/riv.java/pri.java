package cons;

class pri
{

int a;
String b;
	
private pri()
{
a=54;
b="nikhilesh";

System.out.println("hello");
}
int l;int m;
public pri(int x,int y)
{

	this();
	l=x;
	m=y;
	System.out.println(" the sum of two  digits is = "+ (l+m));
}
void show()
{
	System.out.println("a=   "+a+"     b=  "+b);
}

public static void main(String args[])
	{
		pri r=new pri();
		pri t=new pri(5,6);
		r.show();
	}
}

