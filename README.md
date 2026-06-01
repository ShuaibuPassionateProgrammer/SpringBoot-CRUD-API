# Awesome SpringBoot CRUD API

A simple Spring Boot REST API application for managing food items and orders.

## Features

- **Food Item Management**: Create, read, update, and delete food items
- **Order Management**: Manage customer orders
- **RESTful API**: Standard HTTP endpoints for all operations
- **Spring Data JPA**: Database operations with Repository pattern
- **Docker Support**: Multi-stage Docker build for easy deployment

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

- Java 17 or higher
- Maven 3.6.0 or higher
- MySQL database

## Getting Started

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd SpringBoot-CRUD-API
   ```

2. **Configure database properties**
   Set the following environment variables, or edit `src/main/resources/application.properties`:
   ```bash
   export DB_HOST=localhost
   export DB_PORT=3306
   export DB_NAME=springboot_crud
   export DB_USERNAME=root
   export DB_PASSWORD=your_password
   ```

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
- `GET /api/foods` - Get all food items
- `GET /api/foods/{id}` - Get a specific food item
- `POST /api/foods` - Create a new food item
- `PUT /api/foods/{id}` - Update a food item
- `DELETE /api/foods/{id}` - Delete a food item

### Orders
- `GET /api/order?order=item_name` - Place an order

### Hello
- `GET /` - Welcome endpoint

### Health
- `GET /api/test` - API test endpoint
- `GET /api/seed` - Seed/test endpoint

## Environment Variables

| Variable       | Default       | Description                    |
|----------------|---------------|--------------------------------|
| `PORT`         | `8080`        | Server port (Render sets this) |
| `DB_HOST`      | `localhost`   | Database host                  |
| `DB_PORT`      | `3306`        | Database port                  |
| `DB_NAME`      | `springboot_crud` | Database name              |
| `DB_USERNAME`  | `root`        | Database username              |
| `DB_PASSWORD`  | `toor`        | Database password              |
| `JPA_SHOW_SQL` | `true`        | Show SQL queries in logs       |

## Docker

```bash
# Build the Docker image
docker build -t springboot-crud-api .

# Run the container
docker run -p 8080:8080 \
  -e DB_HOST=your_db_host \
  -e DB_USERNAME=your_user \
  -e DB_PASSWORD=your_password \
  springboot-crud-api
```

## Deploy to Render

### Option 1: Docker (Recommended)

1. Push the repo to GitHub
2. In Render Dashboard, create a **New Web Service**
3. Connect your GitHub repository
4. Set **Runtime** to **Docker**
5. Add the following environment variables:
   - `DB_HOST` - your MySQL host
   - `DB_PORT` - `3306`
   - `DB_NAME` - your database name
   - `DB_USERNAME` - your database username
   - `DB_PASSWORD` - your database password

Render will use the `Dockerfile` to build and deploy.

### Option 2: Native Spring Boot (Render Blueprint)

1. Push the repo to GitHub
2. In Render Dashboard, create a **New Web Service**
3. Connect your GitHub repository
4. Set **Runtime** to **Java**
5. Set **Build Command** to `./mvnw clean package -DskipTests`
6. Set **Start Command** to `java -jar target/firstApp-0.0.1-SNAPSHOT.jar`
7. Add environment variables as listed above

## Technologies

- Spring Boot 3.5.5
- Spring Data JPA
- MySQL
- Maven
- Docker

## License

This project is licensed under the MIT License.
