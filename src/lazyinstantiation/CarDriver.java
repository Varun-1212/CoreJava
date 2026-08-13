package lazyinstantiation;

public class CarDriver {

	public static void main(String[] args) {
		Car c = new Car();
        c.createTyre();
        
        Car c1 = new Car();
        c1.createTyre();
		
	}

}
