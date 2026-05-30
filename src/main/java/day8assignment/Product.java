package day8assignment;
public class Product {
    String productId;
    String productName;
    String category;
    double price;
    int stockQuantity;
    String seller;
    double rating;

    public Product(String productId, String productName, String category,
                   double price, int stockQuantity, String seller, double rating) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.seller = seller;
        this.rating = rating;
    }
}