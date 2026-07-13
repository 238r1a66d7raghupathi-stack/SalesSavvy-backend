# SalesSavvy Backend

SalesSavvy Backend is a Spring Boot REST API developed to support user management and authentication features.

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* JWT Authentication
* Maven

## Features

* User registration
* User authentication
* JWT-based authentication
* MySQL database integration
* RESTful API architecture
* Secure configuration using environment variables

## API Endpoint

### Register User

**Method:** POST

**Endpoint:**
`/api/users/register`

Local development URL:
`http://localhost:9090/api/users/register`

## Configuration

The application uses environment variables for sensitive information:

* `DB_USERNAME`
* `DB_PASSWORD`
* `JWT_SECRET`

Sensitive credentials are not stored in the repository.

## Running the Project

1. Clone the repository.
2. Configure the required environment variables.
3. Create the required MySQL database.
4. Run the Spring Boot application.
5. The application runs locally on port `9090`.

## Author

Balla Raghupathi
