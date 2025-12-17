import java.util.LinkedList;

class linker
{
		public static void  main(String args[])
		{
			LinkedList<String> r=new LinkedList<String>();
			r.add("pawan");
			r.add("arpit");
			r.add("shani");
			r.add("zuber");
			System.out.print ("linked list = " +r +"\n");
			//r.remove(2);
			r.remove("zuber");
			r.removeFirst();
			r.removeLast();
			r.add("harsh");
			r.add(1,"arbish");
			System.out.print ("linked list2 = " +r);

	}


}