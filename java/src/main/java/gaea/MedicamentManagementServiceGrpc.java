package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medicament_management.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicamentManagementServiceGrpc {

  private MedicamentManagementServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicamentManagementService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest,
      gaea.MedicamentManagement.AllStatisticsResponse> getGetAllStatisticsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAllStatistics",
      requestType = gaea.MedicamentManagement.MedicamentManagementRequest.class,
      responseType = gaea.MedicamentManagement.AllStatisticsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest,
      gaea.MedicamentManagement.AllStatisticsResponse> getGetAllStatisticsMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest, gaea.MedicamentManagement.AllStatisticsResponse> getGetAllStatisticsMethod;
    if ((getGetAllStatisticsMethod = MedicamentManagementServiceGrpc.getGetAllStatisticsMethod) == null) {
      synchronized (MedicamentManagementServiceGrpc.class) {
        if ((getGetAllStatisticsMethod = MedicamentManagementServiceGrpc.getGetAllStatisticsMethod) == null) {
          MedicamentManagementServiceGrpc.getGetAllStatisticsMethod = getGetAllStatisticsMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentManagement.MedicamentManagementRequest, gaea.MedicamentManagement.AllStatisticsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllStatistics"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentManagement.MedicamentManagementRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentManagement.AllStatisticsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentManagementServiceMethodDescriptorSupplier("GetAllStatistics"))
              .build();
        }
      }
    }
    return getGetAllStatisticsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest,
      gaea.MedicamentManagement.StockWarnListResponse> getGetStockWarnListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStockWarnList",
      requestType = gaea.MedicamentManagement.MedicamentManagementRequest.class,
      responseType = gaea.MedicamentManagement.StockWarnListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest,
      gaea.MedicamentManagement.StockWarnListResponse> getGetStockWarnListMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest, gaea.MedicamentManagement.StockWarnListResponse> getGetStockWarnListMethod;
    if ((getGetStockWarnListMethod = MedicamentManagementServiceGrpc.getGetStockWarnListMethod) == null) {
      synchronized (MedicamentManagementServiceGrpc.class) {
        if ((getGetStockWarnListMethod = MedicamentManagementServiceGrpc.getGetStockWarnListMethod) == null) {
          MedicamentManagementServiceGrpc.getGetStockWarnListMethod = getGetStockWarnListMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentManagement.MedicamentManagementRequest, gaea.MedicamentManagement.StockWarnListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStockWarnList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentManagement.MedicamentManagementRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentManagement.StockWarnListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentManagementServiceMethodDescriptorSupplier("GetStockWarnList"))
              .build();
        }
      }
    }
    return getGetStockWarnListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest,
      gaea.MedicamentManagement.ValidWarnListResponse> getGetValidWarnListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetValidWarnList",
      requestType = gaea.MedicamentManagement.MedicamentManagementRequest.class,
      responseType = gaea.MedicamentManagement.ValidWarnListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest,
      gaea.MedicamentManagement.ValidWarnListResponse> getGetValidWarnListMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentManagement.MedicamentManagementRequest, gaea.MedicamentManagement.ValidWarnListResponse> getGetValidWarnListMethod;
    if ((getGetValidWarnListMethod = MedicamentManagementServiceGrpc.getGetValidWarnListMethod) == null) {
      synchronized (MedicamentManagementServiceGrpc.class) {
        if ((getGetValidWarnListMethod = MedicamentManagementServiceGrpc.getGetValidWarnListMethod) == null) {
          MedicamentManagementServiceGrpc.getGetValidWarnListMethod = getGetValidWarnListMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentManagement.MedicamentManagementRequest, gaea.MedicamentManagement.ValidWarnListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetValidWarnList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentManagement.MedicamentManagementRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentManagement.ValidWarnListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentManagementServiceMethodDescriptorSupplier("GetValidWarnList"))
              .build();
        }
      }
    }
    return getGetValidWarnListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicamentManagementServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentManagementServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentManagementServiceStub>() {
        @java.lang.Override
        public MedicamentManagementServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentManagementServiceStub(channel, callOptions);
        }
      };
    return MedicamentManagementServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicamentManagementServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentManagementServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentManagementServiceBlockingStub>() {
        @java.lang.Override
        public MedicamentManagementServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentManagementServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicamentManagementServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicamentManagementServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentManagementServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentManagementServiceFutureStub>() {
        @java.lang.Override
        public MedicamentManagementServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentManagementServiceFutureStub(channel, callOptions);
        }
      };
    return MedicamentManagementServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicamentManagementServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取药品管理全部统计列表
     * </pre>
     */
    public void getAllStatistics(gaea.MedicamentManagement.MedicamentManagementRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentManagement.AllStatisticsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllStatisticsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取库存预警列表
     * </pre>
     */
    public void getStockWarnList(gaea.MedicamentManagement.MedicamentManagementRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentManagement.StockWarnListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStockWarnListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取有效期预警列表
     * </pre>
     */
    public void getValidWarnList(gaea.MedicamentManagement.MedicamentManagementRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentManagement.ValidWarnListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetValidWarnListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetAllStatisticsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentManagement.MedicamentManagementRequest,
                gaea.MedicamentManagement.AllStatisticsResponse>(
                  this, METHODID_GET_ALL_STATISTICS)))
          .addMethod(
            getGetStockWarnListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentManagement.MedicamentManagementRequest,
                gaea.MedicamentManagement.StockWarnListResponse>(
                  this, METHODID_GET_STOCK_WARN_LIST)))
          .addMethod(
            getGetValidWarnListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentManagement.MedicamentManagementRequest,
                gaea.MedicamentManagement.ValidWarnListResponse>(
                  this, METHODID_GET_VALID_WARN_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class MedicamentManagementServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicamentManagementServiceStub> {
    private MedicamentManagementServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentManagementServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentManagementServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取药品管理全部统计列表
     * </pre>
     */
    public void getAllStatistics(gaea.MedicamentManagement.MedicamentManagementRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentManagement.AllStatisticsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAllStatisticsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取库存预警列表
     * </pre>
     */
    public void getStockWarnList(gaea.MedicamentManagement.MedicamentManagementRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentManagement.StockWarnListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStockWarnListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取有效期预警列表
     * </pre>
     */
    public void getValidWarnList(gaea.MedicamentManagement.MedicamentManagementRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentManagement.ValidWarnListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetValidWarnListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicamentManagementServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicamentManagementServiceBlockingStub> {
    private MedicamentManagementServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentManagementServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentManagementServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取药品管理全部统计列表
     * </pre>
     */
    public gaea.MedicamentManagement.AllStatisticsResponse getAllStatistics(gaea.MedicamentManagement.MedicamentManagementRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAllStatisticsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取库存预警列表
     * </pre>
     */
    public gaea.MedicamentManagement.StockWarnListResponse getStockWarnList(gaea.MedicamentManagement.MedicamentManagementRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStockWarnListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取有效期预警列表
     * </pre>
     */
    public gaea.MedicamentManagement.ValidWarnListResponse getValidWarnList(gaea.MedicamentManagement.MedicamentManagementRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetValidWarnListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicamentManagementServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicamentManagementServiceFutureStub> {
    private MedicamentManagementServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentManagementServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentManagementServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取药品管理全部统计列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentManagement.AllStatisticsResponse> getAllStatistics(
        gaea.MedicamentManagement.MedicamentManagementRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAllStatisticsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取库存预警列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentManagement.StockWarnListResponse> getStockWarnList(
        gaea.MedicamentManagement.MedicamentManagementRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStockWarnListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取有效期预警列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentManagement.ValidWarnListResponse> getValidWarnList(
        gaea.MedicamentManagement.MedicamentManagementRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetValidWarnListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_ALL_STATISTICS = 0;
  private static final int METHODID_GET_STOCK_WARN_LIST = 1;
  private static final int METHODID_GET_VALID_WARN_LIST = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicamentManagementServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicamentManagementServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_ALL_STATISTICS:
          serviceImpl.getAllStatistics((gaea.MedicamentManagement.MedicamentManagementRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentManagement.AllStatisticsResponse>) responseObserver);
          break;
        case METHODID_GET_STOCK_WARN_LIST:
          serviceImpl.getStockWarnList((gaea.MedicamentManagement.MedicamentManagementRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentManagement.StockWarnListResponse>) responseObserver);
          break;
        case METHODID_GET_VALID_WARN_LIST:
          serviceImpl.getValidWarnList((gaea.MedicamentManagement.MedicamentManagementRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentManagement.ValidWarnListResponse>) responseObserver);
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

  private static abstract class MedicamentManagementServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicamentManagementServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.MedicamentManagement.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicamentManagementService");
    }
  }

  private static final class MedicamentManagementServiceFileDescriptorSupplier
      extends MedicamentManagementServiceBaseDescriptorSupplier {
    MedicamentManagementServiceFileDescriptorSupplier() {}
  }

  private static final class MedicamentManagementServiceMethodDescriptorSupplier
      extends MedicamentManagementServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicamentManagementServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicamentManagementServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicamentManagementServiceFileDescriptorSupplier())
              .addMethod(getGetAllStatisticsMethod())
              .addMethod(getGetStockWarnListMethod())
              .addMethod(getGetValidWarnListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
