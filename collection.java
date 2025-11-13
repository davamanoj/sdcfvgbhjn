import java.util.*;
/*class Arraylist
{
public static void main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	ArrayList obj=new ArrayList();
	obj.add(10);
	System.out.print(obj);
}
}

class A
{
public static void main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	ArrayList obj=new ArrayList();
	obj.add(20);
	obj.add(17);
	obj.add(30);
	System.out.print(obj);
}
}

class B
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> al=new ArrayList<>();
		for(int i=1; i<=3; i++)
		{
			al.add(sc.nextInt());
		}
		System.out.print(al.add(300));
		al.add(4000);
		System.out.print(al);		
	}
}

class C
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> al=new ArrayList<>();
		for(int i=0; i<5; i++)
		{
			al.add(sc.nextInt());
		}
		for(int i=0; i<5; i++)
		{
			int lc=0;
			for(int j=i; j>=0; j--)
			{
				if(al.get(i)==al.get(j))
				{
					lc++;
				}
			}
			if(lc==1)
			{
				int oc=0;
				for(int j=0; j<5; j++)
				{
					if(al.get(i)==al.get(j))
					{
						oc++;
					}
				}
			}
			
		} 
}
}


class D
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		ArrayList x=new ArrayList();
		for(int i=0; i<5; i++)
		{
			x.add(sc.nextInt());
		}
		System.out.print(x);
	}
}

//remove the elements from the second index

class E
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		ArrayList x=new ArrayList();
		for(int i=0; i<5; i++)	
		{
			x.add(sc.nextInt());
		}
			System.out.println("removed element "+x.remove(4));
		System.out.print(x);
	}
}*/

/*import java.util.ArrayList;
class Main
{
    public static void main(String[] args)
    {
        ArrayList<Integer> al= new ArrayList<>();
  	al.add(10);
	al.add(20);
	al.add(30);
	al.add(40);
	al.add(50);
        ArrayList<Integer> al2=new ArrayList<>();
      	al2.add(100);
al2.add(200);
al2.add(300);
al2.add(10);
al2.add(20);
		ArrayList<Integer> ll=(ArrayList) al2.clone();

        		ll.add(200);
  		//System.out.print(al2.indexOf(20));
		//System.out.print(al2.lastIndexOf(10));
		System.out.print(al2.containsAll(al));
    }
}*/

//1 st
/*import java.util.ArrayList;
class Main
{
	public static void main(String[] args)
	{
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.remove(2);
		al.set(3,100);
	Iterator al1=al.iterator();
		while(al1.hasNext())
		{
			System.out.print(al1.next()+"  ");
		}

}
}*/


//2 question

/*import java.util.ArrayList;
import java.util.ListIterator;
class Main
{
	public static void main(String[] args)
	{
		ArrayList<Integer> al=new ArrayList<>();
		al.add(100);
		al.add(200);
		al.add(300);
		al.add(400);
		al.add(500);
		ListIterator al1=al.listIterator();
		while(al1.hasNext())
		{
			System.out.print(al1.next()+" ");
		}

	}
}*/

//3

/*import java.util.ArrayList;

class Main
{
	public static void main(String[] args)
	{
		ArrayList<Integer> al=new ArrayList<>();
		al.add(100);
		al.add(200);
		al.add(300);
		al.add(400);
		al.add(500);
		al.add(600);
		al.add(700);
		al.add(800);
		al.add(900);
		Iterator al1=al.iterator();
		while(al1.hasNext())
		{
			System.out.print(al1.next()+" ");
		
		if(al1.hasNext())
		{
			al1.next();
		}
		}

	}
}*/

//4

/*import java.util.ArrayList;
class Main
{
	public static void main(String[] args)
	{
		ArrayList <Integer>al=new ArrayList<>();
		for(int i=0; i<20; i++)
		{
			if(i%2==0)
			{
				al.add(i);
			}
		}
		System.out.println();
	
	
	ArrayList<Integer> al2=new ArrayList<>(al);
	for(int i=0; i<20; i++)
	{
		if(i%3==0)
		{
			al2.add(i);
		}
	}
		al2.retainAll(al);
		System.out.print(al2);
}
		
	

}*/
				
//5
/*import java.util.ArrayList;
class Main
{
public static void main(String[] args)
{
	ArrayList <Integer>al=new ArrayList<>();
	al.add(10);
	al.add(20);
	al.add(30);
	al.add(40);
	al.add(50);
	for(int a:al)
	{
		System.out.println(a);
	}
}
}*/

