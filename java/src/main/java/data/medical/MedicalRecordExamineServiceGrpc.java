package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-检验检查记录-检验记录数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordExamine.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordExamineServiceGrpc {

  private MedicalRecordExamineServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalRecordExamineService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.TMedicalRecordExamine> getGetTMedicalRecordExamineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordExamine",
      requestType = data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest.class,
      responseType = data.medical.MedicalRecordExamine.TMedicalRecordExamine.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.TMedicalRecordExamine> getGetTMedicalRecordExamineMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.TMedicalRecordExamine> getGetTMedicalRecordExamineMethod;
    if ((getGetTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getGetTMedicalRecordExamineMethod) == null) {
      synchronized (MedicalRecordExamineServiceGrpc.class) {
        if ((getGetTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getGetTMedicalRecordExamineMethod) == null) {
          MedicalRecordExamineServiceGrpc.getGetTMedicalRecordExamineMethod = getGetTMedicalRecordExamineMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.TMedicalRecordExamine>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordExamine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.TMedicalRecordExamine.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordExamineServiceMethodDescriptorSupplier("GetTMedicalRecordExamine"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordExamineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse> getCreateTMedicalRecordExamineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordExamine",
      requestType = data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest.class,
      responseType = data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse> getCreateTMedicalRecordExamineMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse> getCreateTMedicalRecordExamineMethod;
    if ((getCreateTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getCreateTMedicalRecordExamineMethod) == null) {
      synchronized (MedicalRecordExamineServiceGrpc.class) {
        if ((getCreateTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getCreateTMedicalRecordExamineMethod) == null) {
          MedicalRecordExamineServiceGrpc.getCreateTMedicalRecordExamineMethod = getCreateTMedicalRecordExamineMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordExamine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordExamineServiceMethodDescriptorSupplier("CreateTMedicalRecordExamine"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordExamineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse> getUpdateTMedicalRecordExamineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordExamine",
      requestType = data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest.class,
      responseType = data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse> getUpdateTMedicalRecordExamineMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse> getUpdateTMedicalRecordExamineMethod;
    if ((getUpdateTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getUpdateTMedicalRecordExamineMethod) == null) {
      synchronized (MedicalRecordExamineServiceGrpc.class) {
        if ((getUpdateTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getUpdateTMedicalRecordExamineMethod) == null) {
          MedicalRecordExamineServiceGrpc.getUpdateTMedicalRecordExamineMethod = getUpdateTMedicalRecordExamineMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordExamine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordExamineServiceMethodDescriptorSupplier("UpdateTMedicalRecordExamine"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordExamineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse> getQueryTMedicalRecordExamineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordExamine",
      requestType = data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest.class,
      responseType = data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest,
      data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse> getQueryTMedicalRecordExamineMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse> getQueryTMedicalRecordExamineMethod;
    if ((getQueryTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getQueryTMedicalRecordExamineMethod) == null) {
      synchronized (MedicalRecordExamineServiceGrpc.class) {
        if ((getQueryTMedicalRecordExamineMethod = MedicalRecordExamineServiceGrpc.getQueryTMedicalRecordExamineMethod) == null) {
          MedicalRecordExamineServiceGrpc.getQueryTMedicalRecordExamineMethod = getQueryTMedicalRecordExamineMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest, data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordExamine"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordExamineServiceMethodDescriptorSupplier("QueryTMedicalRecordExamine"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordExamineMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordExamineServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordExamineServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordExamineServiceStub>() {
        @java.lang.Override
        public MedicalRecordExamineServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordExamineServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordExamineServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordExamineServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordExamineServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordExamineServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordExamineServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordExamineServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordExamineServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordExamineServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordExamineServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordExamineServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordExamineServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordExamineServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordExamineServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检验记录数据
   * </pre>
   */
  public static abstract class MedicalRecordExamineServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id检验记录数据
     * </pre>
     */
    public void getTMedicalRecordExamine(data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.TMedicalRecordExamine> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordExamineMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加检验记录数据
     * </pre>
     */
    public void createTMedicalRecordExamine(data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordExamineMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新检验记录数据
     * </pre>
     */
    public void updateTMedicalRecordExamine(data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordExamineMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询检验记录数据
     * </pre>
     */
    public void queryTMedicalRecordExamine(data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordExamineMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordExamineMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest,
                data.medical.MedicalRecordExamine.TMedicalRecordExamine>(
                  this, METHODID_GET_TMEDICAL_RECORD_EXAMINE)))
          .addMethod(
            getCreateTMedicalRecordExamineMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest,
                data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_EXAMINE)))
          .addMethod(
            getUpdateTMedicalRecordExamineMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest,
                data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_EXAMINE)))
          .addMethod(
            getQueryTMedicalRecordExamineMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest,
                data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_EXAMINE)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检验记录数据
   * </pre>
   */
  public static final class MedicalRecordExamineServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordExamineServiceStub> {
    private MedicalRecordExamineServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordExamineServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordExamineServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id检验记录数据
     * </pre>
     */
    public void getTMedicalRecordExamine(data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.TMedicalRecordExamine> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordExamineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加检验记录数据
     * </pre>
     */
    public void createTMedicalRecordExamine(data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordExamineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新检验记录数据
     * </pre>
     */
    public void updateTMedicalRecordExamine(data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordExamineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询检验记录数据
     * </pre>
     */
    public void queryTMedicalRecordExamine(data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordExamineMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检验记录数据
   * </pre>
   */
  public static final class MedicalRecordExamineServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordExamineServiceBlockingStub> {
    private MedicalRecordExamineServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordExamineServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordExamineServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id检验记录数据
     * </pre>
     */
    public data.medical.MedicalRecordExamine.TMedicalRecordExamine getTMedicalRecordExamine(data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordExamineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加检验记录数据
     * </pre>
     */
    public data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse createTMedicalRecordExamine(data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordExamineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新检验记录数据
     * </pre>
     */
    public data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse updateTMedicalRecordExamine(data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordExamineMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询检验记录数据
     * </pre>
     */
    public data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse queryTMedicalRecordExamine(data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordExamineMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检验记录数据
   * </pre>
   */
  public static final class MedicalRecordExamineServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordExamineServiceFutureStub> {
    private MedicalRecordExamineServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordExamineServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordExamineServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id检验记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordExamine.TMedicalRecordExamine> getTMedicalRecordExamine(
        data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordExamineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加检验记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse> createTMedicalRecordExamine(
        data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordExamineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新检验记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse> updateTMedicalRecordExamine(
        data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordExamineMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询检验记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse> queryTMedicalRecordExamine(
        data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordExamineMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_EXAMINE = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_EXAMINE = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_EXAMINE = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_EXAMINE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordExamineServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordExamineServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_EXAMINE:
          serviceImpl.getTMedicalRecordExamine((data.medical.MedicalRecordExamine.GetTMedicalRecordExamineRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.TMedicalRecordExamine>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_EXAMINE:
          serviceImpl.createTMedicalRecordExamine((data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.CreateTMedicalRecordExamineResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_EXAMINE:
          serviceImpl.updateTMedicalRecordExamine((data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.UpdateTMedicalRecordExamineResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_EXAMINE:
          serviceImpl.queryTMedicalRecordExamine((data.medical.MedicalRecordExamine.QueryTMedicalRecordExamineRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordExamine.ListMedicalRecordExamineResponse>) responseObserver);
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

  private static abstract class MedicalRecordExamineServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordExamineServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalRecordExamine.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordExamineService");
    }
  }

  private static final class MedicalRecordExamineServiceFileDescriptorSupplier
      extends MedicalRecordExamineServiceBaseDescriptorSupplier {
    MedicalRecordExamineServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordExamineServiceMethodDescriptorSupplier
      extends MedicalRecordExamineServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordExamineServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordExamineServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordExamineServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordExamineMethod())
              .addMethod(getCreateTMedicalRecordExamineMethod())
              .addMethod(getUpdateTMedicalRecordExamineMethod())
              .addMethod(getQueryTMedicalRecordExamineMethod())
              .build();
        }
      }
    }
    return result;
  }
}
