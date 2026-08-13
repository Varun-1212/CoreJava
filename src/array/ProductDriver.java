package array;

public class ProductDriver {
	public static void main(String[] args) {
		Product p1=new Product(101, 2000);
		Product p2=new Product(102, 1000);
		Product p3=new Product(103, 3000);
		Product p4=new Product(104, 7000);
		
		Product[] p= {p1,p2,p3,p4};
		
		int sum=0;
		for (int i = 0; i < p.length; i++) {
			sum+=p[i].price;
		}
		System.out.println(sum);
		
				
	}
}
