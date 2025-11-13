import java.util.Scanner;
/*class A
{
static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	A()
	{
		System.out.println("my constructor");
		System.out.println(a);
	}
	public static void main(String[] args)
	{
		System.out.print("hello");
		A obj= new A();
		System.out.print(obj.a);
	}
}



class B
{
static Scanner sc=new Scanner(System.in);
	String s=sc.next();
	B(boolean a)
	{
		System.out.println(a);

	}
public static void main(String[] args)
{
	System.out.println("main method");
	B obj=new B(sc.nextBoolean());
	System.out.println(obj.s);
}
}


class C
{
static Scanner sc=new Scanner(System.in);
	C()
	{
		System.out.println("sai");	
	}
	C(String a)
	{
		System.out.println(a);
	}
	C(int b, double c)
	{
		System.out.println(b);
		System.out.println(c);
	}
public static void main(String[] args)
{
	System.out.println("main method");
	C obj=new C();
	C obj1=new C(sc.next());
	C obj2=new C(sc.nextInt(),sc.nextDouble());
}
} 



class D
{
static Scanner sc=new Scanner(System.in);
	String s;
	int a;
	D(String s1, int a1)
	{
		s=s1;
		a=a1;
	}
public static void main(String[] args)
{
	D obj=new D(sc.next(),sc.nextInt());
	System.out.println(obj.s);
	System.out.println(obj.a);
	System.out.println("end of program");
}
}



class E
{
static Scanner sc=new Scanner(System.in);
	String name;
	int Empid;
	double salary;
	String desg;
	long phono;
	E(String name1,int Empid1,double salary1,String desg1,long phono1);
	{
		name=name1;
		Empid=Empid1;
		salary= salary1;
		desg=desg1;
		phono= phono1;
	}
public static void main(String[] args)
{
	System.out.println("main method");
	E obj= new E(sc.next(),sc.nextInt(),sc.nextDouble(),sc.next(),sc.nextLong());
		System.out.println("employee");
		System.out.println(obj.name);
		System.out.println(obj.Empid);
		System.out.println(obj.salary);
		System.out.println(obj.desg);
		System.out.println(obj.phono);
	
}
}



class F
{
static Scanner sc=new Scanner(System.in);
	F(F obj)
	{
		System.out.println(obj);
	}
	F()
	{
		System.out.println("emp");
	}
public static void main(String[] args)
{

	F obj=new F(new F());
}
}





class G
{
static Scanner sc=new Scanner(System.in);
	G(G obj)
	{
		System.out.println(obj);
	}
	G(String s)
	{
		System.out.println("my parametrs.constructor");
		System.out.println(s);
	}
public static void main(String[] args)
{
	G obj1=new G(new G("hello"));
	System.out.println("obj1");
}
}



class Student
{
static Scanner sc=new Scanner(System.in);
	String name;
	int id;
	Student(String name1,int id1)
	{
		name=name1;
		id=id1;
	}
	Student(Student a)
	{
		name=a.name;
		id=a.id;
	}
public static void main(String[] args)
{
	Student s1=new Student(sc.next(),sc.nextInt());
	Student s2=new Student(sc.next(),sc.nextInt());
	Student s3=new Student(sc.next(),sc.nextInt());
	Student s4=new Student(s2);
	System.out.println(s1.name+" "+s1.id);
	System.out.println(s2.name+" "+s2.id);
	System.out.println(s3.name+" "+s3.id);
	System.out.println(s4.name+" "+s4.id);
}
}


class H
{
static Scanner sc=new Scanner(System.in);
	String name;
	int id;
	double salary;
	H(String name1,int id1,double salary1)
	{
		name=name1;
		id=id1;
		salary=salary1;
	}
	void display()
	{
		System.out.println(name);
		System.out.println(id);
		System.out.println(salary);
	}
	H(H a)
	{
		name=a.name;
		id=a.id;
	}
public static void main(String[] args)
{
	H s1=new H(sc.next(),sc.nextInt(),sc.nextDouble());
	H s2=new H(sc.next(),sc.nextInt(),sc.nextDouble());
	H s3=new H(sc.next(),sc.nextInt(),sc.nextDouble());
	H s4=new H(s2);
	s1.display();
	s2.display();
	s3.display();
	s4.display();
}
}*/

class I
{
static Scanner sc=new Scanner(System.in);
	static boolean m1(int a)
	{
		System.out.println(a);
	return sc.nextBoolean();
	}
	void m2(boolean b)
	{
		System.out.println(b);
	}
	I(String c)
	{
		System.out.println(" constuctor");
	}
public static void main(String[] args)
{
	new I(sc.next()).m2(m1(sc.nextInt()));
}
}


class J
{
static Scanner sc=new Scanner(System.in);
	static int m1(float a)
	{
		System.out.print(a);
		System.out.print("method m1");
		return sc.nextInt();
	}
	static float m2(double b)
	{
		System.out.print(b);
		System.out.print("m2 method");
		return sc.nextFloat();
	}
	void m3(int c)
	{
		System.out.print("m3 method");
		System.out.print(c);
	}
	J(double d)
	{
		System.out.println(d);
	}
	J(char e)
	{
		System.out.println(e);
	}
public static void main(String[] args)
{
	new J(sc.nextDouble()).m3(new J(sc.next().charAt(0)).m1(m2(sc.nextDouble())));
}
}
