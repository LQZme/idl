package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medicament_config.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicamentConfigServiceGrpc {

  private MedicamentConfigServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicamentConfigService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentConfig.GetDefaultConfigRequest,
      gaea.MedicamentConfig.DefaultConfigResponse> getGetDefaultConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDefaultConfig",
      requestType = gaea.MedicamentConfig.GetDefaultConfigRequest.class,
      responseType = gaea.MedicamentConfig.DefaultConfigResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentConfig.GetDefaultConfigRequest,
      gaea.MedicamentConfig.DefaultConfigResponse> getGetDefaultConfigMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentConfig.GetDefaultConfigRequest, gaea.MedicamentConfig.DefaultConfigResponse> getGetDefaultConfigMethod;
    if ((getGetDefaultConfigMethod = MedicamentConfigServiceGrpc.getGetDefaultConfigMethod) == null) {
      synchronized (MedicamentConfigServiceGrpc.class) {
        if ((getGetDefaultConfigMethod = MedicamentConfigServiceGrpc.getGetDefaultConfigMethod) == null) {
          MedicamentConfigServiceGrpc.getGetDefaultConfigMethod = getGetDefaultConfigMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentConfig.GetDefaultConfigRequest, gaea.MedicamentConfig.DefaultConfigResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDefaultConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.GetDefaultConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.DefaultConfigResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentConfigServiceMethodDescriptorSupplier("GetDefaultConfig"))
              .build();
        }
      }
    }
    return getGetDefaultConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentConfig.GetConfigRequest,
      gaea.MedicamentConfig.ConfigResponse> getGetConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConfig",
      requestType = gaea.MedicamentConfig.GetConfigRequest.class,
      responseType = gaea.MedicamentConfig.ConfigResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentConfig.GetConfigRequest,
      gaea.MedicamentConfig.ConfigResponse> getGetConfigMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentConfig.GetConfigRequest, gaea.MedicamentConfig.ConfigResponse> getGetConfigMethod;
    if ((getGetConfigMethod = MedicamentConfigServiceGrpc.getGetConfigMethod) == null) {
      synchronized (MedicamentConfigServiceGrpc.class) {
        if ((getGetConfigMethod = MedicamentConfigServiceGrpc.getGetConfigMethod) == null) {
          MedicamentConfigServiceGrpc.getGetConfigMethod = getGetConfigMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentConfig.GetConfigRequest, gaea.MedicamentConfig.ConfigResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.GetConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.ConfigResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentConfigServiceMethodDescriptorSupplier("GetConfig"))
              .build();
        }
      }
    }
    return getGetConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentConfig.UpdateDefaultConfigRequest,
      gaea.MedicamentConfig.FlagResponse> getUpdateDefaultConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateDefaultConfig",
      requestType = gaea.MedicamentConfig.UpdateDefaultConfigRequest.class,
      responseType = gaea.MedicamentConfig.FlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentConfig.UpdateDefaultConfigRequest,
      gaea.MedicamentConfig.FlagResponse> getUpdateDefaultConfigMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentConfig.UpdateDefaultConfigRequest, gaea.MedicamentConfig.FlagResponse> getUpdateDefaultConfigMethod;
    if ((getUpdateDefaultConfigMethod = MedicamentConfigServiceGrpc.getUpdateDefaultConfigMethod) == null) {
      synchronized (MedicamentConfigServiceGrpc.class) {
        if ((getUpdateDefaultConfigMethod = MedicamentConfigServiceGrpc.getUpdateDefaultConfigMethod) == null) {
          MedicamentConfigServiceGrpc.getUpdateDefaultConfigMethod = getUpdateDefaultConfigMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentConfig.UpdateDefaultConfigRequest, gaea.MedicamentConfig.FlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateDefaultConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.UpdateDefaultConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.FlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentConfigServiceMethodDescriptorSupplier("UpdateDefaultConfig"))
              .build();
        }
      }
    }
    return getUpdateDefaultConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentConfig.UpdateConfigRequest,
      gaea.MedicamentConfig.FlagResponse> getUpdateConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateConfig",
      requestType = gaea.MedicamentConfig.UpdateConfigRequest.class,
      responseType = gaea.MedicamentConfig.FlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentConfig.UpdateConfigRequest,
      gaea.MedicamentConfig.FlagResponse> getUpdateConfigMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentConfig.UpdateConfigRequest, gaea.MedicamentConfig.FlagResponse> getUpdateConfigMethod;
    if ((getUpdateConfigMethod = MedicamentConfigServiceGrpc.getUpdateConfigMethod) == null) {
      synchronized (MedicamentConfigServiceGrpc.class) {
        if ((getUpdateConfigMethod = MedicamentConfigServiceGrpc.getUpdateConfigMethod) == null) {
          MedicamentConfigServiceGrpc.getUpdateConfigMethod = getUpdateConfigMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentConfig.UpdateConfigRequest, gaea.MedicamentConfig.FlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.UpdateConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentConfig.FlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentConfigServiceMethodDescriptorSupplier("UpdateConfig"))
              .build();
        }
      }
    }
    return getUpdateConfigMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicamentConfigServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentConfigServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentConfigServiceStub>() {
        @java.lang.Override
        public MedicamentConfigServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentConfigServiceStub(channel, callOptions);
        }
      };
    return MedicamentConfigServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicamentConfigServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentConfigServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentConfigServiceBlockingStub>() {
        @java.lang.Override
        public MedicamentConfigServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentConfigServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicamentConfigServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicamentConfigServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentConfigServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentConfigServiceFutureStub>() {
        @java.lang.Override
        public MedicamentConfigServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentConfigServiceFutureStub(channel, callOptions);
        }
      };
    return MedicamentConfigServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicamentConfigServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取机构药品默认配置
     * </pre>
     */
    public void getDefaultConfig(gaea.MedicamentConfig.GetDefaultConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.DefaultConfigResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDefaultConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取药品配置
     * </pre>
     */
    public void getConfig(gaea.MedicamentConfig.GetConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.ConfigResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新机构药品默认配置
     * </pre>
     */
    public void updateDefaultConfig(gaea.MedicamentConfig.UpdateDefaultConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.FlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateDefaultConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新药品配置
     * </pre>
     */
    public void updateConfig(gaea.MedicamentConfig.UpdateConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.FlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateConfigMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetDefaultConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentConfig.GetDefaultConfigRequest,
                gaea.MedicamentConfig.DefaultConfigResponse>(
                  this, METHODID_GET_DEFAULT_CONFIG)))
          .addMethod(
            getGetConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentConfig.GetConfigRequest,
                gaea.MedicamentConfig.ConfigResponse>(
                  this, METHODID_GET_CONFIG)))
          .addMethod(
            getUpdateDefaultConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentConfig.UpdateDefaultConfigRequest,
                gaea.MedicamentConfig.FlagResponse>(
                  this, METHODID_UPDATE_DEFAULT_CONFIG)))
          .addMethod(
            getUpdateConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentConfig.UpdateConfigRequest,
                gaea.MedicamentConfig.FlagResponse>(
                  this, METHODID_UPDATE_CONFIG)))
          .build();
    }
  }

  /**
   */
  public static final class MedicamentConfigServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicamentConfigServiceStub> {
    private MedicamentConfigServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentConfigServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentConfigServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取机构药品默认配置
     * </pre>
     */
    public void getDefaultConfig(gaea.MedicamentConfig.GetDefaultConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.DefaultConfigResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDefaultConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取药品配置
     * </pre>
     */
    public void getConfig(gaea.MedicamentConfig.GetConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.ConfigResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新机构药品默认配置
     * </pre>
     */
    public void updateDefaultConfig(gaea.MedicamentConfig.UpdateDefaultConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.FlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateDefaultConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新药品配置
     * </pre>
     */
    public void updateConfig(gaea.MedicamentConfig.UpdateConfigRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicamentConfig.FlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateConfigMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicamentConfigServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicamentConfigServiceBlockingStub> {
    private MedicamentConfigServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentConfigServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentConfigServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取机构药品默认配置
     * </pre>
     */
    public gaea.MedicamentConfig.DefaultConfigResponse getDefaultConfig(gaea.MedicamentConfig.GetDefaultConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDefaultConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取药品配置
     * </pre>
     */
    public gaea.MedicamentConfig.ConfigResponse getConfig(gaea.MedicamentConfig.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新机构药品默认配置
     * </pre>
     */
    public gaea.MedicamentConfig.FlagResponse updateDefaultConfig(gaea.MedicamentConfig.UpdateDefaultConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateDefaultConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新药品配置
     * </pre>
     */
    public gaea.MedicamentConfig.FlagResponse updateConfig(gaea.MedicamentConfig.UpdateConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateConfigMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicamentConfigServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicamentConfigServiceFutureStub> {
    private MedicamentConfigServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentConfigServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentConfigServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取机构药品默认配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentConfig.DefaultConfigResponse> getDefaultConfig(
        gaea.MedicamentConfig.GetDefaultConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDefaultConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取药品配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentConfig.ConfigResponse> getConfig(
        gaea.MedicamentConfig.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新机构药品默认配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentConfig.FlagResponse> updateDefaultConfig(
        gaea.MedicamentConfig.UpdateDefaultConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateDefaultConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新药品配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentConfig.FlagResponse> updateConfig(
        gaea.MedicamentConfig.UpdateConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateConfigMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_DEFAULT_CONFIG = 0;
  private static final int METHODID_GET_CONFIG = 1;
  private static final int METHODID_UPDATE_DEFAULT_CONFIG = 2;
  private static final int METHODID_UPDATE_CONFIG = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicamentConfigServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicamentConfigServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_DEFAULT_CONFIG:
          serviceImpl.getDefaultConfig((gaea.MedicamentConfig.GetDefaultConfigRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentConfig.DefaultConfigResponse>) responseObserver);
          break;
        case METHODID_GET_CONFIG:
          serviceImpl.getConfig((gaea.MedicamentConfig.GetConfigRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentConfig.ConfigResponse>) responseObserver);
          break;
        case METHODID_UPDATE_DEFAULT_CONFIG:
          serviceImpl.updateDefaultConfig((gaea.MedicamentConfig.UpdateDefaultConfigRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentConfig.FlagResponse>) responseObserver);
          break;
        case METHODID_UPDATE_CONFIG:
          serviceImpl.updateConfig((gaea.MedicamentConfig.UpdateConfigRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentConfig.FlagResponse>) responseObserver);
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

  private static abstract class MedicamentConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicamentConfigServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.MedicamentConfig.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicamentConfigService");
    }
  }

  private static final class MedicamentConfigServiceFileDescriptorSupplier
      extends MedicamentConfigServiceBaseDescriptorSupplier {
    MedicamentConfigServiceFileDescriptorSupplier() {}
  }

  private static final class MedicamentConfigServiceMethodDescriptorSupplier
      extends MedicamentConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicamentConfigServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicamentConfigServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicamentConfigServiceFileDescriptorSupplier())
              .addMethod(getGetDefaultConfigMethod())
              .addMethod(getGetConfigMethod())
              .addMethod(getUpdateDefaultConfigMethod())
              .addMethod(getUpdateConfigMethod())
              .build();
        }
      }
    }
    return result;
  }
}
