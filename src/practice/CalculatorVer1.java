package practice;

public class CalculatorVer1 extends Calculator implements ACalculatorVer1 {
	@Override
	public double power(int a, int b) {
		
		return Math.pow(a, b);
	}
}
