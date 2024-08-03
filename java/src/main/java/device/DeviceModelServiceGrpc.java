package device;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 设备型号管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: device/deviceModel.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DeviceModelServiceGrpc {

  private DeviceModelServiceGrpc() {}

  public static final String SERVICE_NAME = "device.DeviceModelService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<device.DeviceModel.CreateDeviceModelRequest,
      device.DeviceModel.CreateDeviceModelResponse> getCreateOrUpdateDeviceModelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateOrUpdateDeviceModel",
      requestType = device.DeviceModel.CreateDeviceModelRequest.class,
      responseType = device.DeviceModel.CreateDeviceModelResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.DeviceModel.CreateDeviceModelRequest,
      device.DeviceModel.CreateDeviceModelResponse> getCreateOrUpdateDeviceModelMethod() {
    io.grpc.MethodDescriptor<device.DeviceModel.CreateDeviceModelRequest, device.DeviceModel.CreateDeviceModelResponse> getCreateOrUpdateDeviceModelMethod;
    if ((getCreateOrUpdateDeviceModelMethod = DeviceModelServiceGrpc.getCreateOrUpdateDeviceModelMethod) == null) {
      synchronized (DeviceModelServiceGrpc.class) {
        if ((getCreateOrUpdateDeviceModelMethod = DeviceModelServiceGrpc.getCreateOrUpdateDeviceModelMethod) == null) {
          DeviceModelServiceGrpc.getCreateOrUpdateDeviceModelMethod = getCreateOrUpdateDeviceModelMethod =
              io.grpc.MethodDescriptor.<device.DeviceModel.CreateDeviceModelRequest, device.DeviceModel.CreateDeviceModelResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateOrUpdateDeviceModel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.CreateDeviceModelRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.CreateDeviceModelResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceModelServiceMethodDescriptorSupplier("CreateOrUpdateDeviceModel"))
              .build();
        }
      }
    }
    return getCreateOrUpdateDeviceModelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.DeviceModel.UpdateDeviceModelStatusRequest,
      device.DeviceModel.UpdateDeviceModelStatusResponse> getUpdateDeviceModelStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateDeviceModelStatus",
      requestType = device.DeviceModel.UpdateDeviceModelStatusRequest.class,
      responseType = device.DeviceModel.UpdateDeviceModelStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.DeviceModel.UpdateDeviceModelStatusRequest,
      device.DeviceModel.UpdateDeviceModelStatusResponse> getUpdateDeviceModelStatusMethod() {
    io.grpc.MethodDescriptor<device.DeviceModel.UpdateDeviceModelStatusRequest, device.DeviceModel.UpdateDeviceModelStatusResponse> getUpdateDeviceModelStatusMethod;
    if ((getUpdateDeviceModelStatusMethod = DeviceModelServiceGrpc.getUpdateDeviceModelStatusMethod) == null) {
      synchronized (DeviceModelServiceGrpc.class) {
        if ((getUpdateDeviceModelStatusMethod = DeviceModelServiceGrpc.getUpdateDeviceModelStatusMethod) == null) {
          DeviceModelServiceGrpc.getUpdateDeviceModelStatusMethod = getUpdateDeviceModelStatusMethod =
              io.grpc.MethodDescriptor.<device.DeviceModel.UpdateDeviceModelStatusRequest, device.DeviceModel.UpdateDeviceModelStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateDeviceModelStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.UpdateDeviceModelStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.UpdateDeviceModelStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceModelServiceMethodDescriptorSupplier("UpdateDeviceModelStatus"))
              .build();
        }
      }
    }
    return getUpdateDeviceModelStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelPageRequest,
      device.DeviceModel.QueryDeviceModelPageResponse> getQueryDeviceModelPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceModelPage",
      requestType = device.DeviceModel.QueryDeviceModelPageRequest.class,
      responseType = device.DeviceModel.QueryDeviceModelPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelPageRequest,
      device.DeviceModel.QueryDeviceModelPageResponse> getQueryDeviceModelPageMethod() {
    io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelPageRequest, device.DeviceModel.QueryDeviceModelPageResponse> getQueryDeviceModelPageMethod;
    if ((getQueryDeviceModelPageMethod = DeviceModelServiceGrpc.getQueryDeviceModelPageMethod) == null) {
      synchronized (DeviceModelServiceGrpc.class) {
        if ((getQueryDeviceModelPageMethod = DeviceModelServiceGrpc.getQueryDeviceModelPageMethod) == null) {
          DeviceModelServiceGrpc.getQueryDeviceModelPageMethod = getQueryDeviceModelPageMethod =
              io.grpc.MethodDescriptor.<device.DeviceModel.QueryDeviceModelPageRequest, device.DeviceModel.QueryDeviceModelPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceModelPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceModelServiceMethodDescriptorSupplier("QueryDeviceModelPage"))
              .build();
        }
      }
    }
    return getQueryDeviceModelPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest,
      device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryDeviceModelByTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceModelByType",
      requestType = device.DeviceModel.QueryDeviceModelByTypeRequest.class,
      responseType = device.DeviceModel.QueryDeviceModelByTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest,
      device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryDeviceModelByTypeMethod() {
    io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest, device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryDeviceModelByTypeMethod;
    if ((getQueryDeviceModelByTypeMethod = DeviceModelServiceGrpc.getQueryDeviceModelByTypeMethod) == null) {
      synchronized (DeviceModelServiceGrpc.class) {
        if ((getQueryDeviceModelByTypeMethod = DeviceModelServiceGrpc.getQueryDeviceModelByTypeMethod) == null) {
          DeviceModelServiceGrpc.getQueryDeviceModelByTypeMethod = getQueryDeviceModelByTypeMethod =
              io.grpc.MethodDescriptor.<device.DeviceModel.QueryDeviceModelByTypeRequest, device.DeviceModel.QueryDeviceModelByTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceModelByType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelByTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelByTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceModelServiceMethodDescriptorSupplier("QueryDeviceModelByType"))
              .build();
        }
      }
    }
    return getQueryDeviceModelByTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest,
      device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryEnableDeviceModelByTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryEnableDeviceModelByType",
      requestType = device.DeviceModel.QueryDeviceModelByTypeRequest.class,
      responseType = device.DeviceModel.QueryDeviceModelByTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest,
      device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryEnableDeviceModelByTypeMethod() {
    io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest, device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryEnableDeviceModelByTypeMethod;
    if ((getQueryEnableDeviceModelByTypeMethod = DeviceModelServiceGrpc.getQueryEnableDeviceModelByTypeMethod) == null) {
      synchronized (DeviceModelServiceGrpc.class) {
        if ((getQueryEnableDeviceModelByTypeMethod = DeviceModelServiceGrpc.getQueryEnableDeviceModelByTypeMethod) == null) {
          DeviceModelServiceGrpc.getQueryEnableDeviceModelByTypeMethod = getQueryEnableDeviceModelByTypeMethod =
              io.grpc.MethodDescriptor.<device.DeviceModel.QueryDeviceModelByTypeRequest, device.DeviceModel.QueryDeviceModelByTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryEnableDeviceModelByType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelByTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelByTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceModelServiceMethodDescriptorSupplier("QueryEnableDeviceModelByType"))
              .build();
        }
      }
    }
    return getQueryEnableDeviceModelByTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceByPlanTypeRequest,
      device.DeviceModel.QueryDeviceByPlanTypeResponse> getQueryDeviceByPlanTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceByPlanType",
      requestType = device.DeviceModel.QueryDeviceByPlanTypeRequest.class,
      responseType = device.DeviceModel.QueryDeviceByPlanTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceByPlanTypeRequest,
      device.DeviceModel.QueryDeviceByPlanTypeResponse> getQueryDeviceByPlanTypeMethod() {
    io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceByPlanTypeRequest, device.DeviceModel.QueryDeviceByPlanTypeResponse> getQueryDeviceByPlanTypeMethod;
    if ((getQueryDeviceByPlanTypeMethod = DeviceModelServiceGrpc.getQueryDeviceByPlanTypeMethod) == null) {
      synchronized (DeviceModelServiceGrpc.class) {
        if ((getQueryDeviceByPlanTypeMethod = DeviceModelServiceGrpc.getQueryDeviceByPlanTypeMethod) == null) {
          DeviceModelServiceGrpc.getQueryDeviceByPlanTypeMethod = getQueryDeviceByPlanTypeMethod =
              io.grpc.MethodDescriptor.<device.DeviceModel.QueryDeviceByPlanTypeRequest, device.DeviceModel.QueryDeviceByPlanTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceByPlanType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceByPlanTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceByPlanTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceModelServiceMethodDescriptorSupplier("QueryDeviceByPlanType"))
              .build();
        }
      }
    }
    return getQueryDeviceByPlanTypeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DeviceModelServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceModelServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceModelServiceStub>() {
        @java.lang.Override
        public DeviceModelServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceModelServiceStub(channel, callOptions);
        }
      };
    return DeviceModelServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DeviceModelServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceModelServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceModelServiceBlockingStub>() {
        @java.lang.Override
        public DeviceModelServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceModelServiceBlockingStub(channel, callOptions);
        }
      };
    return DeviceModelServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DeviceModelServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceModelServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceModelServiceFutureStub>() {
        @java.lang.Override
        public DeviceModelServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceModelServiceFutureStub(channel, callOptions);
        }
      };
    return DeviceModelServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 设备型号管理
   * </pre>
   */
  public static abstract class DeviceModelServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建或更新设备型号信息
     * </pre>
     */
    public void createOrUpdateDeviceModel(device.DeviceModel.CreateDeviceModelRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.CreateDeviceModelResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateOrUpdateDeviceModelMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新设备型号状态
     * </pre>
     */
    public void updateDeviceModelStatus(device.DeviceModel.UpdateDeviceModelStatusRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.UpdateDeviceModelStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateDeviceModelStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设备型号管理分页列表
     * </pre>
     */
    public void queryDeviceModelPage(device.DeviceModel.QueryDeviceModelPageRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceModelPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public void queryDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceModelByTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public void queryEnableDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryEnableDeviceModelByTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过外治方案code获取支持的设备信息
     * </pre>
     */
    public void queryDeviceByPlanType(device.DeviceModel.QueryDeviceByPlanTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceByPlanTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceByPlanTypeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateOrUpdateDeviceModelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.DeviceModel.CreateDeviceModelRequest,
                device.DeviceModel.CreateDeviceModelResponse>(
                  this, METHODID_CREATE_OR_UPDATE_DEVICE_MODEL)))
          .addMethod(
            getUpdateDeviceModelStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.DeviceModel.UpdateDeviceModelStatusRequest,
                device.DeviceModel.UpdateDeviceModelStatusResponse>(
                  this, METHODID_UPDATE_DEVICE_MODEL_STATUS)))
          .addMethod(
            getQueryDeviceModelPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.DeviceModel.QueryDeviceModelPageRequest,
                device.DeviceModel.QueryDeviceModelPageResponse>(
                  this, METHODID_QUERY_DEVICE_MODEL_PAGE)))
          .addMethod(
            getQueryDeviceModelByTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.DeviceModel.QueryDeviceModelByTypeRequest,
                device.DeviceModel.QueryDeviceModelByTypeResponse>(
                  this, METHODID_QUERY_DEVICE_MODEL_BY_TYPE)))
          .addMethod(
            getQueryEnableDeviceModelByTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.DeviceModel.QueryDeviceModelByTypeRequest,
                device.DeviceModel.QueryDeviceModelByTypeResponse>(
                  this, METHODID_QUERY_ENABLE_DEVICE_MODEL_BY_TYPE)))
          .addMethod(
            getQueryDeviceByPlanTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.DeviceModel.QueryDeviceByPlanTypeRequest,
                device.DeviceModel.QueryDeviceByPlanTypeResponse>(
                  this, METHODID_QUERY_DEVICE_BY_PLAN_TYPE)))
          .build();
    }
  }

  /**
   * <pre>
   * 设备型号管理
   * </pre>
   */
  public static final class DeviceModelServiceStub extends io.grpc.stub.AbstractAsyncStub<DeviceModelServiceStub> {
    private DeviceModelServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceModelServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceModelServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新设备型号信息
     * </pre>
     */
    public void createOrUpdateDeviceModel(device.DeviceModel.CreateDeviceModelRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.CreateDeviceModelResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateOrUpdateDeviceModelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新设备型号状态
     * </pre>
     */
    public void updateDeviceModelStatus(device.DeviceModel.UpdateDeviceModelStatusRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.UpdateDeviceModelStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateDeviceModelStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设备型号管理分页列表
     * </pre>
     */
    public void queryDeviceModelPage(device.DeviceModel.QueryDeviceModelPageRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceModelPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public void queryDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceModelByTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public void queryEnableDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryEnableDeviceModelByTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过外治方案code获取支持的设备信息
     * </pre>
     */
    public void queryDeviceByPlanType(device.DeviceModel.QueryDeviceByPlanTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceByPlanTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceByPlanTypeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 设备型号管理
   * </pre>
   */
  public static final class DeviceModelServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DeviceModelServiceBlockingStub> {
    private DeviceModelServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceModelServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceModelServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新设备型号信息
     * </pre>
     */
    public device.DeviceModel.CreateDeviceModelResponse createOrUpdateDeviceModel(device.DeviceModel.CreateDeviceModelRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateOrUpdateDeviceModelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新设备型号状态
     * </pre>
     */
    public device.DeviceModel.UpdateDeviceModelStatusResponse updateDeviceModelStatus(device.DeviceModel.UpdateDeviceModelStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateDeviceModelStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设备型号管理分页列表
     * </pre>
     */
    public device.DeviceModel.QueryDeviceModelPageResponse queryDeviceModelPage(device.DeviceModel.QueryDeviceModelPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceModelPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public device.DeviceModel.QueryDeviceModelByTypeResponse queryDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceModelByTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public device.DeviceModel.QueryDeviceModelByTypeResponse queryEnableDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryEnableDeviceModelByTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过外治方案code获取支持的设备信息
     * </pre>
     */
    public device.DeviceModel.QueryDeviceByPlanTypeResponse queryDeviceByPlanType(device.DeviceModel.QueryDeviceByPlanTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceByPlanTypeMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 设备型号管理
   * </pre>
   */
  public static final class DeviceModelServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DeviceModelServiceFutureStub> {
    private DeviceModelServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceModelServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceModelServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新设备型号信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.DeviceModel.CreateDeviceModelResponse> createOrUpdateDeviceModel(
        device.DeviceModel.CreateDeviceModelRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateOrUpdateDeviceModelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新设备型号状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.DeviceModel.UpdateDeviceModelStatusResponse> updateDeviceModelStatus(
        device.DeviceModel.UpdateDeviceModelStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateDeviceModelStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设备型号管理分页列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.DeviceModel.QueryDeviceModelPageResponse> queryDeviceModelPage(
        device.DeviceModel.QueryDeviceModelPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceModelPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.DeviceModel.QueryDeviceModelByTypeResponse> queryDeviceModelByType(
        device.DeviceModel.QueryDeviceModelByTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceModelByTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.DeviceModel.QueryDeviceModelByTypeResponse> queryEnableDeviceModelByType(
        device.DeviceModel.QueryDeviceModelByTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryEnableDeviceModelByTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过外治方案code获取支持的设备信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.DeviceModel.QueryDeviceByPlanTypeResponse> queryDeviceByPlanType(
        device.DeviceModel.QueryDeviceByPlanTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceByPlanTypeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_OR_UPDATE_DEVICE_MODEL = 0;
  private static final int METHODID_UPDATE_DEVICE_MODEL_STATUS = 1;
  private static final int METHODID_QUERY_DEVICE_MODEL_PAGE = 2;
  private static final int METHODID_QUERY_DEVICE_MODEL_BY_TYPE = 3;
  private static final int METHODID_QUERY_ENABLE_DEVICE_MODEL_BY_TYPE = 4;
  private static final int METHODID_QUERY_DEVICE_BY_PLAN_TYPE = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DeviceModelServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DeviceModelServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_OR_UPDATE_DEVICE_MODEL:
          serviceImpl.createOrUpdateDeviceModel((device.DeviceModel.CreateDeviceModelRequest) request,
              (io.grpc.stub.StreamObserver<device.DeviceModel.CreateDeviceModelResponse>) responseObserver);
          break;
        case METHODID_UPDATE_DEVICE_MODEL_STATUS:
          serviceImpl.updateDeviceModelStatus((device.DeviceModel.UpdateDeviceModelStatusRequest) request,
              (io.grpc.stub.StreamObserver<device.DeviceModel.UpdateDeviceModelStatusResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_MODEL_PAGE:
          serviceImpl.queryDeviceModelPage((device.DeviceModel.QueryDeviceModelPageRequest) request,
              (io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelPageResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_MODEL_BY_TYPE:
          serviceImpl.queryDeviceModelByType((device.DeviceModel.QueryDeviceModelByTypeRequest) request,
              (io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse>) responseObserver);
          break;
        case METHODID_QUERY_ENABLE_DEVICE_MODEL_BY_TYPE:
          serviceImpl.queryEnableDeviceModelByType((device.DeviceModel.QueryDeviceModelByTypeRequest) request,
              (io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_BY_PLAN_TYPE:
          serviceImpl.queryDeviceByPlanType((device.DeviceModel.QueryDeviceByPlanTypeRequest) request,
              (io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceByPlanTypeResponse>) responseObserver);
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

  private static abstract class DeviceModelServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DeviceModelServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return device.DeviceModel.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DeviceModelService");
    }
  }

  private static final class DeviceModelServiceFileDescriptorSupplier
      extends DeviceModelServiceBaseDescriptorSupplier {
    DeviceModelServiceFileDescriptorSupplier() {}
  }

  private static final class DeviceModelServiceMethodDescriptorSupplier
      extends DeviceModelServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DeviceModelServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DeviceModelServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DeviceModelServiceFileDescriptorSupplier())
              .addMethod(getCreateOrUpdateDeviceModelMethod())
              .addMethod(getUpdateDeviceModelStatusMethod())
              .addMethod(getQueryDeviceModelPageMethod())
              .addMethod(getQueryDeviceModelByTypeMethod())
              .addMethod(getQueryEnableDeviceModelByTypeMethod())
              .addMethod(getQueryDeviceByPlanTypeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
