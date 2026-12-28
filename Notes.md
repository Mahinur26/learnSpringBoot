# Notes

**Project Initialization:** Use this website to initialize the Spring Boot Project https://start.spring.io/ (typically with Java 21)

**Running Main Function Via Terminal:**

- For a quick run do this command in the project root: `./mvnw spring-boot:run`
- Running a route example (or use Postman/an IDE): `curl http://localhost:8080/{route}` 

**Loggining into DB**:
1. `docker exec -it {containerName} bash`
2. root@5a7fd4f86cd2:/# `psql -U {userName}`
3. `\c {dbName}` 
- Can see you class table with the command `\d {class}`

## Additional quick bullets

- Primative values typically can't be null so we will use Object data types like Integer>int or Boolean>boolean

- Docker speeds up deployments by using pre-built images

- `pom.xml` is used to add dependencies, make sure to sync the Maven changes with `./mvnw clean compile` after editing this file

- `docker exec -it postgres-learning-spring bash`: Use this command to execute your database then write `\l` to list the postgresql dbs and then `\c {name}` to connect to that specific db if you want to run sql commands.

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

**Docker**:
- Container: Lightweight, standalone, and <ins>executable</ins> package of software. Our actual software running in the real world.
- Image: Snapshot of a container that contains everthing needed to <ins>run</ins> the app. Since images are snapshots we can consider them immutable, and this allows for multiple versions in which we rebuild the image through a CI/CD pipeline each deployment and replace the old container.
- Dockerfile: Script defining how to build the image.
- Docker Compose: Tool for defining and running multi-container apps.
- Registry: A repository for storing and distributing Docker images.
- `docker compose up -d`: Creates and starts all the services defined in the Compose file
- `docker compose stop`: Stops processes so they don't take up my port and system resources 
- `docker compose ps`: 
- `docker compose logs`: Shows logs

**JPA + Spring JPA:** Jakarta Persistence API (previously known as Java Persistence API), allows for Object-Relational Mapping (ORM) so as to bridge the objects in Java's OOP code to a relational database. Basically we can use database tables and manipulate records as regular Java objects.