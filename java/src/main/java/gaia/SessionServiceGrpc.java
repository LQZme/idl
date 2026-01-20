package gaia;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaia/session.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SessionServiceGrpc {

  private SessionServiceGrpc() {}

  public static final String SERVICE_NAME = "gaia.SessionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaia.Session.SessionListDTO,
      gaia.Session.SessionListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = gaia.Session.SessionListDTO.class,
      responseType = gaia.Session.SessionListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.SessionListDTO,
      gaia.Session.SessionListResponse> getListMethod() {
    io.grpc.MethodDescriptor<gaia.Session.SessionListDTO, gaia.Session.SessionListResponse> getListMethod;
    if ((getListMethod = SessionServiceGrpc.getListMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getListMethod = SessionServiceGrpc.getListMethod) == null) {
          SessionServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<gaia.Session.SessionListDTO, gaia.Session.SessionListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionListDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Session.SessionOpenDTO,
      gaia.Group.GroupResDTO> getOpenSessionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OpenSession",
      requestType = gaia.Session.SessionOpenDTO.class,
      responseType = gaia.Group.GroupResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.SessionOpenDTO,
      gaia.Group.GroupResDTO> getOpenSessionMethod() {
    io.grpc.MethodDescriptor<gaia.Session.SessionOpenDTO, gaia.Group.GroupResDTO> getOpenSessionMethod;
    if ((getOpenSessionMethod = SessionServiceGrpc.getOpenSessionMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getOpenSessionMethod = SessionServiceGrpc.getOpenSessionMethod) == null) {
          SessionServiceGrpc.getOpenSessionMethod = getOpenSessionMethod =
              io.grpc.MethodDescriptor.<gaia.Session.SessionOpenDTO, gaia.Group.GroupResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OpenSession"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionOpenDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Group.GroupResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("OpenSession"))
              .build();
        }
      }
    }
    return getOpenSessionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Session.SessionCloseDTO,
      gaia.Group.GroupResDTO> getCloseSessionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CloseSession",
      requestType = gaia.Session.SessionCloseDTO.class,
      responseType = gaia.Group.GroupResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.SessionCloseDTO,
      gaia.Group.GroupResDTO> getCloseSessionMethod() {
    io.grpc.MethodDescriptor<gaia.Session.SessionCloseDTO, gaia.Group.GroupResDTO> getCloseSessionMethod;
    if ((getCloseSessionMethod = SessionServiceGrpc.getCloseSessionMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getCloseSessionMethod = SessionServiceGrpc.getCloseSessionMethod) == null) {
          SessionServiceGrpc.getCloseSessionMethod = getCloseSessionMethod =
              io.grpc.MethodDescriptor.<gaia.Session.SessionCloseDTO, gaia.Group.GroupResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CloseSession"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionCloseDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Group.GroupResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("CloseSession"))
              .build();
        }
      }
    }
    return getCloseSessionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Session.SessionMarkReadDTO,
      com.google.protobuf.Empty> getMarkReadTimeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MarkReadTime",
      requestType = gaia.Session.SessionMarkReadDTO.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.SessionMarkReadDTO,
      com.google.protobuf.Empty> getMarkReadTimeMethod() {
    io.grpc.MethodDescriptor<gaia.Session.SessionMarkReadDTO, com.google.protobuf.Empty> getMarkReadTimeMethod;
    if ((getMarkReadTimeMethod = SessionServiceGrpc.getMarkReadTimeMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getMarkReadTimeMethod = SessionServiceGrpc.getMarkReadTimeMethod) == null) {
          SessionServiceGrpc.getMarkReadTimeMethod = getMarkReadTimeMethod =
              io.grpc.MethodDescriptor.<gaia.Session.SessionMarkReadDTO, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MarkReadTime"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionMarkReadDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("MarkReadTime"))
              .build();
        }
      }
    }
    return getMarkReadTimeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Session.SessionGetDTO,
      gaia.Session.SessionListResDTO> getGetSessionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSession",
      requestType = gaia.Session.SessionGetDTO.class,
      responseType = gaia.Session.SessionListResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.SessionGetDTO,
      gaia.Session.SessionListResDTO> getGetSessionMethod() {
    io.grpc.MethodDescriptor<gaia.Session.SessionGetDTO, gaia.Session.SessionListResDTO> getGetSessionMethod;
    if ((getGetSessionMethod = SessionServiceGrpc.getGetSessionMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getGetSessionMethod = SessionServiceGrpc.getGetSessionMethod) == null) {
          SessionServiceGrpc.getGetSessionMethod = getGetSessionMethod =
              io.grpc.MethodDescriptor.<gaia.Session.SessionGetDTO, gaia.Session.SessionListResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSession"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionGetDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionListResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("GetSession"))
              .build();
        }
      }
    }
    return getGetSessionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Session.SessionGetDTO,
      gaia.Session.SessionSimpleResDTO> getGetSimpleSessionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSimpleSessionInfo",
      requestType = gaia.Session.SessionGetDTO.class,
      responseType = gaia.Session.SessionSimpleResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.SessionGetDTO,
      gaia.Session.SessionSimpleResDTO> getGetSimpleSessionInfoMethod() {
    io.grpc.MethodDescriptor<gaia.Session.SessionGetDTO, gaia.Session.SessionSimpleResDTO> getGetSimpleSessionInfoMethod;
    if ((getGetSimpleSessionInfoMethod = SessionServiceGrpc.getGetSimpleSessionInfoMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getGetSimpleSessionInfoMethod = SessionServiceGrpc.getGetSimpleSessionInfoMethod) == null) {
          SessionServiceGrpc.getGetSimpleSessionInfoMethod = getGetSimpleSessionInfoMethod =
              io.grpc.MethodDescriptor.<gaia.Session.SessionGetDTO, gaia.Session.SessionSimpleResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSimpleSessionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionGetDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.SessionSimpleResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("GetSimpleSessionInfo"))
              .build();
        }
      }
    }
    return getGetSimpleSessionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Session.GroupSessionListDTO,
      gaia.Session.GroupSessionListResponse> getListSessionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListSessionInfo",
      requestType = gaia.Session.GroupSessionListDTO.class,
      responseType = gaia.Session.GroupSessionListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.GroupSessionListDTO,
      gaia.Session.GroupSessionListResponse> getListSessionInfoMethod() {
    io.grpc.MethodDescriptor<gaia.Session.GroupSessionListDTO, gaia.Session.GroupSessionListResponse> getListSessionInfoMethod;
    if ((getListSessionInfoMethod = SessionServiceGrpc.getListSessionInfoMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getListSessionInfoMethod = SessionServiceGrpc.getListSessionInfoMethod) == null) {
          SessionServiceGrpc.getListSessionInfoMethod = getListSessionInfoMethod =
              io.grpc.MethodDescriptor.<gaia.Session.GroupSessionListDTO, gaia.Session.GroupSessionListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListSessionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.GroupSessionListDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.GroupSessionListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("ListSessionInfo"))
              .build();
        }
      }
    }
    return getListSessionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Session.RelationshipQueryAIDTO,
      com.google.protobuf.Empty> getCreateAiSessionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateAiSession",
      requestType = gaia.Session.RelationshipQueryAIDTO.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Session.RelationshipQueryAIDTO,
      com.google.protobuf.Empty> getCreateAiSessionMethod() {
    io.grpc.MethodDescriptor<gaia.Session.RelationshipQueryAIDTO, com.google.protobuf.Empty> getCreateAiSessionMethod;
    if ((getCreateAiSessionMethod = SessionServiceGrpc.getCreateAiSessionMethod) == null) {
      synchronized (SessionServiceGrpc.class) {
        if ((getCreateAiSessionMethod = SessionServiceGrpc.getCreateAiSessionMethod) == null) {
          SessionServiceGrpc.getCreateAiSessionMethod = getCreateAiSessionMethod =
              io.grpc.MethodDescriptor.<gaia.Session.RelationshipQueryAIDTO, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateAiSession"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Session.RelationshipQueryAIDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SessionServiceMethodDescriptorSupplier("CreateAiSession"))
              .build();
        }
      }
    }
    return getCreateAiSessionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SessionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SessionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SessionServiceStub>() {
        @java.lang.Override
        public SessionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SessionServiceStub(channel, callOptions);
        }
      };
    return SessionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SessionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SessionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SessionServiceBlockingStub>() {
        @java.lang.Override
        public SessionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SessionServiceBlockingStub(channel, callOptions);
        }
      };
    return SessionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SessionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SessionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SessionServiceFutureStub>() {
        @java.lang.Override
        public SessionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SessionServiceFutureStub(channel, callOptions);
        }
      };
    return SessionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SessionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询会话列表
     * 按照最新消息时间排序
     * </pre>
     */
    public void list(gaia.Session.SessionListDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.SessionListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 开启会话
     * 开启会话会将群组内所有人的会话修改为可见，并将问诊信息填写标记为已完成，同时对群组内部所有成员禁言解除
     * </pre>
     */
    public void openSession(gaia.Session.SessionOpenDTO request,
        io.grpc.stub.StreamObserver<gaia.Group.GroupResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOpenSessionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 结束会话
     * 结束会话会将群组中的指定成员禁言，并将会话状态标记为已结束
     * </pre>
     */
    public void closeSession(gaia.Session.SessionCloseDTO request,
        io.grpc.stub.StreamObserver<gaia.Group.GroupResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCloseSessionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 标记已读时间
     * </pre>
     */
    public void markReadTime(gaia.Session.SessionMarkReadDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMarkReadTimeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询会话
     * </pre>
     */
    public void getSession(gaia.Session.SessionGetDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.SessionListResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSessionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询基本会话信息
     * </pre>
     */
    public void getSimpleSessionInfo(gaia.Session.SessionGetDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.SessionSimpleResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSimpleSessionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 群组查询会话列表
     * </pre>
     */
    public void listSessionInfo(gaia.Session.GroupSessionListDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.GroupSessionListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListSessionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 舌象深度解读-实名认证后创建AI大脑会话信息并创建会话
     * </pre>
     */
    public void createAiSession(gaia.Session.RelationshipQueryAIDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateAiSessionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.SessionListDTO,
                gaia.Session.SessionListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getOpenSessionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.SessionOpenDTO,
                gaia.Group.GroupResDTO>(
                  this, METHODID_OPEN_SESSION)))
          .addMethod(
            getCloseSessionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.SessionCloseDTO,
                gaia.Group.GroupResDTO>(
                  this, METHODID_CLOSE_SESSION)))
          .addMethod(
            getMarkReadTimeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.SessionMarkReadDTO,
                com.google.protobuf.Empty>(
                  this, METHODID_MARK_READ_TIME)))
          .addMethod(
            getGetSessionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.SessionGetDTO,
                gaia.Session.SessionListResDTO>(
                  this, METHODID_GET_SESSION)))
          .addMethod(
            getGetSimpleSessionInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.SessionGetDTO,
                gaia.Session.SessionSimpleResDTO>(
                  this, METHODID_GET_SIMPLE_SESSION_INFO)))
          .addMethod(
            getListSessionInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.GroupSessionListDTO,
                gaia.Session.GroupSessionListResponse>(
                  this, METHODID_LIST_SESSION_INFO)))
          .addMethod(
            getCreateAiSessionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Session.RelationshipQueryAIDTO,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_AI_SESSION)))
          .build();
    }
  }

  /**
   */
  public static final class SessionServiceStub extends io.grpc.stub.AbstractAsyncStub<SessionServiceStub> {
    private SessionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SessionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SessionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询会话列表
     * 按照最新消息时间排序
     * </pre>
     */
    public void list(gaia.Session.SessionListDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.SessionListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 开启会话
     * 开启会话会将群组内所有人的会话修改为可见，并将问诊信息填写标记为已完成，同时对群组内部所有成员禁言解除
     * </pre>
     */
    public void openSession(gaia.Session.SessionOpenDTO request,
        io.grpc.stub.StreamObserver<gaia.Group.GroupResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOpenSessionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 结束会话
     * 结束会话会将群组中的指定成员禁言，并将会话状态标记为已结束
     * </pre>
     */
    public void closeSession(gaia.Session.SessionCloseDTO request,
        io.grpc.stub.StreamObserver<gaia.Group.GroupResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCloseSessionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 标记已读时间
     * </pre>
     */
    public void markReadTime(gaia.Session.SessionMarkReadDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMarkReadTimeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询会话
     * </pre>
     */
    public void getSession(gaia.Session.SessionGetDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.SessionListResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSessionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询基本会话信息
     * </pre>
     */
    public void getSimpleSessionInfo(gaia.Session.SessionGetDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.SessionSimpleResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSimpleSessionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 群组查询会话列表
     * </pre>
     */
    public void listSessionInfo(gaia.Session.GroupSessionListDTO request,
        io.grpc.stub.StreamObserver<gaia.Session.GroupSessionListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListSessionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 舌象深度解读-实名认证后创建AI大脑会话信息并创建会话
     * </pre>
     */
    public void createAiSession(gaia.Session.RelationshipQueryAIDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateAiSessionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SessionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SessionServiceBlockingStub> {
    private SessionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SessionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SessionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询会话列表
     * 按照最新消息时间排序
     * </pre>
     */
    public gaia.Session.SessionListResponse list(gaia.Session.SessionListDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 开启会话
     * 开启会话会将群组内所有人的会话修改为可见，并将问诊信息填写标记为已完成，同时对群组内部所有成员禁言解除
     * </pre>
     */
    public gaia.Group.GroupResDTO openSession(gaia.Session.SessionOpenDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOpenSessionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 结束会话
     * 结束会话会将群组中的指定成员禁言，并将会话状态标记为已结束
     * </pre>
     */
    public gaia.Group.GroupResDTO closeSession(gaia.Session.SessionCloseDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCloseSessionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 标记已读时间
     * </pre>
     */
    public com.google.protobuf.Empty markReadTime(gaia.Session.SessionMarkReadDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMarkReadTimeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询会话
     * </pre>
     */
    public gaia.Session.SessionListResDTO getSession(gaia.Session.SessionGetDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSessionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询基本会话信息
     * </pre>
     */
    public gaia.Session.SessionSimpleResDTO getSimpleSessionInfo(gaia.Session.SessionGetDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSimpleSessionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 群组查询会话列表
     * </pre>
     */
    public gaia.Session.GroupSessionListResponse listSessionInfo(gaia.Session.GroupSessionListDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListSessionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 舌象深度解读-实名认证后创建AI大脑会话信息并创建会话
     * </pre>
     */
    public com.google.protobuf.Empty createAiSession(gaia.Session.RelationshipQueryAIDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateAiSessionMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SessionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SessionServiceFutureStub> {
    private SessionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SessionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SessionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询会话列表
     * 按照最新消息时间排序
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Session.SessionListResponse> list(
        gaia.Session.SessionListDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 开启会话
     * 开启会话会将群组内所有人的会话修改为可见，并将问诊信息填写标记为已完成，同时对群组内部所有成员禁言解除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Group.GroupResDTO> openSession(
        gaia.Session.SessionOpenDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOpenSessionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 结束会话
     * 结束会话会将群组中的指定成员禁言，并将会话状态标记为已结束
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Group.GroupResDTO> closeSession(
        gaia.Session.SessionCloseDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCloseSessionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 标记已读时间
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> markReadTime(
        gaia.Session.SessionMarkReadDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMarkReadTimeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询会话
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Session.SessionListResDTO> getSession(
        gaia.Session.SessionGetDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSessionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询基本会话信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Session.SessionSimpleResDTO> getSimpleSessionInfo(
        gaia.Session.SessionGetDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSimpleSessionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 群组查询会话列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Session.GroupSessionListResponse> listSessionInfo(
        gaia.Session.GroupSessionListDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListSessionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 舌象深度解读-实名认证后创建AI大脑会话信息并创建会话
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createAiSession(
        gaia.Session.RelationshipQueryAIDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateAiSessionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_OPEN_SESSION = 1;
  private static final int METHODID_CLOSE_SESSION = 2;
  private static final int METHODID_MARK_READ_TIME = 3;
  private static final int METHODID_GET_SESSION = 4;
  private static final int METHODID_GET_SIMPLE_SESSION_INFO = 5;
  private static final int METHODID_LIST_SESSION_INFO = 6;
  private static final int METHODID_CREATE_AI_SESSION = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SessionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SessionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((gaia.Session.SessionListDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Session.SessionListResponse>) responseObserver);
          break;
        case METHODID_OPEN_SESSION:
          serviceImpl.openSession((gaia.Session.SessionOpenDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Group.GroupResDTO>) responseObserver);
          break;
        case METHODID_CLOSE_SESSION:
          serviceImpl.closeSession((gaia.Session.SessionCloseDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Group.GroupResDTO>) responseObserver);
          break;
        case METHODID_MARK_READ_TIME:
          serviceImpl.markReadTime((gaia.Session.SessionMarkReadDTO) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_SESSION:
          serviceImpl.getSession((gaia.Session.SessionGetDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Session.SessionListResDTO>) responseObserver);
          break;
        case METHODID_GET_SIMPLE_SESSION_INFO:
          serviceImpl.getSimpleSessionInfo((gaia.Session.SessionGetDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Session.SessionSimpleResDTO>) responseObserver);
          break;
        case METHODID_LIST_SESSION_INFO:
          serviceImpl.listSessionInfo((gaia.Session.GroupSessionListDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Session.GroupSessionListResponse>) responseObserver);
          break;
        case METHODID_CREATE_AI_SESSION:
          serviceImpl.createAiSession((gaia.Session.RelationshipQueryAIDTO) request,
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

  private static abstract class SessionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SessionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaia.Session.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SessionService");
    }
  }

  private static final class SessionServiceFileDescriptorSupplier
      extends SessionServiceBaseDescriptorSupplier {
    SessionServiceFileDescriptorSupplier() {}
  }

  private static final class SessionServiceMethodDescriptorSupplier
      extends SessionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SessionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SessionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SessionServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getOpenSessionMethod())
              .addMethod(getCloseSessionMethod())
              .addMethod(getMarkReadTimeMethod())
              .addMethod(getGetSessionMethod())
              .addMethod(getGetSimpleSessionInfoMethod())
              .addMethod(getListSessionInfoMethod())
              .addMethod(getCreateAiSessionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
