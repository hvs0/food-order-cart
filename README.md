# Food Order Cart

A Swing desktop program for a small food ordering app. Choose dishes from the menu, set a quantity, and see the order with subtotal, tax and total. The cart logic uses `BigDecimal`, and tax is rounded to the cent.

## Project structure

```
food-order-cart/
├── pom.xml
├── README.md
└── src/main/java/com/hvs0/foodordercart/
    ├── Cart.java   # cart rules, subtotal, tax and total
    └── Main.java   # Swing window and fixed menu
```

## Requirements

- JDK 17 or newer (JDK 21 was used for testing)
- Maven 3.6 or newer (optional; the build also works with plain `javac`)

## Build

With Maven (produces `target/food-order-cart-1.0.0.jar`):

```sh
mvn clean package
```

Without Maven, compile the sources into an `out` folder:

```sh
mkdir -p out
javac -d out src/main/java/com/hvs0/foodordercart/*.java
```

## Run

With the jar built by Maven:

```sh
java -jar target/food-order-cart-1.0.0.jar
```

Or from the compiled `out` folder:

```sh
java -cp out com.hvs0.foodordercart.Main
```

Select a dish, pick a quantity, and press **Add to order**. The order summary shows the subtotal, 8% tax and total. The menu and tax rate are set in `Main.java` and `Cart.java` (`Cart` takes the tax rate as a constructor argument).

## Notes

- The main class is `com.hvs0.foodordercart.Main`. It is set in `pom.xml` so the jar starts on its own.
- Standard library only. There are no external dependencies.

## License

No license is granted. All rights are reserved by the author.
