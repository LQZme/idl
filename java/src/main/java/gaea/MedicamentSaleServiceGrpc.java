package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medicament_sale.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicamentSaleServiceGrpc {

  private MedicamentSaleServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicamentSaleService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentSale.MedicamentSaleBatchPageRequest,
      gaea.MedicamentSale.MedicamentSaleBatchPageResponse> getQueryPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryPage",
      requestType = gaea.MedicamentSale.MedicamentSaleBatchPageRequest.class,
      responseType = gaea.MedicamentSale.MedicamentSaleBatchPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentSale.MedicamentSaleBatchPageRequest,
      gaea.MedicamentSale.MedicamentSaleBatchPageResponse> getQueryPageMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentSale.MedicamentSaleBatchPageRequest, gaea.MedicamentSale.MedicamentSaleBatchPageResponse> getQueryPageMethod;
    if ((getQueryPageMethod = MedicamentSaleServiceGrpc.getQueryPageMethod) == null) {
      synchronized (MedicamentSaleServiceGrpc.class) {
        if ((getQueryPageMethod = MedicamentSaleServiceGrpc.getQueryPageMethod) == null) {
          MedicamentSaleServiceGrpc.getQueryPageMethod = getQueryPageMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentSale.MedicamentSaleBatchPageRequest, gaea.MedicamentSale.MedicamentSaleBatchPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentSale.MedicamentSaleBatchPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentSale.MedicamentSaleBatchPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentSaleServiceMethodDescriptorSupplier("QueryPage"))
              .build();
        }
      }
    }
    return getQueryPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentSale.SaleIdRequest,
      gaea.MedicamentSale.MedicamentSaleAllVOResponse> getGetSingleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSingle",
      requestType = gaea.MedicamentSale.SaleIdRequest.class,
      responseType = gaea.MedicamentSale.MedicamentSaleAllVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentSale.SaleIdRequest,
      gaea.MedicamentSale.MedicamentSaleAllVOResponse> getGetSingleMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentSale.SaleIdRequest, gaea.MedicamentSale.MedicamentSaleAllVOResponse> getGetSingleMethod;
    if ((getGetSingleMethod = MedicamentSaleServiceGrpc.getGetSingleMethod) == null) {
      synchronized (MedicamentSaleServiceGrpc.class) {
        if ((getGetSingleMethod = MedicamentSaleServiceGrpc.getGetSingleMethod) == null) {
          MedicamentSaleServiceGrpc.getGetSingleMethod = getGetSingleMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentSale.SaleIdRequest, gaea.MedicamentSale.MedicamentSaleAllVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSingle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentSale.SaleIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentSale.MedicamentSaleAllVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentSaleServiceMethodDescriptorSupplier("GetSingle"))
              .build();
        }
      }
    }
    return getGetSingleMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicamentSaleServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentSaleServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentSaleServiceStub>() {
        @java.lang.Override
        public MedicamentSaleServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentSaleServiceStub(channel, callOptions);
        }
      };
    return MedicamentSaleServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicamentSaleServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentSaleServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentSaleServiceBlockingStub>() {
        @java.lang.Override
        public MedicamentSaleServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentSaleServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicamentSaleServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicamentSaleServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentSaleServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentSaleServiceFutureStub>() {
        @java.lang.Override
        public MedicamentSaleServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentSaleServiceFutureStub(channel, callOptions);
        }
      };
    return MedicamentSaleServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicamentSaleServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public void queryPage(gaea.MedicamentSale.MedicamentSaleBatchPageRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentSale.MedicamentSaleBatchPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public void getSingle(gaea.MedicamentSale.SaleIdRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentSale.MedicamentSaleAllVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSingleMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentSale.MedicamentSaleBatchPageRequest,
                gaea.MedicamentSale.MedicamentSaleBatchPageResponse>(
                  this, METHODID_QUERY_PAGE)))
          .addMethod(
            getGetSingleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentSale.SaleIdRequest,
                gaea.MedicamentSale.MedicamentSaleAllVOResponse>(
                  this, METHODID_GET_SINGLE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicamentSaleServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicamentSaleServiceStub> {
    private MedicamentSaleServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentSaleServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentSaleServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public void queryPage(gaea.MedicamentSale.MedicamentSaleBatchPageRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentSale.MedicamentSaleBatchPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public void getSingle(gaea.MedicamentSale.SaleIdRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentSale.MedicamentSaleAllVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSingleMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicamentSaleServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicamentSaleServiceBlockingStub> {
    private MedicamentSaleServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentSaleServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentSaleServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public gaea.MedicamentSale.MedicamentSaleBatchPageResponse queryPage(gaea.MedicamentSale.MedicamentSaleBatchPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public gaea.MedicamentSale.MedicamentSaleAllVOResponse getSingle(gaea.MedicamentSale.SaleIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSingleMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicamentSaleServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicamentSaleServiceFutureStub> {
    private MedicamentSaleServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentSaleServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentSaleServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentSale.MedicamentSaleBatchPageResponse> queryPage(
        gaea.MedicamentSale.MedicamentSaleBatchPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentSale.MedicamentSaleAllVOResponse> getSingle(
        gaea.MedicamentSale.SaleIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSingleMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_PAGE = 0;
  private static final int METHODID_GET_SINGLE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicamentSaleServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicamentSaleServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_PAGE:
          serviceImpl.queryPage((gaea.MedicamentSale.MedicamentSaleBatchPageRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentSale.MedicamentSaleBatchPageResponse>) responseObserver);
          break;
        case METHODID_GET_SINGLE:
          serviceImpl.getSingle((gaea.MedicamentSale.SaleIdRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentSale.MedicamentSaleAllVOResponse>) responseObserver);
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

  private static abstract class MedicamentSaleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicamentSaleServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.MedicamentSale.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicamentSaleService");
    }
  }

  private static final class MedicamentSaleServiceFileDescriptorSupplier
      extends MedicamentSaleServiceBaseDescriptorSupplier {
    MedicamentSaleServiceFileDescriptorSupplier() {}
  }

  private static final class MedicamentSaleServiceMethodDescriptorSupplier
      extends MedicamentSaleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicamentSaleServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicamentSaleServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicamentSaleServiceFileDescriptorSupplier())
              .addMethod(getQueryPageMethod())
              .addMethod(getGetSingleMethod())
              .build();
        }
      }
    }
    return result;
  }
}
