# Hot Dog Shop — console ordering app

Group coursework for 5COSC018C Object Oriented Programming (WIUT, 2026/27, Semester 1).

## 1. Chosen product type

**Hot dog.** The customer picks one of three hot dogs, customises it with toppings,
adds it to an order and pays by cash or card.

## 2. Main features

- **Hot dog menu**: Classic (beef sausage, white bun), Chicken (grilled chicken sausage,
  white bun) and Vegan (soy sausage, gluten-free bun). Prices are worked out from the hot dog
  base price plus the sausage price.
- **Toppings**: cheddar cheese, vegetables (the customer picks the vegetable), pickled jalapeño
  and sauce (ketchup, mustard or BBQ). Toppings can be stacked, and each one adds to the
  description and the price.
- **Topping rules**:
  - each category has a limit per hot dog: cheese 2, vegetable 3, sauce 2;
  - the vegan hot dog does not accept cheese.
- **Notifications**: after every choice the app prints the current hot dog and its price.
- **Order management**: add several hot dogs (quantity 1–10 each), view the order with
  subtotals and total, change a quantity, remove an item, or cancel the whole order.
- **Checkout**: pay by cash (change is calculated, not enough cash is rejected) or by card
  (16-digit number and 4-digit PIN; the receipt only shows the last 4 digits).
- **Order status**: after payment the order moves PENDING → ACCEPTED → PREPARING → READY,
  then a new order starts.
- **Input that does not crash**: letters, empty lines, out-of-range numbers and negative
  amounts are rejected with a message and the question is asked again.

## 3. Design patterns

### Creational — Factory Method (`HotDogFactory`)

`HotDogFactory` implements the `HotDogManufacturer` interface. Its `createHotDog(String choice)`
method takes `"classic"`, `"chicken"` or `"vegan"` and returns a ready hot dog as a
`HotDogMenuDisplay`.

**Why:** every hot dog needs a matching sausage, bun and price, and those constructors take
many arguments. The factory keeps all of that in one place, so `ConsoleUI` only says
*which* hot dog it wants and never builds sausages or buns itself. Adding a new hot dog
means changing only the factory.

### Structural — Decorator (`ToppingDecorator`)

`ToppingDecorator` is an abstract class that implements `HotDogMenuDisplay` and wraps
another `HotDogMenuDisplay`. `CheeseTopping`, `VegetableTopping`, `JalapenoTopping` and
`SauceTopping` extend it. Each one adds its own name to `getDescription()` and its own cost
to `getPrice()`.

**Why:** toppings can be combined freely (for example cheese + jalapeño + two sauces).
Making a subclass for every combination is impossible, so each topping wraps the hot dog
at run time instead. The rest of the program treats a decorated hot dog exactly like a
plain one, because both implement the same interface.

### Behavioural — Strategy (`PaymentMethod`)

`PaymentMethod` is an interface with one method, `pay(double amount)`. `CashPayment` and
`CardPayment` implement it in different ways. `Order` holds a `PaymentMethod` set with
`setPaymentMethod(...)` and calls it in `checkOut()` without knowing which one it is.

**Why:** the payment rules for cash (enough money, give change) and card (valid number and
PIN) are completely different, but the order should be paid the same way. The customer
picks the strategy at checkout, and a new payment type can be added without touching `Order`.

## 4. OOP principles (short summary)

- **Encapsulation**: private fields with validation in constructors and setters
  (for example `HotDog` rejects a negative price; `Order` returns its item list as read-only).
- **Inheritance**: `ClassicHotDog`, `ChickenHotDog`, `VeggieHotDog` extend `HotDog`;
  `MeatSausage`, `VeganSausage` extend `Sausage`; all toppings extend `ToppingDecorator`.
- **Abstraction**: abstract classes `HotDog`, `Sausage`, `ToppingDecorator` and the interfaces
  `HotDogMenuDisplay`, `HotDogManufacturer`, `PaymentMethod`, `OrderProcess`.
- **Polymorphism**: `getPrice()` / `getDescription()` work the same on plain and decorated
  hot dogs; `acceptsTopping(...)` is overridden per hot dog; `pay(...)` is overridden per
  payment method.

GitHub repository: https://github.com/Sultonmuro/cookingMarketPlace

## 5. Git log usernames and student IDs

| Git username | Student name | Student ID |
|---|---|------------|
| `Javohir Eshonov` | Javohir Eshonov | `00021468` |
| `Sultonmuro`, `Azizbek Sultonmurodov` | Azizbek Sultonmurodov | `00023983`  |
| `mmuussoo` | Adhambek Sharipov | `00019543` |
| `Sponge005` | Shohrux Isroilov | `00024762` |

Git log screenshots are in this `resources` package (`git_log_XXXXX_1.png`, ...).

## 6. How to run

- Requirements: JDK 17 or newer (Maven project, see `pom.xml`).
- In IntelliJ IDEA: open the project and run `uzb.aziz.Main`.
- From the terminal (project root):
  ```
  mvn compile
  java -cp target/classes uzb.aziz.Main
  ```

## 7. Notes and assumptions

- The app works through numbered menus: type the number of an option and press Enter.
  `0` goes back or exits; yes/no questions accept `y`/`yes` or `n`/`no`.
- All prices are in US dollars (USD) and shown with two decimals.
- There is one customer per run ("Guest"); nothing is saved after the program closes.
- Card payment is simulated: any 16-digit number with a 4-digit PIN is accepted, and no real
  bank is contacted.
- Order status changes (accepted → preparing → ready) happen straight after payment;
  there is no real kitchen timer.
- An empty order cannot be checked out, edited or cancelled; the app asks you to add a hot dog first.
