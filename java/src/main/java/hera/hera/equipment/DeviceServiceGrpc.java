package hera.equipment;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 设备管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/equipment/equipment.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DeviceServiceGrpc {

  private DeviceServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.equipment.DeviceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<device.Device.CreateDeviceRequest,
      device.Device.CreateDeviceFlagResponse> getCreateDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateDevice",
      requestType = device.Device.CreateDeviceRequest.class,
      responseType = device.Device.CreateDeviceFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.CreateDeviceRequest,
      device.Device.CreateDeviceFlagResponse> getCreateDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.CreateDeviceRequest, device.Device.CreateDeviceFlagResponse> getCreateDeviceMethod;
    if ((getCreateDeviceMethod = DeviceServiceGrpc.getCreateDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getCreateDeviceMethod = DeviceServiceGrpc.getCreateDeviceMethod) == null) {
          DeviceServiceGrpc.getCreateDeviceMethod = getCreateDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.CreateDeviceRequest, device.Device.CreateDeviceFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.CreateDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.CreateDeviceFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("CreateDevice"))
              .build();
        }
      }
    }
    return getCreateDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.BatchCreateDeviceRequest,
      device.Device.BatchCreateDeviceFlagResponse> getBatchCreateDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchCreateDevice",
      requestType = device.Device.BatchCreateDeviceRequest.class,
      responseType = device.Device.BatchCreateDeviceFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.BatchCreateDeviceRequest,
      device.Device.BatchCreateDeviceFlagResponse> getBatchCreateDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.BatchCreateDeviceRequest, device.Device.BatchCreateDeviceFlagResponse> getBatchCreateDeviceMethod;
    if ((getBatchCreateDeviceMethod = DeviceServiceGrpc.getBatchCreateDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getBatchCreateDeviceMethod = DeviceServiceGrpc.getBatchCreateDeviceMethod) == null) {
          DeviceServiceGrpc.getBatchCreateDeviceMethod = getBatchCreateDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.BatchCreateDeviceRequest, device.Device.BatchCreateDeviceFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchCreateDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.BatchCreateDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.BatchCreateDeviceFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("BatchCreateDevice"))
              .build();
        }
      }
    }
    return getBatchCreateDeviceMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DeviceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceServiceStub>() {
        @java.lang.Override
        public DeviceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceServiceStub(channel, callOptions);
        }
      };
    return DeviceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DeviceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceServiceBlockingStub>() {
        @java.lang.Override
        public DeviceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceServiceBlockingStub(channel, callOptions);
        }
      };
    return DeviceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DeviceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceServiceFutureStub>() {
        @java.lang.Override
        public DeviceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceServiceFutureStub(channel, callOptions);
        }
      };
    return DeviceServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static abstract class DeviceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public void createDevice(device.Device.CreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.CreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public void batchCreateDevice(device.Device.BatchCreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.BatchCreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchCreateDeviceMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.CreateDeviceRequest,
                device.Device.CreateDeviceFlagResponse>(
                  this, METHODID_CREATE_DEVICE)))
          .addMethod(
            getBatchCreateDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.BatchCreateDeviceRequest,
                device.Device.BatchCreateDeviceFlagResponse>(
                  this, METHODID_BATCH_CREATE_DEVICE)))
          .build();
    }
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static final class DeviceServiceStub extends io.grpc.stub.AbstractAsyncStub<DeviceServiceStub> {
    private DeviceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public void createDevice(device.Device.CreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.CreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public void batchCreateDevice(device.Device.BatchCreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.BatchCreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchCreateDeviceMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static final class DeviceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DeviceServiceBlockingStub> {
    private DeviceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public device.Device.CreateDeviceFlagResponse createDevice(device.Device.CreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public device.Device.BatchCreateDeviceFlagResponse batchCreateDevice(device.Device.BatchCreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchCreateDeviceMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static final class DeviceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DeviceServiceFutureStub> {
    private DeviceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.CreateDeviceFlagResponse> createDevice(
        device.Device.CreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.BatchCreateDeviceFlagResponse> batchCreateDevice(
        device.Device.BatchCreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchCreateDeviceMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_DEVICE = 0;
  private static final int METHODID_BATCH_CREATE_DEVICE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DeviceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DeviceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_DEVICE:
          serviceImpl.createDevice((device.Device.CreateDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.CreateDeviceFlagResponse>) responseObserver);
          break;
        case METHODID_BATCH_CREATE_DEVICE:
          serviceImpl.batchCreateDevice((device.Device.BatchCreateDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.BatchCreateDeviceFlagResponse>) responseObserver);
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

  private static abstract class DeviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DeviceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.equipment.EquipmentOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DeviceService");
    }
  }

  private static final class DeviceServiceFileDescriptorSupplier
      extends DeviceServiceBaseDescriptorSupplier {
    DeviceServiceFileDescriptorSupplier() {}
  }

  private static final class DeviceServiceMethodDescriptorSupplier
      extends DeviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DeviceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DeviceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DeviceServiceFileDescriptorSupplier())
              .addMethod(getCreateDeviceMethod())
              .addMethod(getBatchCreateDeviceMethod())
              .build();
        }
      }
    }
    return result;
  }
}
