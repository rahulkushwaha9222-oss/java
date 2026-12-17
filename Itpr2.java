
class Product {

    int product_id;
    String product_name;
    double price;

    void calculatePrice() {
        System.out.println("Product ID: " + product_id);
        System.out.println("Product Name: " + product_name);
        System.out.println("Product Price: " + price);
    }
}

public class Itpr2 {
    public static void main(String[] args) {

        Product p1 = new Product();

        p1.product_id = 101;
        p1.product_name = "Laptop";
        p1.price = 45000;

        p1.calculatePrice();
    }
}

