# Kafka Local Setup Guide

This guide explains how to set up **Apache Kafka** locally on Windows for development purposes and integrate it with the project.

---

## 1. Prerequisites

* **Java 17+** installed and added to `PATH`
* **Apache Kafka 4.x** (downloaded from [Kafka Downloads](https://kafka.apache.org/downloads))
* Basic understanding of Kafka concepts: **Broker, Topic, Producer, Consumer**

---

## 2. Directory Structure

```
C:\kafka
├── bin\windows        # Kafka scripts for Windows
├── config             # Kafka configuration files
├── kafka-logs         # Log storage (auto-created)
└── libs               # Kafka libraries
```

---

## 3. Configure Kafka (KRaft mode)

Edit `C:\kafka\config\server.properties`:

```properties
# Node and role settings
process.roles=broker,controller
node.id=1
controller.quorum.voters=1@localhost:9093

# Listener settings
listeners=PLAINTEXT://:9092,CONTROLLER://:9093
advertised.listeners=PLAINTEXT://localhost:9092,CONTROLLER://localhost:9093
inter.broker.listener.name=PLAINTEXT
controller.listener.names=CONTROLLER
listener.security.protocol.map=CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT

# Log storage
log.dirs=C:/kafka/kafka-logs
num.partitions=1

# Internal topics replication
offsets.topic.replication.factor=1
transaction.state.log.replication.factor=1
```

> ⚠️ For KRaft mode, ensure the `kafka-logs` folder is empty or freshly created.

---

## 4. Format the Storage Directory

Before starting Kafka, run:

```bat
C:\kafka\bin\windows\kafka-storage.bat format -t <UUID> -c C:\kafka\config\server.properties
```

Example:

```bat
C:\kafka\bin\windows\kafka-storage.bat format -t 12345 -c C:\kafka\config\server.properties
```

> This initializes the metadata directory.

---

## 5. Start Kafka Broker

```bat
C:\kafka\bin\windows\kafka-server-start.bat C:\kafka\config\server.properties
```

* Kafka will start with **PLAINTEXT listener on port 9092**.
* Logs are stored in `C:/kafka/kafka-logs`.

---

## 6. Create a Topic

```bat
C:\kafka\bin\windows\kafka-topics.bat --bootstrap-server localhost:9092 --create --topic test-topic --partitions 1 --replication-factor 1
```

Check existing topics:

```bat
C:\kafka\bin\windows\kafka-topics.bat --bootstrap-server localhost:9092 --list
```

---

## 7. Produce and Consume Messages

**Producer**:

```bat
C:\kafka\bin\windows\kafka-console-producer.bat --bootstrap-server localhost:9092 --topic test-topic
```

**Consumer**:

```bat
C:\kafka\bin\windows\kafka-console-consumer.bat --bootstrap-server localhost:9092 --topic test-topic --from-beginning
```

---

## 8. Integrate with Spring Boot

* Add dependencies in `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.kafka</groupId>
    <artifactId>spring-kafka</artifactId>
</dependency>
```

* Configure `application.properties`:

```properties
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer
spring.kafka.consumer.key-serializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-serializer=org.springframework.kafka.support.serializer.JsonDeserializer
spring.kafka.consumer.group-id=my-group
```

* Use `KafkaTemplate<String, Object>` for producing messages.
* Use `@KafkaListener(topics = "test-topic")` to consume messages.

---

## 9. Cleanup

* To remove all messages/topics:

```bat
C:\kafka\bin\windows\kafka-topics.bat --bootstrap-server localhost:9092 --delete --topic test-topic
```

* Stop Kafka broker with `Ctrl+C`.

---

✅ This setup ensures a **local Kafka environment** suitable for development and testing.

---

I can also make a **shorter version with screenshots and commands for Windows** if you want to include it in your project docs.

Do you want me to do that?
