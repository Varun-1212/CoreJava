package encapsulation;

public class StudentDriver {

	public static void main(String[] args) {
		Student s = new Student();
		s.setmarks(100);
		s.setname("suresh");
		System.out.println(s.getmarks());
		System.out.println(s.getname());

	}

}
