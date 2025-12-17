package Interface;
import java.util.*;


interface client
{
	int a=45;
	void input();
	void output();
}
class raju implements client
{

	String name;
	double salary;
	public void input()
	{
		
		System.out.println("a= "+a);
		System.out.println("enter any value");
		Scanner r=new Scanner(System.in);
		name=r.nextLine();
		salary=r.nextDouble();
	}
	
	public void output()
	{
		System.out.println(name +" " +salary);
	}
	public static void main(String args[])
	{
		client s=new raju();
		s.input();
		s.output();
	}
}



