package abstraction;

public interface Sample {
int a=10;


static void view()
{
	System.out.println("view SM");
}

public static void main(String[] args) {
	System.out.println(a);
view();
	
}
}
