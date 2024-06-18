package zeus.consultation_room;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/consultation_room/consultation_room.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class GlobalConsultationRoomServiceGrpc {

  private GlobalConsultationRoomServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.consultation_room.GlobalConsultationRoomService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest,
      apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest.class,
      responseType = apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest,
      apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest, apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse> getListMethod;
    if ((getListMethod = GlobalConsultationRoomServiceGrpc.getListMethod) == null) {
      synchronized (GlobalConsultationRoomServiceGrpc.class) {
        if ((getListMethod = GlobalConsultationRoomServiceGrpc.getListMethod) == null) {
          GlobalConsultationRoomServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest, apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalConsultationRoomServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = GlobalConsultationRoomServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (GlobalConsultationRoomServiceGrpc.class) {
        if ((getChangeStatusMethod = GlobalConsultationRoomServiceGrpc.getChangeStatusMethod) == null) {
          GlobalConsultationRoomServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalConsultationRoomServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom,
      apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.class,
      responseType = apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom,
      apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom, apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> getCreateMethod;
    if ((getCreateMethod = GlobalConsultationRoomServiceGrpc.getCreateMethod) == null) {
      synchronized (GlobalConsultationRoomServiceGrpc.class) {
        if ((getCreateMethod = GlobalConsultationRoomServiceGrpc.getCreateMethod) == null) {
          GlobalConsultationRoomServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom, apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalConsultationRoomServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom,
      apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.class,
      responseType = apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom,
      apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom, apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> getUpdateMethod;
    if ((getUpdateMethod = GlobalConsultationRoomServiceGrpc.getUpdateMethod) == null) {
      synchronized (GlobalConsultationRoomServiceGrpc.class) {
        if ((getUpdateMethod = GlobalConsultationRoomServiceGrpc.getUpdateMethod) == null) {
          GlobalConsultationRoomServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom, apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalConsultationRoomServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GlobalConsultationRoomServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceStub>() {
        @java.lang.Override
        public GlobalConsultationRoomServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalConsultationRoomServiceStub(channel, callOptions);
        }
      };
    return GlobalConsultationRoomServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GlobalConsultationRoomServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceBlockingStub>() {
        @java.lang.Override
        public GlobalConsultationRoomServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalConsultationRoomServiceBlockingStub(channel, callOptions);
        }
      };
    return GlobalConsultationRoomServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GlobalConsultationRoomServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceFutureStub>() {
        @java.lang.Override
        public GlobalConsultationRoomServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalConsultationRoomServiceFutureStub(channel, callOptions);
        }
      };
    return GlobalConsultationRoomServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class GlobalConsultationRoomServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest request,
        io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 诊室 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建诊室
     * </pre>
     */
    public void create(apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request,
        io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public void update(apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request,
        io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest,
                apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom,
                apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom,
                apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom>(
                  this, METHODID_UPDATE)))
          .build();
    }
  }

  /**
   */
  public static final class GlobalConsultationRoomServiceStub extends io.grpc.stub.AbstractAsyncStub<GlobalConsultationRoomServiceStub> {
    private GlobalConsultationRoomServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalConsultationRoomServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalConsultationRoomServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest request,
        io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 诊室 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建诊室
     * </pre>
     */
    public void create(apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request,
        io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public void update(apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request,
        io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class GlobalConsultationRoomServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<GlobalConsultationRoomServiceBlockingStub> {
    private GlobalConsultationRoomServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalConsultationRoomServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalConsultationRoomServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse list(apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 诊室 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建诊室
     * </pre>
     */
    public apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom create(apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom update(apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class GlobalConsultationRoomServiceFutureStub extends io.grpc.stub.AbstractFutureStub<GlobalConsultationRoomServiceFutureStub> {
    private GlobalConsultationRoomServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalConsultationRoomServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalConsultationRoomServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse> list(
        apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 诊室 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建诊室
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> create(
        apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom> update(
        apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CHANGE_STATUS = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_UPDATE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GlobalConsultationRoomServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GlobalConsultationRoomServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest) request,
              (io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom) request,
              (io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom) request,
              (io.grpc.stub.StreamObserver<apollo.consultation_room.ConsultationRoomOuterClass.ConsultationRoom>) responseObserver);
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

  private static abstract class GlobalConsultationRoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GlobalConsultationRoomServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.consultation_room.ConsultationRoomOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GlobalConsultationRoomService");
    }
  }

  private static final class GlobalConsultationRoomServiceFileDescriptorSupplier
      extends GlobalConsultationRoomServiceBaseDescriptorSupplier {
    GlobalConsultationRoomServiceFileDescriptorSupplier() {}
  }

  private static final class GlobalConsultationRoomServiceMethodDescriptorSupplier
      extends GlobalConsultationRoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GlobalConsultationRoomServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (GlobalConsultationRoomServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GlobalConsultationRoomServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
