package list_sorting;

public class Biryani {
String restaurant;
double price;
int ratings;

public Biryani(String restaurant, double price, int ratings) {
	this.restaurant = restaurant;
	this.price = price;
	this.ratings = ratings;
}

@Override
public String toString() {
	return "Biryani [restaurant=" + restaurant + ", price=" + price + ", ratings=" + ratings + "]";
}

}

