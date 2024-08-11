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

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest,
      com.google.protobuf.Empty> getGlobalConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GlobalConfig",
      requestType = apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest,
      com.google.protobuf.Empty> getGlobalConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest, com.google.protobuf.Empty> getGlobalConfigMethod;
    if ((getGlobalConfigMethod = MechanismConfigServiceGrpc.getGlobalConfigMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getGlobalConfigMethod = MechanismConfigServiceGrpc.getGlobalConfigMethod) == null) {
          MechanismConfigServiceGrpc.getGlobalConfigMethod = getGlobalConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GlobalConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("GlobalConfig"))
              .build();
        }
      }
    }
    return getGlobalConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest,
      apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> getGlobalConfigListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GlobalConfigList",
      requestType = apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest.class,
      responseType = apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest,
      apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> getGlobalConfigListMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest, apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> getGlobalConfigListMethod;
    if ((getGlobalConfigListMethod = MechanismConfigServiceGrpc.getGlobalConfigListMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getGlobalConfigListMethod = MechanismConfigServiceGrpc.getGlobalConfigListMethod) == null) {
          MechanismConfigServiceGrpc.getGlobalConfigListMethod = getGlobalConfigListMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest, apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GlobalConfigList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("GlobalConfigList"))
              .build();
        }
      }
    }
    return getGlobalConfigListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest,
      apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse> getMechanismAuthorizeListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MechanismAuthorizeList",
      requestType = apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest.class,
      responseType = apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest,
      apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse> getMechanismAuthorizeListMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest, apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse> getMechanismAuthorizeListMethod;
    if ((getMechanismAuthorizeListMethod = MechanismConfigServiceGrpc.getMechanismAuthorizeListMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getMechanismAuthorizeListMethod = MechanismConfigServiceGrpc.getMechanismAuthorizeListMethod) == null) {
          MechanismConfigServiceGrpc.getMechanismAuthorizeListMethod = getMechanismAuthorizeListMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest, apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MechanismAuthorizeList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("MechanismAuthorizeList"))
              .build();
        }
      }
    }
    return getMechanismAuthorizeListMethod;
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

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest,
      com.google.protobuf.Empty> getRelevanceReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RelevanceReport",
      requestType = apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest,
      com.google.protobuf.Empty> getRelevanceReportMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest, com.google.protobuf.Empty> getRelevanceReportMethod;
    if ((getRelevanceReportMethod = MechanismConfigServiceGrpc.getRelevanceReportMethod) == null) {
      synchronized (MechanismConfigServiceGrpc.class) {
        if ((getRelevanceReportMethod = MechanismConfigServiceGrpc.getRelevanceReportMethod) == null) {
          MechanismConfigServiceGrpc.getRelevanceReportMethod = getRelevanceReportMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RelevanceReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismConfigServiceMethodDescriptorSupplier("RelevanceReport"))
              .build();
        }
      }
    }
    return getRelevanceReportMethod;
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
     * 全局机构配置项启用、停用
     * </pre>
     */
    public void globalConfig(apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGlobalConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public void globalConfigList(apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGlobalConfigListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public void mechanismAuthorizeList(apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismAuthorizeListMethod(), responseObserver);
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
     *机构配置管理报告
     * </pre>
     */
    public void relevanceReport(apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRelevanceReportMethod(), responseObserver);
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
            getGlobalConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_GLOBAL_CONFIG)))
          .addMethod(
            getGlobalConfigListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest,
                apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse>(
                  this, METHODID_GLOBAL_CONFIG_LIST)))
          .addMethod(
            getMechanismAuthorizeListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest,
                apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse>(
                  this, METHODID_MECHANISM_AUTHORIZE_LIST)))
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
            getRelevanceReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_RELEVANCE_REPORT)))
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
     * 全局机构配置项启用、停用
     * </pre>
     */
    public void globalConfig(apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGlobalConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public void globalConfigList(apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGlobalConfigListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public void mechanismAuthorizeList(apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismAuthorizeListMethod(), getCallOptions()), request, responseObserver);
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
     *机构配置管理报告
     * </pre>
     */
    public void relevanceReport(apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRelevanceReportMethod(), getCallOptions()), request, responseObserver);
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
     * 全局机构配置项启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty globalConfig(apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGlobalConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse globalConfigList(apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGlobalConfigListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse mechanismAuthorizeList(apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismAuthorizeListMethod(), getCallOptions(), request);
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
     *机构配置管理报告
     * </pre>
     */
    public com.google.protobuf.Empty relevanceReport(apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRelevanceReportMethod(), getCallOptions(), request);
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
     * 全局机构配置项启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> globalConfig(
        apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGlobalConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取全局配置列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse> globalConfigList(
        apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGlobalConfigListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构配置授权列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse> mechanismAuthorizeList(
        apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismAuthorizeListMethod(), getCallOptions()), request);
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
     *机构配置管理报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> relevanceReport(
        apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRelevanceReportMethod(), getCallOptions()), request);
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
  private static final int METHODID_GLOBAL_CONFIG = 1;
  private static final int METHODID_GLOBAL_CONFIG_LIST = 2;
  private static final int METHODID_MECHANISM_AUTHORIZE_LIST = 3;
  private static final int METHODID_MECHANISM_AUTHORIZE_CHANGE_STATUS = 4;
  private static final int METHODID_GET_MECHANISM_CONFIG = 5;
  private static final int METHODID_RELEVANCE_REPORT = 6;
  private static final int METHODID_MECHANISM_CONFIG_LIST = 7;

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
        case METHODID_GLOBAL_CONFIG:
          serviceImpl.globalConfig((apollo.mechanism_config.MechanismConfigClass.AuthorizeGlobalConfigRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GLOBAL_CONFIG_LIST:
          serviceImpl.globalConfigList((apollo.mechanism_config.MechanismConfigClass.GlobalConfigListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GlobalMechanismConfigResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_AUTHORIZE_LIST:
          serviceImpl.mechanismAuthorizeList((apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeListResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_AUTHORIZE_CHANGE_STATUS:
          serviceImpl.mechanismAuthorizeChangeStatus((apollo.mechanism_config.MechanismConfigClass.MechanismAuthorizeChangeStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_MECHANISM_CONFIG:
          serviceImpl.getMechanismConfig((apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.GetMechanismConfigResponse>) responseObserver);
          break;
        case METHODID_RELEVANCE_REPORT:
          serviceImpl.relevanceReport((apollo.mechanism_config.MechanismConfigClass.RelevanceReportRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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
              .addMethod(getGlobalConfigMethod())
              .addMethod(getGlobalConfigListMethod())
              .addMethod(getMechanismAuthorizeListMethod())
              .addMethod(getMechanismAuthorizeChangeStatusMethod())
              .addMethod(getGetMechanismConfigMethod())
              .addMethod(getRelevanceReportMethod())
              .addMethod(getMechanismConfigListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
