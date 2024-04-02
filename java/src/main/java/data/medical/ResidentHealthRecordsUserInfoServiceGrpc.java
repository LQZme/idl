package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *城乡居民健康档案-个人基本信息
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TResidentHealthRecordsUserInfo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ResidentHealthRecordsUserInfoServiceGrpc {

  private ResidentHealthRecordsUserInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.ResidentHealthRecordsUserInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo> getGetTResidentHealthRecordsUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTResidentHealthRecordsUserInfo",
      requestType = data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo> getGetTResidentHealthRecordsUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo> getGetTResidentHealthRecordsUserInfoMethod;
    if ((getGetTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getGetTResidentHealthRecordsUserInfoMethod) == null) {
      synchronized (ResidentHealthRecordsUserInfoServiceGrpc.class) {
        if ((getGetTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getGetTResidentHealthRecordsUserInfoMethod) == null) {
          ResidentHealthRecordsUserInfoServiceGrpc.getGetTResidentHealthRecordsUserInfoMethod = getGetTResidentHealthRecordsUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTResidentHealthRecordsUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInfoServiceMethodDescriptorSupplier("GetTResidentHealthRecordsUserInfo"))
              .build();
        }
      }
    }
    return getGetTResidentHealthRecordsUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse> getCreateTResidentHealthRecordsUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTResidentHealthRecordsUserInfo",
      requestType = data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse> getCreateTResidentHealthRecordsUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse> getCreateTResidentHealthRecordsUserInfoMethod;
    if ((getCreateTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getCreateTResidentHealthRecordsUserInfoMethod) == null) {
      synchronized (ResidentHealthRecordsUserInfoServiceGrpc.class) {
        if ((getCreateTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getCreateTResidentHealthRecordsUserInfoMethod) == null) {
          ResidentHealthRecordsUserInfoServiceGrpc.getCreateTResidentHealthRecordsUserInfoMethod = getCreateTResidentHealthRecordsUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTResidentHealthRecordsUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInfoServiceMethodDescriptorSupplier("CreateTResidentHealthRecordsUserInfo"))
              .build();
        }
      }
    }
    return getCreateTResidentHealthRecordsUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse> getUpdateTResidentHealthRecordsUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTResidentHealthRecordsUserInfo",
      requestType = data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse> getUpdateTResidentHealthRecordsUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse> getUpdateTResidentHealthRecordsUserInfoMethod;
    if ((getUpdateTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getUpdateTResidentHealthRecordsUserInfoMethod) == null) {
      synchronized (ResidentHealthRecordsUserInfoServiceGrpc.class) {
        if ((getUpdateTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getUpdateTResidentHealthRecordsUserInfoMethod) == null) {
          ResidentHealthRecordsUserInfoServiceGrpc.getUpdateTResidentHealthRecordsUserInfoMethod = getUpdateTResidentHealthRecordsUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTResidentHealthRecordsUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInfoServiceMethodDescriptorSupplier("UpdateTResidentHealthRecordsUserInfo"))
              .build();
        }
      }
    }
    return getUpdateTResidentHealthRecordsUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse> getQueryTResidentHealthRecordsUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTResidentHealthRecordsUserInfo",
      requestType = data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest,
      data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse> getQueryTResidentHealthRecordsUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse> getQueryTResidentHealthRecordsUserInfoMethod;
    if ((getQueryTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getQueryTResidentHealthRecordsUserInfoMethod) == null) {
      synchronized (ResidentHealthRecordsUserInfoServiceGrpc.class) {
        if ((getQueryTResidentHealthRecordsUserInfoMethod = ResidentHealthRecordsUserInfoServiceGrpc.getQueryTResidentHealthRecordsUserInfoMethod) == null) {
          ResidentHealthRecordsUserInfoServiceGrpc.getQueryTResidentHealthRecordsUserInfoMethod = getQueryTResidentHealthRecordsUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest, data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTResidentHealthRecordsUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInfoServiceMethodDescriptorSupplier("QueryTResidentHealthRecordsUserInfo"))
              .build();
        }
      }
    }
    return getQueryTResidentHealthRecordsUserInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ResidentHealthRecordsUserInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInfoServiceStub>() {
        @java.lang.Override
        public ResidentHealthRecordsUserInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResidentHealthRecordsUserInfoServiceStub(channel, callOptions);
        }
      };
    return ResidentHealthRecordsUserInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ResidentHealthRecordsUserInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInfoServiceBlockingStub>() {
        @java.lang.Override
        public ResidentHealthRecordsUserInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResidentHealthRecordsUserInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return ResidentHealthRecordsUserInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ResidentHealthRecordsUserInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInfoServiceFutureStub>() {
        @java.lang.Override
        public ResidentHealthRecordsUserInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResidentHealthRecordsUserInfoServiceFutureStub(channel, callOptions);
        }
      };
    return ResidentHealthRecordsUserInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *城乡居民健康档案-个人基本信息
   * </pre>
   */
  public static abstract class ResidentHealthRecordsUserInfoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取居民健康档案个人基本信息
     * </pre>
     */
    public void getTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTResidentHealthRecordsUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加居民健康档案个人基本信息
     * </pre>
     */
    public void createTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTResidentHealthRecordsUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新居民健康档案个人基本信息
     * </pre>
     */
    public void updateTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTResidentHealthRecordsUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页居民健康档案个人基本信息
     * </pre>
     */
    public void queryTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTResidentHealthRecordsUserInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTResidentHealthRecordsUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest,
                data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo>(
                  this, METHODID_GET_TRESIDENT_HEALTH_RECORDS_USER_INFO)))
          .addMethod(
            getCreateTResidentHealthRecordsUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest,
                data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse>(
                  this, METHODID_CREATE_TRESIDENT_HEALTH_RECORDS_USER_INFO)))
          .addMethod(
            getUpdateTResidentHealthRecordsUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest,
                data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse>(
                  this, METHODID_UPDATE_TRESIDENT_HEALTH_RECORDS_USER_INFO)))
          .addMethod(
            getQueryTResidentHealthRecordsUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest,
                data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse>(
                  this, METHODID_QUERY_TRESIDENT_HEALTH_RECORDS_USER_INFO)))
          .build();
    }
  }

  /**
   * <pre>
   *城乡居民健康档案-个人基本信息
   * </pre>
   */
  public static final class ResidentHealthRecordsUserInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<ResidentHealthRecordsUserInfoServiceStub> {
    private ResidentHealthRecordsUserInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResidentHealthRecordsUserInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResidentHealthRecordsUserInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取居民健康档案个人基本信息
     * </pre>
     */
    public void getTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加居民健康档案个人基本信息
     * </pre>
     */
    public void createTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新居民健康档案个人基本信息
     * </pre>
     */
    public void updateTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页居民健康档案个人基本信息
     * </pre>
     */
    public void queryTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *城乡居民健康档案-个人基本信息
   * </pre>
   */
  public static final class ResidentHealthRecordsUserInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ResidentHealthRecordsUserInfoServiceBlockingStub> {
    private ResidentHealthRecordsUserInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResidentHealthRecordsUserInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResidentHealthRecordsUserInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取居民健康档案个人基本信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo getTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTResidentHealthRecordsUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加居民健康档案个人基本信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse createTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTResidentHealthRecordsUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新居民健康档案个人基本信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse updateTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTResidentHealthRecordsUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页居民健康档案个人基本信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse queryTResidentHealthRecordsUserInfo(data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTResidentHealthRecordsUserInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *城乡居民健康档案-个人基本信息
   * </pre>
   */
  public static final class ResidentHealthRecordsUserInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ResidentHealthRecordsUserInfoServiceFutureStub> {
    private ResidentHealthRecordsUserInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResidentHealthRecordsUserInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResidentHealthRecordsUserInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取居民健康档案个人基本信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo> getTResidentHealthRecordsUserInfo(
        data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加居民健康档案个人基本信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse> createTResidentHealthRecordsUserInfo(
        data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新居民健康档案个人基本信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse> updateTResidentHealthRecordsUserInfo(
        data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页居民健康档案个人基本信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse> queryTResidentHealthRecordsUserInfo(
        data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTResidentHealthRecordsUserInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TRESIDENT_HEALTH_RECORDS_USER_INFO = 0;
  private static final int METHODID_CREATE_TRESIDENT_HEALTH_RECORDS_USER_INFO = 1;
  private static final int METHODID_UPDATE_TRESIDENT_HEALTH_RECORDS_USER_INFO = 2;
  private static final int METHODID_QUERY_TRESIDENT_HEALTH_RECORDS_USER_INFO = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ResidentHealthRecordsUserInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ResidentHealthRecordsUserInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TRESIDENT_HEALTH_RECORDS_USER_INFO:
          serviceImpl.getTResidentHealthRecordsUserInfo((data.medical.ResidentHealthRecordsUserInfo.GetTResidentHealthRecordsUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.TResidentHealthRecordsUserInfo>) responseObserver);
          break;
        case METHODID_CREATE_TRESIDENT_HEALTH_RECORDS_USER_INFO:
          serviceImpl.createTResidentHealthRecordsUserInfo((data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.CreateTResidentHealthRecordsUserInfoResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TRESIDENT_HEALTH_RECORDS_USER_INFO:
          serviceImpl.updateTResidentHealthRecordsUserInfo((data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.UpdateTResidentHealthRecordsUserInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_TRESIDENT_HEALTH_RECORDS_USER_INFO:
          serviceImpl.queryTResidentHealthRecordsUserInfo((data.medical.ResidentHealthRecordsUserInfo.QueryTResidentHealthRecordsUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInfo.ListResidentHealthRecordsUserInfoResponse>) responseObserver);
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

  private static abstract class ResidentHealthRecordsUserInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ResidentHealthRecordsUserInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.ResidentHealthRecordsUserInfo.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ResidentHealthRecordsUserInfoService");
    }
  }

  private static final class ResidentHealthRecordsUserInfoServiceFileDescriptorSupplier
      extends ResidentHealthRecordsUserInfoServiceBaseDescriptorSupplier {
    ResidentHealthRecordsUserInfoServiceFileDescriptorSupplier() {}
  }

  private static final class ResidentHealthRecordsUserInfoServiceMethodDescriptorSupplier
      extends ResidentHealthRecordsUserInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ResidentHealthRecordsUserInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ResidentHealthRecordsUserInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ResidentHealthRecordsUserInfoServiceFileDescriptorSupplier())
              .addMethod(getGetTResidentHealthRecordsUserInfoMethod())
              .addMethod(getCreateTResidentHealthRecordsUserInfoMethod())
              .addMethod(getUpdateTResidentHealthRecordsUserInfoMethod())
              .addMethod(getQueryTResidentHealthRecordsUserInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
