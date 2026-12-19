# builder - openjdk base image for the first stage
FROM eclipse-temurin:27-jre AS builder
WORKDIR workspace
ARG JAR_FILE=build/libs/*.jar
COPY ${JAR_FILE} catalog-service.jar
ENTRYPOINT ["java", "-jar", "catalog-service.jar"]

# AOT CACHE for 25 above
RUN java -Djarmode=tools -jar catalog-service.jar extract --layers --destination extracted

# openjdk base image for the second stage
FROM eclipse-temurin:27-jre
RUN useradd spring
USER spring
WORKDIR workspace
COPY --from=builder workspace/extracted/dependencies/ ./
COPY --from=builder workspace/extracted/spring-boot-loader/ ./
COPY --from=builder workspace/extracted/snapshot-dependencies/ ./
COPY --from=builder workspace/extracted/snapshot-application/ ./
ENTRYPOINT ["java", "-jar", "catalog-service.jar"]