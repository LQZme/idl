package apollo.mechanism_config;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/mechanism_config/mechanism_config.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismConfigServiceGrpc {

  private MechanismConfigServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.mechanism_config.MechanismConfigService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest,
      com.google.protobuf.Empty> getAuthorizeMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AuthorizeMechanism",
      requestType = apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest,
      com.google.protobuf.Empty> getAuthorizeMechanismMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest, com.google.protobuf.Empty> getAuthorizeMechanismMethod;
    if ((getAuthorizeMechanismMethod = MechanismConfigServiceGrpc.getAuthorizeMechanismMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getAuthorizeMechanismMethod = MechanismConfigServiceGrpc.getAuthorizeMechanismMethod) == null) {
          MechanismConfigServiceGrpc.getAuthorizeMechanismMethod = getAuthorizeMechanismMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AuthorizeMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("AuthorizeMechanism"))
              .build();
        }
      }
    }
    return getAuthorizeMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest,
      com.google.protobuf.Empty> getGlobalAuthorizeMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GlobalAuthorizeMechanism",
      requestType = apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest,
      com.google.protobuf.Empty> getGlobalAuthorizeMechanismMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest, com.google.protobuf.Empty> getGlobalAuthorizeMechanismMethod;
    if ((getGlobalAuthorizeMechanismMethod = MechanismConfigServiceGrpc.getGlobalAuthorizeMechanismMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getGlobalAuthorizeMechanismMethod = MechanismConfigServiceGrpc.getGlobalAuthorizeMechanismMethod) == null) {
          MechanismConfigServiceGrpc.getGlobalAuthorizeMechanismMethod = getGlobalAuthorizeMechanismMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GlobalAuthorizeMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("GlobalAuthorizeMechanism"))
              .build();
        }
      }
    }
    return getGlobalAuthorizeMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> getGlobalMechanismConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GlobalMechanismConfig",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> getGlobalMechanismConfigMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> getGlobalMechanismConfigMethod;
    if ((getGlobalMechanismConfigMethod = MechanismConfigServiceGrpc.getGlobalMechanismConfigMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getGlobalMechanismConfigMethod = MechanismConfigServiceGrpc.getGlobalMechanismConfigMethod) == null) {
          MechanismConfigServiceGrpc.getGlobalMechanismConfigMethod = getGlobalMechanismConfigMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GlobalMechanismConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("GlobalMechanismConfig"))
              .build();
        }
      }
    }
    return getGlobalMechanismConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest,
      apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse> getListMechanismAuthorizeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMechanismAuthorize",
      requestType = apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest.class,
      responseType = apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest,
      apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse> getListMechanismAuthorizeMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest, apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse> getListMechanismAuthorizeMethod;
    if ((getListMechanismAuthorizeMethod = MechanismConfigServiceGrpc.getListMechanismAuthorizeMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getListMechanismAuthorizeMethod = MechanismConfigServiceGrpc.getListMechanismAuthorizeMethod) == null) {
          MechanismConfigServiceGrpc.getListMechanismAuthorizeMethod = getListMechanismAuthorizeMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest, apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMechanismAuthorize"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("ListMechanismAuthorize"))
              .build();
        }
      }
    }
    return getListMechanismAuthorizeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest,
      com.google.protobuf.Empty> getMechanismAuthorizeChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MechanismAuthorizeChangeStatus",
      requestType = apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest,
      com.google.protobuf.Empty> getMechanismAuthorizeChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest, com.google.protobuf.Empty> getMechanismAuthorizeChangeStatusMethod;
    if ((getMechanismAuthorizeChangeStatusMethod = MechanismConfigServiceGrpc.getMechanismAuthorizeChangeStatusMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getMechanismAuthorizeChangeStatusMethod = MechanismConfigServiceGrpc.getMechanismAuthorizeChangeStatusMethod) == null) {
          MechanismConfigServiceGrpc.getMechanismAuthorizeChangeStatusMethod = getMechanismAuthorizeChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MechanismAuthorizeChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("MechanismAuthorizeChangeStatus"))
              .build();
        }
      }
    }
    return getMechanismAuthorizeChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest,
      apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse> getGetMechanismConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMechanismConfig",
      requestType = apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest.class,
      responseType = apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest,
      apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse> getGetMechanismConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest, apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse> getGetMechanismConfigMethod;
    if ((getGetMechanismConfigMethod = MechanismConfigServiceGrpc.getGetMechanismConfigMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getGetMechanismConfigMethod = MechanismConfigServiceGrpc.getGetMechanismConfigMethod) == null) {
          MechanismConfigServiceGrpc.getGetMechanismConfigMethod = getGetMechanismConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest, apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMechanismConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("GetMechanismConfig"))
              .build();
        }
      }
    }
    return getGetMechanismConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest,
      apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> getMechanismConfigListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MechanismConfigList",
      requestType = apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest.class,
      responseType = apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest,
      apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> getMechanismConfigListMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest, apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> getMechanismConfigListMethod;
    if ((getMechanismConfigListMethod = MechanismConfigServiceGrpc.getMechanismConfigListMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getMechanismConfigListMethod = MechanismConfigServiceGrpc.getMechanismConfigListMethod) == null) {
          MechanismConfigServiceGrpc.getMechanismConfigListMethod = getMechanismConfigListMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest, apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MechanismConfigList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("MechanismConfigList"))
              .build();
        }
      }
    }
    return getMechanismConfigListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismConfigServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismConfigServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismConfigServiceStub>() {
        @java.lang.Override
        public MechanismConfigServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismConfigServiceStub(channel, callOptions);
        }
      };
    return MechanismConfigServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismConfigServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismConfigServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismConfigServiceBlockingStub>() {
        @java.lang.Override
        public MechanismConfigServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismConfigServiceBlockingStub(channel, callOptions);
        }
      };
    return MechanismConfigServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismConfigServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismConfigServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismConfigServiceFutureStub>() {
        @java.lang.Override
        public MechanismConfigServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismConfigServiceFutureStub(channel, callOptions);
        }
      };
    return MechanismConfigServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismConfigServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public void authorizeMechanism(apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthorizeMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public void globalAuthorizeMechanism(apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGlobalAuthorizeMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public void globalMechanismConfig(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGlobalMechanismConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public void listMechanismAuthorize(apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMechanismAuthorizeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 授权机构启用停用
     * </pre>
     */
    public void mechanismAuthorizeChangeStatus(apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismAuthorizeChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构配置项
     * </pre>
     */
    public void getMechanismConfig(apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMechanismConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     *前端使用机构配置
     * </pre>
     */
    public void mechanismConfigList(apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismConfigListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAuthorizeMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_AUTHORIZE_MECHANISM)))
          .addMethod(
            getGlobalAuthorizeMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_GLOBAL_AUTHORIZE_MECHANISM)))
          .addMethod(
            getGlobalMechanismConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse>(
                  this, METHODID_GLOBAL_MECHANISM_CONFIG)))
          .addMethod(
            getListMechanismAuthorizeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest,
                apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse>(
                  this, METHODID_LIST_MECHANISM_AUTHORIZE)))
          .addMethod(
            getMechanismAuthorizeChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_MECHANISM_AUTHORIZE_CHANGE_STATUS)))
          .addMethod(
            getGetMechanismConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest,
                apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse>(
                  this, METHODID_GET_MECHANISM_CONFIG)))
          .addMethod(
            getMechanismConfigListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest,
                apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse>(
                  this, METHODID_MECHANISM_CONFIG_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class MechanismConfigServiceStub extends io.grpc.stub.AbstractAsyncStub<MechanismConfigServiceStub> {
    private MechanismConfigServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismConfigServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismConfigServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public void authorizeMechanism(apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthorizeMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public void globalAuthorizeMechanism(apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGlobalAuthorizeMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public void globalMechanismConfig(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGlobalMechanismConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public void listMechanismAuthorize(apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMechanismAuthorizeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 授权机构启用停用
     * </pre>
     */
    public void mechanismAuthorizeChangeStatus(apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismAuthorizeChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构配置项
     * </pre>
     */
    public void getMechanismConfig(apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMechanismConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *前端使用机构配置
     * </pre>
     */
    public void mechanismConfigList(apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismConfigListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MechanismConfigServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismConfigServiceBlockingStub> {
    private MechanismConfigServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismConfigServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismConfigServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty authorizeMechanism(apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthorizeMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty globalAuthorizeMechanism(apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGlobalAuthorizeMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse globalMechanismConfig(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGlobalMechanismConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse listMechanismAuthorize(apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMechanismAuthorizeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 授权机构启用停用
     * </pre>
     */
    public com.google.protobuf.Empty mechanismAuthorizeChangeStatus(apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismAuthorizeChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构配置项
     * </pre>
     */
    public apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse getMechanismConfig(apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMechanismConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *前端使用机构配置
     * </pre>
     */
    public apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse mechanismConfigList(apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismConfigListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MechanismConfigServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismConfigServiceFutureStub> {
    private MechanismConfigServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismConfigServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismConfigServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> authorizeMechanism(
        apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthorizeMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 机构配置项启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> globalAuthorizeMechanism(
        apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGlobalAuthorizeMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> globalMechanismConfig(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGlobalMechanismConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse> listMechanismAuthorize(
        apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMechanismAuthorizeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 授权机构启用停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> mechanismAuthorizeChangeStatus(
        apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismAuthorizeChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构配置项
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse> getMechanismConfig(
        apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMechanismConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *前端使用机构配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> mechanismConfigList(
        apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismConfigListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_AUTHORIZE_MECHANISM = 0;
  private static final int METHODID_GLOBAL_AUTHORIZE_MECHANISM = 1;
  private static final int METHODID_GLOBAL_MECHANISM_CONFIG = 2;
  private static final int METHODID_LIST_MECHANISM_AUTHORIZE = 3;
  private static final int METHODID_MECHANISM_AUTHORIZE_CHANGE_STATUS = 4;
  private static final int METHODID_GET_MECHANISM_CONFIG = 5;
  private static final int METHODID_MECHANISM_CONFIG_LIST = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MechanismConfigServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismConfigServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_AUTHORIZE_MECHANISM:
          serviceImpl.authorizeMechanism((apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GLOBAL_AUTHORIZE_MECHANISM:
          serviceImpl.globalAuthorizeMechanism((apollo.mechanism_config.MechanismConfigClass.AuthorizeMechanismRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GLOBAL_MECHANISM_CONFIG:
          serviceImpl.globalMechanismConfig((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse>) responseObserver);
          break;
        case METHODID_LIST_MECHANISM_AUTHORIZE:
          serviceImpl.listMechanismAuthorize((apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.ListMechanismAuthorizeResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_AUTHORIZE_CHANGE_STATUS:
          serviceImpl.mechanismAuthorizeChangeStatus((apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_MECHANISM_CONFIG:
          serviceImpl.getMechanismConfig((apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_CONFIG_LIST:
          serviceImpl.mechanismConfigList((apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse>) responseObserver);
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

  private static abstract class MechanismConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismConfigServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.mechanism_config.MechanismConfigClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismConfigService");
    }
  }

  private static final class MechanismConfigServiceFileDescriptorSupplier
      extends MechanismConfigServiceBaseDescriptorSupplier {
    MechanismConfigServiceFileDescriptorSupplier() {}
  }

  private static final class MechanismConfigServiceMethodDescriptorSupplier
      extends MechanismConfigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismConfigServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismConfigServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismConfigServiceFileDescriptorSupplier())
              .addMethod(getAuthorizeMechanismMethod())
              .addMethod(getGlobalAuthorizeMechanismMethod())
              .addMethod(getGlobalMechanismConfigMethod())
              .addMethod(getListMechanismAuthorizeMethod())
              .addMethod(getMechanismAuthorizeChangeStatusMethod())
              .addMethod(getGetMechanismConfigMethod())
              .addMethod(getMechanismConfigListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
