import java.util.LinkedList;

class linker2
{
	public static void  main(String args[])
	{
		insert(10);
		insert(39);
		insert(49);
		insert(60);
		System.out.println(" list = ");
		print();	
		deletion();
		print();
	
	}
	
	static void insert(int data)
	{
		node r=new node(data);
			r.next=head;
			head=r;
			
	}



	static void print()
	{
	
		node n=head;
		while(n!=null)
		{
			System.out.println(n.data);
			n=n.next;
		}
	}


	static void deletion()
	{
		node d=head;
		while(d.next!=null)
		{
			d=d.next.next;
			d.next=null;
		}
	}


static class node
{
	int data;
	node next;
	node(int values)
	{
		data=values;
		next=null;
		
	}
	

}
static node head;
}

