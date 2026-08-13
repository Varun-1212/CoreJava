package abstraction;

public interface A {
	
	void print(); // public abstract void print();
	
	
    static void m1() { //public static void m1(){
		System.out.println("Hiiiiii");
	}
	default void m2()
	{
		System.out.println("Byeeeee");
	}
    int a=10; //public static final a=10
	
    //Allowed Abstract methods ---> public abstract
	//Allowed variables --> public static final
	//Allowed concrete Methods ---> Static - public,private
    //                              Non -static - default,private

}
