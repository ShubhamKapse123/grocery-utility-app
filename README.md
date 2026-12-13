# Grocery Utility App

A Java utility application for creating, sorting, filtering, converting, and calculating information about grocery products.

## Why This App Was Created

This project was created as a practical learning exercise for Java fundamentals and Maven-based project development. It turns common grocery-store operations into small, reusable methods so learners can practice and understand:

- Object-oriented programming with the `Product` model
- Java arrays and primitive arrays
- Sorting with `Arrays.sort()` and `Comparator`
- Filtering data with Java Streams
- Converting between objects and CSV-style strings
- Validating input and throwing clear `IllegalArgumentException` errors
- Working with JUnit tests and Maven

The application is intentionally small and console-based, making it easier to focus on Java logic without a database or graphical interface.

## Features

- Create grocery products with a name, category, unit price, and quantity
- Sort products by name
- Sort products by a custom comparator, such as price or quantity
- Sort product names and prices
- Filter products by category, name, price range, or minimum quantity
- Convert products to CSV-style strings and back into `Product` objects
- Create independent copies of price and quantity arrays
- Generate product information
- Calculate total inventory quantity
- Calculate total inventory value using `price * quantity`
- Validate empty, null, invalid, negative, infinite, and malformed values

## Technologies

- Java 17
- Apache Maven
- JUnit 4.13.2
- Java Collections and Streams

## Project Structure

```text
grocery-utility-app/
├── pom.xml
└── src/
    ├── main/
    │   └── java/com/company/grocery/
    │       ├── GroceryApplication.java
    │       ├── GroceryUtils.java
    │       └── Product.java
    └── test/
        └── java/
            └── GroceryUtilsTest.java
```

## Main Classes

### `Product`

The `Product` class represents one grocery item.

```java
new Product("Apple", "Fruits", 5.00, 20);
```

It stores:

- `name`
- `category`
- `price`
- `quantity`

It also provides getters, setters, `toString()`, `equals()`, and `hashCode()`.

### `GroceryUtils`

The `GroceryUtils` class contains reusable static methods for sorting, filtering, conversion, validation, and totals.

Examples:

```java
GroceryUtils.sort(products);
GroceryUtils.sort(products, Comparator.comparingDouble(Product::getPrice));
GroceryUtils.sort(products,
        Comparator.comparingInt(Product::getQuantity).reversed());

Product[] fruits = GroceryUtils.filterByCategory(products, "Fruits");
Product[] affordable = GroceryUtils.filterByPrice(products, 2.50, 5.00);
Product[] apples = GroceryUtils.filterByName(products, "Apple");
Product[] stocked = GroceryUtils.filterByQuantity(products, 10);

double inventoryValue = GroceryUtils.getTotalPrice(products);
int inventoryQuantity = GroceryUtils.getTotalQuantity(products);
```

### `GroceryApplication`

`GroceryApplication` contains a console `main` method demonstrating product sorting. It creates an array of grocery products, sorts it by name, prints the result, sorts it by price, and prints the updated array.

## CSV Format

Products can be converted to and from comma-separated strings:

```text
Name,Category,Price,Quantity
```

Example:

```text
Apple,Fruits,5.0,20
```

```java
String[] rows = GroceryUtils.productsToStringArray(products);
Product[] restored = GroceryUtils.stringsToProducts(rows);
```

Product names must not contain commas because commas are used as field separators.

## Getting Started

### Prerequisites

Install:

- Java JDK 17 or newer
- Apache Maven 3.6 or newer

Verify the tools:

```bash
java -version
mvn -version
```

### Clone the Project

```bash
git clone https://github.com/ShubhamKapse123/grocery-utility-app.git
cd grocery-utility-app
```

### Run the Tests

```bash
mvn test
```

### Run the Application

This project does not use an executable Maven plugin, so compile it and run the main class with Java:

```bash
mvn compile
java -cp target/classes com.company.grocery.GroceryApplication
```

Example output:

```text
[Product{name='Apple', category='Fruits', price=5.0, quantity=20}, ...]
[Product{name='Banana', category='Fruits', price=2.5, quantity=15}, ...]
```

The exact output depends on the product data and sorting order in `GroceryApplication`.

## Input and Validation Rules

The utility methods include validation for many common error cases:

- Null or empty product arrays are rejected where required
- Null product elements are rejected
- Null and blank names or categories are rejected
- Negative prices and quantities are rejected
- Invalid, `NaN`, or infinite prices are rejected
- Invalid price ranges are rejected
- Malformed CSV records are rejected
- CSV records must contain exactly four fields
- Product names cannot contain commas in string conversions
- A null comparator is rejected

Methods that process an entire array generally do not modify the original array when filtering or copying; sorting methods do update the supplied array in place.

## Testing

`GroceryUtilsTest` contains JUnit tests covering sorting, filtering, conversion, validation, totals, and array copying.

Run the complete test suite with:

```bash
mvn test
```

## Possible Future Enhancements

The current project can be extended into a larger application with:

- A menu-based or graphical user interface
- Persistent storage using a file or database
- Add, update, and delete product operations
- Product discount and tax calculations
- Grocery category reporting
- Currency formatting
- REST API or web interface
- A modern testing framework such as JUnit 5

## License

No license has been specified for this repository.
