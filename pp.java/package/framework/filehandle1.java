import java.io.*;
class filehandle1
{
	public static  void    main(String args[])throws Exception
	{
		File r=new File("H:\\pp.java\\package\\framework\\file.text");
		if(r.createNewFile())
		{
			System.out.println("File is created ");
		}
		else
		{
			System.out.println("File is not created: ");
		}
		if(r.exists())
		{
			System.out.println("File Name: "+r.getName());
			System.out.println("File location: "+r.getAbsolutePath());
			System.out.println("File size: "+r.length());
			System.out.println("File writable: "+r.canWrite());			
			System.out.println("File Readable: "+r.canRead());	
			//System.out.println("File remove: "+r.delete());

		}
		else
		{
			System.out.println("file is notexist");
		}
	}


}