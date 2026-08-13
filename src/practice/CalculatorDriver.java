package practice;

public class CalculatorDriver {
	public static void main(String[] args) {
		
	ACalculator a1=new Calculator();
	System.out.println(a1.add(2, 3));
	System.out.println(a1.sub(2,1));
	System.out.println(a1.mul(2, 3));
	System.out.println();
	
	ACalculatorVer1 a2=new CalculatorVer1();
	System.out.println(a2.power(2, 3));
	System.out.println();
	
	ACalculatorVer2 a3=new CalculatorVer2();
	System.out.println(a3.square(2));

}
}
