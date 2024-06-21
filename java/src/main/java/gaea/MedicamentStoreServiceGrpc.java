package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medicament_store.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicamentStoreServiceGrpc {

  private MedicamentStoreServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicamentStoreService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStore.MedicamentStoreBatchPageRequest,
      gaea.MedicamentStore.MedicamentStoreBatchPageResponse> getQueryPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryPage",
      requestType = gaea.MedicamentStore.MedicamentStoreBatchPageRequest.class,
      responseType = gaea.MedicamentStore.MedicamentStoreBatchPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStore.MedicamentStoreBatchPageRequest,
      gaea.MedicamentStore.MedicamentStoreBatchPageResponse> getQueryPageMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStore.MedicamentStoreBatchPageRequest, gaea.MedicamentStore.MedicamentStoreBatchPageResponse> getQueryPageMethod;
    if ((getQueryPageMethod = MedicamentStoreServiceGrpc.getQueryPageMethod) == null) {
      synchronized (MedicamentStoreServiceGrpc.class) {
        if ((getQueryPageMethod = MedicamentStoreServiceGrpc.getQueryPageMethod) == null) {
          MedicamentStoreServiceGrpc.getQueryPageMethod = getQueryPageMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStore.MedicamentStoreBatchPageRequest, gaea.MedicamentStore.MedicamentStoreBatchPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStore.MedicamentStoreBatchPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStore.MedicamentStoreBatchPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStoreServiceMethodDescriptorSupplier("QueryPage"))
              .build();
        }
      }
    }
    return getQueryPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStore.MedicamentStoreBatchAddRequest,
      com.google.protobuf.Empty> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Save",
      requestType = gaea.MedicamentStore.MedicamentStoreBatchAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStore.MedicamentStoreBatchAddRequest,
      com.google.protobuf.Empty> getSaveMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStore.MedicamentStoreBatchAddRequest, com.google.protobuf.Empty> getSaveMethod;
    if ((getSaveMethod = MedicamentStoreServiceGrpc.getSaveMethod) == null) {
      synchronized (MedicamentStoreServiceGrpc.class) {
        if ((getSaveMethod = MedicamentStoreServiceGrpc.getSaveMethod) == null) {
          MedicamentStoreServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStore.MedicamentStoreBatchAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStore.MedicamentStoreBatchAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStoreServiceMethodDescriptorSupplier("Save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicamentStoreServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentStoreServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentStoreServiceStub>() {
        @java.lang.Override
        public MedicamentStoreServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentStoreServiceStub(channel, callOptions);
        }
      };
    return MedicamentStoreServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicamentStoreServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentStoreServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentStoreServiceBlockingStub>() {
        @java.lang.Override
        public MedicamentStoreServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentStoreServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicamentStoreServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicamentStoreServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentStoreServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentStoreServiceFutureStub>() {
        @java.lang.Override
        public MedicamentStoreServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentStoreServiceFutureStub(channel, callOptions);
        }
      };
    return MedicamentStoreServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicamentStoreServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *入库列表单分页查询接口
     * </pre>
     */
    public void queryPage(gaea.MedicamentStore.MedicamentStoreBatchPageRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStore.MedicamentStoreBatchPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryPageMethod(), responseObserver);
    }

    /**
     * <pre>
     *药品入库接口
     * </pre>
     */
    public void save(gaea.MedicamentStore.MedicamentStoreBatchAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStore.MedicamentStoreBatchPageRequest,
                gaea.MedicamentStore.MedicamentStoreBatchPageResponse>(
                  this, METHODID_QUERY_PAGE)))
          .addMethod(
            getSaveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStore.MedicamentStoreBatchAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicamentStoreServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicamentStoreServiceStub> {
    private MedicamentStoreServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentStoreServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentStoreServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *入库列表单分页查询接口
     * </pre>
     */
    public void queryPage(gaea.MedicamentStore.MedicamentStoreBatchPageRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStore.MedicamentStoreBatchPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *药品入库接口
     * </pre>
     */
    public void save(gaea.MedicamentStore.MedicamentStoreBatchAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicamentStoreServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicamentStoreServiceBlockingStub> {
    private MedicamentStoreServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentStoreServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentStoreServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *入库列表单分页查询接口
     * </pre>
     */
    public gaea.MedicamentStore.MedicamentStoreBatchPageResponse queryPage(gaea.MedicamentStore.MedicamentStoreBatchPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *药品入库接口
     * </pre>
     */
    public com.google.protobuf.Empty save(gaea.MedicamentStore.MedicamentStoreBatchAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicamentStoreServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicamentStoreServiceFutureStub> {
    private MedicamentStoreServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentStoreServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentStoreServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *入库列表单分页查询接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStore.MedicamentStoreBatchPageResponse> queryPage(
        gaea.MedicamentStore.MedicamentStoreBatchPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *药品入库接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> save(
        gaea.MedicamentStore.MedicamentStoreBatchAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_PAGE = 0;
  private static final int METHODID_SAVE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicamentStoreServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicamentStoreServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_PAGE:
          serviceImpl.queryPage((gaea.MedicamentStore.MedicamentStoreBatchPageRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStore.MedicamentStoreBatchPageResponse>) responseObserver);
          break;
        case METHODID_SAVE:
          serviceImpl.save((gaea.MedicamentStore.MedicamentStoreBatchAddRequest) request,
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

  private static abstract class MedicamentStoreServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicamentStoreServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.MedicamentStore.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicamentStoreService");
    }
  }

  private static final class MedicamentStoreServiceFileDescriptorSupplier
      extends MedicamentStoreServiceBaseDescriptorSupplier {
    MedicamentStoreServiceFileDescriptorSupplier() {}
  }

  private static final class MedicamentStoreServiceMethodDescriptorSupplier
      extends MedicamentStoreServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicamentStoreServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicamentStoreServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicamentStoreServiceFileDescriptorSupplier())
              .addMethod(getQueryPageMethod())
              .addMethod(getSaveMethod())
              .build();
        }
      }
    }
    return result;
  }
}
