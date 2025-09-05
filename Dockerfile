FROM openjdk:11-jdk-slim

WORKDIR /app

# Copy source code
COPY src/ /app/src/

# Create output directory and compile Java files
RUN mkdir -p /app/out/production/storemvc && \
    find /app/src -name "*.java" -exec javac -d /app/out/production/storemvc {} +

# Set classpath and run the application
ENV CLASSPATH=/app/out/production/storemvc
EXPOSE 8080

# Create logs directory
RUN mkdir -p /app/logs

CMD ["java", "-cp", "/app/out/production/storemvc", "com.example.store.view.Main"]