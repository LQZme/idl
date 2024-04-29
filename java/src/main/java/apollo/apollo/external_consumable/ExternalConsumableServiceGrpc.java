package apollo.external_consumable;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_consumable/external_consumable.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalConsumableServiceGrpc {

  private ExternalConsumableServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_consumable.ExternalConsumableService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.external_consumable.ExternalConsumableOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.external_consumable.ExternalConsumableOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.external_consumable.ExternalConsumableOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.external_consumable.ExternalConsumableOuterClass.ListResponse> getListMethod;
    if ((getListMethod = ExternalConsumableServiceGrpc.getListMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getListMethod = ExternalConsumableServiceGrpc.getListMethod) == null) {
          ExternalConsumableServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.external_consumable.ExternalConsumableOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_consumable.ExternalConsumableOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable,
      apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.class,
      responseType = apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable,
      apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable, apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> getCreateMethod;
    if ((getCreateMethod = ExternalConsumableServiceGrpc.getCreateMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getCreateMethod = ExternalConsumableServiceGrpc.getCreateMethod) == null) {
          ExternalConsumableServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable, apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable,
      apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.class,
      responseType = apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable,
      apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable, apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> getUpdateMethod;
    if ((getUpdateMethod = ExternalConsumableServiceGrpc.getUpdateMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getUpdateMethod = ExternalConsumableServiceGrpc.getUpdateMethod) == null) {
          ExternalConsumableServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable, apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = ExternalConsumableServiceGrpc.getDeleteMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getDeleteMethod = ExternalConsumableServiceGrpc.getDeleteMethod) == null) {
          ExternalConsumableServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalConsumableServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceStub>() {
        @java.lang.Override
        public ExternalConsumableServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalConsumableServiceStub(channel, callOptions);
        }
      };
    return ExternalConsumableServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalConsumableServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceBlockingStub>() {
        @java.lang.Override
        public ExternalConsumableServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalConsumableServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalConsumableServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalConsumableServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceFutureStub>() {
        @java.lang.Override
        public ExternalConsumableServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalConsumableServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalConsumableServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalConsumableServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request,
        io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request,
        io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest request,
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
                apollo.external_consumable.ExternalConsumableOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable,
                apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable,
                apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalConsumableServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalConsumableServiceStub> {
    private ExternalConsumableServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalConsumableServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalConsumableServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request,
        io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request,
        io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalConsumableServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalConsumableServiceBlockingStub> {
    private ExternalConsumableServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalConsumableServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalConsumableServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.external_consumable.ExternalConsumableOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable create(apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable update(apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalConsumableServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalConsumableServiceFutureStub> {
    private ExternalConsumableServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalConsumableServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalConsumableServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_consumable.ExternalConsumableOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> create(
        apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable> update(
        apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest request) {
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
    private final ExternalConsumableServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalConsumableServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable) request,
              (io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable) request,
              (io.grpc.stub.StreamObserver<apollo.external_consumable.ExternalConsumableOuterClass.ExternalConsumable>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.external_consumable.ExternalConsumableOuterClass.DeleteRequest) request,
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

  private static abstract class ExternalConsumableServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalConsumableServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.external_consumable.ExternalConsumableOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalConsumableService");
    }
  }

  private static final class ExternalConsumableServiceFileDescriptorSupplier
      extends ExternalConsumableServiceBaseDescriptorSupplier {
    ExternalConsumableServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalConsumableServiceMethodDescriptorSupplier
      extends ExternalConsumableServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalConsumableServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalConsumableServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalConsumableServiceFileDescriptorSupplier())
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
