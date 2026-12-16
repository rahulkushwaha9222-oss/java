class Products {
    String name, brand;
    int productId, price;

    void setData(String name, String brand, int productId, int price) {
        this.name = name;
        this.brand = brand;
        this.productId = productId;
        this.price = price;

        System.out.println("Product Record Added");
    }

    void getData() {
        System.out.println("Product Name\t" + this.name);
        System.out.println("Product Brand\t" + this.brand);
        System.out.println("Product ID\t" + this.productId);
        System.out.println("Product Price\t" + this.price);
    }
}

public class product {
    public static void main(String[] args) {

        Products chips = new Products();

        chips.setData("chips", "lays", 1, 10);

        chips.getData();
    }
}