package apollo.body_position_check;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/body_position_check/body_position_check.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BodyPositionCheckServiceGrpc {

  private BodyPositionCheckServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.body_position_check.BodyPositionCheckService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest,
      com.google.protobuf.Empty> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "save",
      requestType = apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest,
      com.google.protobuf.Empty> getSaveMethod() {
    io.grpc.MethodDescriptor<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest, com.google.protobuf.Empty> getSaveMethod;
    if ((getSaveMethod = BodyPositionCheckServiceGrpc.getSaveMethod) == null) {
      synchronized (BodyPositionCheckServiceGrpc.class) {
        if ((getSaveMethod = BodyPositionCheckServiceGrpc.getSaveMethod) == null) {
          BodyPositionCheckServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new BodyPositionCheckServiceMethodDescriptorSupplier("save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest,
      apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "list",
      requestType = apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest.class,
      responseType = apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest,
      apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest, apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse> getListMethod;
    if ((getListMethod = BodyPositionCheckServiceGrpc.getListMethod) == null) {
      synchronized (BodyPositionCheckServiceGrpc.class) {
        if ((getListMethod = BodyPositionCheckServiceGrpc.getListMethod) == null) {
          BodyPositionCheckServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest, apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "list"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BodyPositionCheckServiceMethodDescriptorSupplier("list"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BodyPositionCheckServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BodyPositionCheckServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BodyPositionCheckServiceStub>() {
        @java.lang.Override
        public BodyPositionCheckServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BodyPositionCheckServiceStub(channel, callOptions);
        }
      };
    return BodyPositionCheckServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BodyPositionCheckServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BodyPositionCheckServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BodyPositionCheckServiceBlockingStub>() {
        @java.lang.Override
        public BodyPositionCheckServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BodyPositionCheckServiceBlockingStub(channel, callOptions);
        }
      };
    return BodyPositionCheckServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BodyPositionCheckServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BodyPositionCheckServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BodyPositionCheckServiceFutureStub>() {
        @java.lang.Override
        public BodyPositionCheckServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BodyPositionCheckServiceFutureStub(channel, callOptions);
        }
      };
    return BodyPositionCheckServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class BodyPositionCheckServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 保存体位
     * </pre>
     */
    public void save(apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     * <pre>
     * 关联列表
     * </pre>
     */
    public void list(apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest request,
        io.grpc.stub.StreamObserver<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSaveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest,
                apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse>(
                  this, METHODID_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class BodyPositionCheckServiceStub extends io.grpc.stub.AbstractAsyncStub<BodyPositionCheckServiceStub> {
    private BodyPositionCheckServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BodyPositionCheckServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BodyPositionCheckServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存体位
     * </pre>
     */
    public void save(apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 关联列表
     * </pre>
     */
    public void list(apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest request,
        io.grpc.stub.StreamObserver<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class BodyPositionCheckServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<BodyPositionCheckServiceBlockingStub> {
    private BodyPositionCheckServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BodyPositionCheckServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BodyPositionCheckServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存体位
     * </pre>
     */
    public com.google.protobuf.Empty save(apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 关联列表
     * </pre>
     */
    public apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse list(apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BodyPositionCheckServiceFutureStub extends io.grpc.stub.AbstractFutureStub<BodyPositionCheckServiceFutureStub> {
    private BodyPositionCheckServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BodyPositionCheckServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BodyPositionCheckServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存体位
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> save(
        apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 关联列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse> list(
        apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SAVE = 0;
  private static final int METHODID_LIST = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BodyPositionCheckServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BodyPositionCheckServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SAVE:
          serviceImpl.save((apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckSaveRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.body_position_check.BodyPositionCheckOuterClass.BodyPositionCheckListResponse>) responseObserver);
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

  private static abstract class BodyPositionCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BodyPositionCheckServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.body_position_check.BodyPositionCheckOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BodyPositionCheckService");
    }
  }

  private static final class BodyPositionCheckServiceFileDescriptorSupplier
      extends BodyPositionCheckServiceBaseDescriptorSupplier {
    BodyPositionCheckServiceFileDescriptorSupplier() {}
  }

  private static final class BodyPositionCheckServiceMethodDescriptorSupplier
      extends BodyPositionCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BodyPositionCheckServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (BodyPositionCheckServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BodyPositionCheckServiceFileDescriptorSupplier())
              .addMethod(getSaveMethod())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
