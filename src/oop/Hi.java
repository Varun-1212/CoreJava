package oop;

public class Hi {

	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2=s1;
		Student s3 = new Student();
		System.out.println(s1==s2);
        System.out.println(s1==s3);
	}
}
