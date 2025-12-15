# first-app (Roomate Helper)

This is a tiny Maven Java demo application that prints an engaging welcome screen and shows how to run the project.

Run locally (recommended with Maven):

1. Build the project:

```bash
mvn clean package
```

2. Run with Maven (no manual javac needed):

```bash
mvn exec:java -Dexec.mainClass="roomate.App"
```

Alternative: compile and run the class directly (from project root):

```bash
javac -d out src/main/java/roomate/App.java
java -cp out roomate.App
```

Notes:
- The class is in the `roomate` package, so you must run it by its full package name: `roomate.App`.
- If you build a jar, run it with `java -cp target/first-app-1.0-SNAPSHOT.jar roomate.App`.
