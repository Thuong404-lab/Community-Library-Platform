# Giai đoạn 1: Build file JAR bằng Maven Wrapper
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Copy Maven Wrapper và pom.xml để tải cache dependencies trước
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw
RUN ./mvnw dependency:go-offline -B

# Copy mã nguồn và đóng gói
COPY src ./src
RUN ./mvnw clean package -DskipTests

# Giai đoạn 2: Runtime image nhẹ bằng JRE 21
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
