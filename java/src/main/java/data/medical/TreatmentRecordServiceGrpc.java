package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-治疗记录
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TTreatmentRecord.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TreatmentRecordServiceGrpc {

  private TreatmentRecordServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.TreatmentRecordService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.TreatmentRecord.GetTTreatmentRecordRequest,
      data.medical.TreatmentRecord.TTreatmentRecord> getGetTTreatmentRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTTreatmentRecord",
      requestType = data.medical.TreatmentRecord.GetTTreatmentRecordRequest.class,
      responseType = data.medical.TreatmentRecord.TTreatmentRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TreatmentRecord.GetTTreatmentRecordRequest,
      data.medical.TreatmentRecord.TTreatmentRecord> getGetTTreatmentRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.TreatmentRecord.GetTTreatmentRecordRequest, data.medical.TreatmentRecord.TTreatmentRecord> getGetTTreatmentRecordMethod;
    if ((getGetTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getGetTTreatmentRecordMethod) == null) {
      synchronized (TreatmentRecordServiceGrpc.class) {
        if ((getGetTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getGetTTreatmentRecordMethod) == null) {
          TreatmentRecordServiceGrpc.getGetTTreatmentRecordMethod = getGetTTreatmentRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.TreatmentRecord.GetTTreatmentRecordRequest, data.medical.TreatmentRecord.TTreatmentRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTTreatmentRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.GetTTreatmentRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.TTreatmentRecord.getDefaultInstance()))
              .setSchemaDescriptor(new TreatmentRecordServiceMethodDescriptorSupplier("GetTTreatmentRecord"))
              .build();
        }
      }
    }
    return getGetTTreatmentRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TreatmentRecord.TTreatmentRecord,
      data.medical.TreatmentRecord.CreateTTreatmentRecordResponse> getCreateTTreatmentRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTTreatmentRecord",
      requestType = data.medical.TreatmentRecord.TTreatmentRecord.class,
      responseType = data.medical.TreatmentRecord.CreateTTreatmentRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TreatmentRecord.TTreatmentRecord,
      data.medical.TreatmentRecord.CreateTTreatmentRecordResponse> getCreateTTreatmentRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.TreatmentRecord.TTreatmentRecord, data.medical.TreatmentRecord.CreateTTreatmentRecordResponse> getCreateTTreatmentRecordMethod;
    if ((getCreateTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getCreateTTreatmentRecordMethod) == null) {
      synchronized (TreatmentRecordServiceGrpc.class) {
        if ((getCreateTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getCreateTTreatmentRecordMethod) == null) {
          TreatmentRecordServiceGrpc.getCreateTTreatmentRecordMethod = getCreateTTreatmentRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.TreatmentRecord.TTreatmentRecord, data.medical.TreatmentRecord.CreateTTreatmentRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTTreatmentRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.TTreatmentRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.CreateTTreatmentRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TreatmentRecordServiceMethodDescriptorSupplier("CreateTTreatmentRecord"))
              .build();
        }
      }
    }
    return getCreateTTreatmentRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TreatmentRecord.TTreatmentRecord,
      data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse> getUpdateTTreatmentRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTTreatmentRecord",
      requestType = data.medical.TreatmentRecord.TTreatmentRecord.class,
      responseType = data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TreatmentRecord.TTreatmentRecord,
      data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse> getUpdateTTreatmentRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.TreatmentRecord.TTreatmentRecord, data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse> getUpdateTTreatmentRecordMethod;
    if ((getUpdateTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getUpdateTTreatmentRecordMethod) == null) {
      synchronized (TreatmentRecordServiceGrpc.class) {
        if ((getUpdateTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getUpdateTTreatmentRecordMethod) == null) {
          TreatmentRecordServiceGrpc.getUpdateTTreatmentRecordMethod = getUpdateTTreatmentRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.TreatmentRecord.TTreatmentRecord, data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTTreatmentRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.TTreatmentRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TreatmentRecordServiceMethodDescriptorSupplier("UpdateTTreatmentRecord"))
              .build();
        }
      }
    }
    return getUpdateTTreatmentRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TreatmentRecord.QueryTTreatmentRecordRequest,
      data.medical.TreatmentRecord.ListTreatmentRecordResponse> getQueryTTreatmentRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTTreatmentRecord",
      requestType = data.medical.TreatmentRecord.QueryTTreatmentRecordRequest.class,
      responseType = data.medical.TreatmentRecord.ListTreatmentRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TreatmentRecord.QueryTTreatmentRecordRequest,
      data.medical.TreatmentRecord.ListTreatmentRecordResponse> getQueryTTreatmentRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.TreatmentRecord.QueryTTreatmentRecordRequest, data.medical.TreatmentRecord.ListTreatmentRecordResponse> getQueryTTreatmentRecordMethod;
    if ((getQueryTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getQueryTTreatmentRecordMethod) == null) {
      synchronized (TreatmentRecordServiceGrpc.class) {
        if ((getQueryTTreatmentRecordMethod = TreatmentRecordServiceGrpc.getQueryTTreatmentRecordMethod) == null) {
          TreatmentRecordServiceGrpc.getQueryTTreatmentRecordMethod = getQueryTTreatmentRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.TreatmentRecord.QueryTTreatmentRecordRequest, data.medical.TreatmentRecord.ListTreatmentRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTTreatmentRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.QueryTTreatmentRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.ListTreatmentRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TreatmentRecordServiceMethodDescriptorSupplier("QueryTTreatmentRecord"))
              .build();
        }
      }
    }
    return getQueryTTreatmentRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TreatmentRecord.treatmentRequest,
      data.medical.TreatmentRecord.treatmentResponse> getSubTreatmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "subTreatment",
      requestType = data.medical.TreatmentRecord.treatmentRequest.class,
      responseType = data.medical.TreatmentRecord.treatmentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<data.medical.TreatmentRecord.treatmentRequest,
      data.medical.TreatmentRecord.treatmentResponse> getSubTreatmentMethod() {
    io.grpc.MethodDescriptor<data.medical.TreatmentRecord.treatmentRequest, data.medical.TreatmentRecord.treatmentResponse> getSubTreatmentMethod;
    if ((getSubTreatmentMethod = TreatmentRecordServiceGrpc.getSubTreatmentMethod) == null) {
      synchronized (TreatmentRecordServiceGrpc.class) {
        if ((getSubTreatmentMethod = TreatmentRecordServiceGrpc.getSubTreatmentMethod) == null) {
          TreatmentRecordServiceGrpc.getSubTreatmentMethod = getSubTreatmentMethod =
              io.grpc.MethodDescriptor.<data.medical.TreatmentRecord.treatmentRequest, data.medical.TreatmentRecord.treatmentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "subTreatment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.treatmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TreatmentRecord.treatmentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TreatmentRecordServiceMethodDescriptorSupplier("subTreatment"))
              .build();
        }
      }
    }
    return getSubTreatmentMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TreatmentRecordServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TreatmentRecordServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TreatmentRecordServiceStub>() {
        @java.lang.Override
        public TreatmentRecordServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TreatmentRecordServiceStub(channel, callOptions);
        }
      };
    return TreatmentRecordServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TreatmentRecordServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TreatmentRecordServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TreatmentRecordServiceBlockingStub>() {
        @java.lang.Override
        public TreatmentRecordServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TreatmentRecordServiceBlockingStub(channel, callOptions);
        }
      };
    return TreatmentRecordServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TreatmentRecordServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TreatmentRecordServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TreatmentRecordServiceFutureStub>() {
        @java.lang.Override
        public TreatmentRecordServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TreatmentRecordServiceFutureStub(channel, callOptions);
        }
      };
    return TreatmentRecordServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-治疗记录
   * </pre>
   */
  public static abstract class TreatmentRecordServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id查新
     * </pre>
     */
    public void getTTreatmentRecord(data.medical.TreatmentRecord.GetTTreatmentRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.TTreatmentRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTTreatmentRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加治疗记录数据
     * </pre>
     */
    public void createTTreatmentRecord(data.medical.TreatmentRecord.TTreatmentRecord request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.CreateTTreatmentRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTTreatmentRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新治疗记录数据
     * </pre>
     */
    public void updateTTreatmentRecord(data.medical.TreatmentRecord.TTreatmentRecord request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTTreatmentRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询治疗记录数据
     * </pre>
     */
    public void queryTTreatmentRecord(data.medical.TreatmentRecord.QueryTTreatmentRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.ListTreatmentRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTTreatmentRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public void subTreatment(data.medical.TreatmentRecord.treatmentRequest request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.treatmentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubTreatmentMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTTreatmentRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TreatmentRecord.GetTTreatmentRecordRequest,
                data.medical.TreatmentRecord.TTreatmentRecord>(
                  this, METHODID_GET_TTREATMENT_RECORD)))
          .addMethod(
            getCreateTTreatmentRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TreatmentRecord.TTreatmentRecord,
                data.medical.TreatmentRecord.CreateTTreatmentRecordResponse>(
                  this, METHODID_CREATE_TTREATMENT_RECORD)))
          .addMethod(
            getUpdateTTreatmentRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TreatmentRecord.TTreatmentRecord,
                data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse>(
                  this, METHODID_UPDATE_TTREATMENT_RECORD)))
          .addMethod(
            getQueryTTreatmentRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TreatmentRecord.QueryTTreatmentRecordRequest,
                data.medical.TreatmentRecord.ListTreatmentRecordResponse>(
                  this, METHODID_QUERY_TTREATMENT_RECORD)))
          .addMethod(
            getSubTreatmentMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                data.medical.TreatmentRecord.treatmentRequest,
                data.medical.TreatmentRecord.treatmentResponse>(
                  this, METHODID_SUB_TREATMENT)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-治疗记录
   * </pre>
   */
  public static final class TreatmentRecordServiceStub extends io.grpc.stub.AbstractAsyncStub<TreatmentRecordServiceStub> {
    private TreatmentRecordServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TreatmentRecordServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TreatmentRecordServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id查新
     * </pre>
     */
    public void getTTreatmentRecord(data.medical.TreatmentRecord.GetTTreatmentRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.TTreatmentRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTTreatmentRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加治疗记录数据
     * </pre>
     */
    public void createTTreatmentRecord(data.medical.TreatmentRecord.TTreatmentRecord request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.CreateTTreatmentRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTTreatmentRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新治疗记录数据
     * </pre>
     */
    public void updateTTreatmentRecord(data.medical.TreatmentRecord.TTreatmentRecord request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTTreatmentRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询治疗记录数据
     * </pre>
     */
    public void queryTTreatmentRecord(data.medical.TreatmentRecord.QueryTTreatmentRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.ListTreatmentRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTTreatmentRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public void subTreatment(data.medical.TreatmentRecord.treatmentRequest request,
        io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.treatmentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubTreatmentMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-治疗记录
   * </pre>
   */
  public static final class TreatmentRecordServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TreatmentRecordServiceBlockingStub> {
    private TreatmentRecordServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TreatmentRecordServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TreatmentRecordServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id查新
     * </pre>
     */
    public data.medical.TreatmentRecord.TTreatmentRecord getTTreatmentRecord(data.medical.TreatmentRecord.GetTTreatmentRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTTreatmentRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加治疗记录数据
     * </pre>
     */
    public data.medical.TreatmentRecord.CreateTTreatmentRecordResponse createTTreatmentRecord(data.medical.TreatmentRecord.TTreatmentRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTTreatmentRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新治疗记录数据
     * </pre>
     */
    public data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse updateTTreatmentRecord(data.medical.TreatmentRecord.TTreatmentRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTTreatmentRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询治疗记录数据
     * </pre>
     */
    public data.medical.TreatmentRecord.ListTreatmentRecordResponse queryTTreatmentRecord(data.medical.TreatmentRecord.QueryTTreatmentRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTTreatmentRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public java.util.Iterator<data.medical.TreatmentRecord.treatmentResponse> subTreatment(
        data.medical.TreatmentRecord.treatmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubTreatmentMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-治疗记录
   * </pre>
   */
  public static final class TreatmentRecordServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TreatmentRecordServiceFutureStub> {
    private TreatmentRecordServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TreatmentRecordServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TreatmentRecordServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id查新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.TreatmentRecord.TTreatmentRecord> getTTreatmentRecord(
        data.medical.TreatmentRecord.GetTTreatmentRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTTreatmentRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加治疗记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.TreatmentRecord.CreateTTreatmentRecordResponse> createTTreatmentRecord(
        data.medical.TreatmentRecord.TTreatmentRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTTreatmentRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新治疗记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse> updateTTreatmentRecord(
        data.medical.TreatmentRecord.TTreatmentRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTTreatmentRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询治疗记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.TreatmentRecord.ListTreatmentRecordResponse> queryTTreatmentRecord(
        data.medical.TreatmentRecord.QueryTTreatmentRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTTreatmentRecordMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TTREATMENT_RECORD = 0;
  private static final int METHODID_CREATE_TTREATMENT_RECORD = 1;
  private static final int METHODID_UPDATE_TTREATMENT_RECORD = 2;
  private static final int METHODID_QUERY_TTREATMENT_RECORD = 3;
  private static final int METHODID_SUB_TREATMENT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TreatmentRecordServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TreatmentRecordServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TTREATMENT_RECORD:
          serviceImpl.getTTreatmentRecord((data.medical.TreatmentRecord.GetTTreatmentRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.TTreatmentRecord>) responseObserver);
          break;
        case METHODID_CREATE_TTREATMENT_RECORD:
          serviceImpl.createTTreatmentRecord((data.medical.TreatmentRecord.TTreatmentRecord) request,
              (io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.CreateTTreatmentRecordResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TTREATMENT_RECORD:
          serviceImpl.updateTTreatmentRecord((data.medical.TreatmentRecord.TTreatmentRecord) request,
              (io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.UpdateTTreatmentRecordResponse>) responseObserver);
          break;
        case METHODID_QUERY_TTREATMENT_RECORD:
          serviceImpl.queryTTreatmentRecord((data.medical.TreatmentRecord.QueryTTreatmentRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.ListTreatmentRecordResponse>) responseObserver);
          break;
        case METHODID_SUB_TREATMENT:
          serviceImpl.subTreatment((data.medical.TreatmentRecord.treatmentRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.TreatmentRecord.treatmentResponse>) responseObserver);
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

  private static abstract class TreatmentRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TreatmentRecordServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.TreatmentRecord.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TreatmentRecordService");
    }
  }

  private static final class TreatmentRecordServiceFileDescriptorSupplier
      extends TreatmentRecordServiceBaseDescriptorSupplier {
    TreatmentRecordServiceFileDescriptorSupplier() {}
  }

  private static final class TreatmentRecordServiceMethodDescriptorSupplier
      extends TreatmentRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TreatmentRecordServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TreatmentRecordServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TreatmentRecordServiceFileDescriptorSupplier())
              .addMethod(getGetTTreatmentRecordMethod())
              .addMethod(getCreateTTreatmentRecordMethod())
              .addMethod(getUpdateTTreatmentRecordMethod())
              .addMethod(getQueryTTreatmentRecordMethod())
              .addMethod(getSubTreatmentMethod())
              .build();
        }
      }
    }
    return result;
  }
}
