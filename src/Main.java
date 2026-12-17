import java.math.BigDecimal;
import java.util.Map;
import java.util.Scanner;

/**
 * Console demo of {@link Cart} with a fixed menu.
 */
public class Main {

    private static final Map<String, BigDecimal> MENU = Map.of(
            "Margherita pizza", new BigDecimal("9.50"),
            "Veggie burger", new BigDecimal("7.25"),
            "Caesar salad", new BigDecimal("6.00"),
            "Iced tea", new BigDecimal("2.50"));

    public static void main(String[] args) {
        Cart cart = new Cart(new BigDecimal("0.08"));
        Scanner in = new Scanner(System.in);
        System.out.println("Food order - choose a dish by number, 0 to check out");
        while (true) {
            int index = 1;
            for (Map.Entry<String, BigDecimal> e : MENU.entrySet()) {
                System.out.printf("%d) %-18s %s%n", index++, e.getKey(), e.getValue());
            }
            System.out.print("Dish (0 = checkout): ");
            String line = in.nextLine().trim();
            if (line.equals("0")) {
                break;
            }
            try {
                int choice = Integer.parseInt(line);
                String dish = (String) MENU.keySet().toArray()[choice - 1];
                System.out.print("Quantity: ");
                cart.add(dish, MENU.get(dish), Integer.parseInt(in.nextLine().trim()));
            } catch (RuntimeException e) {
                System.out.println("Please enter a valid menu number and quantity.");
            }
        }
        System.out.println("\nOrder summary:");
        cart.lines().forEach((dish, qty) -> System.out.println("  " + qty + " x " + dish));
        System.out.println("Subtotal: " + cart.subtotal());
        System.out.println("Tax (8%): " + cart.tax());
        System.out.println("Total:    " + cart.total());
    }
}
