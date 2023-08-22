package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-病历概要-医疗费用记录数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordUserMedicalExpense.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordUserMedicalExpenseServiceGrpc {

  private MedicalRecordUserMedicalExpenseServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalRecordUserMedicalExpenseService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getGetTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserMedicalExpense",
      requestType = data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getGetTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getGetTMedicalRecordUserMedicalExpenseMethod;
    if ((getGetTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getGetTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getGetTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getGetTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getGetTMedicalRecordUserMedicalExpenseMethod = getGetTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("GetTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserMedicalExpenseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> getCreateTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordUserMedicalExpense",
      requestType = data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> getCreateTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> getCreateTMedicalRecordUserMedicalExpenseMethod;
    if ((getCreateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getCreateTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getCreateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getCreateTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getCreateTMedicalRecordUserMedicalExpenseMethod = getCreateTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("CreateTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordUserMedicalExpenseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> getUpdateTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordUserMedicalExpense",
      requestType = data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> getUpdateTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> getUpdateTMedicalRecordUserMedicalExpenseMethod;
    if ((getUpdateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getUpdateTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getUpdateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getUpdateTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getUpdateTMedicalRecordUserMedicalExpenseMethod = getUpdateTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("UpdateTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordUserMedicalExpenseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> getQueryTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordUserMedicalExpense",
      requestType = data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest,
      data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> getQueryTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> getQueryTMedicalRecordUserMedicalExpenseMethod;
    if ((getQueryTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getQueryTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getQueryTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getQueryTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getQueryTMedicalRecordUserMedicalExpenseMethod = getQueryTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest, data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("QueryTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordUserMedicalExpenseMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordUserMedicalExpenseServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceStub>() {
        @java.lang.Override
        public MedicalRecordUserMedicalExpenseServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserMedicalExpenseServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordUserMedicalExpenseServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordUserMedicalExpenseServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordUserMedicalExpenseServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserMedicalExpenseServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordUserMedicalExpenseServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordUserMedicalExpenseServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordUserMedicalExpenseServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserMedicalExpenseServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordUserMedicalExpenseServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-病历概要-医疗费用记录数据
   * </pre>
   */
  public static abstract class MedicalRecordUserMedicalExpenseServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取医疗费用记录数据
     * </pre>
     */
    public void getTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加医疗费用记录数据
     * </pre>
     */
    public void createTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新医疗费用记录数据
     * </pre>
     */
    public void updateTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询医疗费用记录数据
     * </pre>
     */
    public void queryTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest,
                data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .addMethod(
            getCreateTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest,
                data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .addMethod(
            getUpdateTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest,
                data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .addMethod(
            getQueryTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest,
                data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-病历概要-医疗费用记录数据
   * </pre>
   */
  public static final class MedicalRecordUserMedicalExpenseServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordUserMedicalExpenseServiceStub> {
    private MedicalRecordUserMedicalExpenseServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserMedicalExpenseServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserMedicalExpenseServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗费用记录数据
     * </pre>
     */
    public void getTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加医疗费用记录数据
     * </pre>
     */
    public void createTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新医疗费用记录数据
     * </pre>
     */
    public void updateTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询医疗费用记录数据
     * </pre>
     */
    public void queryTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-病历概要-医疗费用记录数据
   * </pre>
   */
  public static final class MedicalRecordUserMedicalExpenseServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordUserMedicalExpenseServiceBlockingStub> {
    private MedicalRecordUserMedicalExpenseServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserMedicalExpenseServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserMedicalExpenseServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗费用记录数据
     * </pre>
     */
    public data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense getTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加医疗费用记录数据
     * </pre>
     */
    public data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse createTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新医疗费用记录数据
     * </pre>
     */
    public data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse updateTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询医疗费用记录数据
     * </pre>
     */
    public data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse queryTMedicalRecordUserMedicalExpense(data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-病历概要-医疗费用记录数据
   * </pre>
   */
  public static final class MedicalRecordUserMedicalExpenseServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordUserMedicalExpenseServiceFutureStub> {
    private MedicalRecordUserMedicalExpenseServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserMedicalExpenseServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserMedicalExpenseServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗费用记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getTMedicalRecordUserMedicalExpense(
        data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加医疗费用记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> createTMedicalRecordUserMedicalExpense(
        data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新医疗费用记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> updateTMedicalRecordUserMedicalExpense(
        data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询医疗费用记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> queryTMedicalRecordUserMedicalExpense(
        data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordUserMedicalExpenseServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordUserMedicalExpenseServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.getTMedicalRecordUserMedicalExpense((data.medical.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.createTMedicalRecordUserMedicalExpense((data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.updateTMedicalRecordUserMedicalExpense((data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.queryTMedicalRecordUserMedicalExpense((data.medical.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse>) responseObserver);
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

  private static abstract class MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalRecordUserMedicalExpense.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordUserMedicalExpenseService");
    }
  }

  private static final class MedicalRecordUserMedicalExpenseServiceFileDescriptorSupplier
      extends MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier {
    MedicalRecordUserMedicalExpenseServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier
      extends MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordUserMedicalExpenseMethod())
              .addMethod(getCreateTMedicalRecordUserMedicalExpenseMethod())
              .addMethod(getUpdateTMedicalRecordUserMedicalExpenseMethod())
              .addMethod(getQueryTMedicalRecordUserMedicalExpenseMethod())
              .build();
        }
      }
    }
    return result;
  }
}
