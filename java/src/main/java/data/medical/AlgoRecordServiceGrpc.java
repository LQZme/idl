package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 算法记录
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TAlgoRecord.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AlgoRecordServiceGrpc {

  private AlgoRecordServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.AlgoRecordService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTAlgoRecord",
      requestType = data.medical.AlgoRecord.GetTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.TAlgoRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest, data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod;
    if ((getGetTAlgoRecordMethod = AlgoRecordServiceGrpc.getGetTAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getGetTAlgoRecordMethod = AlgoRecordServiceGrpc.getGetTAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getGetTAlgoRecordMethod = getGetTAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.GetTAlgoRecordRequest, data.medical.AlgoRecord.TAlgoRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.GetTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.TAlgoRecord.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("GetTAlgoRecord"))
              .build();
        }
      }
    }
    return getGetTAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.CreateTAlgoRecordRequest,
      data.medical.AlgoRecord.CreateTAlgoRecordResponse> getCreateTAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTAlgoRecord",
      requestType = data.medical.AlgoRecord.CreateTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.CreateTAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.CreateTAlgoRecordRequest,
      data.medical.AlgoRecord.CreateTAlgoRecordResponse> getCreateTAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.CreateTAlgoRecordRequest, data.medical.AlgoRecord.CreateTAlgoRecordResponse> getCreateTAlgoRecordMethod;
    if ((getCreateTAlgoRecordMethod = AlgoRecordServiceGrpc.getCreateTAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getCreateTAlgoRecordMethod = AlgoRecordServiceGrpc.getCreateTAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getCreateTAlgoRecordMethod = getCreateTAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.CreateTAlgoRecordRequest, data.medical.AlgoRecord.CreateTAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.CreateTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.CreateTAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("CreateTAlgoRecord"))
              .build();
        }
      }
    }
    return getCreateTAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.UpdateTAlgoRecordRequest,
      data.medical.AlgoRecord.UpdateTAlgoRecordResponse> getUpdateTAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTAlgoRecord",
      requestType = data.medical.AlgoRecord.UpdateTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.UpdateTAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.UpdateTAlgoRecordRequest,
      data.medical.AlgoRecord.UpdateTAlgoRecordResponse> getUpdateTAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.UpdateTAlgoRecordRequest, data.medical.AlgoRecord.UpdateTAlgoRecordResponse> getUpdateTAlgoRecordMethod;
    if ((getUpdateTAlgoRecordMethod = AlgoRecordServiceGrpc.getUpdateTAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getUpdateTAlgoRecordMethod = AlgoRecordServiceGrpc.getUpdateTAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getUpdateTAlgoRecordMethod = getUpdateTAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.UpdateTAlgoRecordRequest, data.medical.AlgoRecord.UpdateTAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.UpdateTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.UpdateTAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("UpdateTAlgoRecord"))
              .build();
        }
      }
    }
    return getUpdateTAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.QueryTAlgoRecordRequest,
      data.medical.AlgoRecord.ListAlgoRecordResponse> getQueryTAlgoRecordInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTAlgoRecordInfo",
      requestType = data.medical.AlgoRecord.QueryTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.ListAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.QueryTAlgoRecordRequest,
      data.medical.AlgoRecord.ListAlgoRecordResponse> getQueryTAlgoRecordInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.QueryTAlgoRecordRequest, data.medical.AlgoRecord.ListAlgoRecordResponse> getQueryTAlgoRecordInfoMethod;
    if ((getQueryTAlgoRecordInfoMethod = AlgoRecordServiceGrpc.getQueryTAlgoRecordInfoMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getQueryTAlgoRecordInfoMethod = AlgoRecordServiceGrpc.getQueryTAlgoRecordInfoMethod) == null) {
          AlgoRecordServiceGrpc.getQueryTAlgoRecordInfoMethod = getQueryTAlgoRecordInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.QueryTAlgoRecordRequest, data.medical.AlgoRecord.ListAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTAlgoRecordInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.QueryTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.ListAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("QueryTAlgoRecordInfo"))
              .build();
        }
      }
    }
    return getQueryTAlgoRecordInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest,
      data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> getReceiveFaceV2TAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReceiveFaceV2TAlgoRecord",
      requestType = data.medical.AlgoRecord.ReceiveTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.ReceiveTAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest,
      data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> getReceiveFaceV2TAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest, data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> getReceiveFaceV2TAlgoRecordMethod;
    if ((getReceiveFaceV2TAlgoRecordMethod = AlgoRecordServiceGrpc.getReceiveFaceV2TAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getReceiveFaceV2TAlgoRecordMethod = AlgoRecordServiceGrpc.getReceiveFaceV2TAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getReceiveFaceV2TAlgoRecordMethod = getReceiveFaceV2TAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest, data.medical.AlgoRecord.ReceiveTAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReceiveFaceV2TAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.ReceiveTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.ReceiveTAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("ReceiveFaceV2TAlgoRecord"))
              .build();
        }
      }
    }
    return getReceiveFaceV2TAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest,
      data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> getReceiveBodyV2TAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReceiveBodyV2TAlgoRecord",
      requestType = data.medical.AlgoRecord.ReceiveTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.ReceiveTAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest,
      data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> getReceiveBodyV2TAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest, data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> getReceiveBodyV2TAlgoRecordMethod;
    if ((getReceiveBodyV2TAlgoRecordMethod = AlgoRecordServiceGrpc.getReceiveBodyV2TAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getReceiveBodyV2TAlgoRecordMethod = AlgoRecordServiceGrpc.getReceiveBodyV2TAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getReceiveBodyV2TAlgoRecordMethod = getReceiveBodyV2TAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.ReceiveTAlgoRecordRequest, data.medical.AlgoRecord.ReceiveTAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReceiveBodyV2TAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.ReceiveTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.ReceiveTAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("ReceiveBodyV2TAlgoRecord"))
              .build();
        }
      }
    }
    return getReceiveBodyV2TAlgoRecordMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AlgoRecordServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceStub>() {
        @java.lang.Override
        public AlgoRecordServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AlgoRecordServiceStub(channel, callOptions);
        }
      };
    return AlgoRecordServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AlgoRecordServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceBlockingStub>() {
        @java.lang.Override
        public AlgoRecordServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AlgoRecordServiceBlockingStub(channel, callOptions);
        }
      };
    return AlgoRecordServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AlgoRecordServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceFutureStub>() {
        @java.lang.Override
        public AlgoRecordServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AlgoRecordServiceFutureStub(channel, callOptions);
        }
      };
    return AlgoRecordServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static abstract class AlgoRecordServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public void getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public void createTAlgoRecord(data.medical.AlgoRecord.CreateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CreateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public void updateTAlgoRecord(data.medical.AlgoRecord.UpdateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.UpdateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public void queryTAlgoRecordInfo(data.medical.AlgoRecord.QueryTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ListAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTAlgoRecordInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 接收头面2.0算法推送数据
     * </pre>
     */
    public void receiveFaceV2TAlgoRecord(data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReceiveFaceV2TAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 接收全身2.0算法推送数据
     * </pre>
     */
    public void receiveBodyV2TAlgoRecord(data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReceiveBodyV2TAlgoRecordMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.GetTAlgoRecordRequest,
                data.medical.AlgoRecord.TAlgoRecord>(
                  this, METHODID_GET_TALGO_RECORD)))
          .addMethod(
            getCreateTAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.CreateTAlgoRecordRequest,
                data.medical.AlgoRecord.CreateTAlgoRecordResponse>(
                  this, METHODID_CREATE_TALGO_RECORD)))
          .addMethod(
            getUpdateTAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.UpdateTAlgoRecordRequest,
                data.medical.AlgoRecord.UpdateTAlgoRecordResponse>(
                  this, METHODID_UPDATE_TALGO_RECORD)))
          .addMethod(
            getQueryTAlgoRecordInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.QueryTAlgoRecordRequest,
                data.medical.AlgoRecord.ListAlgoRecordResponse>(
                  this, METHODID_QUERY_TALGO_RECORD_INFO)))
          .addMethod(
            getReceiveFaceV2TAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.ReceiveTAlgoRecordRequest,
                data.medical.AlgoRecord.ReceiveTAlgoRecordResponse>(
                  this, METHODID_RECEIVE_FACE_V2TALGO_RECORD)))
          .addMethod(
            getReceiveBodyV2TAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.ReceiveTAlgoRecordRequest,
                data.medical.AlgoRecord.ReceiveTAlgoRecordResponse>(
                  this, METHODID_RECEIVE_BODY_V2TALGO_RECORD)))
          .build();
    }
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static final class AlgoRecordServiceStub extends io.grpc.stub.AbstractAsyncStub<AlgoRecordServiceStub> {
    private AlgoRecordServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AlgoRecordServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AlgoRecordServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public void getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public void createTAlgoRecord(data.medical.AlgoRecord.CreateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CreateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public void updateTAlgoRecord(data.medical.AlgoRecord.UpdateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.UpdateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public void queryTAlgoRecordInfo(data.medical.AlgoRecord.QueryTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ListAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTAlgoRecordInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 接收头面2.0算法推送数据
     * </pre>
     */
    public void receiveFaceV2TAlgoRecord(data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReceiveFaceV2TAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 接收全身2.0算法推送数据
     * </pre>
     */
    public void receiveBodyV2TAlgoRecord(data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReceiveBodyV2TAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static final class AlgoRecordServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AlgoRecordServiceBlockingStub> {
    private AlgoRecordServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AlgoRecordServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AlgoRecordServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public data.medical.AlgoRecord.TAlgoRecord getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public data.medical.AlgoRecord.CreateTAlgoRecordResponse createTAlgoRecord(data.medical.AlgoRecord.CreateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public data.medical.AlgoRecord.UpdateTAlgoRecordResponse updateTAlgoRecord(data.medical.AlgoRecord.UpdateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public data.medical.AlgoRecord.ListAlgoRecordResponse queryTAlgoRecordInfo(data.medical.AlgoRecord.QueryTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTAlgoRecordInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 接收头面2.0算法推送数据
     * </pre>
     */
    public data.medical.AlgoRecord.ReceiveTAlgoRecordResponse receiveFaceV2TAlgoRecord(data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReceiveFaceV2TAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 接收全身2.0算法推送数据
     * </pre>
     */
    public data.medical.AlgoRecord.ReceiveTAlgoRecordResponse receiveBodyV2TAlgoRecord(data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReceiveBodyV2TAlgoRecordMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static final class AlgoRecordServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AlgoRecordServiceFutureStub> {
    private AlgoRecordServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AlgoRecordServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AlgoRecordServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.TAlgoRecord> getTAlgoRecord(
        data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.CreateTAlgoRecordResponse> createTAlgoRecord(
        data.medical.AlgoRecord.CreateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.UpdateTAlgoRecordResponse> updateTAlgoRecord(
        data.medical.AlgoRecord.UpdateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.ListAlgoRecordResponse> queryTAlgoRecordInfo(
        data.medical.AlgoRecord.QueryTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTAlgoRecordInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 接收头面2.0算法推送数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> receiveFaceV2TAlgoRecord(
        data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReceiveFaceV2TAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 接收全身2.0算法推送数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse> receiveBodyV2TAlgoRecord(
        data.medical.AlgoRecord.ReceiveTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReceiveBodyV2TAlgoRecordMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TALGO_RECORD = 0;
  private static final int METHODID_CREATE_TALGO_RECORD = 1;
  private static final int METHODID_UPDATE_TALGO_RECORD = 2;
  private static final int METHODID_QUERY_TALGO_RECORD_INFO = 3;
  private static final int METHODID_RECEIVE_FACE_V2TALGO_RECORD = 4;
  private static final int METHODID_RECEIVE_BODY_V2TALGO_RECORD = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AlgoRecordServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AlgoRecordServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TALGO_RECORD:
          serviceImpl.getTAlgoRecord((data.medical.AlgoRecord.GetTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord>) responseObserver);
          break;
        case METHODID_CREATE_TALGO_RECORD:
          serviceImpl.createTAlgoRecord((data.medical.AlgoRecord.CreateTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CreateTAlgoRecordResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TALGO_RECORD:
          serviceImpl.updateTAlgoRecord((data.medical.AlgoRecord.UpdateTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.UpdateTAlgoRecordResponse>) responseObserver);
          break;
        case METHODID_QUERY_TALGO_RECORD_INFO:
          serviceImpl.queryTAlgoRecordInfo((data.medical.AlgoRecord.QueryTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ListAlgoRecordResponse>) responseObserver);
          break;
        case METHODID_RECEIVE_FACE_V2TALGO_RECORD:
          serviceImpl.receiveFaceV2TAlgoRecord((data.medical.AlgoRecord.ReceiveTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse>) responseObserver);
          break;
        case METHODID_RECEIVE_BODY_V2TALGO_RECORD:
          serviceImpl.receiveBodyV2TAlgoRecord((data.medical.AlgoRecord.ReceiveTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ReceiveTAlgoRecordResponse>) responseObserver);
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

  private static abstract class AlgoRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AlgoRecordServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.AlgoRecord.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AlgoRecordService");
    }
  }

  private static final class AlgoRecordServiceFileDescriptorSupplier
      extends AlgoRecordServiceBaseDescriptorSupplier {
    AlgoRecordServiceFileDescriptorSupplier() {}
  }

  private static final class AlgoRecordServiceMethodDescriptorSupplier
      extends AlgoRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AlgoRecordServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AlgoRecordServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AlgoRecordServiceFileDescriptorSupplier())
              .addMethod(getGetTAlgoRecordMethod())
              .addMethod(getCreateTAlgoRecordMethod())
              .addMethod(getUpdateTAlgoRecordMethod())
              .addMethod(getQueryTAlgoRecordInfoMethod())
              .addMethod(getReceiveFaceV2TAlgoRecordMethod())
              .addMethod(getReceiveBodyV2TAlgoRecordMethod())
              .build();
        }
      }
    }
    return result;
  }
}
