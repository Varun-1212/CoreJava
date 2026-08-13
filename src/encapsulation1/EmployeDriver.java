package encapsulation1;

public class EmployeDriver {
public static void main(String[] args) {
	
	//for non-nonstatic method
	Employe e1=new Employe(3,"King");
	e1.returnEmploye();
	System.out.println(e1.eid);
	System.out.println(e1.ename);
	
	//for static method
//		Employe e2=Employe.returnEmploye();
	
}
}
