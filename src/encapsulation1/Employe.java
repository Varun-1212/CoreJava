package encapsulation1;

public class Employe {
	int eid;
	String ename;
	
	Employe(int eid,String ename){
		this.eid=eid;
		this.ename=ename;
	}
	//method returning object reference
	public Employe returnEmploye() {
		Employe e = new Employe(1,"Smith");
		return e;
	}

}
