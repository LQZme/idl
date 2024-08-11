package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medicament_stock.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicamentStockServiceGrpc {

  private MedicamentStockServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicamentStockService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.InboundListResponse> getGetInboundListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInboundList",
      requestType = gaea.MedicamentStock.MedicamentStockRequest.class,
      responseType = gaea.MedicamentStock.InboundListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.InboundListResponse> getGetInboundListMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.InboundListResponse> getGetInboundListMethod;
    if ((getGetInboundListMethod = MedicamentStockServiceGrpc.getGetInboundListMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getGetInboundListMethod = MedicamentStockServiceGrpc.getGetInboundListMethod) == null) {
          MedicamentStockServiceGrpc.getGetInboundListMethod = getGetInboundListMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.InboundListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInboundList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.MedicamentStockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.InboundListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("GetInboundList"))
              .build();
        }
      }
    }
    return getGetInboundListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.OutboundListResponse> getGetOutboundListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetOutboundList",
      requestType = gaea.MedicamentStock.MedicamentStockRequest.class,
      responseType = gaea.MedicamentStock.OutboundListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.OutboundListResponse> getGetOutboundListMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.OutboundListResponse> getGetOutboundListMethod;
    if ((getGetOutboundListMethod = MedicamentStockServiceGrpc.getGetOutboundListMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getGetOutboundListMethod = MedicamentStockServiceGrpc.getGetOutboundListMethod) == null) {
          MedicamentStockServiceGrpc.getGetOutboundListMethod = getGetOutboundListMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.OutboundListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetOutboundList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.MedicamentStockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.OutboundListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("GetOutboundList"))
              .build();
        }
      }
    }
    return getGetOutboundListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.InvalidListResponse> getGetInvalidListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInvalidList",
      requestType = gaea.MedicamentStock.MedicamentStockRequest.class,
      responseType = gaea.MedicamentStock.InvalidListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.InvalidListResponse> getGetInvalidListMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.InvalidListResponse> getGetInvalidListMethod;
    if ((getGetInvalidListMethod = MedicamentStockServiceGrpc.getGetInvalidListMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getGetInvalidListMethod = MedicamentStockServiceGrpc.getGetInvalidListMethod) == null) {
          MedicamentStockServiceGrpc.getGetInvalidListMethod = getGetInvalidListMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.InvalidListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInvalidList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.MedicamentStockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.InvalidListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("GetInvalidList"))
              .build();
        }
      }
    }
    return getGetInvalidListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.StatisticsListResponse> getGetStatisticsListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStatisticsList",
      requestType = gaea.MedicamentStock.MedicamentStockRequest.class,
      responseType = gaea.MedicamentStock.StatisticsListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest,
      gaea.MedicamentStock.StatisticsListResponse> getGetStatisticsListMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.StatisticsListResponse> getGetStatisticsListMethod;
    if ((getGetStatisticsListMethod = MedicamentStockServiceGrpc.getGetStatisticsListMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getGetStatisticsListMethod = MedicamentStockServiceGrpc.getGetStatisticsListMethod) == null) {
          MedicamentStockServiceGrpc.getGetStatisticsListMethod = getGetStatisticsListMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.MedicamentStockRequest, gaea.MedicamentStock.StatisticsListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStatisticsList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.MedicamentStockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.StatisticsListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("GetStatisticsList"))
              .build();
        }
      }
    }
    return getGetStatisticsListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.DetailRequest,
      gaea.MedicamentStock.DetailResponse> getGetDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDetail",
      requestType = gaea.MedicamentStock.DetailRequest.class,
      responseType = gaea.MedicamentStock.DetailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.DetailRequest,
      gaea.MedicamentStock.DetailResponse> getGetDetailMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.DetailRequest, gaea.MedicamentStock.DetailResponse> getGetDetailMethod;
    if ((getGetDetailMethod = MedicamentStockServiceGrpc.getGetDetailMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getGetDetailMethod = MedicamentStockServiceGrpc.getGetDetailMethod) == null) {
          MedicamentStockServiceGrpc.getGetDetailMethod = getGetDetailMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.DetailRequest, gaea.MedicamentStock.DetailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.DetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.DetailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("GetDetail"))
              .build();
        }
      }
    }
    return getGetDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.CheckStockRequest,
      gaea.MedicamentStock.CheckStockResponse> getCheckStockMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckStock",
      requestType = gaea.MedicamentStock.CheckStockRequest.class,
      responseType = gaea.MedicamentStock.CheckStockResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.CheckStockRequest,
      gaea.MedicamentStock.CheckStockResponse> getCheckStockMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.CheckStockRequest, gaea.MedicamentStock.CheckStockResponse> getCheckStockMethod;
    if ((getCheckStockMethod = MedicamentStockServiceGrpc.getCheckStockMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getCheckStockMethod = MedicamentStockServiceGrpc.getCheckStockMethod) == null) {
          MedicamentStockServiceGrpc.getCheckStockMethod = getCheckStockMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.CheckStockRequest, gaea.MedicamentStock.CheckStockResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckStock"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.CheckStockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.CheckStockResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("CheckStock"))
              .build();
        }
      }
    }
    return getCheckStockMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.OccupyStockRequest,
      gaea.MedicamentStock.OccupyStockResponse> getOccupyStockMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OccupyStock",
      requestType = gaea.MedicamentStock.OccupyStockRequest.class,
      responseType = gaea.MedicamentStock.OccupyStockResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.OccupyStockRequest,
      gaea.MedicamentStock.OccupyStockResponse> getOccupyStockMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.OccupyStockRequest, gaea.MedicamentStock.OccupyStockResponse> getOccupyStockMethod;
    if ((getOccupyStockMethod = MedicamentStockServiceGrpc.getOccupyStockMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getOccupyStockMethod = MedicamentStockServiceGrpc.getOccupyStockMethod) == null) {
          MedicamentStockServiceGrpc.getOccupyStockMethod = getOccupyStockMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.OccupyStockRequest, gaea.MedicamentStock.OccupyStockResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OccupyStock"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.OccupyStockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.OccupyStockResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("OccupyStock"))
              .build();
        }
      }
    }
    return getOccupyStockMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.ReleaseStockRequest,
      gaea.MedicamentStock.ReleaseStockResponse> getReleaseStockMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReleaseStock",
      requestType = gaea.MedicamentStock.ReleaseStockRequest.class,
      responseType = gaea.MedicamentStock.ReleaseStockResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.ReleaseStockRequest,
      gaea.MedicamentStock.ReleaseStockResponse> getReleaseStockMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.ReleaseStockRequest, gaea.MedicamentStock.ReleaseStockResponse> getReleaseStockMethod;
    if ((getReleaseStockMethod = MedicamentStockServiceGrpc.getReleaseStockMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getReleaseStockMethod = MedicamentStockServiceGrpc.getReleaseStockMethod) == null) {
          MedicamentStockServiceGrpc.getReleaseStockMethod = getReleaseStockMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.ReleaseStockRequest, gaea.MedicamentStock.ReleaseStockResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReleaseStock"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.ReleaseStockRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.ReleaseStockResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("ReleaseStock"))
              .build();
        }
      }
    }
    return getReleaseStockMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentStock.CalculateTotalPriceRequest,
      gaea.MedicamentStock.CalculateTotalPriceResponse> getCalculateTotalPriceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CalculateTotalPrice",
      requestType = gaea.MedicamentStock.CalculateTotalPriceRequest.class,
      responseType = gaea.MedicamentStock.CalculateTotalPriceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentStock.CalculateTotalPriceRequest,
      gaea.MedicamentStock.CalculateTotalPriceResponse> getCalculateTotalPriceMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentStock.CalculateTotalPriceRequest, gaea.MedicamentStock.CalculateTotalPriceResponse> getCalculateTotalPriceMethod;
    if ((getCalculateTotalPriceMethod = MedicamentStockServiceGrpc.getCalculateTotalPriceMethod) == null) {
      synchronized (MedicamentStockServiceGrpc.class) {
        if ((getCalculateTotalPriceMethod = MedicamentStockServiceGrpc.getCalculateTotalPriceMethod) == null) {
          MedicamentStockServiceGrpc.getCalculateTotalPriceMethod = getCalculateTotalPriceMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentStock.CalculateTotalPriceRequest, gaea.MedicamentStock.CalculateTotalPriceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CalculateTotalPrice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.CalculateTotalPriceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentStock.CalculateTotalPriceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentStockServiceMethodDescriptorSupplier("CalculateTotalPrice"))
              .build();
        }
      }
    }
    return getCalculateTotalPriceMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicamentStockServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentStockServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentStockServiceStub>() {
        @java.lang.Override
        public MedicamentStockServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentStockServiceStub(channel, callOptions);
        }
      };
    return MedicamentStockServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicamentStockServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentStockServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentStockServiceBlockingStub>() {
        @java.lang.Override
        public MedicamentStockServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentStockServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicamentStockServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicamentStockServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentStockServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentStockServiceFutureStub>() {
        @java.lang.Override
        public MedicamentStockServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentStockServiceFutureStub(channel, callOptions);
        }
      };
    return MedicamentStockServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicamentStockServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取入库明细列表
     * </pre>
     */
    public void getInboundList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.InboundListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInboundListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取出库明细列表
     * </pre>
     */
    public void getOutboundList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.OutboundListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetOutboundListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取失效明细列表
     * </pre>
     */
    public void getInvalidList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.InvalidListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInvalidListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取库存统计列表
     * </pre>
     */
    public void getStatisticsList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.StatisticsListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStatisticsListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取库存明细详情
     * </pre>
     */
    public void getDetail(gaea.MedicamentStock.DetailRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.DetailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     * 校验药品库存情况
     * </pre>
     */
    public void checkStock(gaea.MedicamentStock.CheckStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.CheckStockResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckStockMethod(), responseObserver);
    }

    /**
     * <pre>
     * 占用库存
     * </pre>
     */
    public void occupyStock(gaea.MedicamentStock.OccupyStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.OccupyStockResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOccupyStockMethod(), responseObserver);
    }

    /**
     * <pre>
     * 释放药品库存占用
     * </pre>
     */
    public void releaseStock(gaea.MedicamentStock.ReleaseStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.ReleaseStockResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReleaseStockMethod(), responseObserver);
    }

    /**
     * <pre>
     * 计算开方时药品总金额
     * </pre>
     */
    public void calculateTotalPrice(gaea.MedicamentStock.CalculateTotalPriceRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.CalculateTotalPriceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCalculateTotalPriceMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetInboundListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.MedicamentStockRequest,
                gaea.MedicamentStock.InboundListResponse>(
                  this, METHODID_GET_INBOUND_LIST)))
          .addMethod(
            getGetOutboundListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.MedicamentStockRequest,
                gaea.MedicamentStock.OutboundListResponse>(
                  this, METHODID_GET_OUTBOUND_LIST)))
          .addMethod(
            getGetInvalidListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.MedicamentStockRequest,
                gaea.MedicamentStock.InvalidListResponse>(
                  this, METHODID_GET_INVALID_LIST)))
          .addMethod(
            getGetStatisticsListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.MedicamentStockRequest,
                gaea.MedicamentStock.StatisticsListResponse>(
                  this, METHODID_GET_STATISTICS_LIST)))
          .addMethod(
            getGetDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.DetailRequest,
                gaea.MedicamentStock.DetailResponse>(
                  this, METHODID_GET_DETAIL)))
          .addMethod(
            getCheckStockMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.CheckStockRequest,
                gaea.MedicamentStock.CheckStockResponse>(
                  this, METHODID_CHECK_STOCK)))
          .addMethod(
            getOccupyStockMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.OccupyStockRequest,
                gaea.MedicamentStock.OccupyStockResponse>(
                  this, METHODID_OCCUPY_STOCK)))
          .addMethod(
            getReleaseStockMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.ReleaseStockRequest,
                gaea.MedicamentStock.ReleaseStockResponse>(
                  this, METHODID_RELEASE_STOCK)))
          .addMethod(
            getCalculateTotalPriceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentStock.CalculateTotalPriceRequest,
                gaea.MedicamentStock.CalculateTotalPriceResponse>(
                  this, METHODID_CALCULATE_TOTAL_PRICE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicamentStockServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicamentStockServiceStub> {
    private MedicamentStockServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentStockServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentStockServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取入库明细列表
     * </pre>
     */
    public void getInboundList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.InboundListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInboundListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取出库明细列表
     * </pre>
     */
    public void getOutboundList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.OutboundListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetOutboundListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取失效明细列表
     * </pre>
     */
    public void getInvalidList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.InvalidListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInvalidListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取库存统计列表
     * </pre>
     */
    public void getStatisticsList(gaea.MedicamentStock.MedicamentStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.StatisticsListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStatisticsListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取库存明细详情
     * </pre>
     */
    public void getDetail(gaea.MedicamentStock.DetailRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.DetailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 校验药品库存情况
     * </pre>
     */
    public void checkStock(gaea.MedicamentStock.CheckStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.CheckStockResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckStockMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 占用库存
     * </pre>
     */
    public void occupyStock(gaea.MedicamentStock.OccupyStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.OccupyStockResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOccupyStockMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 释放药品库存占用
     * </pre>
     */
    public void releaseStock(gaea.MedicamentStock.ReleaseStockRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.ReleaseStockResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReleaseStockMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 计算开方时药品总金额
     * </pre>
     */
    public void calculateTotalPrice(gaea.MedicamentStock.CalculateTotalPriceRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentStock.CalculateTotalPriceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCalculateTotalPriceMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicamentStockServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicamentStockServiceBlockingStub> {
    private MedicamentStockServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentStockServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentStockServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取入库明细列表
     * </pre>
     */
    public gaea.MedicamentStock.InboundListResponse getInboundList(gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInboundListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取出库明细列表
     * </pre>
     */
    public gaea.MedicamentStock.OutboundListResponse getOutboundList(gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetOutboundListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取失效明细列表
     * </pre>
     */
    public gaea.MedicamentStock.InvalidListResponse getInvalidList(gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInvalidListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取库存统计列表
     * </pre>
     */
    public gaea.MedicamentStock.StatisticsListResponse getStatisticsList(gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStatisticsListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取库存明细详情
     * </pre>
     */
    public gaea.MedicamentStock.DetailResponse getDetail(gaea.MedicamentStock.DetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 校验药品库存情况
     * </pre>
     */
    public gaea.MedicamentStock.CheckStockResponse checkStock(gaea.MedicamentStock.CheckStockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckStockMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 占用库存
     * </pre>
     */
    public gaea.MedicamentStock.OccupyStockResponse occupyStock(gaea.MedicamentStock.OccupyStockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOccupyStockMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 释放药品库存占用
     * </pre>
     */
    public gaea.MedicamentStock.ReleaseStockResponse releaseStock(gaea.MedicamentStock.ReleaseStockRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReleaseStockMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 计算开方时药品总金额
     * </pre>
     */
    public gaea.MedicamentStock.CalculateTotalPriceResponse calculateTotalPrice(gaea.MedicamentStock.CalculateTotalPriceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCalculateTotalPriceMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicamentStockServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicamentStockServiceFutureStub> {
    private MedicamentStockServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentStockServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentStockServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取入库明细列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.InboundListResponse> getInboundList(
        gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInboundListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取出库明细列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.OutboundListResponse> getOutboundList(
        gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetOutboundListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取失效明细列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.InvalidListResponse> getInvalidList(
        gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInvalidListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取库存统计列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.StatisticsListResponse> getStatisticsList(
        gaea.MedicamentStock.MedicamentStockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStatisticsListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取库存明细详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.DetailResponse> getDetail(
        gaea.MedicamentStock.DetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 校验药品库存情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.CheckStockResponse> checkStock(
        gaea.MedicamentStock.CheckStockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckStockMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 占用库存
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.OccupyStockResponse> occupyStock(
        gaea.MedicamentStock.OccupyStockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOccupyStockMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 释放药品库存占用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.ReleaseStockResponse> releaseStock(
        gaea.MedicamentStock.ReleaseStockRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReleaseStockMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 计算开方时药品总金额
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentStock.CalculateTotalPriceResponse> calculateTotalPrice(
        gaea.MedicamentStock.CalculateTotalPriceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCalculateTotalPriceMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_INBOUND_LIST = 0;
  private static final int METHODID_GET_OUTBOUND_LIST = 1;
  private static final int METHODID_GET_INVALID_LIST = 2;
  private static final int METHODID_GET_STATISTICS_LIST = 3;
  private static final int METHODID_GET_DETAIL = 4;
  private static final int METHODID_CHECK_STOCK = 5;
  private static final int METHODID_OCCUPY_STOCK = 6;
  private static final int METHODID_RELEASE_STOCK = 7;
  private static final int METHODID_CALCULATE_TOTAL_PRICE = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicamentStockServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicamentStockServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_INBOUND_LIST:
          serviceImpl.getInboundList((gaea.MedicamentStock.MedicamentStockRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.InboundListResponse>) responseObserver);
          break;
        case METHODID_GET_OUTBOUND_LIST:
          serviceImpl.getOutboundList((gaea.MedicamentStock.MedicamentStockRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.OutboundListResponse>) responseObserver);
          break;
        case METHODID_GET_INVALID_LIST:
          serviceImpl.getInvalidList((gaea.MedicamentStock.MedicamentStockRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.InvalidListResponse>) responseObserver);
          break;
        case METHODID_GET_STATISTICS_LIST:
          serviceImpl.getStatisticsList((gaea.MedicamentStock.MedicamentStockRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.StatisticsListResponse>) responseObserver);
          break;
        case METHODID_GET_DETAIL:
          serviceImpl.getDetail((gaea.MedicamentStock.DetailRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.DetailResponse>) responseObserver);
          break;
        case METHODID_CHECK_STOCK:
          serviceImpl.checkStock((gaea.MedicamentStock.CheckStockRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.CheckStockResponse>) responseObserver);
          break;
        case METHODID_OCCUPY_STOCK:
          serviceImpl.occupyStock((gaea.MedicamentStock.OccupyStockRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.OccupyStockResponse>) responseObserver);
          break;
        case METHODID_RELEASE_STOCK:
          serviceImpl.releaseStock((gaea.MedicamentStock.ReleaseStockRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.ReleaseStockResponse>) responseObserver);
          break;
        case METHODID_CALCULATE_TOTAL_PRICE:
          serviceImpl.calculateTotalPrice((gaea.MedicamentStock.CalculateTotalPriceRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentStock.CalculateTotalPriceResponse>) responseObserver);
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

  private static abstract class MedicamentStockServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicamentStockServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.MedicamentStock.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicamentStockService");
    }
  }

  private static final class MedicamentStockServiceFileDescriptorSupplier
      extends MedicamentStockServiceBaseDescriptorSupplier {
    MedicamentStockServiceFileDescriptorSupplier() {}
  }

  private static final class MedicamentStockServiceMethodDescriptorSupplier
      extends MedicamentStockServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicamentStockServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicamentStockServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicamentStockServiceFileDescriptorSupplier())
              .addMethod(getGetInboundListMethod())
              .addMethod(getGetOutboundListMethod())
              .addMethod(getGetInvalidListMethod())
              .addMethod(getGetStatisticsListMethod())
              .addMethod(getGetDetailMethod())
              .addMethod(getCheckStockMethod())
              .addMethod(getOccupyStockMethod())
              .addMethod(getReleaseStockMethod())
              .addMethod(getCalculateTotalPriceMethod())
              .build();
        }
      }
    }
    return result;
  }
}
