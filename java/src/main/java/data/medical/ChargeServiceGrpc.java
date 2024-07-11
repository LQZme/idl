package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *收费管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/Charge.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ChargeServiceGrpc {

  private ChargeServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.ChargeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.GetTChargeRequest,
      data.medical.Charge.TCharge> getGetTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTCharge",
      requestType = data.medical.Charge.GetTChargeRequest.class,
      responseType = data.medical.Charge.TCharge.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.GetTChargeRequest,
      data.medical.Charge.TCharge> getGetTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.GetTChargeRequest, data.medical.Charge.TCharge> getGetTChargeMethod;
    if ((getGetTChargeMethod = ChargeServiceGrpc.getGetTChargeMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getGetTChargeMethod = ChargeServiceGrpc.getGetTChargeMethod) == null) {
          ChargeServiceGrpc.getGetTChargeMethod = getGetTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.GetTChargeRequest, data.medical.Charge.TCharge>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.GetTChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.TCharge.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("GetTCharge"))
              .build();
        }
      }
    }
    return getGetTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.TCharge,
      data.medical.Charge.ChargeResponse> getCreateTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTCharge",
      requestType = data.medical.Charge.TCharge.class,
      responseType = data.medical.Charge.ChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.TCharge,
      data.medical.Charge.ChargeResponse> getCreateTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.TCharge, data.medical.Charge.ChargeResponse> getCreateTChargeMethod;
    if ((getCreateTChargeMethod = ChargeServiceGrpc.getCreateTChargeMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getCreateTChargeMethod = ChargeServiceGrpc.getCreateTChargeMethod) == null) {
          ChargeServiceGrpc.getCreateTChargeMethod = getCreateTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.TCharge, data.medical.Charge.ChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.TCharge.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("CreateTCharge"))
              .build();
        }
      }
    }
    return getCreateTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest,
      data.medical.Charge.ChargeResponse> getCreateTChargeListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTChargeList",
      requestType = data.medical.Charge.ListChargeRequest.class,
      responseType = data.medical.Charge.ChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest,
      data.medical.Charge.ChargeResponse> getCreateTChargeListMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest, data.medical.Charge.ChargeResponse> getCreateTChargeListMethod;
    if ((getCreateTChargeListMethod = ChargeServiceGrpc.getCreateTChargeListMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getCreateTChargeListMethod = ChargeServiceGrpc.getCreateTChargeListMethod) == null) {
          ChargeServiceGrpc.getCreateTChargeListMethod = getCreateTChargeListMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.ListChargeRequest, data.medical.Charge.ChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTChargeList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ListChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("CreateTChargeList"))
              .build();
        }
      }
    }
    return getCreateTChargeListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest,
      data.medical.Charge.ChargeResponse> getPaymentTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PaymentTCharge",
      requestType = data.medical.Charge.ListChargeRequest.class,
      responseType = data.medical.Charge.ChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest,
      data.medical.Charge.ChargeResponse> getPaymentTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest, data.medical.Charge.ChargeResponse> getPaymentTChargeMethod;
    if ((getPaymentTChargeMethod = ChargeServiceGrpc.getPaymentTChargeMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getPaymentTChargeMethod = ChargeServiceGrpc.getPaymentTChargeMethod) == null) {
          ChargeServiceGrpc.getPaymentTChargeMethod = getPaymentTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.ListChargeRequest, data.medical.Charge.ChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PaymentTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ListChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("PaymentTCharge"))
              .build();
        }
      }
    }
    return getPaymentTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.QueryTChargeRequest,
      data.medical.Charge.ListChargeResponse> getQueryTChargeInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTChargeInfo",
      requestType = data.medical.Charge.QueryTChargeRequest.class,
      responseType = data.medical.Charge.ListChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.QueryTChargeRequest,
      data.medical.Charge.ListChargeResponse> getQueryTChargeInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.QueryTChargeRequest, data.medical.Charge.ListChargeResponse> getQueryTChargeInfoMethod;
    if ((getQueryTChargeInfoMethod = ChargeServiceGrpc.getQueryTChargeInfoMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getQueryTChargeInfoMethod = ChargeServiceGrpc.getQueryTChargeInfoMethod) == null) {
          ChargeServiceGrpc.getQueryTChargeInfoMethod = getQueryTChargeInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.QueryTChargeRequest, data.medical.Charge.ListChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTChargeInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.QueryTChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ListChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("QueryTChargeInfo"))
              .build();
        }
      }
    }
    return getQueryTChargeInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.RefundsRequest,
      data.medical.Charge.ChargeResponse> getRefundsTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefundsTCharge",
      requestType = data.medical.Charge.RefundsRequest.class,
      responseType = data.medical.Charge.ChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.RefundsRequest,
      data.medical.Charge.ChargeResponse> getRefundsTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.RefundsRequest, data.medical.Charge.ChargeResponse> getRefundsTChargeMethod;
    if ((getRefundsTChargeMethod = ChargeServiceGrpc.getRefundsTChargeMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getRefundsTChargeMethod = ChargeServiceGrpc.getRefundsTChargeMethod) == null) {
          ChargeServiceGrpc.getRefundsTChargeMethod = getRefundsTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.RefundsRequest, data.medical.Charge.ChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefundsTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.RefundsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("RefundsTCharge"))
              .build();
        }
      }
    }
    return getRefundsTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.OutputTChargeRequest,
      data.medical.Charge.OutputResponse> getOutputTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "outputTCharge",
      requestType = data.medical.Charge.OutputTChargeRequest.class,
      responseType = data.medical.Charge.OutputResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.OutputTChargeRequest,
      data.medical.Charge.OutputResponse> getOutputTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.OutputTChargeRequest, data.medical.Charge.OutputResponse> getOutputTChargeMethod;
    if ((getOutputTChargeMethod = ChargeServiceGrpc.getOutputTChargeMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getOutputTChargeMethod = ChargeServiceGrpc.getOutputTChargeMethod) == null) {
          ChargeServiceGrpc.getOutputTChargeMethod = getOutputTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.OutputTChargeRequest, data.medical.Charge.OutputResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "outputTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.OutputTChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.OutputResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("outputTCharge"))
              .build();
        }
      }
    }
    return getOutputTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.thirdRequest,
      data.medical.Charge.ListChargeRequest> getGetTChargeByThirdIdsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTChargeByThirdIds",
      requestType = data.medical.Charge.thirdRequest.class,
      responseType = data.medical.Charge.ListChargeRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.thirdRequest,
      data.medical.Charge.ListChargeRequest> getGetTChargeByThirdIdsMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.thirdRequest, data.medical.Charge.ListChargeRequest> getGetTChargeByThirdIdsMethod;
    if ((getGetTChargeByThirdIdsMethod = ChargeServiceGrpc.getGetTChargeByThirdIdsMethod) == null) {
      synchronized (ChargeServiceGrpc.class) {
        if ((getGetTChargeByThirdIdsMethod = ChargeServiceGrpc.getGetTChargeByThirdIdsMethod) == null) {
          ChargeServiceGrpc.getGetTChargeByThirdIdsMethod = getGetTChargeByThirdIdsMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.thirdRequest, data.medical.Charge.ListChargeRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTChargeByThirdIds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.thirdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ListChargeRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ChargeServiceMethodDescriptorSupplier("GetTChargeByThirdIds"))
              .build();
        }
      }
    }
    return getGetTChargeByThirdIdsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ChargeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChargeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChargeServiceStub>() {
        @java.lang.Override
        public ChargeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChargeServiceStub(channel, callOptions);
        }
      };
    return ChargeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ChargeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChargeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChargeServiceBlockingStub>() {
        @java.lang.Override
        public ChargeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChargeServiceBlockingStub(channel, callOptions);
        }
      };
    return ChargeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ChargeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ChargeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ChargeServiceFutureStub>() {
        @java.lang.Override
        public ChargeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ChargeServiceFutureStub(channel, callOptions);
        }
      };
    return ChargeServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *收费管理
   * </pre>
   */
  public static abstract class ChargeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过orderId查询缴费单
     * </pre>
     */
    public void getTCharge(data.medical.Charge.GetTChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.TCharge> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public void createTCharge(data.medical.Charge.TCharge request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     *批量创建收费单
     * </pre>
     */
    public void createTChargeList(data.medical.Charge.ListChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTChargeListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public void paymentTCharge(data.medical.Charge.ListChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPaymentTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 分页查询缴费单
     * </pre>
     */
    public void queryTChargeInfo(data.medical.Charge.QueryTChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTChargeInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public void refundsTCharge(data.medical.Charge.RefundsRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundsTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     *打印凭条
     * </pre>
     */
    public void outputTCharge(data.medical.Charge.OutputTChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.OutputResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOutputTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public void getTChargeByThirdIds(data.medical.Charge.thirdRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTChargeByThirdIdsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.GetTChargeRequest,
                data.medical.Charge.TCharge>(
                  this, METHODID_GET_TCHARGE)))
          .addMethod(
            getCreateTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.TCharge,
                data.medical.Charge.ChargeResponse>(
                  this, METHODID_CREATE_TCHARGE)))
          .addMethod(
            getCreateTChargeListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.ListChargeRequest,
                data.medical.Charge.ChargeResponse>(
                  this, METHODID_CREATE_TCHARGE_LIST)))
          .addMethod(
            getPaymentTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.ListChargeRequest,
                data.medical.Charge.ChargeResponse>(
                  this, METHODID_PAYMENT_TCHARGE)))
          .addMethod(
            getQueryTChargeInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.QueryTChargeRequest,
                data.medical.Charge.ListChargeResponse>(
                  this, METHODID_QUERY_TCHARGE_INFO)))
          .addMethod(
            getRefundsTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.RefundsRequest,
                data.medical.Charge.ChargeResponse>(
                  this, METHODID_REFUNDS_TCHARGE)))
          .addMethod(
            getOutputTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.OutputTChargeRequest,
                data.medical.Charge.OutputResponse>(
                  this, METHODID_OUTPUT_TCHARGE)))
          .addMethod(
            getGetTChargeByThirdIdsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.thirdRequest,
                data.medical.Charge.ListChargeRequest>(
                  this, METHODID_GET_TCHARGE_BY_THIRD_IDS)))
          .build();
    }
  }

  /**
   * <pre>
   *收费管理
   * </pre>
   */
  public static final class ChargeServiceStub extends io.grpc.stub.AbstractAsyncStub<ChargeServiceStub> {
    private ChargeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChargeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChargeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过orderId查询缴费单
     * </pre>
     */
    public void getTCharge(data.medical.Charge.GetTChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.TCharge> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public void createTCharge(data.medical.Charge.TCharge request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *批量创建收费单
     * </pre>
     */
    public void createTChargeList(data.medical.Charge.ListChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTChargeListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public void paymentTCharge(data.medical.Charge.ListChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPaymentTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 分页查询缴费单
     * </pre>
     */
    public void queryTChargeInfo(data.medical.Charge.QueryTChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTChargeInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public void refundsTCharge(data.medical.Charge.RefundsRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefundsTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *打印凭条
     * </pre>
     */
    public void outputTCharge(data.medical.Charge.OutputTChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.OutputResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOutputTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public void getTChargeByThirdIds(data.medical.Charge.thirdRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTChargeByThirdIdsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *收费管理
   * </pre>
   */
  public static final class ChargeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ChargeServiceBlockingStub> {
    private ChargeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChargeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChargeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过orderId查询缴费单
     * </pre>
     */
    public data.medical.Charge.TCharge getTCharge(data.medical.Charge.GetTChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public data.medical.Charge.ChargeResponse createTCharge(data.medical.Charge.TCharge request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *批量创建收费单
     * </pre>
     */
    public data.medical.Charge.ChargeResponse createTChargeList(data.medical.Charge.ListChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTChargeListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public data.medical.Charge.ChargeResponse paymentTCharge(data.medical.Charge.ListChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPaymentTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 分页查询缴费单
     * </pre>
     */
    public data.medical.Charge.ListChargeResponse queryTChargeInfo(data.medical.Charge.QueryTChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTChargeInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public data.medical.Charge.ChargeResponse refundsTCharge(data.medical.Charge.RefundsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefundsTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *打印凭条
     * </pre>
     */
    public data.medical.Charge.OutputResponse outputTCharge(data.medical.Charge.OutputTChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOutputTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public data.medical.Charge.ListChargeRequest getTChargeByThirdIds(data.medical.Charge.thirdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTChargeByThirdIdsMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *收费管理
   * </pre>
   */
  public static final class ChargeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ChargeServiceFutureStub> {
    private ChargeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ChargeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ChargeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过orderId查询缴费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.TCharge> getTCharge(
        data.medical.Charge.GetTChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ChargeResponse> createTCharge(
        data.medical.Charge.TCharge request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *批量创建收费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ChargeResponse> createTChargeList(
        data.medical.Charge.ListChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTChargeListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ChargeResponse> paymentTCharge(
        data.medical.Charge.ListChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPaymentTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 分页查询缴费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ListChargeResponse> queryTChargeInfo(
        data.medical.Charge.QueryTChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTChargeInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ChargeResponse> refundsTCharge(
        data.medical.Charge.RefundsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefundsTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *打印凭条
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.OutputResponse> outputTCharge(
        data.medical.Charge.OutputTChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOutputTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ListChargeRequest> getTChargeByThirdIds(
        data.medical.Charge.thirdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTChargeByThirdIdsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TCHARGE = 0;
  private static final int METHODID_CREATE_TCHARGE = 1;
  private static final int METHODID_CREATE_TCHARGE_LIST = 2;
  private static final int METHODID_PAYMENT_TCHARGE = 3;
  private static final int METHODID_QUERY_TCHARGE_INFO = 4;
  private static final int METHODID_REFUNDS_TCHARGE = 5;
  private static final int METHODID_OUTPUT_TCHARGE = 6;
  private static final int METHODID_GET_TCHARGE_BY_THIRD_IDS = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ChargeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ChargeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TCHARGE:
          serviceImpl.getTCharge((data.medical.Charge.GetTChargeRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.TCharge>) responseObserver);
          break;
        case METHODID_CREATE_TCHARGE:
          serviceImpl.createTCharge((data.medical.Charge.TCharge) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse>) responseObserver);
          break;
        case METHODID_CREATE_TCHARGE_LIST:
          serviceImpl.createTChargeList((data.medical.Charge.ListChargeRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse>) responseObserver);
          break;
        case METHODID_PAYMENT_TCHARGE:
          serviceImpl.paymentTCharge((data.medical.Charge.ListChargeRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse>) responseObserver);
          break;
        case METHODID_QUERY_TCHARGE_INFO:
          serviceImpl.queryTChargeInfo((data.medical.Charge.QueryTChargeRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeResponse>) responseObserver);
          break;
        case METHODID_REFUNDS_TCHARGE:
          serviceImpl.refundsTCharge((data.medical.Charge.RefundsRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse>) responseObserver);
          break;
        case METHODID_OUTPUT_TCHARGE:
          serviceImpl.outputTCharge((data.medical.Charge.OutputTChargeRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.OutputResponse>) responseObserver);
          break;
        case METHODID_GET_TCHARGE_BY_THIRD_IDS:
          serviceImpl.getTChargeByThirdIds((data.medical.Charge.thirdRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeRequest>) responseObserver);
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

  private static abstract class ChargeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ChargeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.Charge.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ChargeService");
    }
  }

  private static final class ChargeServiceFileDescriptorSupplier
      extends ChargeServiceBaseDescriptorSupplier {
    ChargeServiceFileDescriptorSupplier() {}
  }

  private static final class ChargeServiceMethodDescriptorSupplier
      extends ChargeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ChargeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ChargeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ChargeServiceFileDescriptorSupplier())
              .addMethod(getGetTChargeMethod())
              .addMethod(getCreateTChargeMethod())
              .addMethod(getCreateTChargeListMethod())
              .addMethod(getPaymentTChargeMethod())
              .addMethod(getQueryTChargeInfoMethod())
              .addMethod(getRefundsTChargeMethod())
              .addMethod(getOutputTChargeMethod())
              .addMethod(getGetTChargeByThirdIdsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
