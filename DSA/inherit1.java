class inherit1
{
	public static void main(String args[])
	{
		tesla r=new tesla();
		
		r.ciaz();
		r.cybertruck();
		
	honda s=new honda();
	s.ciaz();
	s.amaze();		
	}
}

class maruti
{
	public void ciaz()
	{
		System.out.println("yyyy");
	}
	
	
}

class honda extends maruti
{
	public void amaze()
	{
		System.out.println("amaze-xyz");
	}
}




class tesla extends maruti
{
	public void cybertruck()
	{
		System.out.println("made for global");
	}
}