# Inventory-Management-System
Inventory Management SystemA lightweight, console-based Inventory Management System built in Java. This project demonstrates core object-oriented programming (OOP) principles by separating inventory state management from item addition, retrieval, and testing operations.Table of ContentsProject OverviewFeaturesProject StructureClass DescriptionsPrerequisitesGetting StartedRunning in Eclipse IDERunning via Command LineUsageFuture EnhancementsLicenseProject OverviewThe Inventory Management System (com.version1) is designed to manage stock items efficiently through modular Java classes. It provides a clean separation of concerns between storing inventory data, adding new items, retrieving existing items, and executing test workflows.FeaturesAdd Items: Insert new items or update stock quantities in the inventory.Retrieve Items: Fetch or remove items from the inventory safely.Centralized Inventory Logic: Encapsulated inventory state and operations within a dedicated Inventory class.Dedicated Test Driver: Includes a Test class to run and verify inventory operations.Eclipse Ready: Pre-configured with .project, .classpath, and .settings for seamless import into Eclipse IDE.Project StructureInventoryManagementSystem/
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
├── src/
│   └── com/
│       └── version1/
│           ├── AddItem.java
│           ├── Inventory.java
│           ├── RetrieveItem.java
│           └── Test.java
├── .classpath
└── .project
Class DescriptionsAll source files reside in the com.version1 package under src/com/version1/:ClassFileDescriptionInventoryInventory.javaCore class responsible for maintaining the inventory data structure and providing methods to manage stock levels.AddItemAddItem.javaHandles the logic/task for adding items into the Inventory.RetrieveItemRetrieveItem.javaHandles the logic/task for retrieving or removing items from the Inventory.TestTest.javaThe main entry point (main method) used to initialize the system, execute operations, and test the inventory workflow.PrerequisitesJava Development Kit (JDK): JDK 8 or higher installed on your machine.IDE (Optional): Eclipse IDE for Java Developers (recommended, as Eclipse configuration files are included).Getting StartedRunning in Eclipse IDEExtract InventoryManagementSystem.zip to your preferred workspace directory.Open Eclipse IDE.Go to File > Import...Select General > Existing Projects into Workspace and click Next.Browse to the extracted InventoryManagementSystem folder and click Finish.In the Package Explorer, navigate to src/com/version1/Test.java.Right-click Test.java and select Run As > Java Application.Running via Command LineExtract the zip file and navigate to the project root directory:cd InventoryManagementSystem
Compile the source files into the bin directory:javac -d bin src/com/version1/*.java
Run the Test class:java -cp bin com.version1.Test
UsageOnce Test.java is executed, the program will run the configured inventory operations (adding items, retrieving items, and displaying inventory status) in the console.Note: If your Test.java uses interactive console prompts (e.g., via Scanner), follow the on-screen menu to add or retrieve items. If it runs automated test cases or multithreaded tasks, observe the console output for execution results.Future EnhancementsAdd persistent storage using a database (MySQL/PostgreSQL) or file I/O (CSV/JSON).Implement input validation and custom exception handling (e.g., OutOfStockException).Add unit tests using JUnit.Build a graphical user interface (JavaFX/Swing) or REST API (Spring Boot).LicenseThis project is open-source and available for educational and personal use.
