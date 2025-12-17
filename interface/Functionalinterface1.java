interface first
{
	void say(String msg); //abstract method

	int hashCode();
	String toString();
	boolean equals(Object obj);
}

public class Functionalinterface1 implements first
{
	public void say(String msg)
	{
	System.out.println(msg);
	}


	public static void main(String args[])
	{
		Functionalinterface1 ref=new Functionalinterface1();
		ref.say("Rohit");
	}
}