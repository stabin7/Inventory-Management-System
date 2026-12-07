# Inventory-Management-System
# Inventory Management System

A console-based Java application for managing product inventory with capacity tracking, duplicate ID prevention, and item lookup. Built using core Java collections (`LinkedHashMap`) and object-oriented design principles.

---

## Features

- **Add Products:** Store items with a unique integer ID, product name, and quantity.
- **Capacity Enforcement:** Enforces a maximum inventory capacity of **500 units**, blocking additions that exceed available space.
- **Duplicate & Input Validation:**
  - Prevents duplicate product IDs.
  - Rejects blank product names and quantities less than or equal to zero.
  - Handles non-numeric inputs gracefully using `InputMismatchException` during product addition and retrieval.
- **Retrieve Products:** Look up any stored product by its ID and display its details.
- **Check Available Space:** View remaining unit capacity in real time or see when the inventory is full.
- **Interactive CLI Menu:** Continuous menu-driven loop for performing operations until exit.

---

## Project Structure

```text
InventoryManagementSystem/
├── .classpath
├── .project
├── .settings/
│   ├── org.eclipse.core.resources.prefs
│   └── org.eclipse.jdt.core.prefs
├── bin/
│   └── com/
│       └── version1/
│           ├── AddItem.class
│           ├── Inventory.class
│           ├── RetrieveItem.class
│           └── Test.class
└── src/
    └── com/
        └── version1/
            ├── AddItem.java
            ├── Inventory.java
            ├── RetrieveItem.java
            └── Test.java
```

---

## Class Overview (`com.version1`)

| Class | Responsibility |
| :--- | :--- |
| **`AddItem`** | Immutable product model storing `id`, `prname` (name), and `pQuant` (quantity). Overrides `toString()` for formatted console display. |
| **`Inventory`** | Core business logic. Manages products in a `LinkedHashMap<Integer, AddItem>`, enforces the `500`-unit `CAPACITY` limit, tracks `totalQuantity`, and exposes `addProduct()`, `findProduct()`, and `getAvailableSpace()`. |
| **`RetrieveItem`** | Handles product lookup via `retrieveProduct(int id)` using an injected `Inventory` instance, printing either the product details or a not-found message. |
| **`Test`** | Application entry point (`main` method). Runs the interactive `Scanner`-based CLI menu and delegates user actions to `Inventory` and `RetrieveItem`. |

---

## Prerequisites

- **Java Development Kit (JDK):** Configured for **Java 25** (compatible with **Java 11+** due to `String.isBlank()`).
- **IDE (Optional):** Eclipse IDE (pre-configured with `.project` and `.classpath`), IntelliJ IDEA, or VS Code.

---

## Getting Started

### Option 1: Run from the Command Line

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/](https://github.com/)<your-username>/<your-repo-name>.git
   cd <your-repo-name>/InventoryManagementSystem
   ```

2. **Compile the source files:**
   ```bash
   javac -d bin src/com/version1/*.java
   ```

3. **Run the application:**
   ```bash
   java -cp bin com.version1.Test
   ```

### Option 2: Run in Eclipse IDE

1. Open Eclipse and select **File > Import > General > Existing Projects into Workspace**.
2. Browse to the `InventoryManagementSystem` folder and click **Finish**.
3. Open `src/com/version1/Test.java`.
4. Right-click inside the editor and select **Run As > Java Application**.

---

## Usage Example

```text
************************
1. Add to the inventory
2. Retrieve product
3. Check available space
4. Exit
Enter your choice: 1
Enter product ID: 101
Enter product name: Wireless Mouse
Enter quantity: 50
Product added successfully.

************************
1. Add to the inventory
2. Retrieve product
3. Check available space
4. Exit
Enter your choice: 2
Enter product ID: 101
ID: 101, Name: Wireless Mouse, Quantity: 50

************************
1. Add to the inventory
2. Retrieve product
3. Check available space
4. Exit
Enter your choice: 3
Available space: 450 units

************************
1. Add to the inventory
2. Retrieve product
3. Check available space
4. Exit
Enter your choice: 4
Exiting inventory system.
```

---

## Future Enhancements

- Add options to **update quantities**, **remove products**, and **list all items** in inventory.
- Wrap the main menu `choice` input in a `try-catch` block to prevent crashes on non-numeric menu selections.
- Persist inventory data using file storage (CSV/JSON) or a relational database (JDBC).
- Add unit tests with JUnit.
