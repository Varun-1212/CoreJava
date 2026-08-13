package array;

public class EmployeeDriver {
	public static void main(String[] args) {
		Employee e1=new Employee("Akhil", 16000);
		Employee e2=new Employee("Santosh", 10000);
		Employee e3=new Employee("Ravi", 40000);
		Employee e4=new Employee("Surya", 18000);
		Employee e5=new Employee("Akshay", 50000);
		
		Employee[] e=new Employee[5];
		
		e[0]=e1; 
		e[1]=e2;
		e[2]=e3;
		e[3]=e4;
		e[4]=e5; 
		
		
		for(int i=0;i<e.length;i++)
		{
			if (e[i].salary>15000 && e[i].salary<30000) {
				System.out.println(e[i].name);
			}
		}
	
		
		
}
}
