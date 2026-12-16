class Product
{
 private String product_name;
 private double product_price;
 public String getProduct_name() {
    return product_name;
 }
 public void setProduct_name(String product_name) {
    this.product_name = product_name;
 }
 public double getProduct_price() {
    return product_price;
 }
 public void setProduct_price(double product_price) {
    this.product_price = product_price;
 }

}
public class ProductExample {
    public static void main(String[] args) {
        Product obj = new Product();
        //obj.product_name ="Mobile";
        obj.setProduct_name("Mobile");
        obj.setProduct_price(32123);
        System.out.println(obj.getProduct_name());
        System.out.println(obj.getProduct_price());
    }
}