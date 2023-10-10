package apollo.onset_season;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/onset_season/onset_season.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OnsetSeasonServiceGrpc {

  private OnsetSeasonServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.onset_season.OnsetSeasonService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.onset_season.OnsetSeasonOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.onset_season.OnsetSeasonOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.onset_season.OnsetSeasonOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.onset_season.OnsetSeasonOuterClass.ListResponse> getListMethod;
    if ((getListMethod = OnsetSeasonServiceGrpc.getListMethod) == null) {
      synchronized (OnsetSeasonServiceGrpc.class) {
        if ((getListMethod = OnsetSeasonServiceGrpc.getListMethod) == null) {
          OnsetSeasonServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.onset_season.OnsetSeasonOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.onset_season.OnsetSeasonOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OnsetSeasonServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason,
      apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.class,
      responseType = apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason,
      apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason, apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> getCreateMethod;
    if ((getCreateMethod = OnsetSeasonServiceGrpc.getCreateMethod) == null) {
      synchronized (OnsetSeasonServiceGrpc.class) {
        if ((getCreateMethod = OnsetSeasonServiceGrpc.getCreateMethod) == null) {
          OnsetSeasonServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason, apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.getDefaultInstance()))
              .setSchemaDescriptor(new OnsetSeasonServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason,
      apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.class,
      responseType = apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason,
      apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason, apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> getUpdateMethod;
    if ((getUpdateMethod = OnsetSeasonServiceGrpc.getUpdateMethod) == null) {
      synchronized (OnsetSeasonServiceGrpc.class) {
        if ((getUpdateMethod = OnsetSeasonServiceGrpc.getUpdateMethod) == null) {
          OnsetSeasonServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason, apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason.getDefaultInstance()))
              .setSchemaDescriptor(new OnsetSeasonServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = OnsetSeasonServiceGrpc.getDeleteMethod) == null) {
      synchronized (OnsetSeasonServiceGrpc.class) {
        if ((getDeleteMethod = OnsetSeasonServiceGrpc.getDeleteMethod) == null) {
          OnsetSeasonServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OnsetSeasonServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OnsetSeasonServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OnsetSeasonServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OnsetSeasonServiceStub>() {
        @java.lang.Override
        public OnsetSeasonServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OnsetSeasonServiceStub(channel, callOptions);
        }
      };
    return OnsetSeasonServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OnsetSeasonServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OnsetSeasonServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OnsetSeasonServiceBlockingStub>() {
        @java.lang.Override
        public OnsetSeasonServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OnsetSeasonServiceBlockingStub(channel, callOptions);
        }
      };
    return OnsetSeasonServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OnsetSeasonServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OnsetSeasonServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OnsetSeasonServiceFutureStub>() {
        @java.lang.Override
        public OnsetSeasonServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OnsetSeasonServiceFutureStub(channel, callOptions);
        }
      };
    return OnsetSeasonServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class OnsetSeasonServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request,
        io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request,
        io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.onset_season.OnsetSeasonOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason,
                apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason,
                apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class OnsetSeasonServiceStub extends io.grpc.stub.AbstractAsyncStub<OnsetSeasonServiceStub> {
    private OnsetSeasonServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OnsetSeasonServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OnsetSeasonServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request,
        io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request,
        io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class OnsetSeasonServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<OnsetSeasonServiceBlockingStub> {
    private OnsetSeasonServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OnsetSeasonServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OnsetSeasonServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.onset_season.OnsetSeasonOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason create(apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason update(apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class OnsetSeasonServiceFutureStub extends io.grpc.stub.AbstractFutureStub<OnsetSeasonServiceFutureStub> {
    private OnsetSeasonServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OnsetSeasonServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OnsetSeasonServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.onset_season.OnsetSeasonOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> create(
        apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason> update(
        apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_DELETE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OnsetSeasonServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OnsetSeasonServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason) request,
              (io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason) request,
              (io.grpc.stub.StreamObserver<apollo.onset_season.OnsetSeasonOuterClass.OnsetSeason>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.onset_season.OnsetSeasonOuterClass.DeleteRequest) request,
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

  private static abstract class OnsetSeasonServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OnsetSeasonServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.onset_season.OnsetSeasonOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OnsetSeasonService");
    }
  }

  private static final class OnsetSeasonServiceFileDescriptorSupplier
      extends OnsetSeasonServiceBaseDescriptorSupplier {
    OnsetSeasonServiceFileDescriptorSupplier() {}
  }

  private static final class OnsetSeasonServiceMethodDescriptorSupplier
      extends OnsetSeasonServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OnsetSeasonServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OnsetSeasonServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OnsetSeasonServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
