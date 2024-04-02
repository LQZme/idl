package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *城乡居民健康档案-健康体检信息
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TResidentHealthRecordsUserInspect.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ResidentHealthRecordsUserInspectServiceGrpc {

  private ResidentHealthRecordsUserInspectServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.ResidentHealthRecordsUserInspectService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect> getGetTResidentHealthRecordsUserInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTResidentHealthRecordsUserInspect",
      requestType = data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect> getGetTResidentHealthRecordsUserInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect> getGetTResidentHealthRecordsUserInspectMethod;
    if ((getGetTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getGetTResidentHealthRecordsUserInspectMethod) == null) {
      synchronized (ResidentHealthRecordsUserInspectServiceGrpc.class) {
        if ((getGetTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getGetTResidentHealthRecordsUserInspectMethod) == null) {
          ResidentHealthRecordsUserInspectServiceGrpc.getGetTResidentHealthRecordsUserInspectMethod = getGetTResidentHealthRecordsUserInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTResidentHealthRecordsUserInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInspectServiceMethodDescriptorSupplier("GetTResidentHealthRecordsUserInspect"))
              .build();
        }
      }
    }
    return getGetTResidentHealthRecordsUserInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse> getCreateTResidentHealthRecordsUserInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTResidentHealthRecordsUserInspect",
      requestType = data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse> getCreateTResidentHealthRecordsUserInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse> getCreateTResidentHealthRecordsUserInspectMethod;
    if ((getCreateTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getCreateTResidentHealthRecordsUserInspectMethod) == null) {
      synchronized (ResidentHealthRecordsUserInspectServiceGrpc.class) {
        if ((getCreateTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getCreateTResidentHealthRecordsUserInspectMethod) == null) {
          ResidentHealthRecordsUserInspectServiceGrpc.getCreateTResidentHealthRecordsUserInspectMethod = getCreateTResidentHealthRecordsUserInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTResidentHealthRecordsUserInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInspectServiceMethodDescriptorSupplier("CreateTResidentHealthRecordsUserInspect"))
              .build();
        }
      }
    }
    return getCreateTResidentHealthRecordsUserInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse> getUpdateTResidentHealthRecordsUserInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTResidentHealthRecordsUserInspect",
      requestType = data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse> getUpdateTResidentHealthRecordsUserInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse> getUpdateTResidentHealthRecordsUserInspectMethod;
    if ((getUpdateTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getUpdateTResidentHealthRecordsUserInspectMethod) == null) {
      synchronized (ResidentHealthRecordsUserInspectServiceGrpc.class) {
        if ((getUpdateTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getUpdateTResidentHealthRecordsUserInspectMethod) == null) {
          ResidentHealthRecordsUserInspectServiceGrpc.getUpdateTResidentHealthRecordsUserInspectMethod = getUpdateTResidentHealthRecordsUserInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTResidentHealthRecordsUserInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInspectServiceMethodDescriptorSupplier("UpdateTResidentHealthRecordsUserInspect"))
              .build();
        }
      }
    }
    return getUpdateTResidentHealthRecordsUserInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse> getQueryTResidentHealthRecordsUserInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTResidentHealthRecordsUserInspect",
      requestType = data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest.class,
      responseType = data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest,
      data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse> getQueryTResidentHealthRecordsUserInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse> getQueryTResidentHealthRecordsUserInspectMethod;
    if ((getQueryTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getQueryTResidentHealthRecordsUserInspectMethod) == null) {
      synchronized (ResidentHealthRecordsUserInspectServiceGrpc.class) {
        if ((getQueryTResidentHealthRecordsUserInspectMethod = ResidentHealthRecordsUserInspectServiceGrpc.getQueryTResidentHealthRecordsUserInspectMethod) == null) {
          ResidentHealthRecordsUserInspectServiceGrpc.getQueryTResidentHealthRecordsUserInspectMethod = getQueryTResidentHealthRecordsUserInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest, data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTResidentHealthRecordsUserInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ResidentHealthRecordsUserInspectServiceMethodDescriptorSupplier("QueryTResidentHealthRecordsUserInspect"))
              .build();
        }
      }
    }
    return getQueryTResidentHealthRecordsUserInspectMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ResidentHealthRecordsUserInspectServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInspectServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInspectServiceStub>() {
        @java.lang.Override
        public ResidentHealthRecordsUserInspectServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResidentHealthRecordsUserInspectServiceStub(channel, callOptions);
        }
      };
    return ResidentHealthRecordsUserInspectServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ResidentHealthRecordsUserInspectServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInspectServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInspectServiceBlockingStub>() {
        @java.lang.Override
        public ResidentHealthRecordsUserInspectServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResidentHealthRecordsUserInspectServiceBlockingStub(channel, callOptions);
        }
      };
    return ResidentHealthRecordsUserInspectServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ResidentHealthRecordsUserInspectServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInspectServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ResidentHealthRecordsUserInspectServiceFutureStub>() {
        @java.lang.Override
        public ResidentHealthRecordsUserInspectServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ResidentHealthRecordsUserInspectServiceFutureStub(channel, callOptions);
        }
      };
    return ResidentHealthRecordsUserInspectServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *城乡居民健康档案-健康体检信息
   * </pre>
   */
  public static abstract class ResidentHealthRecordsUserInspectServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取居民健康档案健康体检信息
     * </pre>
     */
    public void getTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTResidentHealthRecordsUserInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加居民健康档案健康体检信息
     * </pre>
     */
    public void createTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTResidentHealthRecordsUserInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新居民健康档案健康体检信息
     * </pre>
     */
    public void updateTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTResidentHealthRecordsUserInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页居民健康档案健康体检信息
     * </pre>
     */
    public void queryTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTResidentHealthRecordsUserInspectMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTResidentHealthRecordsUserInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest,
                data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect>(
                  this, METHODID_GET_TRESIDENT_HEALTH_RECORDS_USER_INSPECT)))
          .addMethod(
            getCreateTResidentHealthRecordsUserInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest,
                data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse>(
                  this, METHODID_CREATE_TRESIDENT_HEALTH_RECORDS_USER_INSPECT)))
          .addMethod(
            getUpdateTResidentHealthRecordsUserInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest,
                data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse>(
                  this, METHODID_UPDATE_TRESIDENT_HEALTH_RECORDS_USER_INSPECT)))
          .addMethod(
            getQueryTResidentHealthRecordsUserInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest,
                data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse>(
                  this, METHODID_QUERY_TRESIDENT_HEALTH_RECORDS_USER_INSPECT)))
          .build();
    }
  }

  /**
   * <pre>
   *城乡居民健康档案-健康体检信息
   * </pre>
   */
  public static final class ResidentHealthRecordsUserInspectServiceStub extends io.grpc.stub.AbstractAsyncStub<ResidentHealthRecordsUserInspectServiceStub> {
    private ResidentHealthRecordsUserInspectServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResidentHealthRecordsUserInspectServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResidentHealthRecordsUserInspectServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取居民健康档案健康体检信息
     * </pre>
     */
    public void getTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加居民健康档案健康体检信息
     * </pre>
     */
    public void createTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新居民健康档案健康体检信息
     * </pre>
     */
    public void updateTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页居民健康档案健康体检信息
     * </pre>
     */
    public void queryTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *城乡居民健康档案-健康体检信息
   * </pre>
   */
  public static final class ResidentHealthRecordsUserInspectServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ResidentHealthRecordsUserInspectServiceBlockingStub> {
    private ResidentHealthRecordsUserInspectServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResidentHealthRecordsUserInspectServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResidentHealthRecordsUserInspectServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取居民健康档案健康体检信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect getTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTResidentHealthRecordsUserInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加居民健康档案健康体检信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse createTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTResidentHealthRecordsUserInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新居民健康档案健康体检信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse updateTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTResidentHealthRecordsUserInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页居民健康档案健康体检信息
     * </pre>
     */
    public data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse queryTResidentHealthRecordsUserInspect(data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTResidentHealthRecordsUserInspectMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *城乡居民健康档案-健康体检信息
   * </pre>
   */
  public static final class ResidentHealthRecordsUserInspectServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ResidentHealthRecordsUserInspectServiceFutureStub> {
    private ResidentHealthRecordsUserInspectServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ResidentHealthRecordsUserInspectServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ResidentHealthRecordsUserInspectServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取居民健康档案健康体检信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect> getTResidentHealthRecordsUserInspect(
        data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加居民健康档案健康体检信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse> createTResidentHealthRecordsUserInspect(
        data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新居民健康档案健康体检信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse> updateTResidentHealthRecordsUserInspect(
        data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页居民健康档案健康体检信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse> queryTResidentHealthRecordsUserInspect(
        data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTResidentHealthRecordsUserInspectMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TRESIDENT_HEALTH_RECORDS_USER_INSPECT = 0;
  private static final int METHODID_CREATE_TRESIDENT_HEALTH_RECORDS_USER_INSPECT = 1;
  private static final int METHODID_UPDATE_TRESIDENT_HEALTH_RECORDS_USER_INSPECT = 2;
  private static final int METHODID_QUERY_TRESIDENT_HEALTH_RECORDS_USER_INSPECT = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ResidentHealthRecordsUserInspectServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ResidentHealthRecordsUserInspectServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TRESIDENT_HEALTH_RECORDS_USER_INSPECT:
          serviceImpl.getTResidentHealthRecordsUserInspect((data.medical.ResidentHealthRecordsUserInspect.GetTResidentHealthRecordsUserInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.TResidentHealthRecordsUserInspect>) responseObserver);
          break;
        case METHODID_CREATE_TRESIDENT_HEALTH_RECORDS_USER_INSPECT:
          serviceImpl.createTResidentHealthRecordsUserInspect((data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.CreateTResidentHealthRecordsUserInspectResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TRESIDENT_HEALTH_RECORDS_USER_INSPECT:
          serviceImpl.updateTResidentHealthRecordsUserInspect((data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.UpdateTResidentHealthRecordsUserInspectResponse>) responseObserver);
          break;
        case METHODID_QUERY_TRESIDENT_HEALTH_RECORDS_USER_INSPECT:
          serviceImpl.queryTResidentHealthRecordsUserInspect((data.medical.ResidentHealthRecordsUserInspect.QueryTResidentHealthRecordsUserInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.ResidentHealthRecordsUserInspect.ListResidentHealthRecordsUserInspectResponse>) responseObserver);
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

  private static abstract class ResidentHealthRecordsUserInspectServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ResidentHealthRecordsUserInspectServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.ResidentHealthRecordsUserInspect.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ResidentHealthRecordsUserInspectService");
    }
  }

  private static final class ResidentHealthRecordsUserInspectServiceFileDescriptorSupplier
      extends ResidentHealthRecordsUserInspectServiceBaseDescriptorSupplier {
    ResidentHealthRecordsUserInspectServiceFileDescriptorSupplier() {}
  }

  private static final class ResidentHealthRecordsUserInspectServiceMethodDescriptorSupplier
      extends ResidentHealthRecordsUserInspectServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ResidentHealthRecordsUserInspectServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ResidentHealthRecordsUserInspectServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ResidentHealthRecordsUserInspectServiceFileDescriptorSupplier())
              .addMethod(getGetTResidentHealthRecordsUserInspectMethod())
              .addMethod(getCreateTResidentHealthRecordsUserInspectMethod())
              .addMethod(getUpdateTResidentHealthRecordsUserInspectMethod())
              .addMethod(getQueryTResidentHealthRecordsUserInspectMethod())
              .build();
        }
      }
    }
    return result;
  }
}
