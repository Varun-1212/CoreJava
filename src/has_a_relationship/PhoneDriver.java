package has_a_relationship;

public class PhoneDriver {
public static void main(String[] args) {
	Phone p1=new Phone("Oneplus", 20000.50, "Black","260W");
	System.out.println(p1.brand);
	System.out.println(p1.price);
	System.out.println(p1.color);
	System.out.println(p1.b.watt);
}
}
