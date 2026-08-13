package nonprimitive_typecasting;

class Father
{
	int a=10;
}

class Son extends Father
{
	int b=20;
}

public class Driver {
public static void main(String[] args) {
	Father f=new Son();
	Son s=(Son) f;
	System.out.println(s.a);
	System.out.println(s.b);
}
}
