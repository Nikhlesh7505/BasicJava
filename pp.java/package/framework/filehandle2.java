import java.io.*;
class filehandle2
{
	public static  void    main(String args[])throws Exception
	{
		try
		{
			FileWriter f=new FileWriter("H:\\pp.java\\package\\framework\\file.text");
			try
			{
				f.write("java is the best programming languange to  my opinion");
				System.out.println("hellO");
			}
			finally
			{
				f.close();
			}
			System.out.println("successfully data wrote in file");
		}
		catch(IOException e)
		{
			System.out.println(e);
		}
	}


}