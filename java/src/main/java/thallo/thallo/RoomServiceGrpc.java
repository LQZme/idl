package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/room/room.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RoomServiceGrpc {

  private RoomServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.RoomService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest,
      thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse> getQueryPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryPage",
      requestType = thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest.class,
      responseType = thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest,
      thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse> getQueryPageMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest, thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse> getQueryPageMethod;
    if ((getQueryPageMethod = RoomServiceGrpc.getQueryPageMethod) == null) {
      synchronized (RoomServiceGrpc.class) {
        if ((getQueryPageMethod = RoomServiceGrpc.getQueryPageMethod) == null) {
          RoomServiceGrpc.getQueryPageMethod = getQueryPageMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest, thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RoomServiceMethodDescriptorSupplier("QueryPage"))
              .build();
        }
      }
    }
    return getQueryPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest,
      com.google.protobuf.Empty> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Save",
      requestType = thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest,
      com.google.protobuf.Empty> getSaveMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest, com.google.protobuf.Empty> getSaveMethod;
    if ((getSaveMethod = RoomServiceGrpc.getSaveMethod) == null) {
      synchronized (RoomServiceGrpc.class) {
        if ((getSaveMethod = RoomServiceGrpc.getSaveMethod) == null) {
          RoomServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new RoomServiceMethodDescriptorSupplier("Save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = RoomServiceGrpc.getUpdateMethod) == null) {
      synchronized (RoomServiceGrpc.class) {
        if ((getUpdateMethod = RoomServiceGrpc.getUpdateMethod) == null) {
          RoomServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new RoomServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = RoomServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (RoomServiceGrpc.class) {
        if ((getChangeStatusMethod = RoomServiceGrpc.getChangeStatusMethod) == null) {
          RoomServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new RoomServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest,
      thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse> getQueryEnableListByMechanismCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryEnableListByMechanismCode",
      requestType = thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest.class,
      responseType = thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest,
      thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse> getQueryEnableListByMechanismCodeMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest, thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse> getQueryEnableListByMechanismCodeMethod;
    if ((getQueryEnableListByMechanismCodeMethod = RoomServiceGrpc.getQueryEnableListByMechanismCodeMethod) == null) {
      synchronized (RoomServiceGrpc.class) {
        if ((getQueryEnableListByMechanismCodeMethod = RoomServiceGrpc.getQueryEnableListByMechanismCodeMethod) == null) {
          RoomServiceGrpc.getQueryEnableListByMechanismCodeMethod = getQueryEnableListByMechanismCodeMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest, thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryEnableListByMechanismCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RoomServiceMethodDescriptorSupplier("QueryEnableListByMechanismCode"))
              .build();
        }
      }
    }
    return getQueryEnableListByMechanismCodeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RoomServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoomServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoomServiceStub>() {
        @java.lang.Override
        public RoomServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoomServiceStub(channel, callOptions);
        }
      };
    return RoomServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RoomServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoomServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoomServiceBlockingStub>() {
        @java.lang.Override
        public RoomServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoomServiceBlockingStub(channel, callOptions);
        }
      };
    return RoomServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RoomServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RoomServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RoomServiceFutureStub>() {
        @java.lang.Override
        public RoomServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RoomServiceFutureStub(channel, callOptions);
        }
      };
    return RoomServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RoomServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public void queryPage(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     */
    public void changeStatus(thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据机构code查询机构下所有启用的理疗室和所对应的床位
     * </pre>
     */
    public void queryEnableListByMechanismCode(thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryEnableListByMechanismCodeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest,
                thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse>(
                  this, METHODID_QUERY_PAGE)))
          .addMethod(
            getSaveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getQueryEnableListByMechanismCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest,
                thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse>(
                  this, METHODID_QUERY_ENABLE_LIST_BY_MECHANISM_CODE)))
          .build();
    }
  }

  /**
   */
  public static final class RoomServiceStub extends io.grpc.stub.AbstractAsyncStub<RoomServiceStub> {
    private RoomServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoomServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoomServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public void queryPage(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void changeStatus(thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据机构code查询机构下所有启用的理疗室和所对应的床位
     * </pre>
     */
    public void queryEnableListByMechanismCode(thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryEnableListByMechanismCodeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RoomServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RoomServiceBlockingStub> {
    private RoomServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoomServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoomServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse queryPage(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.protobuf.Empty save(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.protobuf.Empty update(thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty changeStatus(thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据机构code查询机构下所有启用的理疗室和所对应的床位
     * </pre>
     */
    public thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse queryEnableListByMechanismCode(thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryEnableListByMechanismCodeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RoomServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RoomServiceFutureStub> {
    private RoomServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RoomServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RoomServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse> queryPage(
        thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> save(
        thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据机构code查询机构下所有启用的理疗室和所对应的床位
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse> queryEnableListByMechanismCode(
        thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryEnableListByMechanismCodeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_PAGE = 0;
  private static final int METHODID_SAVE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_CHANGE_STATUS = 3;
  private static final int METHODID_QUERY_ENABLE_LIST_BY_MECHANISM_CODE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RoomServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RoomServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_PAGE:
          serviceImpl.queryPage((thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomPageResponse>) responseObserver);
          break;
        case METHODID_SAVE:
          serviceImpl.save((thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((thallo.ThalloExternalTreatmentRoom.ExternalTreatmentRoomModifyRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((thallo.ThalloExternalTreatmentRoom.ChangeRoomStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_QUERY_ENABLE_LIST_BY_MECHANISM_CODE:
          serviceImpl.queryEnableListByMechanismCode((thallo.ThalloExternalTreatmentRoom.MechanismCodeRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentRoom.EnableRoomVOListResponse>) responseObserver);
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

  private static abstract class RoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RoomServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloExternalTreatmentRoom.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RoomService");
    }
  }

  private static final class RoomServiceFileDescriptorSupplier
      extends RoomServiceBaseDescriptorSupplier {
    RoomServiceFileDescriptorSupplier() {}
  }

  private static final class RoomServiceMethodDescriptorSupplier
      extends RoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RoomServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RoomServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RoomServiceFileDescriptorSupplier())
              .addMethod(getQueryPageMethod())
              .addMethod(getSaveMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getQueryEnableListByMechanismCodeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
