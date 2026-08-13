package encapsulation;

public class Product {
	private int price;
	private int pid;
	
	public void setprice(int price) {
		if(price>0) {
			this.price=price;
		}
		else {
			System.out.println("Enter positive price");
		}
	}
    public int getprice()
    {
    	return price;
    }
}

