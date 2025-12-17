package inheritence;

abstract class animal
{

	public abstract void sound();
	public abstract void rank();
}
class dog extends animal
{
	public void sound()
	{
		System.out.println("THE DOG IS BARKING");
	}
		 
public void rank()
	{
		System.out.println("1st rank");
	}
	
}
class lion extends animal
{
	 
public void rank()
	{
		System.out.println("1st rank");
	}
public void sound()
	{
	System.out.println("THE LION IS ROARING");	
	}	
}

class absrctclass_eg
{

	public static void main(String args[])
	{
		animal r=new dog();
		animal r1=new lion();
		
		r1.rank();
		r.sound();
		r1.sound();

	}

}