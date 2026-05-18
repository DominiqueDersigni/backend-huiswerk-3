public class Customer {
    private String customername;
    private SuperMarket supermarket;

    public SuperMarket getSupermarket() {
        return supermarket;
    }
    public Customer(String customername) {
        this.customername = customername;
    }

    public void goToSupermarket(SuperMarket supermarket) {
        this.supermarket = supermarket;
    }

    public void buyItem(String productname, int amount) {
        if (this.supermarket == null) {
            System.out.println("Select a supermarket to go to first");
            return;
        }
        for (Product product : supermarket.products) {
            if (product.getName().equalsIgnoreCase(productname)) {
                supermarket.buyItem(product, amount);
                return;
            }
        }
        System.out.println(supermarket.getSupermarketname() + " does not sell " + productname);
    }
}