package org.example;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import org.example.stub.Banque;
import org.example.stub.banqueServiceGrpc;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class banqueclientgrpc2 {
    public static void main(String[] args) throws IOException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9292).usePlaintext().build();
        banqueServiceGrpc.banqueServiceStub asyncStub = banqueServiceGrpc.newStub(channel);
        Banque.ConvertRequest request = Banque.ConvertRequest.newBuilder()
                .setCurrencyfrom("Euro").setCurrencyto("dinar").setMontant(50000).build();
        asyncStub.convert(request, new StreamObserver<Banque.ConvertResponse>() {
            @Override public void onNext(Banque.ConvertResponse r) {
                System.out.println("---------------------------");
                System.out.println(r);
                System.out.println("---------------------------");
            }
            @Override public void onError(Throwable t) { System.out.println(t.getMessage()); }
            @Override public void onCompleted() { System.out.println("Fin........."); }
        });
        System.out.println("Encore à lire.......?");
        System.in.read();
    }
}
