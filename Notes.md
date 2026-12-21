# Notes

**Project Initialization:** Use this website to initialize the Spring Boot Project https://start.spring.io/ (typically with Java 21)

**Running Main Function Via Terminal:**

- For a quick run do this command in the project root: `./mvnw spring-boot:run`
- Running a route example (or use Postman/an IDE): `curl http://localhost:8080/{route}` 

## Additional quick bullets

- Primative values typically can't be null so we will use Object data types like Integer>int or Boolean>boolean

## Definitions

**cURL:** CLI tool/library that lets you send a request to a server. Using the URL we input + any metadata, the server sends back a plain text/raw response.
- `curl -i`: (Includes) Shows the status line + headers (e.g. `HTTP/1.1 200`, `Content-Type`)
- `curl -v`: (Verbose) Prints legit everything, use when more details are needed.
    
**HTTP**: 

**GET**:

**POST**:

**DELETE**:

**PUT**:

**Controller:** A naming convention used in Spring Boot to define a class that groups related API endpoints. Each method in this class is an endpoint. So the LarperController contains api routes related to the Larper class.