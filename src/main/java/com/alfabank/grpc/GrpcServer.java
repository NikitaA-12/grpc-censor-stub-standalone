package com.alfabank.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.protobuf.services.ProtoReflectionService;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class GrpcServer {
    private Server server;

    public void start(int port) throws IOException {
        server = ServerBuilder.forPort(port)
                .addService(new CensorCheckServiceImpl()) // Теперь будет работать
                .addService(ProtoReflectionService.newInstance())
                .build()
                .start();

        System.out.println("gRPC сервер запущен на порту " + port);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.err.println("Завершение работы сервера...");
            try {
                if (server != null) {
                    server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
                }
            } catch (InterruptedException e) {
                e.printStackTrace(System.err);
            }
        }));
    }

    public void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        int port = 50051;
        if (args.length > 0) {
            port = Integer.parseInt(args[0]);
        }

        GrpcServer server = new GrpcServer();
        server.start(port);
        server.blockUntilShutdown();
    }
}