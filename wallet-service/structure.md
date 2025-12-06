ewallet-service/
│
├─ src/main/java/org/ecom/
│   ├─ config/
│   │   ├─ KafkaConfig.java
│   │   └─ AppConfig.java
│   │
│   ├─ controller/
│   │   └─ WalletController.java
│   │
│   ├─ dto/
│   │   ├─ ReserveRequest.java
│   │   ├─ ReserveResponse.java
│   │   └─ PaymentEvent.java
│   │
│   ├─ model/
│   │   ├─ Wallet.java
│   │   └─ ReserveEvent.java
│   │
│   ├─ repository/
│   │   └─ WalletRepository.java
│   │
│   ├─ service/
│   │   ├─ WalletService.java
│   │   └─ WalletTransactionService.java (optional for separating logic)
│   │
│   └─ utils/
│       └─ Attributes.java
│
├─ src/main/resources/
│   ├─ application.properties
│   └─ kafka/
│       ├─ producer-config.yaml (optional)
│       └─ consumer-config.yaml (optional)
│
└─ build.gradle / pom.xml
