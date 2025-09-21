# Microservices sample (Eureka + Products + Orders)
This archive contains three Spring Boot projects:
1. eureka-server (port 8761)
2. products-service (port 8081)
3. orders-service (port 8082)

Each microservice is a simple Spring Boot app using H2 in-memory DB.
Products and Orders services register with Eureka and expose endpoints:
 - Products: GET/POST /products
 - Orders: GET/POST /orders

Each service has an endpoint demonstrating calling the other service:
 - Products -> /products/orders-from-orders-service
 - Orders -> /orders/products-from-products-service

OAuth2 Google login is configured as an OAuth2 client for both services.
Replace CLIENT_ID and CLIENT_SECRET in application.yml with credentials you obtain from Google Cloud Console.
Dockerfiles are included for containerization.

To run locally:
1. Start eureka-server (run the application or `mvn spring-boot:run`) on port 8761
2. Start products-service and orders-service
3. Use Postman or browser to interact. H2 console available at /h2-console

Notes:
- For simplicity inter-service calls use fixed URLs (http://products-service:8081/... and http://orders-service:8082/...) which work in Docker Compose or when you map hostnames.
- You can modify controllers to use Eureka discovery and load-balanced RestTemplate / Feign as next step.
