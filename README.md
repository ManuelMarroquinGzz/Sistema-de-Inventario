# Custom HTTP REST API for Inventory Management

A native Java backend application that implements a custom HTTP server from scratch to manage product inventory via a RESTful API architecture.

## Technical Highlights
- **Native HTTP Handling**: Built strictly on top of `com.sun.net.httpserver` without relying on bulky external frameworks (like Spring Boot), demonstrating a deep understanding of core network sockets and HTTP protocols.
- **Layered Architecture**: Organized using the enterprise standard Service-Repository pattern, ensuring clean separation of concerns.
- **Data Serialization**: Features automated local JSON persistence handled directly by the IO stream pipeline.
- **REST Endpoints**: Exposes fully functional `GET` and `POST` methods communicating through structured JSON strings.

## How to Run
1. Navigate to the `src` folder.
2. Compile the classes: `javac *.java`
3. Launch the server: `java Main`
4. Access the API at `http://localhost:8080/api/productos`