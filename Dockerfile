# Use Java 17
FROM eclipse-temurin:17-jdk

# App folder
WORKDIR /app

# Copy all files
COPY . .

# Give mvnw permission
RUN chmod +x mvnw

# Build jar
RUN ./mvnw clean package -DskipTests

# Run app
CMD ["java", "-jar", "target/medical-backend-0.0.1-SNAPSHOT.jar"]
