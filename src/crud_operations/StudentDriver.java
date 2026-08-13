package crud_operations;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class StudentDriver {

	static ArrayList<Student> db = new ArrayList<Student>();
	static Scanner sc=new Scanner(System.in);
	
	
	//Create
	public static void addStudent()
	{
		System.out.println("Enter Name:");
		String name=sc.next();
		System.out.println("Enter CGPA");
		double cgpa=sc.nextDouble();
		
		Student s=new Student(name, cgpa);
		db.add(s);
		System.out.println("Student Added Successfully\n-------------------");
	}
	
	//Read
	public static void displayAllStudents()
	{
		for(Student ele:db)
		{
			System.out.println(ele);
		}
	}
	
	//Update
	public static void updateCGPA()
	{
		System.out.println("Enter SID");
		int sid=sc.nextInt();
		
		for(Student ele:db)
		{
			if(ele.sid==sid)
			{
				System.out.println("Old CGPA : "+ele.cgpa);
				System.out.println("Enter new CGPA");
				double cgpa=sc.nextDouble();
				ele.cgpa=cgpa;
				System.out.println("CGPA updated succesfully");
                System.out.println(ele);
			}
		}
	}
	
	//Delete
	public static void deleteStudent()
	{
		Iterator<Student> i=db.iterator();
		System.out.println("Enter SID");
		int sid=sc.nextInt();
		
		if(checkSid(sid))
		{
		while(i.hasNext())
		{
			if(i.next().sid==sid) {
				i.remove();
				System.out.println("Student removed Successfully!");
				break;
			}
		}
		}
		else
		{
			System.out.println("Invalid SID");
		}
	}
	
	public static boolean checkSid(int sid)
	{
		Iterator<Student> i=db.iterator();
		
		while(i.hasNext())
		{
			if(i.next().sid==sid)
			{
				return true;
			}
		}
		return false;
	}
	
	public static void main(String[] args) {
		addStudent();
		addStudent();
		displayAllStudents();
		deleteStudent();
		displayAllStudents();
		
	}
}
