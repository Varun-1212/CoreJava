package using_set;

public class Product {
String brand;
int ratings;

public Product(String brand, int ratings) {
	this.brand = brand;
	this.ratings = ratings;
}

@Override
public String toString() {
	return "Product [brand=" + brand + ", ratings=" + ratings + "]";
}

}
