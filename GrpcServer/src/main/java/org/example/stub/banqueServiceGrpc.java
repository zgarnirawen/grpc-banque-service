package org.example.stub;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.58.0)",
    comments = "Source: banque.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class banqueServiceGrpc {

  private banqueServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "banqueService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getConvertMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "convert",
      requestType = org.example.stub.Banque.ConvertRequest.class,
      responseType = org.example.stub.Banque.ConvertResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getConvertMethod() {
    io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse> getConvertMethod;
    if ((getConvertMethod = banqueServiceGrpc.getConvertMethod) == null) {
      synchronized (banqueServiceGrpc.class) {
        if ((getConvertMethod = banqueServiceGrpc.getConvertMethod) == null) {
          banqueServiceGrpc.getConvertMethod = getConvertMethod =
              io.grpc.MethodDescriptor.<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "convert"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertResponse.getDefaultInstance()))
              .setSchemaDescriptor(new banqueServiceMethodDescriptorSupplier("convert"))
              .build();
        }
      }
    }
    return getConvertMethod;
  }

  private static volatile io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getGetcurrencyStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getcurrencyStream",
      requestType = org.example.stub.Banque.ConvertRequest.class,
      responseType = org.example.stub.Banque.ConvertResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getGetcurrencyStreamMethod() {
    io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse> getGetcurrencyStreamMethod;
    if ((getGetcurrencyStreamMethod = banqueServiceGrpc.getGetcurrencyStreamMethod) == null) {
      synchronized (banqueServiceGrpc.class) {
        if ((getGetcurrencyStreamMethod = banqueServiceGrpc.getGetcurrencyStreamMethod) == null) {
          banqueServiceGrpc.getGetcurrencyStreamMethod = getGetcurrencyStreamMethod =
              io.grpc.MethodDescriptor.<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getcurrencyStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertResponse.getDefaultInstance()))
              .setSchemaDescriptor(new banqueServiceMethodDescriptorSupplier("getcurrencyStream"))
              .build();
        }
      }
    }
    return getGetcurrencyStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getPerformcurrencyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "performcurrency",
      requestType = org.example.stub.Banque.ConvertRequest.class,
      responseType = org.example.stub.Banque.ConvertResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getPerformcurrencyMethod() {
    io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse> getPerformcurrencyMethod;
    if ((getPerformcurrencyMethod = banqueServiceGrpc.getPerformcurrencyMethod) == null) {
      synchronized (banqueServiceGrpc.class) {
        if ((getPerformcurrencyMethod = banqueServiceGrpc.getPerformcurrencyMethod) == null) {
          banqueServiceGrpc.getPerformcurrencyMethod = getPerformcurrencyMethod =
              io.grpc.MethodDescriptor.<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "performcurrency"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertResponse.getDefaultInstance()))
              .setSchemaDescriptor(new banqueServiceMethodDescriptorSupplier("performcurrency"))
              .build();
        }
      }
    }
    return getPerformcurrencyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getFullcurrencyStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "fullcurrencyStream",
      requestType = org.example.stub.Banque.ConvertRequest.class,
      responseType = org.example.stub.Banque.ConvertResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest,
      org.example.stub.Banque.ConvertResponse> getFullcurrencyStreamMethod() {
    io.grpc.MethodDescriptor<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse> getFullcurrencyStreamMethod;
    if ((getFullcurrencyStreamMethod = banqueServiceGrpc.getFullcurrencyStreamMethod) == null) {
      synchronized (banqueServiceGrpc.class) {
        if ((getFullcurrencyStreamMethod = banqueServiceGrpc.getFullcurrencyStreamMethod) == null) {
          banqueServiceGrpc.getFullcurrencyStreamMethod = getFullcurrencyStreamMethod =
              io.grpc.MethodDescriptor.<org.example.stub.Banque.ConvertRequest, org.example.stub.Banque.ConvertResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "fullcurrencyStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  org.example.stub.Banque.ConvertResponse.getDefaultInstance()))
              .setSchemaDescriptor(new banqueServiceMethodDescriptorSupplier("fullcurrencyStream"))
              .build();
        }
      }
    }
    return getFullcurrencyStreamMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static banqueServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<banqueServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<banqueServiceStub>() {
        @java.lang.Override
        public banqueServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new banqueServiceStub(channel, callOptions);
        }
      };
    return banqueServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static banqueServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<banqueServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<banqueServiceBlockingStub>() {
        @java.lang.Override
        public banqueServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new banqueServiceBlockingStub(channel, callOptions);
        }
      };
    return banqueServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static banqueServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<banqueServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<banqueServiceFutureStub>() {
        @java.lang.Override
        public banqueServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new banqueServiceFutureStub(channel, callOptions);
        }
      };
    return banqueServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void convert(org.example.stub.Banque.ConvertRequest request,
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConvertMethod(), responseObserver);
    }

    /**
     */
    default void getcurrencyStream(org.example.stub.Banque.ConvertRequest request,
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetcurrencyStreamMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertRequest> performcurrency(
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getPerformcurrencyMethod(), responseObserver);
    }

    /**
     */
    default io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertRequest> fullcurrencyStream(
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getFullcurrencyStreamMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service banqueService.
   */
  public static abstract class banqueServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return banqueServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service banqueService.
   */
  public static final class banqueServiceStub
      extends io.grpc.stub.AbstractAsyncStub<banqueServiceStub> {
    private banqueServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected banqueServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new banqueServiceStub(channel, callOptions);
    }

    /**
     */
    public void convert(org.example.stub.Banque.ConvertRequest request,
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getConvertMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getcurrencyStream(org.example.stub.Banque.ConvertRequest request,
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getGetcurrencyStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertRequest> performcurrency(
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getPerformcurrencyMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertRequest> fullcurrencyStream(
        io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getFullcurrencyStreamMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service banqueService.
   */
  public static final class banqueServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<banqueServiceBlockingStub> {
    private banqueServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected banqueServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new banqueServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public org.example.stub.Banque.ConvertResponse convert(org.example.stub.Banque.ConvertRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getConvertMethod(), getCallOptions(), request);
    }

    /**
     */
    public java.util.Iterator<org.example.stub.Banque.ConvertResponse> getcurrencyStream(
        org.example.stub.Banque.ConvertRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getGetcurrencyStreamMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service banqueService.
   */
  public static final class banqueServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<banqueServiceFutureStub> {
    private banqueServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected banqueServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new banqueServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<org.example.stub.Banque.ConvertResponse> convert(
        org.example.stub.Banque.ConvertRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getConvertMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CONVERT = 0;
  private static final int METHODID_GETCURRENCY_STREAM = 1;
  private static final int METHODID_PERFORMCURRENCY = 2;
  private static final int METHODID_FULLCURRENCY_STREAM = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CONVERT:
          serviceImpl.convert((org.example.stub.Banque.ConvertRequest) request,
              (io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse>) responseObserver);
          break;
        case METHODID_GETCURRENCY_STREAM:
          serviceImpl.getcurrencyStream((org.example.stub.Banque.ConvertRequest) request,
              (io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PERFORMCURRENCY:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.performcurrency(
              (io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse>) responseObserver);
        case METHODID_FULLCURRENCY_STREAM:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.fullcurrencyStream(
              (io.grpc.stub.StreamObserver<org.example.stub.Banque.ConvertResponse>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getConvertMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              org.example.stub.Banque.ConvertRequest,
              org.example.stub.Banque.ConvertResponse>(
                service, METHODID_CONVERT)))
        .addMethod(
          getGetcurrencyStreamMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              org.example.stub.Banque.ConvertRequest,
              org.example.stub.Banque.ConvertResponse>(
                service, METHODID_GETCURRENCY_STREAM)))
        .addMethod(
          getPerformcurrencyMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              org.example.stub.Banque.ConvertRequest,
              org.example.stub.Banque.ConvertResponse>(
                service, METHODID_PERFORMCURRENCY)))
        .addMethod(
          getFullcurrencyStreamMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              org.example.stub.Banque.ConvertRequest,
              org.example.stub.Banque.ConvertResponse>(
                service, METHODID_FULLCURRENCY_STREAM)))
        .build();
  }

  private static abstract class banqueServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    banqueServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return org.example.stub.Banque.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("banqueService");
    }
  }

  private static final class banqueServiceFileDescriptorSupplier
      extends banqueServiceBaseDescriptorSupplier {
    banqueServiceFileDescriptorSupplier() {}
  }

  private static final class banqueServiceMethodDescriptorSupplier
      extends banqueServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    banqueServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (banqueServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new banqueServiceFileDescriptorSupplier())
              .addMethod(getConvertMethod())
              .addMethod(getGetcurrencyStreamMethod())
              .addMethod(getPerformcurrencyMethod())
              .addMethod(getFullcurrencyStreamMethod())
              .build();
        }
      }
    }
    return result;
  }
}
