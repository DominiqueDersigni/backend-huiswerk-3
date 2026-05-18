import java.util.ArrayList;
import java.util.List;

public class SuperMarket {
    private String supermarketname;
    List<Product> products;

    public String getSupermarketname() {
        return supermarketname;
    }

    public SuperMarket(String supermarket, List<Product> products) {
        this.supermarketname = supermarket;

        if (products == null) {
            this.products = new ArrayList<>();
        } else {
            this.products = products;
        }
    }

    public void buyItem(Product product, int amount) {
        if (amount <= product.getAmount()) {
            product.setAmount(product.getAmount() - amount);
            double totalPrice = amount * product.getPrice();
            System.out.println("You bought " + amount + " " + product.getName() + " for " + totalPrice + " euro");
        } else {
            System.out.println("You cannot buy " + amount + " " + product.getName() + ", we only have " + product.getAmount() + " in stock.");
        }
    }

    public void restockItem(String productName, int amount) {
        for (Product product : this.products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                product.setAmount(product.getAmount() + amount);
                return;
            }
        }
        System.out.println(productName + " not found in " + getSupermarketname());
    }
}