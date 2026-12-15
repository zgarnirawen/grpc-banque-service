package org.example.webservice;

import io.grpc.stub.StreamObserver;
import org.example.stub.Banque;
import org.example.stub.banqueServiceGrpc;

import java.util.Timer;
import java.util.TimerTask;

public class ServiceGrpc extends banqueServiceGrpc.banqueServiceImplBase {

    // 1. Unary
    @Override
    public void convert(Banque.ConvertRequest request,
                        StreamObserver<Banque.ConvertResponse> responseObserver) {
        Banque.ConvertResponse result = Banque.ConvertResponse.newBuilder()
                .setCurrencyfrom(request.getCurrencyfrom())
                .setCurrencyto(request.getCurrencyto())
                .setMontant(request.getMontant())
                .setResult(request.getMontant() * 3.4)
                .build();
        responseObserver.onNext(result);
        responseObserver.onCompleted();
    }

    // 2. Server streaming: one response per second, 10 times
    @Override
    public void getcurrencyStream(Banque.ConvertRequest request,
                                  StreamObserver<Banque.ConvertResponse> responseObserver) {
        String from = request.getCurrencyfrom();
        String to = request.getCurrencyto();
        double montant = request.getMontant();
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            int i = 0;
            @Override
            public void run() {
                responseObserver.onNext(Banque.ConvertResponse.newBuilder()
                        .setCurrencyfrom(from)
                        .setCurrencyto(to)
                        .setMontant(montant)
                        .setResult(montant * Math.random() * 100)
                        .build());
                i++;
                if (i == 10) {
                    responseObserver.onCompleted();
                    timer.cancel();
                }
            }
        }, 1000, 1000);
    }

    // 3. Client streaming: accumulate amounts, reply once at the end
    @Override
    public StreamObserver<Banque.ConvertRequest> performcurrency(
            StreamObserver<Banque.ConvertResponse> responseObserver) {
        return new StreamObserver<>() {
            double sum = 0;
            @Override public void onNext(Banque.ConvertRequest r) { sum += r.getMontant(); }
            @Override public void onError(Throwable t) { }
            @Override public void onCompleted() {
                responseObserver.onNext(Banque.ConvertResponse.newBuilder().setResult(sum).build());
                responseObserver.onCompleted();
            }
        };
    }

    // 4. Bidirectional streaming: one response per received message
    @Override
    public StreamObserver<Banque.ConvertRequest> fullcurrencyStream(
            StreamObserver<Banque.ConvertResponse> responseObserver) {
        return new StreamObserver<>() {
            @Override public void onNext(Banque.ConvertRequest r) {
                responseObserver.onNext(Banque.ConvertResponse.newBuilder()
                        .setResult(r.getMontant() * Math.random())
                        .build());
            }
            @Override public void onError(Throwable t) { }
            @Override public void onCompleted() { responseObserver.onCompleted(); }
        };
    }
}
