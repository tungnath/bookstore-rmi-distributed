# bookstore-rmi-distributed

### A Distributed Bookstore Application using Java RMI

## Setup Instructions:

### Clone the repo

```bash
git clone
```

### Build and Run the Services

1. Navigate to the project root:
2. Compile the code:

```bash
mvn clean compile
```

3. Start the Servers hosting different Services on different terminals:

```bash
java -cp target/classes com.ninjabooks.book.BookServer
```

```bash
java -cp target/classes com.ninjabooks.user.UserServer
```

### Run the Client

1. Navigate to the project root:
2. Run the client code in a separate terminal (after starting the servers):

```bash
java -cp target/classes com.ninjabooks.BookStoreClient
```