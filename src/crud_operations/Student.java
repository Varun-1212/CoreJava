package crud_operations;

public class Student {
String name;
int sid;
double cgpa;
static int n=101;
public Student(String name, double cgpa) {
	this.name = name;
	this.sid = n++;
	this.cgpa = cgpa;
}
@Override
public String toString() {
	return "Student [name=" + name + ", sid=" + sid + ", cgpa=" + cgpa + "]";
}




}
