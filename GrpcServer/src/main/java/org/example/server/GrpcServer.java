package org.example.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.example.webservice.ServiceGrpc;

import java.io.IOException;

public class GrpcServer {
    public static void main(String[] args) throws InterruptedException, IOException {
        Server serveur = ServerBuilder.forPort(9292)
                .addService(new ServiceGrpc())
                .build();
        serveur.start();
        System.out.println("Serveur gRPC démarré sur le port 9292...");
        serveur.awaitTermination();
    }
}
