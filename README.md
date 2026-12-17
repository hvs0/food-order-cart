# Food Order Cart

The ordering logic behind a small food app, with a Swing desktop front end. Pick dishes
from a fixed menu, then check out to see the subtotal, tax and total.

- Prices use `BigDecimal`; tax is rounded half-up to the cent.
- Standard library only.

## Requirements

- JDK 17 or newer

## Build and run

```sh
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

## Files

- `src/Cart.java`: cart rules and totals.
- `src/Main.java`: the Swing window and menu.

## License

No license is granted. All rights are reserved by the author.
