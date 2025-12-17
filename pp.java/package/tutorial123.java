package Interface;
import java.util.*;
class A
{
	private void show()
	{
		System.out.println("hello everyone i am  from kandharpur and here is my latest upgradation ");
	}
	void show(int x)
	{
		this.show();
		System.out.println(" upgradation "+x);
	}
}

class tutorial123
{
	
	public static void main(String args[])
	{
		A s=new A();
		//tutorial123 s=new tutorial123();
		s.show(34);
	}

}


