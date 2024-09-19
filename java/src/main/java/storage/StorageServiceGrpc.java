package storage;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: storage/storage.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class StorageServiceGrpc {

  private StorageServiceGrpc() {}

  public static final String SERVICE_NAME = "storage.assisted_consultation.StorageService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<storage.StorageClass.PutObjectRequest,
      storage.StorageClass.PutObjectResponse> getPutObjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutObject",
      requestType = storage.StorageClass.PutObjectRequest.class,
      responseType = storage.StorageClass.PutObjectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<storage.StorageClass.PutObjectRequest,
      storage.StorageClass.PutObjectResponse> getPutObjectMethod() {
    io.grpc.MethodDescriptor<storage.StorageClass.PutObjectRequest, storage.StorageClass.PutObjectResponse> getPutObjectMethod;
    if ((getPutObjectMethod = StorageServiceGrpc.getPutObjectMethod) == null) {
      synchronized (StorageServiceGrpc.class) {
        if ((getPutObjectMethod = StorageServiceGrpc.getPutObjectMethod) == null) {
          StorageServiceGrpc.getPutObjectMethod = getPutObjectMethod =
              io.grpc.MethodDescriptor.<storage.StorageClass.PutObjectRequest, storage.StorageClass.PutObjectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutObject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.PutObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.PutObjectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new StorageServiceMethodDescriptorSupplier("PutObject"))
              .build();
        }
      }
    }
    return getPutObjectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<storage.StorageClass.GetObjectRequest,
      storage.StorageClass.GetObjectResponse> getGetObjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetObject",
      requestType = storage.StorageClass.GetObjectRequest.class,
      responseType = storage.StorageClass.GetObjectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<storage.StorageClass.GetObjectRequest,
      storage.StorageClass.GetObjectResponse> getGetObjectMethod() {
    io.grpc.MethodDescriptor<storage.StorageClass.GetObjectRequest, storage.StorageClass.GetObjectResponse> getGetObjectMethod;
    if ((getGetObjectMethod = StorageServiceGrpc.getGetObjectMethod) == null) {
      synchronized (StorageServiceGrpc.class) {
        if ((getGetObjectMethod = StorageServiceGrpc.getGetObjectMethod) == null) {
          StorageServiceGrpc.getGetObjectMethod = getGetObjectMethod =
              io.grpc.MethodDescriptor.<storage.StorageClass.GetObjectRequest, storage.StorageClass.GetObjectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetObject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.GetObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.GetObjectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new StorageServiceMethodDescriptorSupplier("GetObject"))
              .build();
        }
      }
    }
    return getGetObjectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<storage.StorageClass.SignObjectRequest,
      storage.StorageClass.SignObjectResponse> getSignObjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SignObject",
      requestType = storage.StorageClass.SignObjectRequest.class,
      responseType = storage.StorageClass.SignObjectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<storage.StorageClass.SignObjectRequest,
      storage.StorageClass.SignObjectResponse> getSignObjectMethod() {
    io.grpc.MethodDescriptor<storage.StorageClass.SignObjectRequest, storage.StorageClass.SignObjectResponse> getSignObjectMethod;
    if ((getSignObjectMethod = StorageServiceGrpc.getSignObjectMethod) == null) {
      synchronized (StorageServiceGrpc.class) {
        if ((getSignObjectMethod = StorageServiceGrpc.getSignObjectMethod) == null) {
          StorageServiceGrpc.getSignObjectMethod = getSignObjectMethod =
              io.grpc.MethodDescriptor.<storage.StorageClass.SignObjectRequest, storage.StorageClass.SignObjectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SignObject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.SignObjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.SignObjectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new StorageServiceMethodDescriptorSupplier("SignObject"))
              .build();
        }
      }
    }
    return getSignObjectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<storage.StorageClass.ListObjectsRequest,
      storage.StorageClass.ListObjectsResponse> getListObjectsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListObjects",
      requestType = storage.StorageClass.ListObjectsRequest.class,
      responseType = storage.StorageClass.ListObjectsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<storage.StorageClass.ListObjectsRequest,
      storage.StorageClass.ListObjectsResponse> getListObjectsMethod() {
    io.grpc.MethodDescriptor<storage.StorageClass.ListObjectsRequest, storage.StorageClass.ListObjectsResponse> getListObjectsMethod;
    if ((getListObjectsMethod = StorageServiceGrpc.getListObjectsMethod) == null) {
      synchronized (StorageServiceGrpc.class) {
        if ((getListObjectsMethod = StorageServiceGrpc.getListObjectsMethod) == null) {
          StorageServiceGrpc.getListObjectsMethod = getListObjectsMethod =
              io.grpc.MethodDescriptor.<storage.StorageClass.ListObjectsRequest, storage.StorageClass.ListObjectsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListObjects"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.ListObjectsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.ListObjectsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new StorageServiceMethodDescriptorSupplier("ListObjects"))
              .build();
        }
      }
    }
    return getListObjectsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<storage.StorageClass.SendSmsRequest,
      com.google.protobuf.Empty> getSendSmsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendSms",
      requestType = storage.StorageClass.SendSmsRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<storage.StorageClass.SendSmsRequest,
      com.google.protobuf.Empty> getSendSmsMethod() {
    io.grpc.MethodDescriptor<storage.StorageClass.SendSmsRequest, com.google.protobuf.Empty> getSendSmsMethod;
    if ((getSendSmsMethod = StorageServiceGrpc.getSendSmsMethod) == null) {
      synchronized (StorageServiceGrpc.class) {
        if ((getSendSmsMethod = StorageServiceGrpc.getSendSmsMethod) == null) {
          StorageServiceGrpc.getSendSmsMethod = getSendSmsMethod =
              io.grpc.MethodDescriptor.<storage.StorageClass.SendSmsRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendSms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  storage.StorageClass.SendSmsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new StorageServiceMethodDescriptorSupplier("SendSms"))
              .build();
        }
      }
    }
    return getSendSmsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static StorageServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StorageServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StorageServiceStub>() {
        @java.lang.Override
        public StorageServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StorageServiceStub(channel, callOptions);
        }
      };
    return StorageServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static StorageServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StorageServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StorageServiceBlockingStub>() {
        @java.lang.Override
        public StorageServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StorageServiceBlockingStub(channel, callOptions);
        }
      };
    return StorageServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static StorageServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StorageServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StorageServiceFutureStub>() {
        @java.lang.Override
        public StorageServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StorageServiceFutureStub(channel, callOptions);
        }
      };
    return StorageServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class StorageServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void putObject(storage.StorageClass.PutObjectRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.PutObjectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutObjectMethod(), responseObserver);
    }

    /**
     */
    public void getObject(storage.StorageClass.GetObjectRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.GetObjectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetObjectMethod(), responseObserver);
    }

    /**
     */
    public void signObject(storage.StorageClass.SignObjectRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.SignObjectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSignObjectMethod(), responseObserver);
    }

    /**
     */
    public void listObjects(storage.StorageClass.ListObjectsRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.ListObjectsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListObjectsMethod(), responseObserver);
    }

    /**
     */
    public void sendSms(storage.StorageClass.SendSmsRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendSmsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPutObjectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                storage.StorageClass.PutObjectRequest,
                storage.StorageClass.PutObjectResponse>(
                  this, METHODID_PUT_OBJECT)))
          .addMethod(
            getGetObjectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                storage.StorageClass.GetObjectRequest,
                storage.StorageClass.GetObjectResponse>(
                  this, METHODID_GET_OBJECT)))
          .addMethod(
            getSignObjectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                storage.StorageClass.SignObjectRequest,
                storage.StorageClass.SignObjectResponse>(
                  this, METHODID_SIGN_OBJECT)))
          .addMethod(
            getListObjectsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                storage.StorageClass.ListObjectsRequest,
                storage.StorageClass.ListObjectsResponse>(
                  this, METHODID_LIST_OBJECTS)))
          .addMethod(
            getSendSmsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                storage.StorageClass.SendSmsRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SEND_SMS)))
          .build();
    }
  }

  /**
   */
  public static final class StorageServiceStub extends io.grpc.stub.AbstractAsyncStub<StorageServiceStub> {
    private StorageServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StorageServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StorageServiceStub(channel, callOptions);
    }

    /**
     */
    public void putObject(storage.StorageClass.PutObjectRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.PutObjectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutObjectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getObject(storage.StorageClass.GetObjectRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.GetObjectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetObjectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void signObject(storage.StorageClass.SignObjectRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.SignObjectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSignObjectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listObjects(storage.StorageClass.ListObjectsRequest request,
        io.grpc.stub.StreamObserver<storage.StorageClass.ListObjectsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListObjectsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void sendSms(storage.StorageClass.SendSmsRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendSmsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class StorageServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<StorageServiceBlockingStub> {
    private StorageServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StorageServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StorageServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public storage.StorageClass.PutObjectResponse putObject(storage.StorageClass.PutObjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutObjectMethod(), getCallOptions(), request);
    }

    /**
     */
    public storage.StorageClass.GetObjectResponse getObject(storage.StorageClass.GetObjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetObjectMethod(), getCallOptions(), request);
    }

    /**
     */
    public storage.StorageClass.SignObjectResponse signObject(storage.StorageClass.SignObjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSignObjectMethod(), getCallOptions(), request);
    }

    /**
     */
    public storage.StorageClass.ListObjectsResponse listObjects(storage.StorageClass.ListObjectsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListObjectsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty sendSms(storage.StorageClass.SendSmsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendSmsMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class StorageServiceFutureStub extends io.grpc.stub.AbstractFutureStub<StorageServiceFutureStub> {
    private StorageServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StorageServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StorageServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<storage.StorageClass.PutObjectResponse> putObject(
        storage.StorageClass.PutObjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutObjectMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<storage.StorageClass.GetObjectResponse> getObject(
        storage.StorageClass.GetObjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetObjectMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<storage.StorageClass.SignObjectResponse> signObject(
        storage.StorageClass.SignObjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSignObjectMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<storage.StorageClass.ListObjectsResponse> listObjects(
        storage.StorageClass.ListObjectsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListObjectsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> sendSms(
        storage.StorageClass.SendSmsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendSmsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PUT_OBJECT = 0;
  private static final int METHODID_GET_OBJECT = 1;
  private static final int METHODID_SIGN_OBJECT = 2;
  private static final int METHODID_LIST_OBJECTS = 3;
  private static final int METHODID_SEND_SMS = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final StorageServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(StorageServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PUT_OBJECT:
          serviceImpl.putObject((storage.StorageClass.PutObjectRequest) request,
              (io.grpc.stub.StreamObserver<storage.StorageClass.PutObjectResponse>) responseObserver);
          break;
        case METHODID_GET_OBJECT:
          serviceImpl.getObject((storage.StorageClass.GetObjectRequest) request,
              (io.grpc.stub.StreamObserver<storage.StorageClass.GetObjectResponse>) responseObserver);
          break;
        case METHODID_SIGN_OBJECT:
          serviceImpl.signObject((storage.StorageClass.SignObjectRequest) request,
              (io.grpc.stub.StreamObserver<storage.StorageClass.SignObjectResponse>) responseObserver);
          break;
        case METHODID_LIST_OBJECTS:
          serviceImpl.listObjects((storage.StorageClass.ListObjectsRequest) request,
              (io.grpc.stub.StreamObserver<storage.StorageClass.ListObjectsResponse>) responseObserver);
          break;
        case METHODID_SEND_SMS:
          serviceImpl.sendSms((storage.StorageClass.SendSmsRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class StorageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    StorageServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return storage.StorageClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("StorageService");
    }
  }

  private static final class StorageServiceFileDescriptorSupplier
      extends StorageServiceBaseDescriptorSupplier {
    StorageServiceFileDescriptorSupplier() {}
  }

  private static final class StorageServiceMethodDescriptorSupplier
      extends StorageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    StorageServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (StorageServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new StorageServiceFileDescriptorSupplier())
              .addMethod(getPutObjectMethod())
              .addMethod(getGetObjectMethod())
              .addMethod(getSignObjectMethod())
              .addMethod(getListObjectsMethod())
              .addMethod(getSendSmsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
