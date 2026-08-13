package has_a_relationship;

public class StudentDriver {
public static void main(String[] args) {
	Student s1=new Student("Dinesh",101);
	Student s2=new Student("Ramesh",101);
	
	//creating laptop for Ramesh
	s2.addLaptop();
	
	s2.details();

	
}
}