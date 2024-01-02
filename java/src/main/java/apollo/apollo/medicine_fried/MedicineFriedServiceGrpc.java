package apollo.medicine_fried;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/medicine_fried/medicine_fried.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicineFriedServiceGrpc {

  private MedicineFriedServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.medicine_fried.MedicineFriedService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getListMethod;
    if ((getListMethod = MedicineFriedServiceGrpc.getListMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getListMethod = MedicineFriedServiceGrpc.getListMethod) == null) {
          MedicineFriedServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      responseType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getCreateMethod;
    if ((getCreateMethod = MedicineFriedServiceGrpc.getCreateMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getCreateMethod = MedicineFriedServiceGrpc.getCreateMethod) == null) {
          MedicineFriedServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      responseType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getUpdateMethod;
    if ((getUpdateMethod = MedicineFriedServiceGrpc.getUpdateMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getUpdateMethod = MedicineFriedServiceGrpc.getUpdateMethod) == null) {
          MedicineFriedServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = MedicineFriedServiceGrpc.getDeleteMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getDeleteMethod = MedicineFriedServiceGrpc.getDeleteMethod) == null) {
          MedicineFriedServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicineFriedServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceStub>() {
        @java.lang.Override
        public MedicineFriedServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineFriedServiceStub(channel, callOptions);
        }
      };
    return MedicineFriedServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicineFriedServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceBlockingStub>() {
        @java.lang.Override
        public MedicineFriedServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineFriedServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicineFriedServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicineFriedServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceFutureStub>() {
        @java.lang.Override
        public MedicineFriedServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineFriedServiceFutureStub(channel, callOptions);
        }
      };
    return MedicineFriedServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicineFriedServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request,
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
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicineFriedServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicineFriedServiceStub> {
    private MedicineFriedServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineFriedServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineFriedServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicineFriedServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicineFriedServiceBlockingStub> {
    private MedicineFriedServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineFriedServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineFriedServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried create(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried update(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicineFriedServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicineFriedServiceFutureStub> {
    private MedicineFriedServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineFriedServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineFriedServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> create(
        apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> update(
        apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request) {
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
    private final MedicineFriedServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicineFriedServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest) request,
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

  private static abstract class MedicineFriedServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicineFriedServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.medicine_fried.MedicineFriedOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicineFriedService");
    }
  }

  private static final class MedicineFriedServiceFileDescriptorSupplier
      extends MedicineFriedServiceBaseDescriptorSupplier {
    MedicineFriedServiceFileDescriptorSupplier() {}
  }

  private static final class MedicineFriedServiceMethodDescriptorSupplier
      extends MedicineFriedServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicineFriedServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicineFriedServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicineFriedServiceFileDescriptorSupplier())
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
