package apollo.medicine_oral;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/medicine_oral/medicine_oral.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicineOralServiceGrpc {

  private MedicineOralServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.medicine_oral.MedicineOralService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_oral.MedicineOralOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.medicine_oral.MedicineOralOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_oral.MedicineOralOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.medicine_oral.MedicineOralOuterClass.ListResponse> getListMethod;
    if ((getListMethod = MedicineOralServiceGrpc.getListMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getListMethod = MedicineOralServiceGrpc.getListMethod) == null) {
          MedicineOralServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.medicine_oral.MedicineOralOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.class,
      responseType = apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getCreateMethod;
    if ((getCreateMethod = MedicineOralServiceGrpc.getCreateMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getCreateMethod = MedicineOralServiceGrpc.getCreateMethod) == null) {
          MedicineOralServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.class,
      responseType = apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getUpdateMethod;
    if ((getUpdateMethod = MedicineOralServiceGrpc.getUpdateMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getUpdateMethod = MedicineOralServiceGrpc.getUpdateMethod) == null) {
          MedicineOralServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = MedicineOralServiceGrpc.getDeleteMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getDeleteMethod = MedicineOralServiceGrpc.getDeleteMethod) == null) {
          MedicineOralServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicineOralServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceStub>() {
        @java.lang.Override
        public MedicineOralServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineOralServiceStub(channel, callOptions);
        }
      };
    return MedicineOralServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicineOralServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceBlockingStub>() {
        @java.lang.Override
        public MedicineOralServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineOralServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicineOralServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicineOralServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceFutureStub>() {
        @java.lang.Override
        public MedicineOralServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineOralServiceFutureStub(channel, callOptions);
        }
      };
    return MedicineOralServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicineOralServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request,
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
                apollo.medicine_oral.MedicineOralOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
                apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
                apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicineOralServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicineOralServiceStub> {
    private MedicineOralServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineOralServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineOralServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicineOralServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicineOralServiceBlockingStub> {
    private MedicineOralServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineOralServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineOralServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.medicine_oral.MedicineOralOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.medicine_oral.MedicineOralOuterClass.MedicineOral create(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.medicine_oral.MedicineOralOuterClass.MedicineOral update(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicineOralServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicineOralServiceFutureStub> {
    private MedicineOralServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineOralServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineOralServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_oral.MedicineOralOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> create(
        apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> update(
        apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request) {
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
    private final MedicineOralServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicineOralServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.medicine_oral.MedicineOralOuterClass.MedicineOral) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.medicine_oral.MedicineOralOuterClass.MedicineOral) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest) request,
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

  private static abstract class MedicineOralServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicineOralServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.medicine_oral.MedicineOralOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicineOralService");
    }
  }

  private static final class MedicineOralServiceFileDescriptorSupplier
      extends MedicineOralServiceBaseDescriptorSupplier {
    MedicineOralServiceFileDescriptorSupplier() {}
  }

  private static final class MedicineOralServiceMethodDescriptorSupplier
      extends MedicineOralServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicineOralServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicineOralServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicineOralServiceFileDescriptorSupplier())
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
