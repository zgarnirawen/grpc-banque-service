package org.example;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import org.example.stub.Banque;
import org.example.stub.banqueServiceGrpc;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class banqueclientgrpc {
    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9292).usePlaintext().build();
        banqueServiceGrpc.banqueServiceBlockingStub blockingStub = banqueServiceGrpc.newBlockingStub(channel);
        Banque.ConvertRequest request = Banque.ConvertRequest.newBuilder()
                .setCurrencyfrom("Euro").setCurrencyto("dinar").setMontant(50000).build();
        Banque.ConvertResponse response = blockingStub.convert(request);
        System.out.println(response);   // result: 170000.0
        channel.shutdown();
    }
}
