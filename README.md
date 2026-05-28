# Awesome SpringBoot CRUD API

A simple Spring Boot REST API application for managing food items and orders.

## Features

- **Food Item Management**: Create, read, update, and delete food items
- **Order Management**: Manage customer orders
- **RESTful API**: Standard HTTP endpoints for all operations
- **Spring Data JPA**: Database operations with Repository pattern

## Project Structure

```
src/main/java/com/codewith/firstApp/
├── FirstAppApplication.java          # Main application class
├── controllers/
│   ├── FoodItemController.java       # Food item REST endpoints
│   ├── OrderController.java          # Order REST endpoints
│   └── HelloController.java          # Hello/welcome endpoint
├── entity/
│   └── FoodItems.java                # Food item entity model
└── repository/
    └── FoodItemRepository.java       # Database access for food items
```

## Prerequisites

- Java 8 or higher
- Maven 3.6.0 or higher
- Database (configured in application.properties)

## Getting Started

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd SpringBoot-CRUD-API
   ```

2. **Configure database properties**
   Edit `src/main/resources/application.properties` with your database configuration.
   (See `application.properties.example` for reference)

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Food Items
- `GET /api/fooditems` - Get all food items
- `GET /api/fooditems/{id}` - Get a specific food item
- `POST /api/fooditems` - Create a new food item
- `PUT /api/fooditems/{id}` - Update a food item
- `DELETE /api/fooditems/{id}` - Delete a food item

### Orders
- `GET /api/orders` - Get all orders
- `POST /api/orders` - Create a new order

### Hello
- `GET /hello` - Welcome endpoint

## Technologies

- Spring Boot
- Spring Data JPA
- Maven

## License

This project is licensed under the MIT License.
