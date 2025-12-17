@FunctionalInterface

interface first 
{
	void say(String msg);
}

public class Functionalinterface4
{
	public void say(String msg)
	{
	System.out.println(msg+" can do anything");
	}


	public static void main(String args[])
	{
		
		Functionalinterface4 ref=new Functionalinterface4();
		first obj=ref::say;
	
		ref.say("Rohit");
		
	}
}