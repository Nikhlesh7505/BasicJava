interface say1
{

 //void doit();

	default void doit(String n)
	{
		System.out.println(n+" can do anything");
	}

	
}


@FunctionalInterface

interface first extends say1
{
	void say(String msg);
}

public class Functionalinterface2 implements first
{
	public void say(String msg)
	{
	System.out.println(msg);
	}


	public static void main(String args[])
	{
		first ref=new Functionalinterface2();
	
		ref.say("Rohit");
		ref.doit("Nikhlesh");
		
	}
}