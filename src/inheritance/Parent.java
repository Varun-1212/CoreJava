package inheritance;

public class Parent {
	
	//parent static method
		public static void demo()
		{
			System.out.println("from parent static method");
		}
		
		//parent non static method
		public void test()
		{
			System.out.println("from parent non static method");
		}
		
		
		public static void main(String[] args) {
			
			//for accessing child static method
			Child.hai();
			
			//for accessing child non static method
		    Child c = new Child();
		    c.hai();
		    
		  //for accessing parent static method
			demo();
			
			//for accessing parent non static method
		    Parent p = new Parent();
		    p.test();
		
		
		    
		    //using parent object reference
		    p.demo();
		    p.test();
		    c.hai();
		    c.hello();
		    
		}
		
		

}
