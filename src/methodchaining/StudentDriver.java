package methodchaining;

public class StudentDriver {
	public static void main(String[] args) {
		Student s = new Student();
		s.setsid(101).setsname("Dinga").display();
		
	}
}