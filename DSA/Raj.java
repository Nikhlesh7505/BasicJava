interface intro
{
	void dog();
	void cat();
}
class water
{
	void fish();
}

class Raj extends water implements intro
{
	public void dog()
	{
		System.out.println("barks");
	}

	public void cat()
	{
		System.out.println("meow");
	}

	public void fish()
	{
		System.out.println(".........");

	}
	
	public static void main(String args[])
	{
		intro r=new Raj();
		r.dog();
		r.cat();
		r.fish();
	}
}