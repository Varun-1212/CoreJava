package methodchaining;

public class Student {
	 private int sid;
	 private String sname;
	
	Student() {
		
	}
	
	public Student setsid(int sid) {
		this.sid=sid;
		return this; //returns the updated object
	}
	public Student setsname(String sname) {
		this.sname=sname;
		return this;
	}
	//display method
	public void display() {
		System.out.println(sid);
		System.out.println(sname);
	}
    
}