//6
/*import java.util.ArrayList;
class Main
{
	public static void main(String[] args)
	{
		ArrayList<Integer> al=new ArrayList<>();
		al.add(20);
		al.add(10);
		al.add(50);
		al.add(30);
		al.add(40);
		for(int i=0; i<al.size()-1; i++)
		{
			if(al.get(i)> al.get(i+1))
			{
				int temp=al.get(i);
				al.set(i,al.get(i+1));
				al.set(i+1,temp);
			}	
		}
		for(int i=0; i<al.size(); i++)
		{
			System.out.print(al.get(i)+" ");
		}
}
}*/






/* Linked List*/

/*import java.util.LinkedList;
import java.util.ListIterator;
class Main
{
	public static void main(String[] args)
	{
		LinkedList li=new LinkedList();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		li.remove(2);
		li.add(2,200);
		li.set(3,400);
		 ListIterator<Integer> li1 = li.listIterator();
		{
			while(li1.hasNext())
			{
				System.out.print(li1.next()+" ");
			}
		}
		System.out.println();
		ListIterator<Integer> li2=li.listIterator(li.size());
		{
			while(li2.hasPrevious())
			{
				System.out.print(li2.previous()+" ");
			}
		}
	}
}*/




//2?


		
/*import java.util.LinkedList;
class Main
{
	public static void main(String[] args)
	{
		LinkedList<Integer>li=new LinkedList();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		li.remove(2);
		System.out.print(li);
	}
}*/


/*import java.util.LinkedList;
class Main
{
	public static void main(String[] args)
	{
		LinkedList li=new LinkedList();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		System.out.println("frist: "+li.removeFirst());
		System.out.println("Last:"+li.removeLast());
	}
}*/



/*import java.util.LinkedList;
class Main
{
	public static void main(String[] args)
	{
		LinkedList<Integer> li=new LinkedList();
		li.add(100);
		li.add(40);
		li.add(200);
		li.add(50);
		li.add(300);
		li.add(400);
		li.add(250);
		for(int j=0; j<li.size(); j++)
		{
		   for(int i=j+1; i<size(); i++)
		   {
			if(li.get(j)>li.get(i))
			{
				temp =li.get(i);
				
			}
		  }
		}
		for(int i=0; i<li.size(); i++)
		{
			System.out.println(li.get(i));
		}
}
}*/



//queue

/*import java.util.PriorityQueue;
class Main
{
	public static void main(String[] args)
	{
		PriorityQueue pq=new PriorityQueue();
		pq.add(10);
		pq.add(20);
		pq.add(30);
		pq.add(40);
		System.out.print(pq);
	}
}*/

//hash set 
//1st 
/*import java.util.HashSet;
class Main
{
	public static void main(String[] args)
	{
		HashSet hs=new HashSet();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(50);
		hs.add(60);
		System.out.print(hs);
	}
}*/
//2nd 

/*import java.util.HashSet;
class Main
{
	public static void main(String[] args)
	{
		HashSet<Integer> hs=new HashSet<>();
		
		hs.add(1);
		hs.add(2);
		hs.add(3);
		hs.add(4);
		hs.add(5);
		hs.add(6);
		hs.add(7);
		hs.add(8);
		hs.add(9);
		hs.add(10);
		for(Integer x:hs)
		{
			System.out.println(x);
		}

	}
}*/


//3rd

/*import java.util.HashSet;
import java.util.Iterator;
class Main
{
	public static void main(String[] args)
	{
		HashSet hs=new HashSet();
		hs.add(10);
		hs.add(10);
		hs.add(null);
		hs.add(null);
		hs.add(20);
		hs.add(30);
		hs.add(60);
		hs.add(40);
		hs.add(50);
		Iterator as=hs.iterator();
		while(as.hasNext())
		{
			System.out.println(as.next());
		}
		
		
	}
}
*/

//4th

/*import java.util.HashSet;
class Main
{
	public static void main(String[] args)
	{
		HashSet<Integer> hs=new HashSet<>();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(50);
		HashSet<Integer> hs2=new HashSet();
		hs2.add(100);
		hs2.add(200);
		hs2.add(300);
		hs2.add(10);
		hs2.add(20);
		hs.retainAll(hs2);
		System.out.println(hs);
}
}*/
	


//linked has set

import java.util.LinkedHashSet;
class Main
{
	public static void main(String[] args)
	{
		LinkedHashSet <Integer> hs=new LinkedHashSet<>();
		hs.add(10);
		hs.add(20);
		
		LinkedHashSet<Integer> hs1=new LinkedHashSet<>(hs);
		hs1.add(100);
		hs1.add(200);
		
		Iterator<Integer> li=hs1.iterator();
		int sum=0;
		int val=0;
		while(li.hasNext())
		{
			 val=li.next();
			sum+=val;
		}
		System.out.print(sum);

		
	}
}


import java.util.LinkedHasSet;
class Mian
{
	public static void main(String[] args)
	{
		
		
		

































	
		
