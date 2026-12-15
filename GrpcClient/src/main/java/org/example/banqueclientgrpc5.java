package org.example;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import org.example.stub.Banque;
import org.example.stub.banqueServiceGrpc;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class banqueclientgrpc5 {
    public static void main(String[] args) throws IOException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9292).usePlaintext().build();
        banqueServiceGrpc.banqueServiceStub asyncStub = banqueServiceGrpc.newStub(channel);

        // Observer that listens to the server's response(s)
        StreamObserver<Banque.ConvertRequest> sender = asyncStub.fullcurrencyStream(new StreamObserver<Banque.ConvertResponse>() {
            @Override public void onNext(Banque.ConvertResponse r) {
                System.out.println("----------------------------");
                System.out.println(r);
                System.out.println("----------------------------");
            }
            @Override public void onError(Throwable t) { System.out.println(t.getMessage()); }
            @Override public void onCompleted() { System.out.println("Fin-----"); }
        });

        // Send one request per second, 10 times, then close the stream
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            int counter = 0;
            @Override public void run() {
                Banque.ConvertRequest request = Banque.ConvertRequest.newBuilder()
                        .setMontant(Math.random()).build();
                sender.onNext(request);
                System.out.println("==========> Counter=" + counter);
                counter++;
                if (counter == 10) {
                    sender.onCompleted();
                    timer.cancel();
                }
            }
        }, 1000, 1000);
        System.out.println("Encore à lire.......?");
        System.in.read();
    }
}
