# Inventory Management System

A Full-Stack application for managing product inventory, built with **Spring Boot**, **Angular** and **PostgreSQL**.

## Quick Start

### 1. Database Setup
* Create a database named: `interwaytaskdb`
* Update backend/src/main/resources/application.properties with your PostgreSQL username and password.
Note on Security: In this repository, application.properties contains plain-text credentials for ease of evaluation.
In a production environment, I would use environment variables (like ${DB_USERNAME} and ${DB_PASSWORD}) to keep sensitive data out.

### 2. Run the Backend (Spring Boot)
1. Navigate to the `InventoryOfProducts` folder.
2. Run the `InventoryOfProductsApplication` from your IDE.
3. The API will be available at: `http://localhost:8080`

### 3. Run the Frontend (Angular)
1. Navigate to the `InventoryOfProductsFrontend` folder.
2. Install dependencies: `npm install`
3. Start the app: `npm start` or `ng serve`
4. Open your browser at: `http://localhost:4200`

## Key Features
* **Full CRUD**: Implemented standardized RESTful endpoints for the complete lifecycle of product data.
* **Soft Delete**: Instead of a hard delete, the system utilizes a logical delete pattern to preserve data integrity while ensuring "deleted" records are excluded from active results.
* **Intelligent Update**: Using @PatchMapping combined with a ProductDTO to allow partial updates, preventing accidental overwrites of fields not included in the request.
* **Multi-Strategy Search**:
  - Direct Filtering: Precise lookups using filterByName.
  - Dynamic Search: A flexible /search endpoint that handles optional parameters for both name and category simultaneously.
* **Pagination**: Using Spring Data Pageable to ensure the frontend only loads what is necessary, drastically improving performance for large datasets.


### 4. Postman Testing Guide
1. Create a Product

Method: POST

URL: http://localhost:8080/api/products

Body (JSON):

JSON
{
  "name": "Mechanical Keyboard",
  "price": 120.00,
  "quantityInStock": 50,
  "category": "Electronics",
  "description": "RGB Backlit"
}

2. Get Paginated Products
   
Method: GET

URL: http://localhost:8080/api/products?page=0&size=5

Note: Observe the content array and metadata fields like totalElements.

4. Search Products (Dynamic)
   
Method: GET

URL: http://localhost:8080/api/products/search?category=Electronics&name=Keyboard

Note: You can omit either parameter to test the optional logic.

7. Partial Update (Patch)
   
Method: PATCH

URL: http://localhost:8080/api/products/1

Body (JSON):

JSON
{
  "price": 99.99
}

9. Delete (Soft Delete)
    
Method: DELETE

URL: http://localhost:8080/api/products/1

Verification: Run the Get Paginated Products request again; ID 1 should no longer appear in the list (but it is still in the database with tagged with 'deleted')

## 🛠️ Tech Stack
* **Backend**: Java 17, Spring Boot, Spring Data JPA, Hibernate, PostgreSQL.
* **Frontend**: Angular, TypeScript, CSS Grid.
