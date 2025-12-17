@FunctionalInterface

interface first 
{
	void say(String msg);
}

public class Functionalinterface3 
{
	public static void say(String msg)
	{
	System.out.println(msg+" can do anything");
	}


	public static void main(String args[])
	{
		first ref=Functionalinterface3::say;
		
	
		ref.say("Rohit");
		
	}
}