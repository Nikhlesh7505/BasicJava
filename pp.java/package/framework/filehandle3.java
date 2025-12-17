import java.io.*;
class filehandle3
{
	public static  void    main(String args[])throws Exception
	{
		try
		{
			FileReader f=new FileReader("H:\\pp.java\\package\\framework\\file.text");
			try
			{
				int i;
				while(( i=f.read())!=-1)
				{
					System.out.print((char)i);
				}
				
			}
			finally
			{
				f.close();
			}
			System.out.println("\n successfully data wrote in file");
		}
		catch(IOException e)
		{
			System.out.println(e);
		}
	}


}