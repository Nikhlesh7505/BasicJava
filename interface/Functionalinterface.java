@FunctionalInterface

interface first
{
	void say(String msg);
}

public class Functionalinterface implements first
{
	public void say(String msg)
	{
	System.out.println(msg);
	}


	public static void main(String args[])
	{
		Functionalinterface ref=new Functionalinterface();
		ref.say("Rohit");
	}
}