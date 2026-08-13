package using_multithreading;

public class P1 {
public static void main(String[] args) {
	Thread t=new Thread();
	System.out.println(t.getName());
	System.out.println(t.getId());
	System.out.println("-----------");
	
	Thread t1=new Thread();
	t1.setName("Ravi");
	System.out.println(t1.getName());
	System.out.println(t1.getId());
	System.out.println("-----------------");
	
	Thread t2=new Thread("Surya");
	System.out.println(t2.getName());
	System.out.println(t2.getId());
}
}
