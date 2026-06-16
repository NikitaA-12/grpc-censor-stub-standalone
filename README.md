# Установка и запуск

## Сборка проекта (если требуется) 

```bash
./build.sh
```

## Запуск сервера

```bash
./run-server.sh
```

Сервер запустится на порту 50051. Для изменения порта:

```bash
./run-server.sh 60051 
```

## Проверка работы 

### С помощью Java-клиента 

Создайте файл `GrpcClientTest.java` со следующим содержимым:

```java
import com.alfabank.grpc.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class GrpcClientTest {
    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
            .usePlaintext()
            .build();

        CensorCheckServiceGrpc.CensorCheckServiceBlockingStub stub = 
            CensorCheckServiceGrpc.newBlockingStub(channel);

        CensorCheckResponse response = stub.censorCheck(CensorCheckRequest.newBuilder().build());
        
        System.out.println("Response from server:");
        System.out.println(response);

        channel.shutdown();
    }
}
```

Компиляция и запуск клиента: 

```bash
javac -cp "target/grpc-censor-stub-standalone.jar" GrpcClientTest.java
java -cp ".;target/grpc-censor-stub-standalone.jar" GrpcClientTest
```

## Ответ сервера

Сервер всегда возвращает следующий ответ:

```json
{
  "accessDestination": "internal",
  "systemId": "Test_ALL_TRUE",
  "messageId": "0SR82Us7hLqA",
  "messages": {
    "texts": [
      {
        "content": "",
        "role": "user"
      }
    ]
  },
  "maxCompletionTokens": 400,
  "riskLevel": "low",
  "explanation": "неприемлемый контент не обнаружен",
  "sessionId": "0SR82Us7hLqA",
  "version": 1,
  "model": "Qween3-235B-A22B"
}
```

