package is_a_relationship;
class University
{
	String u_name;
	University(String u_name)
	{
		this.u_name=u_name;
		
	}
	public void universityDet()
	{
		System.out.println(u_name);
		System.out.println("---------");
	}
}

class College extends University
{
	String c_name;
	College(String u_name,String c_name)
	{
		super(u_name);
		this.c_name=c_name;
		
	}
	public void collegeDet()
	{
		System.out.println(u_name);
		System.out.println(c_name);
		System.out.println("---------");
	}
	
}

class Department extends College
{
	int deptno;
	Department(String u_name,String c_name,int deptno)
	{
		super(u_name,c_name);
		this.deptno=deptno;
		
	}
	public void deptDet()
	{
		
		System.out.println(u_name);
		System.out.println(c_name);
		System.out.println(deptno);
		System.out.println("---------");
	}
}

public class MultilevelDriver {
public static void main(String[] args) {
	University u=new University("JNTUH");
	u.universityDet();
	College c=new College("Anurag", "Anurag College");
	c.collegeDet();
	Department d=new Department("OU","CBIT",101);
	d.deptDet();
	

}
}
