package apollo.body_position;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/body_position/body_position.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BodyPositionServiceGrpc {

  private BodyPositionServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.body_position.BodyPositionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.ListRequest,
      apollo.body_position.BodyPositionOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.body_position.BodyPositionOuterClass.ListRequest.class,
      responseType = apollo.body_position.BodyPositionOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.ListRequest,
      apollo.body_position.BodyPositionOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.ListRequest, apollo.body_position.BodyPositionOuterClass.ListResponse> getListMethod;
    if ((getListMethod = BodyPositionServiceGrpc.getListMethod) == null) {
      synchronized (BodyPositionServiceGrpc.class) {
        if ((getListMethod = BodyPositionServiceGrpc.getListMethod) == null) {
          BodyPositionServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.body_position.BodyPositionOuterClass.ListRequest, apollo.body_position.BodyPositionOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position.BodyPositionOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position.BodyPositionOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BodyPositionServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.BodyPositionRequest,
      apollo.body_position.BodyPositionOuterClass.BodyPositionResponse> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Save",
      requestType = apollo.body_position.BodyPositionOuterClass.BodyPositionRequest.class,
      responseType = apollo.body_position.BodyPositionOuterClass.BodyPositionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.BodyPositionRequest,
      apollo.body_position.BodyPositionOuterClass.BodyPositionResponse> getSaveMethod() {
    io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.BodyPositionRequest, apollo.body_position.BodyPositionOuterClass.BodyPositionResponse> getSaveMethod;
    if ((getSaveMethod = BodyPositionServiceGrpc.getSaveMethod) == null) {
      synchronized (BodyPositionServiceGrpc.class) {
        if ((getSaveMethod = BodyPositionServiceGrpc.getSaveMethod) == null) {
          BodyPositionServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<apollo.body_position.BodyPositionOuterClass.BodyPositionRequest, apollo.body_position.BodyPositionOuterClass.BodyPositionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position.BodyPositionOuterClass.BodyPositionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position.BodyPositionOuterClass.BodyPositionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BodyPositionServiceMethodDescriptorSupplier("Save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = BodyPositionServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (BodyPositionServiceGrpc.class) {
        if ((getChangeStatusMethod = BodyPositionServiceGrpc.getChangeStatusMethod) == null) {
          BodyPositionServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new BodyPositionServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BodyPositionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BodyPositionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BodyPositionServiceStub>() {
        @java.lang.Override
        public BodyPositionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BodyPositionServiceStub(channel, callOptions);
        }
      };
    return BodyPositionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BodyPositionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BodyPositionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BodyPositionServiceBlockingStub>() {
        @java.lang.Override
        public BodyPositionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BodyPositionServiceBlockingStub(channel, callOptions);
        }
      };
    return BodyPositionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BodyPositionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BodyPositionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BodyPositionServiceFutureStub>() {
        @java.lang.Override
        public BodyPositionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BodyPositionServiceFutureStub(channel, callOptions);
        }
      };
    return BodyPositionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class BodyPositionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 体位列表
     * </pre>
     */
    public void list(apollo.body_position.BodyPositionOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.body_position.BodyPositionOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(apollo.body_position.BodyPositionOuterClass.BodyPositionRequest request,
        io.grpc.stub.StreamObserver<apollo.body_position.BodyPositionOuterClass.BodyPositionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.body_position.BodyPositionOuterClass.ListRequest,
                apollo.body_position.BodyPositionOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getSaveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.body_position.BodyPositionOuterClass.BodyPositionRequest,
                apollo.body_position.BodyPositionOuterClass.BodyPositionResponse>(
                  this, METHODID_SAVE)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class BodyPositionServiceStub extends io.grpc.stub.AbstractAsyncStub<BodyPositionServiceStub> {
    private BodyPositionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BodyPositionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BodyPositionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 体位列表
     * </pre>
     */
    public void list(apollo.body_position.BodyPositionOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.body_position.BodyPositionOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(apollo.body_position.BodyPositionOuterClass.BodyPositionRequest request,
        io.grpc.stub.StreamObserver<apollo.body_position.BodyPositionOuterClass.BodyPositionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class BodyPositionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<BodyPositionServiceBlockingStub> {
    private BodyPositionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BodyPositionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BodyPositionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 体位列表
     * </pre>
     */
    public apollo.body_position.BodyPositionOuterClass.ListResponse list(apollo.body_position.BodyPositionOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.body_position.BodyPositionOuterClass.BodyPositionResponse save(apollo.body_position.BodyPositionOuterClass.BodyPositionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BodyPositionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<BodyPositionServiceFutureStub> {
    private BodyPositionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BodyPositionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BodyPositionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 体位列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.body_position.BodyPositionOuterClass.ListResponse> list(
        apollo.body_position.BodyPositionOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.body_position.BodyPositionOuterClass.BodyPositionResponse> save(
        apollo.body_position.BodyPositionOuterClass.BodyPositionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_SAVE = 1;
  private static final int METHODID_CHANGE_STATUS = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BodyPositionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BodyPositionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.body_position.BodyPositionOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.body_position.BodyPositionOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_SAVE:
          serviceImpl.save((apollo.body_position.BodyPositionOuterClass.BodyPositionRequest) request,
              (io.grpc.stub.StreamObserver<apollo.body_position.BodyPositionOuterClass.BodyPositionResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((apollo.body_position.BodyPositionOuterClass.BodyPositionStatusRequest) request,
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

  private static abstract class BodyPositionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BodyPositionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.body_position.BodyPositionOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BodyPositionService");
    }
  }

  private static final class BodyPositionServiceFileDescriptorSupplier
      extends BodyPositionServiceBaseDescriptorSupplier {
    BodyPositionServiceFileDescriptorSupplier() {}
  }

  private static final class BodyPositionServiceMethodDescriptorSupplier
      extends BodyPositionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BodyPositionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (BodyPositionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BodyPositionServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getSaveMethod())
              .addMethod(getChangeStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
