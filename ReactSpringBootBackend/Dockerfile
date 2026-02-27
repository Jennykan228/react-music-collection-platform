# Use an official OpenJDK runtime as a parent image
FROM maven:3.9-eclipse-temurin-17 AS build

# Set the working directory to /app
WORKDIR /app

# Copy the fat jar into the container at /app
COPY /target/app.jar /app

# Make port 8081 available to the world outside this container
EXPOSE 8081

# Run jar file when the container launches
CMD ["java", "-jar", "app.jar"]