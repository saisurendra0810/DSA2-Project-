import java.util.*;

class Product {
    String category;
    int price;
    int productId;

    Product(String category, int price, int productId) {
        this.category = category;
        this.price = price;
        this.productId = productId;
    }
}

public class FlipkartCatalog {

    static List<Product> products = new ArrayList<>();

    static void addProduct(String category, int price, int id) {
        products.add(new Product(category, price, id));
    }

    static void rangeQuery(String category, int low, int high) {

        System.out.println("Products in range:");

        for (Product p : products) {
            if (p.category.equals(category) &&
                    p.price >= low &&
                    p.price <= high) {

                System.out.println(
                        "Product ID: " + p.productId +
                        " Price: " + p.price);
            }
        }
    }

    public static void main(String[] args) {

        addProduct("electronics", 11800, 101);
        addProduct("electronics", 12300, 102);
        addProduct("electronics", 12900, 103);
        addProduct("electronics", 13500, 104);
        addProduct("electronics", 14100, 105);
        addProduct("electronics", 14700, 106);
        addProduct("electronics", 15400, 107);

        rangeQuery("electronics", 12000, 14800);
    }
}