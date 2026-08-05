import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderService orderService = new OrderService();
        boolean running = true;

        System.out.println("ByteBites – festivalens foodtruck");

        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> showDishes(orderService);
                case "2" -> createOrder(scanner, orderService);
                case "0" -> running = false;
                default -> System.out.println("Ugyldigt valg. Vælg 0, 1 eller 2.");
            }
        }

        System.out.println("Programmet er afsluttet.");
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("1. Vis retter");
        System.out.println("2. Opret bestilling");
        System.out.println("0. Afslut");
        System.out.print("Vælg: ");
    }

    private static void showDishes(OrderService orderService) {
        System.out.println("Retter:");

        for (int i = 0; i < orderService.getDishes().size(); i++) {
            System.out.printf("%d. %s%n", i + 1, orderService.getDishes().get(i));
        }
    }

    private static void createOrder(Scanner scanner, OrderService orderService) {
        if (!orderService.canAcceptMoreOrders()) {
            System.out.println("Der kan højst gemmes ti bestillinger.");
            return;
        }

        showDishes(orderService);
        System.out.print("Vælg ret (1-3): ");
        Integer dishChoice = parseInteger(scanner.nextLine().trim());
        if (dishChoice == null) {
            System.out.println("Ugyldig ret. Vælg 1, 2 eller 3.");
            return;
        }

        System.out.print("Angiv antal: ");
        Integer quantity = parseInteger(scanner.nextLine().trim());
        if (quantity == null) {
            System.out.println("Ugyldigt antal. Indtast et positivt heltal.");
            return;
        }

        try {
            Order order = orderService.createOrder(dishChoice, quantity);
            System.out.printf(
                    "Bestilling oprettet: id=%s, ret=%s, antal=%d, status=%s%n",
                    order.getId(),
                    order.getDishName(),
                    order.getQuantity(),
                    order.getStatus()
            );
        } catch (IllegalArgumentException | IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static Integer parseInteger(String input) {
        try {
            return Integer.valueOf(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }
}
