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
  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListPersonalRequest,
      apollo.config_switch.ConfigSwitchClass.ListPersonalResponse> getListPersonalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPersonal",
      requestType = apollo.config_switch.ConfigSwitchClass.ListPersonalRequest.class,
      responseType = apollo.config_switch.ConfigSwitchClass.ListPersonalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListPersonalRequest,
      apollo.config_switch.ConfigSwitchClass.ListPersonalResponse> getListPersonalMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListPersonalRequest, apollo.config_switch.ConfigSwitchClass.ListPersonalResponse> getListPersonalMethod;
    if ((getListPersonalMethod = ConfigSwitchServiceGrpc.getListPersonalMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getListPersonalMethod = ConfigSwitchServiceGrpc.getListPersonalMethod) == null) {
          ConfigSwitchServiceGrpc.getListPersonalMethod = getListPersonalMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.ListPersonalRequest, apollo.config_switch.ConfigSwitchClass.ListPersonalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPersonal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListPersonalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListPersonalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("ListPersonal"))
              .build();
        }
      }
    }
    return getListPersonalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListGlobalRequest,
      apollo.config_switch.ConfigSwitchClass.ListGlobalResponse> getListGlobalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListGlobal",
      requestType = apollo.config_switch.ConfigSwitchClass.ListGlobalRequest.class,
      responseType = apollo.config_switch.ConfigSwitchClass.ListGlobalResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListGlobalRequest,
      apollo.config_switch.ConfigSwitchClass.ListGlobalResponse> getListGlobalMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.ListGlobalRequest, apollo.config_switch.ConfigSwitchClass.ListGlobalResponse> getListGlobalMethod;
    if ((getListGlobalMethod = ConfigSwitchServiceGrpc.getListGlobalMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getListGlobalMethod = ConfigSwitchServiceGrpc.getListGlobalMethod) == null) {
          ConfigSwitchServiceGrpc.getListGlobalMethod = getListGlobalMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.ListGlobalRequest, apollo.config_switch.ConfigSwitchClass.ListGlobalResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListGlobal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListGlobalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.ListGlobalResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("ListGlobal"))
              .build();
        }
      }
    }
    return getListGlobalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest,
      com.google.protobuf.Empty> getCreateUpdatePersonalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePersonal",
      requestType = apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest,
      com.google.protobuf.Empty> getCreateUpdatePersonalMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest, com.google.protobuf.Empty> getCreateUpdatePersonalMethod;
    if ((getCreateUpdatePersonalMethod = ConfigSwitchServiceGrpc.getCreateUpdatePersonalMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getCreateUpdatePersonalMethod = ConfigSwitchServiceGrpc.getCreateUpdatePersonalMethod) == null) {
          ConfigSwitchServiceGrpc.getCreateUpdatePersonalMethod = getCreateUpdatePersonalMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePersonal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("CreateUpdatePersonal"))
              .build();
        }
      }
    }
    return getCreateUpdatePersonalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest,
      com.google.protobuf.Empty> getCreateUpdateGlobalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdateGlobal",
      requestType = apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest,
      com.google.protobuf.Empty> getCreateUpdateGlobalMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest, com.google.protobuf.Empty> getCreateUpdateGlobalMethod;
    if ((getCreateUpdateGlobalMethod = ConfigSwitchServiceGrpc.getCreateUpdateGlobalMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getCreateUpdateGlobalMethod = ConfigSwitchServiceGrpc.getCreateUpdateGlobalMethod) == null) {
          ConfigSwitchServiceGrpc.getCreateUpdateGlobalMethod = getCreateUpdateGlobalMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateGlobal"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("CreateUpdateGlobal"))
              .build();
        }
      }
    }
    return getCreateUpdateGlobalMethod;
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
      com.google.protobuf.Empty> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.config_switch.ConfigSwitchClass.SwitchItem.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.SwitchItem,
      com.google.protobuf.Empty> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.config_switch.ConfigSwitchClass.SwitchItem, com.google.protobuf.Empty> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = ConfigSwitchServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (ConfigSwitchServiceGrpc.class) {
        if ((getCreateUpdateMethod = ConfigSwitchServiceGrpc.getCreateUpdateMethod) == null) {
          ConfigSwitchServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.config_switch.ConfigSwitchClass.SwitchItem, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.config_switch.ConfigSwitchClass.SwitchItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConfigSwitchServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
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
     * 获取个人配置列表
     * </pre>
     */
    public void listPersonal(apollo.config_switch.ConfigSwitchClass.ListPersonalRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListPersonalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPersonalMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public void listGlobal(apollo.config_switch.ConfigSwitchClass.ListGlobalRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListGlobalResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListGlobalMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建更新个人配置
     * </pre>
     */
    public void createUpdatePersonal(apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePersonalMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建更新全局配置
     * </pre>
     */
    public void createUpdateGlobal(apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateGlobalMethod(), responseObserver);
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
    public void createUpdate(apollo.config_switch.ConfigSwitchClass.SwitchItem request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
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
            getListPersonalMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.ListPersonalRequest,
                apollo.config_switch.ConfigSwitchClass.ListPersonalResponse>(
                  this, METHODID_LIST_PERSONAL)))
          .addMethod(
            getListGlobalMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.ListGlobalRequest,
                apollo.config_switch.ConfigSwitchClass.ListGlobalResponse>(
                  this, METHODID_LIST_GLOBAL)))
          .addMethod(
            getCreateUpdatePersonalMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_UPDATE_PERSONAL)))
          .addMethod(
            getCreateUpdateGlobalMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_UPDATE_GLOBAL)))
          .addMethod(
            getListSwitchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.ListSwitchRequest,
                apollo.config_switch.ConfigSwitchClass.ListSwitchResponse>(
                  this, METHODID_LIST_SWITCH)))
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.config_switch.ConfigSwitchClass.SwitchItem,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_UPDATE)))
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
     * 获取个人配置列表
     * </pre>
     */
    public void listPersonal(apollo.config_switch.ConfigSwitchClass.ListPersonalRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListPersonalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPersonalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public void listGlobal(apollo.config_switch.ConfigSwitchClass.ListGlobalRequest request,
        io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListGlobalResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListGlobalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建更新个人配置
     * </pre>
     */
    public void createUpdatePersonal(apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePersonalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建更新全局配置
     * </pre>
     */
    public void createUpdateGlobal(apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateGlobalMethod(), getCallOptions()), request, responseObserver);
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
    public void createUpdate(apollo.config_switch.ConfigSwitchClass.SwitchItem request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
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
     * 获取个人配置列表
     * </pre>
     */
    public apollo.config_switch.ConfigSwitchClass.ListPersonalResponse listPersonal(apollo.config_switch.ConfigSwitchClass.ListPersonalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPersonalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public apollo.config_switch.ConfigSwitchClass.ListGlobalResponse listGlobal(apollo.config_switch.ConfigSwitchClass.ListGlobalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListGlobalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建更新个人配置
     * </pre>
     */
    public com.google.protobuf.Empty createUpdatePersonal(apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePersonalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建更新全局配置
     * </pre>
     */
    public com.google.protobuf.Empty createUpdateGlobal(apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateGlobalMethod(), getCallOptions(), request);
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
    public com.google.protobuf.Empty createUpdate(apollo.config_switch.ConfigSwitchClass.SwitchItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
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
     * 获取个人配置列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.config_switch.ConfigSwitchClass.ListPersonalResponse> listPersonal(
        apollo.config_switch.ConfigSwitchClass.ListPersonalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPersonalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.config_switch.ConfigSwitchClass.ListGlobalResponse> listGlobal(
        apollo.config_switch.ConfigSwitchClass.ListGlobalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListGlobalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建更新个人配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUpdatePersonal(
        apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePersonalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建更新全局配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUpdateGlobal(
        apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateGlobalMethod(), getCallOptions()), request);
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
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUpdate(
        apollo.config_switch.ConfigSwitchClass.SwitchItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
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

  private static final int METHODID_LIST_PERSONAL = 0;
  private static final int METHODID_LIST_GLOBAL = 1;
  private static final int METHODID_CREATE_UPDATE_PERSONAL = 2;
  private static final int METHODID_CREATE_UPDATE_GLOBAL = 3;
  private static final int METHODID_LIST_SWITCH = 4;
  private static final int METHODID_CREATE_UPDATE = 5;
  private static final int METHODID_DELETE_SWITCH = 6;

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
        case METHODID_LIST_PERSONAL:
          serviceImpl.listPersonal((apollo.config_switch.ConfigSwitchClass.ListPersonalRequest) request,
              (io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListPersonalResponse>) responseObserver);
          break;
        case METHODID_LIST_GLOBAL:
          serviceImpl.listGlobal((apollo.config_switch.ConfigSwitchClass.ListGlobalRequest) request,
              (io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListGlobalResponse>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_PERSONAL:
          serviceImpl.createUpdatePersonal((apollo.config_switch.ConfigSwitchClass.CreateUpdatePersonalRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_GLOBAL:
          serviceImpl.createUpdateGlobal((apollo.config_switch.ConfigSwitchClass.CreateUpdateGlobalRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST_SWITCH:
          serviceImpl.listSwitch((apollo.config_switch.ConfigSwitchClass.ListSwitchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.config_switch.ConfigSwitchClass.ListSwitchResponse>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.config_switch.ConfigSwitchClass.SwitchItem) request,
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
              .addMethod(getListPersonalMethod())
              .addMethod(getListGlobalMethod())
              .addMethod(getCreateUpdatePersonalMethod())
              .addMethod(getCreateUpdateGlobalMethod())
              .addMethod(getListSwitchMethod())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getDeleteSwitchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
