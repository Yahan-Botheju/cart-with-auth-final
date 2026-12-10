#build
FROM gradle:8.14-jdk17 AS build

WORKDIR /app

#copy gradle files
COPY build.gradle settings.gradle ./
COPY gradle ./gradle

#resolve dependencies
RUN gradle dependencies --no-daemon

#copy source code
COPY src ./src

#build spring boot jar
RUN gradle bootJar -x test --no-daemon


#run time
FROM eclipse-temurin:17-jre

WORKDIR /app

#initiate non root user
RUN groupadd -r appuser && \
    useradd -r -g appuser appuser

#copy executable jar only
COPY --from=build --chown=appuser:appuser \
    /app/build/libs/app.jar ./app.jar

#switch to non root user
USER appuser

#app port
EXPOSE 5000

#start application
ENTRYPOINT ["java", "-jar", "app.jar"]



