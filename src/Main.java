import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Product> productsHE = new ArrayList<>();
        productsHE.add(new Product("bread", 2.15, 20));
        productsHE.add(new Product("fruit", 1.50, 30));
        productsHE.add(new Product("toiletpaper", 4.50, 18));
        productsHE.add(new Product("cheese", 3.05, 12));

        List<Product> productsD = new ArrayList<>();
        productsD.add(new Product("croissants", 2.00, 14));
        productsD.add(new Product("vegetables", 0.99, 50));
        productsD.add(new Product("kitchentowel", 2.75, 15));
        productsD.add(new Product("milk", 1.50, 18));

        List<Product> productsC = new ArrayList<>();
        productsC.add(new Product("cookies", 2.50, 17));
        productsC.add(new Product("salad", 1.50, 25));
        productsC.add(new Product("cleaningwipes", 2.25, 8));
        productsC.add(new Product("yoghurt", 1.99, 12));

        Map<String, SuperMarket> supermarkets = new HashMap<>();
        supermarkets.put("halbert eijn", new SuperMarket("Halbert Eijn", productsHE));
        supermarkets.put("dumbo", new SuperMarket("Dumbo", productsD));
        supermarkets.put("caldi", new SuperMarket("Caldi", productsC));

        Customer customer = new Customer("Dominique");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("1 - Pick a supermarket");
            System.out.println("2 - Buy a product");
            System.out.println("3 - Restock a product");
            System.out.println("4 - Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Which supermarket do you want to go to?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Halbert Eijn");
                    System.out.println("- Dumbo");
                    System.out.println("- Caldi");
                    String superMarketChoice = scanner.nextLine().toLowerCase();
                    SuperMarket chosenSuperMarket = supermarkets.get(superMarketChoice);
                    customer.goToSupermarket(chosenSuperMarket);
                    break;
                case 2:
                    if (customer.getSupermarket() == null) {
                        System.out.println("Pick a supermarket first.");
                        break;
                    }
                System.out.println("Which product do you want to buy?");
                String productName = scanner.nextLine();
                System.out.println("How many do you want to buy?");
                int amount = scanner.nextInt();
                scanner.nextLine();
                customer.buyItem(productName, amount);
                break;
                case 3:
                    System.out.println("Which supermarket do you want to restock?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Halbert Eijn");
                    System.out.println("- Dumbo");
                    System.out.println("- Caldi");
                    superMarketChoice = scanner.nextLine().toLowerCase();
                    chosenSuperMarket = supermarkets.get(superMarketChoice);
                    System.out.println("Which product do you want to restock in "+ chosenSuperMarket.getSupermarketname() + "?");
                    productName = scanner.nextLine();
                    System.out.println("How many do you want to add?");
                    amount = scanner.nextInt();
                    scanner.nextLine();
                    chosenSuperMarket.restockItem(productName, amount);
                    break;
                case 4:
                    System.out.println("Thank you for shopping with us, goodbye!");
                    return;
                default:
                    System.out.println("Invalid input, try again.");
                    break;
            }
        }
    }
}
