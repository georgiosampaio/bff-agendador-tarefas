FROM maven:3.10.2-amazoncorretto-21-debian-trixie AS build

WORKDIR /app

COPY . .

RUN mvn clean install -DskipTests
FROM azul-zulu:21-jdk-debian13

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8083

CMD ["java", "-jar", "/app/bff-agendador-tarefas.jar"]


