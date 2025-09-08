# Use a base image with a Java runtime. This is a lightweight image
# that contains the JRE, which is enough to run your application.
# The '20-jre-slim' tag corresponds to OpenJDK 20.
FROM openjdk:20-jdk-slim

# Set the working directory inside the container. All subsequent
# instructions will be run from this directory.
WORKDIR /app

# Copy the application's packaged JAR file from your local machine
# into the container's working directory.
# The `target/` directory is where Maven puts the built JAR.
# The name of your JAR file might be different, so check the `target/` directory.
# This assumes your project is a JAR and not a WAR file.
COPY target/weather-app-1.0-SNAPSHOT.jar app.jar

# Define the command to run when the container starts.
# This command executes the Java application.
ENTRYPOINT ["java", "-jar", "app.jar"]

# The `docker run` command will require you to set the environment variable
# for the OpenWeatherMap API key. This is a good practice for secrets.
# For example: docker run -e OPENWEATHER_API_KEY=your_key_here my-weather-app