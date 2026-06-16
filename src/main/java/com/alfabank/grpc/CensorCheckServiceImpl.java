package com.alfabank.grpc;

import io.grpc.stub.StreamObserver;
import com.alfabank.grpc.CensorCheckServiceGrpc.CensorCheckServiceImplBase;
import com.alfabank.grpc.CensorProto.*;

public class CensorCheckServiceImpl extends CensorCheckServiceImplBase {
    @Override
    public void censorCheck(CensorCheckRequest request, StreamObserver<CensorCheckResponse> responseObserver) {
        // Создаем фиксированный ответ
        CensorCheckResponse response = CensorCheckResponse.newBuilder()
                .setAccessDestination("internal")
                .setSystemId("Test_ALL_TRUE")
                .setMessageId("0SR82Us7hLqA")
                .setMessages(MessageList.newBuilder()
                        .addTexts(MessageText.newBuilder()
                                .setContent("")
                                .setRole("user")
                                .build())
                        .build())
                .setMaxCompletionTokens(400)
                .setRiskLevel("low")
                .setExplanation("неприемлемый контент не обнаружен")
                .setSessionId("0SR82Us7hLqA")
                .setVersion(1)
                .setModel("Qween3-235B-A22B")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}