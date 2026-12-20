# Thomas Travels

Thomas Travels is a Java console application that demonstrates basic object-oriented programming with an `ArrayList` of drivers. It creates a sample fleet, checks drivers by category and ID, and calculates category totals and maximum distance traveled.

## Features

- Store drivers with an ID, name, category, and total distance.
- Check whether a named driver belongs to the `Car` category.
- Find a driver from the list by ID.
- Count drivers in a selected category.
- List drivers in a selected category.
- Find the driver with the greatest total distance.

## Requirements

- Java SE 8 or later
- Eclipse is optional; the project can also be run from a terminal

The Eclipse project is configured for `JavaSE-1.8`, uses `src` as the source folder, and writes compiled classes to `bin`.

## Project Structure

```text
Thomas Travels/
├── src/
│   └── com/
│       └── Package/
│           ├── Driver.java
│           ├── Travel.java
│           └── TestDriver.java
├── bin/
│   └── com/
│       └── Package/
│           ├── Driver.class
│           ├── Travel.class
│           └── TestDriver.class
├── Thomas Travels.pdf
├── .classpath
└── .project
```

## Data Model

### `Driver`

Located in `src/com/Package/Driver.java`.

| Field | Type | Description |
|---|---|---|
| `driverId` | `int` | Unique identifier for the driver |
| `category` | `String` | Vehicle category, such as `Car`, `Lorry`, or `Auto` |
| `driverName` | `String` | Driver name |
| `totalDistance` | `double` | Total distance traveled in kilometers |

The default `Driver()` constructor prompts for a driver name. The parameterized constructor initializes a driver record without prompting.

### `Travel`

Located in `src/com/Package/Travel.java`, this class operates on an `ArrayList<Driver>`:

| Method | Return type | Description |
|---|---|---|
| `isCarDriver(ArrayList<Driver>, Driver)` | `boolean` | Matches the supplied driver name and checks whether it belongs to the `Car` category |
| `retrivebyDriverId(ArrayList<Driver>, int)` | `String` | Finds a driver ID and returns a formatted driver description |
| `RetriveCountOfDriver(ArrayList<Driver>, String)` | `int` | Counts drivers in a category |
| `retriveDriver(ArrayList<Driver>, String)` | `ArrayList<Driver>` | Returns the drivers in a category |
| `RetriveMaximumDistanceTravelledDriver(ArrayList<Driver>)` | `Driver` | Returns the driver with the greatest recorded distance |

Category comparisons in `Travel` are case-insensitive.

### `TestDriver`

Located in `src/com/Package/TestDriver.java`, this is the console entry point. It initializes five drivers:

| ID | Name | Category | Distance |
|---:|---|---|---:|
| 100 | Bhanu | Car | 599.0 km |
| 101 | Jafeer | Lorry | 699.99 km |
| 102 | SaiNadh | Car | 899.0 km |
| 103 | Santosh | Auto | 999.99 km |
| 104 | Pavan | Lorry | 799.0 km |

## Run the Application

### Eclipse

1. Open Eclipse and import the project with **File > Import > General > Existing Projects into Workspace**.
2. Select this project directory.
3. Open `src/com/Package/TestDriver.java`.
4. Run it as a Java application.

### PowerShell or Command Prompt

From the project root, compile the sources:

```powershell
javac -d bin src\com\Package\Driver.java src\com\Package\Travel.java src\com\Package\TestDriver.java
```

Run the console application:

```powershell
java -cp bin com.Package.TestDriver
```

## Interactive Input

The application prompts for:

1. A driver name to check for `Car` category membership.
2. A driver ID.
3. A driver category.

Example:

```text
Enter Driver name to check that he is car driver or not :
SaiNadh
Enter Driver Id :
102
Enter category of Driver :
Car
```

For this example:

- `SaiNadh` is a `Car` driver.
- Driver ID `102` belongs to `SaiNadh`.
- The `Car` category contains 2 drivers.
- The maximum-distance driver is `Santosh`, at `999.99 KM`.
