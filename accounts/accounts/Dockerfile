# Use an official OpenJDK runtime as a parent image
FROM openjdk:17-jdk-slim

MAINTAINER Rohit Ethape

COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

ENTRYPOINT["java","-jar","/accounts-0.0.1-SNAPSHOT.jar"]



