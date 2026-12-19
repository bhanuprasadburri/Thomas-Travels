# Thomas Travels

Thomas Travels is a Java console application that stores and analyzes information about drivers used by a travel service. The project demonstrates basic object-oriented programming, `ArrayList` processing, and console input in Java.

## Features

- Create and store drivers with an ID, name, category, and total distance traveled.
- Check whether a driver belongs to the **Car** category.
- Search for a driver by ID.
- Count drivers in a category.
- Retrieve all drivers in a category.
- Find the driver who has traveled the greatest distance.

## Technologies

- Java 8 (Java SE 1.8)
- Eclipse Java project
- Standard Java libraries

## Project Structure

```text
Thomas Travels/
|-- src/
|   `-- com/
|       `-- Package/
|           |-- Driver.java
|           |-- Travel.java
|           `-- TestDriver.java
|-- bin/
|   `-- com/
|       `-- Package/
|           |-- Driver.class
|           |-- Travel.class
|           `-- TestDriver.class
|-- Thomas Travels.pdf
|-- .classpath
`-- .project
```

## Classes

### `Driver`

Represents a travel driver.

| Field | Type | Description |
|---|---|---|
| `driverId` | `int` | Unique driver identifier |
| `category` | `String` | Driver category, such as Auto, Car, or Lorry |
| `driverName` | `String` | Driver name |
| `totalDistance` | `double` | Total distance traveled in kilometers |

The class includes getters and setters for all fields.

### `Travel`

Provides operations for a list of `Driver` objects:

- `isCarDriver(Driver driver)` - checks whether the driver's category is `Car`.
- `retrivebyDriverId(ArrayList<Driver> driver, int driverId)` - finds a driver by ID and returns a formatted description.
- `RetriveCountOfDriver(ArrayList<Driver> driver, String category)` - counts drivers in the requested category.
- `retriveDriver(ArrayList<Driver> driver, String category)` - returns drivers belonging to the requested category.
- `RetriveMaximumDistanceTravelledDriver(ArrayList<Driver> driver)` - returns the driver with the greatest `totalDistance`.

Category comparisons are case-insensitive.

### `TestDriver`

Contains the `main` method and sample data for five drivers. It demonstrates every operation in `Travel` and accepts:

1. A driver ID.
2. A driver category.

## How to Run

### Eclipse

1. Open Eclipse.
2. Import the project using **File > Import > General > Existing Projects into Workspace**.
3. Select this project directory.
4. Open `src/com/Package/TestDriver.java`.
5. Run the file as a Java application.

### Command Line

Compile from the project directory:

```powershell
javac -d bin src\com\Package\Driver.java src\com\Package\Travel.java src\com\Package\TestDriver.java
```

Run the application:

```powershell
java -cp bin com.Package.TestDriver
```

The application will first ask for a driver ID and then a category.

## Example Input

```text
Enter Driver Id :
102
Enter category of Driver :
Car
```

Expected data includes:

| ID | Name | Category | Distance |
|---|---|---|---|
| 100 | Bhanu | Car | 599.0 km |
| 101 | Jafeer | Lorry | 699.99 km |
| 102 | SaiNadh | Car | 899.0 km |
| 103 | Santosh | Auto | 999.99 km |
| 104 | Pavan | Lorry | 799.0 km |

For the example input, driver 102 is returned and the Car category has two drivers. The maximum-distance driver is Santosh, with `999.99 km`.
