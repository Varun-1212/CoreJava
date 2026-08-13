package constructoroverloading;

public class Student {
	
	int sid;
	String sname;
	String stream;
	

	Student(int sid)
	{
		
		this.sid=sid;
	}
	Student(int sid,String sname) {
		this(sid);
		this.sname=sname;
	}
	Student(int sid,String sname,String stream) {
		this(sid,sname);
		this.stream=stream;
	}

}

