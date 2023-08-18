package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-医疗机构-信息数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalInstitutionInfo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalInstitutionInfoServiceGrpc {

  private MedicalInstitutionInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalInstitutionInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo> getGetTMedicalInstitutionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalInstitutionInfo",
      requestType = data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest.class,
      responseType = data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo> getGetTMedicalInstitutionInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo> getGetTMedicalInstitutionInfoMethod;
    if ((getGetTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getGetTMedicalInstitutionInfoMethod) == null) {
      synchronized (MedicalInstitutionInfoServiceGrpc.class) {
        if ((getGetTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getGetTMedicalInstitutionInfoMethod) == null) {
          MedicalInstitutionInfoServiceGrpc.getGetTMedicalInstitutionInfoMethod = getGetTMedicalInstitutionInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalInstitutionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalInstitutionInfoServiceMethodDescriptorSupplier("GetTMedicalInstitutionInfo"))
              .build();
        }
      }
    }
    return getGetTMedicalInstitutionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse> getCreateTMedicalInstitutionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalInstitutionInfo",
      requestType = data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest.class,
      responseType = data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse> getCreateTMedicalInstitutionInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse> getCreateTMedicalInstitutionInfoMethod;
    if ((getCreateTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getCreateTMedicalInstitutionInfoMethod) == null) {
      synchronized (MedicalInstitutionInfoServiceGrpc.class) {
        if ((getCreateTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getCreateTMedicalInstitutionInfoMethod) == null) {
          MedicalInstitutionInfoServiceGrpc.getCreateTMedicalInstitutionInfoMethod = getCreateTMedicalInstitutionInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalInstitutionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalInstitutionInfoServiceMethodDescriptorSupplier("CreateTMedicalInstitutionInfo"))
              .build();
        }
      }
    }
    return getCreateTMedicalInstitutionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse> getUpdateTMedicalInstitutionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalInstitutionInfo",
      requestType = data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest.class,
      responseType = data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse> getUpdateTMedicalInstitutionInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse> getUpdateTMedicalInstitutionInfoMethod;
    if ((getUpdateTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getUpdateTMedicalInstitutionInfoMethod) == null) {
      synchronized (MedicalInstitutionInfoServiceGrpc.class) {
        if ((getUpdateTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getUpdateTMedicalInstitutionInfoMethod) == null) {
          MedicalInstitutionInfoServiceGrpc.getUpdateTMedicalInstitutionInfoMethod = getUpdateTMedicalInstitutionInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalInstitutionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalInstitutionInfoServiceMethodDescriptorSupplier("UpdateTMedicalInstitutionInfo"))
              .build();
        }
      }
    }
    return getUpdateTMedicalInstitutionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse> getQueryTMedicalInstitutionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalInstitutionInfo",
      requestType = data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest.class,
      responseType = data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest,
      data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse> getQueryTMedicalInstitutionInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse> getQueryTMedicalInstitutionInfoMethod;
    if ((getQueryTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getQueryTMedicalInstitutionInfoMethod) == null) {
      synchronized (MedicalInstitutionInfoServiceGrpc.class) {
        if ((getQueryTMedicalInstitutionInfoMethod = MedicalInstitutionInfoServiceGrpc.getQueryTMedicalInstitutionInfoMethod) == null) {
          MedicalInstitutionInfoServiceGrpc.getQueryTMedicalInstitutionInfoMethod = getQueryTMedicalInstitutionInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest, data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalInstitutionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalInstitutionInfoServiceMethodDescriptorSupplier("QueryTMedicalInstitutionInfo"))
              .build();
        }
      }
    }
    return getQueryTMedicalInstitutionInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalInstitutionInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalInstitutionInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalInstitutionInfoServiceStub>() {
        @java.lang.Override
        public MedicalInstitutionInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalInstitutionInfoServiceStub(channel, callOptions);
        }
      };
    return MedicalInstitutionInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalInstitutionInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalInstitutionInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalInstitutionInfoServiceBlockingStub>() {
        @java.lang.Override
        public MedicalInstitutionInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalInstitutionInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalInstitutionInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalInstitutionInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalInstitutionInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalInstitutionInfoServiceFutureStub>() {
        @java.lang.Override
        public MedicalInstitutionInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalInstitutionInfoServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalInstitutionInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-医疗机构-信息数据
   * </pre>
   */
  public static abstract class MedicalInstitutionInfoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public void getTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalInstitutionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public void createTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalInstitutionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public void updateTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalInstitutionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public void queryTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalInstitutionInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalInstitutionInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest,
                data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo>(
                  this, METHODID_GET_TMEDICAL_INSTITUTION_INFO)))
          .addMethod(
            getCreateTMedicalInstitutionInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest,
                data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse>(
                  this, METHODID_CREATE_TMEDICAL_INSTITUTION_INFO)))
          .addMethod(
            getUpdateTMedicalInstitutionInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest,
                data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse>(
                  this, METHODID_UPDATE_TMEDICAL_INSTITUTION_INFO)))
          .addMethod(
            getQueryTMedicalInstitutionInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest,
                data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse>(
                  this, METHODID_QUERY_TMEDICAL_INSTITUTION_INFO)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-医疗机构-信息数据
   * </pre>
   */
  public static final class MedicalInstitutionInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalInstitutionInfoServiceStub> {
    private MedicalInstitutionInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalInstitutionInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalInstitutionInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public void getTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalInstitutionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public void createTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalInstitutionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public void updateTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalInstitutionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public void queryTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalInstitutionInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-医疗机构-信息数据
   * </pre>
   */
  public static final class MedicalInstitutionInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalInstitutionInfoServiceBlockingStub> {
    private MedicalInstitutionInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalInstitutionInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalInstitutionInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo getTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalInstitutionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse createTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalInstitutionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse updateTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalInstitutionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse queryTMedicalInstitutionInfo(data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalInstitutionInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-医疗机构-信息数据
   * </pre>
   */
  public static final class MedicalInstitutionInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalInstitutionInfoServiceFutureStub> {
    private MedicalInstitutionInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalInstitutionInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalInstitutionInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo> getTMedicalInstitutionInfo(
        data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalInstitutionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse> createTMedicalInstitutionInfo(
        data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalInstitutionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse> updateTMedicalInstitutionInfo(
        data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalInstitutionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询医疗机构信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse> queryTMedicalInstitutionInfo(
        data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalInstitutionInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_INSTITUTION_INFO = 0;
  private static final int METHODID_CREATE_TMEDICAL_INSTITUTION_INFO = 1;
  private static final int METHODID_UPDATE_TMEDICAL_INSTITUTION_INFO = 2;
  private static final int METHODID_QUERY_TMEDICAL_INSTITUTION_INFO = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalInstitutionInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalInstitutionInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_INSTITUTION_INFO:
          serviceImpl.getTMedicalInstitutionInfo((data.medical.MedicalInstitutionInfo.GetTMedicalInstitutionInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.TMedicalInstitutionInfo>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_INSTITUTION_INFO:
          serviceImpl.createTMedicalInstitutionInfo((data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.CreateTMedicalInstitutionInfoResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_INSTITUTION_INFO:
          serviceImpl.updateTMedicalInstitutionInfo((data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.UpdateTMedicalInstitutionInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_INSTITUTION_INFO:
          serviceImpl.queryTMedicalInstitutionInfo((data.medical.MedicalInstitutionInfo.QueryTMedicalInstitutionInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalInstitutionInfo.ListMedicalInstitutionInfoResponse>) responseObserver);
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

  private static abstract class MedicalInstitutionInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalInstitutionInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalInstitutionInfo.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalInstitutionInfoService");
    }
  }

  private static final class MedicalInstitutionInfoServiceFileDescriptorSupplier
      extends MedicalInstitutionInfoServiceBaseDescriptorSupplier {
    MedicalInstitutionInfoServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalInstitutionInfoServiceMethodDescriptorSupplier
      extends MedicalInstitutionInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalInstitutionInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalInstitutionInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalInstitutionInfoServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalInstitutionInfoMethod())
              .addMethod(getCreateTMedicalInstitutionInfoMethod())
              .addMethod(getUpdateTMedicalInstitutionInfoMethod())
              .addMethod(getQueryTMedicalInstitutionInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
