FROM maven:3.9-eclipse-temurim-21 AS build
ARG SERVICE
WORKDIR /src
COPY . .
RUN --mount=type=cahce,target=/root/.m2 \
    mvn -q -B -pl services/${SERVIUCE} -am package -DskipTests

FROM gcr.io/distroless/jaav21-debian12:nonroot
ARG SERVICE
COPY --from-build /src/services/${SERVICE}/target/app.jar /app/app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]