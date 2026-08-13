package encapsulation;

public class EmployeDriver {

	public static void main(String[] args) {
		Employe e = new Employe();
		
		e.setname("Ramesh");
		e.setsalary(30000);
		System.out.println(e.getname());
		System.out.println(e.getsalary());
	}

}
