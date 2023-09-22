package device;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *红外检查管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: device/check.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CheckServiceGrpc {

  private CheckServiceGrpc() {}

  public static final String SERVICE_NAME = "device.CheckService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<device.Check.InfraredDataRequest,
      device.Check.InfraredVo> getUploadInfraredMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadInfrared",
      requestType = device.Check.InfraredDataRequest.class,
      responseType = device.Check.InfraredVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.InfraredDataRequest,
      device.Check.InfraredVo> getUploadInfraredMethod() {
    io.grpc.MethodDescriptor<device.Check.InfraredDataRequest, device.Check.InfraredVo> getUploadInfraredMethod;
    if ((getUploadInfraredMethod = CheckServiceGrpc.getUploadInfraredMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getUploadInfraredMethod = CheckServiceGrpc.getUploadInfraredMethod) == null) {
          CheckServiceGrpc.getUploadInfraredMethod = getUploadInfraredMethod =
              io.grpc.MethodDescriptor.<device.Check.InfraredDataRequest, device.Check.InfraredVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadInfrared"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.InfraredDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.InfraredVo.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("UploadInfrared"))
              .build();
        }
      }
    }
    return getUploadInfraredMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CheckServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceStub>() {
        @java.lang.Override
        public CheckServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceStub(channel, callOptions);
        }
      };
    return CheckServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CheckServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceBlockingStub>() {
        @java.lang.Override
        public CheckServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceBlockingStub(channel, callOptions);
        }
      };
    return CheckServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CheckServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceFutureStub>() {
        @java.lang.Override
        public CheckServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceFutureStub(channel, callOptions);
        }
      };
    return CheckServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static abstract class CheckServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public void uploadInfrared(device.Check.InfraredDataRequest request,
        io.grpc.stub.StreamObserver<device.Check.InfraredVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUploadInfraredMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getUploadInfraredMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.InfraredDataRequest,
                device.Check.InfraredVo>(
                  this, METHODID_UPLOAD_INFRARED)))
          .build();
    }
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static final class CheckServiceStub extends io.grpc.stub.AbstractAsyncStub<CheckServiceStub> {
    private CheckServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public void uploadInfrared(device.Check.InfraredDataRequest request,
        io.grpc.stub.StreamObserver<device.Check.InfraredVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUploadInfraredMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static final class CheckServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CheckServiceBlockingStub> {
    private CheckServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public device.Check.InfraredVo uploadInfrared(device.Check.InfraredDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUploadInfraredMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static final class CheckServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CheckServiceFutureStub> {
    private CheckServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.InfraredVo> uploadInfrared(
        device.Check.InfraredDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUploadInfraredMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_UPLOAD_INFRARED = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CheckServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CheckServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_UPLOAD_INFRARED:
          serviceImpl.uploadInfrared((device.Check.InfraredDataRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.InfraredVo>) responseObserver);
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

  private static abstract class CheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CheckServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return device.Check.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CheckService");
    }
  }

  private static final class CheckServiceFileDescriptorSupplier
      extends CheckServiceBaseDescriptorSupplier {
    CheckServiceFileDescriptorSupplier() {}
  }

  private static final class CheckServiceMethodDescriptorSupplier
      extends CheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CheckServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CheckServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CheckServiceFileDescriptorSupplier())
              .addMethod(getUploadInfraredMethod())
              .build();
        }
      }
    }
    return result;
  }
}
