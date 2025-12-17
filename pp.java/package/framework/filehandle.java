import java.io.*;
class filehandle
{
	public static  void    main(String args[])throws Exception
	{
		File r=new File("H:\\pp.java\\package\\framework\\file.text");
		if(r.createNewFile())
		{
			System.out.println("successfully created");

		}
		else
		{
			System.out.println("file already exist");
		}
	}


}