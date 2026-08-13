package using_multithreading;

public class TomJerryDriver {
public static void main(String[] args) {
	Tom t=new Tom();
	t.setName("Tom");
	Jerry j=new Jerry();
	t.setName("Jerry");
	t.start();
	j.start();
	
}
}
