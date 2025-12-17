package inheritence;

abstract class animal
{

	public void sound();
}
class dog extends animal
{
	public void sound()
	{
		System.out.println("THE DOG IS BARKING");
	}
}
class lion extends animal
{
	public void sound()
	{
	System.out.println("THE LION IS ROARING");	
	} 

}

class absrctclass_eg
{

	public static void main(String args[])
	{
		dog r=new dog();
		lion r1=new lion();
		r.sound();
		r1.sound();

	}

}