package practice;

public class Calculator implements ACalculator{
	@Override
	public double add(int a, int b) {
		return a+b;
	}

	@Override
	public double sub(int a, int b) {
	
		return a-b;
	}

	@Override
	public double mul(int a, int b) {
		
		return a*b;
	}
	
}
