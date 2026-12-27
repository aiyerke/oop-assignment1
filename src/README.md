# Cinema Ticket Management System

## 1. Project Description

This project is a simple Cinema Ticket Management System written in Java. It was created for Assignment 1 of the Object-Oriented Programming course at Astana IT University.

The main idea of this project is to create movie tickets, store them in a cinema, and manage their booking status.

This project helped me practice working with classes, objects, constructors, encapsulation, arrays, methods, and exception handling.

## 2. Project Structure

The project consists of four Java classes:

- `MovieTicket.java` — represents one movie ticket.
- `Cinema.java` — stores and manages movie tickets.
- `Main.java` — demonstrates how the program works.
- `MovieTicketTest.java` — contains 18 test cases.

## 3. MovieTicket Class

The `MovieTicket` class represents one movie ticket. Each ticket has its own information and booking status.

### Fields

| Field | Description |
|---|---|
| `nextId` | Generates IDs for new tickets. |
| `id` | Stores the unique ticket ID. |
| `movieTitle` | Stores the name of the movie. |
| `price` | Stores the ticket price. |
| `seatNumber` | Stores the seat number. |
| `booked` | Shows whether the ticket is booked. |

The `nextId` field is static because it is shared by all tickets. The `id` field is final because it should not change after ticket creation.

### Constructors

The `MovieTicket` class has two constructors.

The first constructor receives the movie title, price, and seat number. It initializes the ticket information.

The second constructor uses `this()` to call the first constructor and provide a default value.

This is an example of constructor overloading and constructor chaining.

### Getters and Setters

Getters are used to get information from an object, while setters are used to change its data.

The fields are private, so they cannot be changed directly from another class. This is an example of encapsulation.

Setters also check the input values before updating the data.

### Methods

| Method | Description |
|---|---|
| `book()` | Books a movie ticket. |
| `cancelBooking()` | Cancels the ticket booking. |
| `applyDiscount()` | Applies a discount to the ticket price. |
| `isAvailable()` | Checks whether the ticket is available. |
| `toString()` | Returns ticket information in a readable format. |

The `toString()` method is overridden to make the output easier to read.

## 4. Cinema Class

The `Cinema` class manages multiple movie tickets. It uses an array of `MovieTicket` objects to store them.

### Fields

| Field | Description |
|---|---|
| `tickets` | An array that stores movie ticket objects. |
| `count` | Stores the current number of tickets. |

The constructor receives the capacity of the cinema and creates an array of that size.

### Methods

| Method | Description |
|---|---|
| `addTicket()` | Adds a new ticket to the array. |
| `findTicketById()` | Searches for a ticket using its ID. |
| `removeTicketById()` | Removes a ticket using its ID. |
| `averagePrice()` | Calculates the average ticket price. |
| `countAvailableTickets()` | Counts the available tickets. |
| `printAllTickets()` | Prints information about all tickets. |
| `getCount()` | Returns the current number of tickets. |

When a ticket is removed, the remaining elements are moved to fill the empty position.

The `count` variable helps the program keep track of the number of tickets stored in the array.

## 5. Main Class

The `Main` class is used to demonstrate how the program works.

It creates movie ticket objects and a cinema object. It also calls different methods to demonstrate ticket management, booking, searching, and other operations.

## 6. OOP Concepts Used

### Classes and Objects

`MovieTicket` and `Cinema` are classes that represent different parts of the system.

Objects are created from these classes using the `new` keyword.

### Encapsulation

The fields are private, and getters and setters are used to access or update them. This helps protect the data from incorrect changes.

### Constructor Overloading

The `MovieTicket` class has multiple constructors with different parameters.

### Constructor Chaining

The `this()` keyword is used to call another constructor from the same class.

### Method Overriding

The `toString()` method is overridden to display ticket information in a readable way.

### Static Keyword

The static field `nextId` is used to generate IDs for all ticket objects.

### Final Keyword

The final field `id` cannot be changed after the ticket is created.

### Exception Handling

The program uses `IllegalArgumentException` to handle invalid input values.

This helps prevent objects from storing incorrect data.

### Arrays

The `Cinema` class uses an array to store multiple `MovieTicket` objects.

## 7. Testing

The `MovieTicketTest` class contains 18 test cases.

The tests check different parts of the program, including:

- Creating movie tickets.
- Constructor behavior.
- Getting and changing ticket information.
- Invalid input values.
- Booking and cancelling tickets.
- Checking ticket availability.
- Applying discounts.
- Adding tickets to the cinema.
- Searching for tickets.
- Removing tickets.
- Calculating statistics.
- Working with different array conditions.

### Test Results

| Result | Number |
|---|---:|
| Passed | 18 |
| Failed | 0 |
| Total | 18 |

**All 18 tests passed successfully.**

Testing helped me check whether the methods work correctly in different situations.

## 8. UML Class Diagram

The UML class diagram shows the structure of the project, including its classes, fields, methods, and relationships.

The `Cinema` class stores multiple `MovieTicket` objects, which shows the relationship between these two classes.

## 9. How to Run the Project

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure that Java is installed.
4. Open `Main.java`.
5. Run the `main()` method.

To check the test cases, run `MovieTicketTest.java`.

## 10. Technologies Used

- Java
- IntelliJ IDEA
- GitHub
- UML

## 11. Conclusion

During this assignment, I practiced the basic concepts of Object-Oriented Programming.

I learned how to create classes and objects, protect data using encapsulation, use constructors and methods, and work with arrays and exceptions.

I also practiced writing and running tests to check that the program works correctly.