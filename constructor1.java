import java.util.Scanner;
/*class A
{
static Scanner sc=new Scanner(System.in);
	A()
	{
		System.out.println("my constructor");
	}
public static void main(String[] args)
{
		System.out.println("hello");
		A obj= new A();
		
}
}

class B
{
static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	B()
	{
		System.out.println("my constructor");
		System.out.println(a);
	}
public static void main(String[] args)
{
	System.out.println("hello");
	B obj= new B();
	System.out.println(obj.a);
}
}

class C
{
static Scanner sc=new Scanner(System.in);


	int a ;
	int b;
	C()
	{
		System.out.print("manoj");
	}
	public int m1(a,b){
return a+b;
}
public static void main(String[] args){
A a1 = new A();
int m1value =a1.m1(10,20);
System.out.println(m1value);
}
}
*/

class D
{
static Scanner sc=new Scanner(System.in);
	String emp_name;
	int emp_id;
	double emp_salary;
	String emp_desi;
	String location;
	String organization;
	D(String name1,int id1,double salary1,String desi1,String location1, String organization1)
	{
		emp_name=name1;
		emp_id= id1;
		emp_salary=salary1;
		emp_desi=desi1;
		location= location1;
		organization=organization1;
	}
public static void main(String[] args)
{
	D obj1=new D(sc.next(),sc.nextInt(),sc.nextDouble(),sc.next(),sc.next(),sc.next());
	D obj2=new D(sc.next(),sc.nextInt(),sc.nextDouble(),sc.next(),sc.next(),sc.next());
	System.out.println("   ");
	System.out.println("constuctors");
	System.out.println(obj1.emp_name);
	System.out.println(obj1.emp_id);
	System.out.println(obj1.emp_salary);
	System.out.println(obj1.emp_desi);
	System.out.println(obj1.location);
	System.out.println(obj1.organization);
}
}

class Trip
{
static Scanner sc=new Scanner(System.in);
	String hotel;
	String place;
	int duration;
	double price;
	Trip(String hotel1, String place1,int duration1, double price1)
	{
		System.out.println("vacation");
		System.out.println("   ");
		hotel = hotel1;
		place= place1;
		duration= duration1;
		price=price1;
	}
	void display()
	{
		System.out.println("persons");
		System.out.println(" ");
		System.out.println(hotel);
		System.out.println(place);
		System.out.println(duration);
		System.out.println(price);
		
	}
	Trip(Trip a)
	{
		hotel = a.hotel;
		place= a.place;
		duration= a.duration;
		price=a.price;
	}
public static void main(String[] args)
{
	Trip obj1=new Trip(sc.next(),sc.next(),sc.nextInt(),sc.nextDouble());
	Trip obj2=new Trip(sc.next(),sc.next(),sc.nextInt(),sc.nextDouble());
	Trip obj3=new Trip(sc.next(),sc.next(),sc.nextInt(),sc.nextDouble());
	Trip obj4=new Trip(obj2);
	Trip obj5=new Trip(obj3);
	obj1.display();
	obj2.display();		
	obj3.display();
	obj4.display();
	obj5.display();
}
}

class E
{
static Scanner sc=new Scanner(System.in);
	E(int a)
	{
		System.out.println("m1 method");	
		System.out.println(a);
		System.out.println(" ");	
	}
	E(String a, boolean b)
	{
		System.out.println("m2 method");
		System.out.println(a);
		System.out.println(b);
		System.out.println("   ");
	}
	E(byte a,float b,double c)
	{
		System.out.println("m2 method");
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println("     ");
	}
public static void main(String[] args)
{
	E obj1=new E(sc.nextInt());
	E obj2=new E(sc.next(),sc.nextBoolean());
	E obj3=new E(sc.nextByte(),sc.nextFloat(),sc.nextDouble());
}
}

class F
{
static Scanner sc=new Scanner(System.in);
	F()
	{
		System.out.println("constuctor");
		m1(sc.nextFloat());
		System.out.println("    ");
	}
	F(int a, String b)	
	{
		System.out.println("constuctor 1");
		System.out.println(a);
		System.out.println(b);
		m2(sc.nextDouble());
		System.out.println("    ");
	}
	F(boolean a, String b, double c)
	{
		System.out.println("constuctor 2");
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		m3(sc.nextInt());
		System.out.println("   ");
	}
	int m1(float a)
	{
		System.out.println("m1method");
		System.out.println(a);
	return sc.nextInt();
	}
	String m2(double b)
	{
	System.out.println("m2 method ");
		System.out.println(b);
		return sc.next();
	}
	boolean m3(int c)
	{
		System.out.println("m3 method");
		System.out.println(c);
		return sc.nextBoolean();
	}
public static void main(String[] args)
{
	F obj1=new F();
	F obj2=new F(sc.nextInt(),sc.next()) ;
	F obj3=new F(sc.nextBoolean(),sc.next(),sc.nextDouble()) ;
	System.out.println(obj1.m1(sc.nextFloat()));
	System.out.println(obj2.m2(sc.nextDouble()));
	System.out.println(obj3.m3(sc.nextInt()));	
}
}



class G
{
static Scanner sc=new Scanner(System.in);
	static int a;
		 boolean b;
		double c;
	float m1(long a)
	{
		System.out.println("m1 method");
		System.out.println(a);
		return sc.nextFloat();
	}
	G()
	{
		System.out.println("m2 method");
	}
	G(int a, String b)
	{
		System.out.println(a);
		System.out.println(b);
	}
public static void main(String[] args)
{
	G obj1=new G();
	G obj2=new G(sc.nextInt(),sc.next());
	System.out.println(obj1.m1(sc.nextLong()));
	System.out.println(obj1.a=sc.nextInt());
	System.out.println(obj1.b=sc.nextBoolean());
	System.out.println(obj1.c=sc.nextDouble());
}
}