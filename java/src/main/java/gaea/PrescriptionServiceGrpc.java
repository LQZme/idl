package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/prescription.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PrescriptionServiceGrpc {

  private PrescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.PrescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionInfo,
      com.google.protobuf.Empty> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = gaea.GaeaPrescription.PrescriptionInfo.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionInfo,
      com.google.protobuf.Empty> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionInfo, com.google.protobuf.Empty> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = PrescriptionServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getCreateUpdateMethod = PrescriptionServiceGrpc.getCreateUpdateMethod) == null) {
          PrescriptionServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionInfo, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionInfo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionListRequest,
      gaea.GaeaPrescription.PrescriptionListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = gaea.GaeaPrescription.PrescriptionListRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionListRequest,
      gaea.GaeaPrescription.PrescriptionListResponse> getListMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionListRequest, gaea.GaeaPrescription.PrescriptionListResponse> getListMethod;
    if ((getListMethod = PrescriptionServiceGrpc.getListMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getListMethod = PrescriptionServiceGrpc.getListMethod) == null) {
          PrescriptionServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionListRequest, gaea.GaeaPrescription.PrescriptionListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetRequest,
      gaea.GaeaPrescription.PrescriptionInfo> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = gaea.GaeaPrescription.PrescriptionGetRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetRequest,
      gaea.GaeaPrescription.PrescriptionInfo> getGetMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetRequest, gaea.GaeaPrescription.PrescriptionInfo> getGetMethod;
    if ((getGetMethod = PrescriptionServiceGrpc.getGetMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetMethod = PrescriptionServiceGrpc.getGetMethod) == null) {
          PrescriptionServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionGetRequest, gaea.GaeaPrescription.PrescriptionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionGetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionUpdateStateRequest,
      com.google.protobuf.Empty> getUpdateStateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateState",
      requestType = gaea.GaeaPrescription.PrescriptionUpdateStateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionUpdateStateRequest,
      com.google.protobuf.Empty> getUpdateStateMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionUpdateStateRequest, com.google.protobuf.Empty> getUpdateStateMethod;
    if ((getUpdateStateMethod = PrescriptionServiceGrpc.getUpdateStateMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getUpdateStateMethod = PrescriptionServiceGrpc.getUpdateStateMethod) == null) {
          PrescriptionServiceGrpc.getUpdateStateMethod = getUpdateStateMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionUpdateStateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateState"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionUpdateStateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("UpdateState"))
              .build();
        }
      }
    }
    return getUpdateStateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PrescriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceStub>() {
        @java.lang.Override
        public PrescriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceStub(channel, callOptions);
        }
      };
    return PrescriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PrescriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceBlockingStub>() {
        @java.lang.Override
        public PrescriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return PrescriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PrescriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceFutureStub>() {
        @java.lang.Override
        public PrescriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceFutureStub(channel, callOptions);
        }
      };
    return PrescriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PrescriptionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public void createUpdate(gaea.GaeaPrescription.PrescriptionInfo request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public void list(gaea.GaeaPrescription.PrescriptionListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取处方详情
     * </pre>
     */
    public void get(gaea.GaeaPrescription.PrescriptionGetRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public void updateState(gaea.GaeaPrescription.PrescriptionUpdateStateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateStateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionInfo,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionListRequest,
                gaea.GaeaPrescription.PrescriptionListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionGetRequest,
                gaea.GaeaPrescription.PrescriptionInfo>(
                  this, METHODID_GET)))
          .addMethod(
            getUpdateStateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionUpdateStateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_STATE)))
          .build();
    }
  }

  /**
   */
  public static final class PrescriptionServiceStub extends io.grpc.stub.AbstractAsyncStub<PrescriptionServiceStub> {
    private PrescriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public void createUpdate(gaea.GaeaPrescription.PrescriptionInfo request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public void list(gaea.GaeaPrescription.PrescriptionListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取处方详情
     * </pre>
     */
    public void get(gaea.GaeaPrescription.PrescriptionGetRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public void updateState(gaea.GaeaPrescription.PrescriptionUpdateStateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateStateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PrescriptionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PrescriptionServiceBlockingStub> {
    private PrescriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public com.google.protobuf.Empty createUpdate(gaea.GaeaPrescription.PrescriptionInfo request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionListResponse list(gaea.GaeaPrescription.PrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取处方详情
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionInfo get(gaea.GaeaPrescription.PrescriptionGetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public com.google.protobuf.Empty updateState(gaea.GaeaPrescription.PrescriptionUpdateStateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateStateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PrescriptionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PrescriptionServiceFutureStub> {
    private PrescriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUpdate(
        gaea.GaeaPrescription.PrescriptionInfo request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionListResponse> list(
        gaea.GaeaPrescription.PrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取处方详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionInfo> get(
        gaea.GaeaPrescription.PrescriptionGetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateState(
        gaea.GaeaPrescription.PrescriptionUpdateStateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateStateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;
  private static final int METHODID_LIST = 1;
  private static final int METHODID_GET = 2;
  private static final int METHODID_UPDATE_STATE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PrescriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PrescriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((gaea.GaeaPrescription.PrescriptionInfo) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((gaea.GaeaPrescription.PrescriptionListRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionListResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((gaea.GaeaPrescription.PrescriptionGetRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionInfo>) responseObserver);
          break;
        case METHODID_UPDATE_STATE:
          serviceImpl.updateState((gaea.GaeaPrescription.PrescriptionUpdateStateRequest) request,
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

  private static abstract class PrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PrescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.GaeaPrescription.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PrescriptionService");
    }
  }

  private static final class PrescriptionServiceFileDescriptorSupplier
      extends PrescriptionServiceBaseDescriptorSupplier {
    PrescriptionServiceFileDescriptorSupplier() {}
  }

  private static final class PrescriptionServiceMethodDescriptorSupplier
      extends PrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PrescriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PrescriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PrescriptionServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getListMethod())
              .addMethod(getGetMethod())
              .addMethod(getUpdateStateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
