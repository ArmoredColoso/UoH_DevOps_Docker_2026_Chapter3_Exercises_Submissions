# Starting from eclipse-temurin:21-jdk base image
FROM eclipse-temurin:21-jdk

# Defining the working directory
WORKDIR /usr/src/app

# Exposing the port
EXPOSE 8080

# Copy the app file inside the container
COPY App.java .

# Compile the app
RUN javac App.java

# Start the app
CMD ["java", "App"]