package apollo.config_switch;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/config_switch/config_switch.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ConfigSwitchServiceGrpc {

  private ConfigSwitchServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.config_switch.ConfigSwitchService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListRequest,
      apollo.config_switch.ConfigSwitchClass.ListResponse> getListSwitchConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSwitchConfig",
      requestType = apollo.config_switch.ConfigSwitchClass.ListRequest.class,
      responseType = apollo.config_switch.ConfigSwitchClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListRequest,
      apollo.config_switch.ConfigSwitchClass.ListResponse> getListSwitchConfigMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListRequest, apollo.config_switch.ConfigSwitchClass.ListResponse> getListSwitchConfigMethod;
    if ((getListSwitchConfigMethod = ConfigSwitchServiceGrpc.getListSwitchConfigMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getListSwitchConfigMethod = ConfigSwitchServiceGrpc.getListSwitchConfigMethod) == null) {
          ConfigSwitchServiceGrpc.getListSwitchConfigMethod = getListSwitchConfigMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.ListRequest, apollo.config_switch.ConfigSwitchClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSwitchConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("ListSwitchConfig"))
              .build();
        }
      }
    }
    return getListSwitchConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest,
      com.google.protobuf.Empty> getCreateUpdateSwitchConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdateSwitchConfig",
      requestType = apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest,
      com.google.protobuf.Empty> getCreateUpdateSwitchConfigMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest, com.google.protobuf.Empty> getCreateUpdateSwitchConfigMethod;
    if ((getCreateUpdateSwitchConfigMethod = ConfigSwitchServiceGrpc.getCreateUpdateSwitchConfigMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getCreateUpdateSwitchConfigMethod = ConfigSwitchServiceGrpc.getCreateUpdateSwitchConfigMethod) == null) {
          ConfigSwitchServiceGrpc.getCreateUpdateSwitchConfigMethod = getCreateUpdateSwitchConfigMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateSwitchConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("CreateUpdateSwitchConfig"))
              .build();
        }
      }
    }
    return getCreateUpdateSwitchConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListSwitchRequest,
      apollo.config_switch.ConfigSwitchClass.ListSwitchResponse> getListSwitchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSwitch",
      requestType = apollo.config_switch.ConfigSwitchClass.ListSwitchRequest.class,
      responseType = apollo.config_switch.ConfigSwitchClass.ListSwitchResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListSwitchRequest,
      apollo.config_switch.ConfigSwitchClass.ListSwitchResponse> getListSwitchMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListSwitchRequest, apollo.config_switch.ConfigSwitchClass.ListSwitchResponse> getListSwitchMethod;
    if ((getListSwitchMethod = ConfigSwitchServiceGrpc.getListSwitchMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getListSwitchMethod = ConfigSwitchServiceGrpc.getListSwitchMethod) == null) {
          ConfigSwitchServiceGrpc.getListSwitchMethod = getListSwitchMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.ListSwitchRequest, apollo.config_switch.ConfigSwitchClass.ListSwitchResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSwitch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListSwitchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListSwitchResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("ListSwitch"))
              .build();
        }
      }
    }
    return getListSwitchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.SwitchItem,
      com.google.protobuf.Empty> getCreateUpdateSwitchItemMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdateSwitchItem",
      requestType = apollo.config_switch.ConfigSwitchClass.SwitchItem.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.SwitchItem,
      com.google.protobuf.Empty> getCreateUpdateSwitchItemMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.SwitchItem, com.google.protobuf.Empty> getCreateUpdateSwitchItemMethod;
    if ((getCreateUpdateSwitchItemMethod = ConfigSwitchServiceGrpc.getCreateUpdateSwitchItemMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getCreateUpdateSwitchItemMethod = ConfigSwitchServiceGrpc.getCreateUpdateSwitchItemMethod) == null) {
          ConfigSwitchServiceGrpc.getCreateUpdateSwitchItemMethod = getCreateUpdateSwitchItemMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.SwitchItem, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateSwitchItem"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.SwitchItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("CreateUpdateSwitchItem"))
              .build();
        }
      }
    }
    return getCreateUpdateSwitchItemMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest,
      com.google.protobuf.Empty> getDeleteSwitchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteSwitch",
      requestType = apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest,
      com.google.protobuf.Empty> getDeleteSwitchMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest, com.google.protobuf.Empty> getDeleteSwitchMethod;
    if ((getDeleteSwitchMethod = ConfigSwitchServiceGrpc.getDeleteSwitchMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getDeleteSwitchMethod = ConfigSwitchServiceGrpc.getDeleteSwitchMethod) == null) {
          ConfigSwitchServiceGrpc.getDeleteSwitchMethod = getDeleteSwitchMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteSwitch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("DeleteSwitch"))
              .build();
        }
      }
    }
    return getDeleteSwitchMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ConfigSwitchServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ConfigSwitchServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ConfigSwitchServiceStub>() {
        @java.lang.Override
        public ConfigSwitchServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ConfigSwitchServiceStub(channel, callOptions);
        }
      };
    return ConfigSwitchServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ConfigSwitchServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ConfigSwitchServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ConfigSwitchServiceBlockingStub>() {
        @java.lang.Override
        public ConfigSwitchServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ConfigSwitchServiceBlockingStub(channel, callOptions);
        }
      };
    return ConfigSwitchServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ConfigSwitchServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ConfigSwitchServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ConfigSwitchServiceFutureStub>() {
        @java.lang.Override
        public ConfigSwitchServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ConfigSwitchServiceFutureStub(channel, callOptions);
        }
      };
    return ConfigSwitchServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ConfigSwitchServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取配置列表
     * </pre>
     */
    public void listSwitchConfig(apollo.config_switch.ConfigSwitchClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSwitchConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建更新配置
     * </pre>
     */
    public void createUpdateSwitchConfig(apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateSwitchConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取配置项列表
     * </pre>
     */
    public void listSwitch(apollo.config_switch.ConfigSwitchClass.ListSwitchRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListSwitchResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSwitchMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建更新配置项
     * </pre>
     */
    public void createUpdateSwitchItem(apollo.config_switch.ConfigSwitchClass.SwitchItem request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateSwitchItemMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除配置项
     * </pre>
     */
    public void deleteSwitch(apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteSwitchMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListSwitchConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.ListRequest,
                apollo.config_switch.ConfigSwitchClass.ListResponse>(
                  this, METHODID_LIST_SWITCH_CONFIG)))
          .addMethod(
            getCreateUpdateSwitchConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_UPDATE_SWITCH_CONFIG)))
          .addMethod(
            getListSwitchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.ListSwitchRequest,
                apollo.config_switch.ConfigSwitchClass.ListSwitchResponse>(
                  this, METHODID_LIST_SWITCH)))
          .addMethod(
            getCreateUpdateSwitchItemMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.SwitchItem,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_UPDATE_SWITCH_ITEM)))
          .addMethod(
            getDeleteSwitchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_SWITCH)))
          .build();
    }
  }

  /**
   */
  public static final class ConfigSwitchServiceStub extends io.grpc.stub.AbstractAsyncStub<ConfigSwitchServiceStub> {
    private ConfigSwitchServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ConfigSwitchServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ConfigSwitchServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置列表
     * </pre>
     */
    public void listSwitchConfig(apollo.config_switch.ConfigSwitchClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSwitchConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建更新配置
     * </pre>
     */
    public void createUpdateSwitchConfig(apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateSwitchConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取配置项列表
     * </pre>
     */
    public void listSwitch(apollo.config_switch.ConfigSwitchClass.ListSwitchRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListSwitchResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSwitchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建更新配置项
     * </pre>
     */
    public void createUpdateSwitchItem(apollo.config_switch.ConfigSwitchClass.SwitchItem request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateSwitchItemMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除配置项
     * </pre>
     */
    public void deleteSwitch(apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteSwitchMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ConfigSwitchServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ConfigSwitchServiceBlockingStub> {
    private ConfigSwitchServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ConfigSwitchServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ConfigSwitchServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置列表
     * </pre>
     */
    public apollo.config_switch.ConfigSwitchClass.ListResponse listSwitchConfig(apollo.config_switch.ConfigSwitchClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSwitchConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建更新配置
     * </pre>
     */
    public com.google.protobuf.Empty createUpdateSwitchConfig(apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateSwitchConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取配置项列表
     * </pre>
     */
    public apollo.config_switch.ConfigSwitchClass.ListSwitchResponse listSwitch(apollo.config_switch.ConfigSwitchClass.ListSwitchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSwitchMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建更新配置项
     * </pre>
     */
    public com.google.protobuf.Empty createUpdateSwitchItem(apollo.config_switch.ConfigSwitchClass.SwitchItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateSwitchItemMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除配置项
     * </pre>
     */
    public com.google.protobuf.Empty deleteSwitch(apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteSwitchMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ConfigSwitchServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ConfigSwitchServiceFutureStub> {
    private ConfigSwitchServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ConfigSwitchServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ConfigSwitchServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.config_switch.ConfigSwitchClass.ListResponse> listSwitchConfig(
        apollo.config_switch.ConfigSwitchClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSwitchConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建更新配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUpdateSwitchConfig(
        apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateSwitchConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取配置项列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.config_switch.ConfigSwitchClass.ListSwitchResponse> listSwitch(
        apollo.config_switch.ConfigSwitchClass.ListSwitchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSwitchMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建更新配置项
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUpdateSwitchItem(
        apollo.config_switch.ConfigSwitchClass.SwitchItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateSwitchItemMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除配置项
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteSwitch(
        apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteSwitchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_SWITCH_CONFIG = 0;
  private static final int METHODID_CREATE_UPDATE_SWITCH_CONFIG = 1;
  private static final int METHODID_LIST_SWITCH = 2;
  private static final int METHODID_CREATE_UPDATE_SWITCH_ITEM = 3;
  private static final int METHODID_DELETE_SWITCH = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ConfigSwitchServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ConfigSwitchServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_SWITCH_CONFIG:
          serviceImpl.listSwitchConfig((apollo.config_switch.ConfigSwitchClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_SWITCH_CONFIG:
          serviceImpl.createUpdateSwitchConfig((apollo.config_switch.ConfigSwitchClass.CreateUpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST_SWITCH:
          serviceImpl.listSwitch((apollo.config_switch.ConfigSwitchClass.ListSwitchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListSwitchResponse>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_SWITCH_ITEM:
          serviceImpl.createUpdateSwitchItem((apollo.config_switch.ConfigSwitchClass.SwitchItem) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_SWITCH:
          serviceImpl.deleteSwitch((apollo.config_switch.ConfigSwitchClass.DeleteSwitchRequest) request,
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

  private static abstract class ConfigSwitchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ConfigSwitchServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.config_switch.ConfigSwitchClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ConfigSwitchService");
    }
  }

  private static final class ConfigSwitchServiceFileDescriptorSupplier
      extends ConfigSwitchServiceBaseDescriptorSupplier {
    ConfigSwitchServiceFileDescriptorSupplier() {}
  }

  private static final class ConfigSwitchServiceMethodDescriptorSupplier
      extends ConfigSwitchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ConfigSwitchServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ConfigSwitchServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ConfigSwitchServiceFileDescriptorSupplier())
              .addMethod(getListSwitchConfigMethod())
              .addMethod(getCreateUpdateSwitchConfigMethod())
              .addMethod(getListSwitchMethod())
              .addMethod(getCreateUpdateSwitchItemMethod())
              .addMethod(getDeleteSwitchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
