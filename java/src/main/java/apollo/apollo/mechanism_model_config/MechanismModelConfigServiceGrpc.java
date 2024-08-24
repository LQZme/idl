package apollo.mechanism_model_config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/mechanism_model_config/mechanism_model_config.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismModelConfigServiceGrpc {

  private MechanismModelConfigServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.mechanism_model_config.MechanismModelConfigService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest,
      com.google.protobuf.Empty> getSaveConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveConfig",
      requestType = apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest,
      com.google.protobuf.Empty> getSaveConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest, com.google.protobuf.Empty> getSaveConfigMethod;
    if ((getSaveConfigMethod = MechanismModelConfigServiceGrpc.getSaveConfigMethod) == null) {
      synchronized (MechanismModelConfigServiceGrpc.class) {
        if ((getSaveConfigMethod = MechanismModelConfigServiceGrpc.getSaveConfigMethod) == null) {
          MechanismModelConfigServiceGrpc.getSaveConfigMethod = getSaveConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismModelConfigServiceMethodDescriptorSupplier("SaveConfig"))
              .build();
        }
      }
    }
    return getSaveConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest,
      com.google.protobuf.Empty> getSaveWebhookConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveWebhookConfig",
      requestType = apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest,
      com.google.protobuf.Empty> getSaveWebhookConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest, com.google.protobuf.Empty> getSaveWebhookConfigMethod;
    if ((getSaveWebhookConfigMethod = MechanismModelConfigServiceGrpc.getSaveWebhookConfigMethod) == null) {
      synchronized (MechanismModelConfigServiceGrpc.class) {
        if ((getSaveWebhookConfigMethod = MechanismModelConfigServiceGrpc.getSaveWebhookConfigMethod) == null) {
          MechanismModelConfigServiceGrpc.getSaveWebhookConfigMethod = getSaveWebhookConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveWebhookConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismModelConfigServiceMethodDescriptorSupplier("SaveWebhookConfig"))
              .build();
        }
      }
    }
    return getSaveWebhookConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
      apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig> getGetConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConfig",
      requestType = apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest.class,
      responseType = apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
      apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig> getGetConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest, apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig> getGetConfigMethod;
    if ((getGetConfigMethod = MechanismModelConfigServiceGrpc.getGetConfigMethod) == null) {
      synchronized (MechanismModelConfigServiceGrpc.class) {
        if ((getGetConfigMethod = MechanismModelConfigServiceGrpc.getGetConfigMethod) == null) {
          MechanismModelConfigServiceGrpc.getGetConfigMethod = getGetConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest, apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismModelConfigServiceMethodDescriptorSupplier("GetConfig"))
              .build();
        }
      }
    }
    return getGetConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
      apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse> getGetCheckConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCheckConfig",
      requestType = apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest.class,
      responseType = apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
      apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse> getGetCheckConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest, apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse> getGetCheckConfigMethod;
    if ((getGetCheckConfigMethod = MechanismModelConfigServiceGrpc.getGetCheckConfigMethod) == null) {
      synchronized (MechanismModelConfigServiceGrpc.class) {
        if ((getGetCheckConfigMethod = MechanismModelConfigServiceGrpc.getGetCheckConfigMethod) == null) {
          MechanismModelConfigServiceGrpc.getGetCheckConfigMethod = getGetCheckConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest, apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCheckConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismModelConfigServiceMethodDescriptorSupplier("GetCheckConfig"))
              .build();
        }
      }
    }
    return getGetCheckConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
      apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse> getGetSystemConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSystemConfig",
      requestType = apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest.class,
      responseType = apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
      apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse> getGetSystemConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest, apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse> getGetSystemConfigMethod;
    if ((getGetSystemConfigMethod = MechanismModelConfigServiceGrpc.getGetSystemConfigMethod) == null) {
      synchronized (MechanismModelConfigServiceGrpc.class) {
        if ((getGetSystemConfigMethod = MechanismModelConfigServiceGrpc.getGetSystemConfigMethod) == null) {
          MechanismModelConfigServiceGrpc.getGetSystemConfigMethod = getGetSystemConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest, apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSystemConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismModelConfigServiceMethodDescriptorSupplier("GetSystemConfig"))
              .build();
        }
      }
    }
    return getGetSystemConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMechanismModelConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteMechanismModelConfig",
      requestType = apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMechanismModelConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMechanismModelConfigMethod;
    if ((getDeleteMechanismModelConfigMethod = MechanismModelConfigServiceGrpc.getDeleteMechanismModelConfigMethod) == null) {
      synchronized (MechanismModelConfigServiceGrpc.class) {
        if ((getDeleteMechanismModelConfigMethod = MechanismModelConfigServiceGrpc.getDeleteMechanismModelConfigMethod) == null) {
          MechanismModelConfigServiceGrpc.getDeleteMechanismModelConfigMethod = getDeleteMechanismModelConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteMechanismModelConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismModelConfigServiceMethodDescriptorSupplier("DeleteMechanismModelConfig"))
              .build();
        }
      }
    }
    return getDeleteMechanismModelConfigMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismModelConfigServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismModelConfigServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismModelConfigServiceStub>() {
        @java.lang.Override
        public MechanismModelConfigServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismModelConfigServiceStub(channel, callOptions);
        }
      };
    return MechanismModelConfigServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismModelConfigServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismModelConfigServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismModelConfigServiceBlockingStub>() {
        @java.lang.Override
        public MechanismModelConfigServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismModelConfigServiceBlockingStub(channel, callOptions);
        }
      };
    return MechanismModelConfigServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismModelConfigServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismModelConfigServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismModelConfigServiceFutureStub>() {
        @java.lang.Override
        public MechanismModelConfigServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismModelConfigServiceFutureStub(channel, callOptions);
        }
      };
    return MechanismModelConfigServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismModelConfigServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 保存配置
     * </pre>
     */
    public void saveConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public void saveWebhookConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveWebhookConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取配置
     * </pre>
     */
    public void getConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取检查配置
     * </pre>
     */
    public void getCheckConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCheckConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取机构和全局配置
     * </pre>
     */
    public void getSystemConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSystemConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     *删除机构配置
     * </pre>
     */
    public void deleteMechanismModelConfig(apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMechanismModelConfigMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSaveConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE_CONFIG)))
          .addMethod(
            getSaveWebhookConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE_WEBHOOK_CONFIG)))
          .addMethod(
            getGetConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
                apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig>(
                  this, METHODID_GET_CONFIG)))
          .addMethod(
            getGetCheckConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
                apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse>(
                  this, METHODID_GET_CHECK_CONFIG)))
          .addMethod(
            getGetSystemConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest,
                apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse>(
                  this, METHODID_GET_SYSTEM_CONFIG)))
          .addMethod(
            getDeleteMechanismModelConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_MECHANISM_MODEL_CONFIG)))
          .build();
    }
  }

  /**
   */
  public static final class MechanismModelConfigServiceStub extends io.grpc.stub.AbstractAsyncStub<MechanismModelConfigServiceStub> {
    private MechanismModelConfigServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismModelConfigServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismModelConfigServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存配置
     * </pre>
     */
    public void saveConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public void saveWebhookConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveWebhookConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取配置
     * </pre>
     */
    public void getConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取检查配置
     * </pre>
     */
    public void getCheckConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCheckConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取机构和全局配置
     * </pre>
     */
    public void getSystemConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSystemConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *删除机构配置
     * </pre>
     */
    public void deleteMechanismModelConfig(apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMechanismModelConfigMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MechanismModelConfigServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismModelConfigServiceBlockingStub> {
    private MechanismModelConfigServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismModelConfigServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismModelConfigServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存配置
     * </pre>
     */
    public com.google.protobuf.Empty saveConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public com.google.protobuf.Empty saveWebhookConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveWebhookConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取配置
     * </pre>
     */
    public apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig getConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取检查配置
     * </pre>
     */
    public apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse getCheckConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCheckConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取机构和全局配置
     * </pre>
     */
    public apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse getSystemConfig(apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSystemConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *删除机构配置
     * </pre>
     */
    public com.google.protobuf.Empty deleteMechanismModelConfig(apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMechanismModelConfigMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MechanismModelConfigServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismModelConfigServiceFutureStub> {
    private MechanismModelConfigServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismModelConfigServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismModelConfigServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> saveConfig(
        apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> saveWebhookConfig(
        apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveWebhookConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig> getConfig(
        apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取检查配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse> getCheckConfig(
        apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCheckConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取机构和全局配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse> getSystemConfig(
        apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSystemConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *删除机构配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteMechanismModelConfig(
        apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMechanismModelConfigMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SAVE_CONFIG = 0;
  private static final int METHODID_SAVE_WEBHOOK_CONFIG = 1;
  private static final int METHODID_GET_CONFIG = 2;
  private static final int METHODID_GET_CHECK_CONFIG = 3;
  private static final int METHODID_GET_SYSTEM_CONFIG = 4;
  private static final int METHODID_DELETE_MECHANISM_MODEL_CONFIG = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MechanismModelConfigServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismModelConfigServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SAVE_CONFIG:
          serviceImpl.saveConfig((apollo.mechanism_model_config.MechanismModelConfigClass.SaveConfigRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SAVE_WEBHOOK_CONFIG:
          serviceImpl.saveWebhookConfig((apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_CONFIG:
          serviceImpl.getConfig((apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.MechanismModelConfig>) responseObserver);
          break;
        case METHODID_GET_CHECK_CONFIG:
          serviceImpl.getCheckConfig((apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.GetCheckConfigResponse>) responseObserver);
          break;
        case METHODID_GET_SYSTEM_CONFIG:
          serviceImpl.getSystemConfig((apollo.mechanism_model_config.MechanismModelConfigClass.GetConfigRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_model_config.MechanismModelConfigClass.GetSystemConfigResponse>) responseObserver);
          break;
        case METHODID_DELETE_MECHANISM_MODEL_CONFIG:
          serviceImpl.deleteMechanismModelConfig((apollo.mechanism_model_config.MechanismModelConfigClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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

  private static abstract class MechanismModelConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismModelConfigServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.mechanism_model_config.MechanismModelConfigClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismModelConfigService");
    }
  }

  private static final class MechanismModelConfigServiceFileDescriptorSupplier
      extends MechanismModelConfigServiceBaseDescriptorSupplier {
    MechanismModelConfigServiceFileDescriptorSupplier() {}
  }

  private static final class MechanismModelConfigServiceMethodDescriptorSupplier
      extends MechanismModelConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismModelConfigServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismModelConfigServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismModelConfigServiceFileDescriptorSupplier())
              .addMethod(getSaveConfigMethod())
              .addMethod(getSaveWebhookConfigMethod())
              .addMethod(getGetConfigMethod())
              .addMethod(getGetCheckConfigMethod())
              .addMethod(getGetSystemConfigMethod())
              .addMethod(getDeleteMechanismModelConfigMethod())
              .build();
        }
      }
    }
    return result;
  }
}
