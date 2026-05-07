FROM ghcr.io/graalvm/native-image-community:25 AS build
WORKDIR /app

RUN microdnf install -y findutils

COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .
COPY src src

RUN ./gradlew nativeCompile --no-daemon

FROM debian:bookworm-slim
WORKDIR /app

COPY --from=build /app/build/native/nativeCompile/rinha-backend-java-ann ./app-binary

RUN chmod +x ./app-binary

ENTRYPOINT ["./app-binary"]