package apollo.consultation_room;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/consultation_room/consultation_room.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ConsultationRoomServiceGrpc {

  private ConsultationRoomServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.consultation_room.ConsultationRoomService";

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
    if ((getListMethod = ConsultationRoomServiceGrpc.getListMethod) == null) {
      synchronized (ConsultationRoomServiceGrpc.class) {
        if ((getListMethod = ConsultationRoomServiceGrpc.getListMethod) == null) {
          ConsultationRoomServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest, apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ListRoomRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ListRoomResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ConsultationRoomServiceMethodDescriptorSupplier("List"))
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
    if ((getChangeStatusMethod = ConsultationRoomServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (ConsultationRoomServiceGrpc.class) {
        if ((getChangeStatusMethod = ConsultationRoomServiceGrpc.getChangeStatusMethod) == null) {
          ConsultationRoomServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.ChangeRoomStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConsultationRoomServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = ConsultationRoomServiceGrpc.getCreateMethod) == null) {
      synchronized (ConsultationRoomServiceGrpc.class) {
        if ((getCreateMethod = ConsultationRoomServiceGrpc.getCreateMethod) == null) {
          ConsultationRoomServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConsultationRoomServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = ConsultationRoomServiceGrpc.getUpdateMethod) == null) {
      synchronized (ConsultationRoomServiceGrpc.class) {
        if ((getUpdateMethod = ConsultationRoomServiceGrpc.getUpdateMethod) == null) {
          ConsultationRoomServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConsultationRoomServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = ConsultationRoomServiceGrpc.getDeleteMethod) == null) {
      synchronized (ConsultationRoomServiceGrpc.class) {
        if ((getDeleteMethod = ConsultationRoomServiceGrpc.getDeleteMethod) == null) {
          ConsultationRoomServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ConsultationRoomServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ConsultationRoomServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ConsultationRoomServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ConsultationRoomServiceStub>() {
        @java.lang.Override
        public ConsultationRoomServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ConsultationRoomServiceStub(channel, callOptions);
        }
      };
    return ConsultationRoomServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ConsultationRoomServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ConsultationRoomServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ConsultationRoomServiceBlockingStub>() {
        @java.lang.Override
        public ConsultationRoomServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ConsultationRoomServiceBlockingStub(channel, callOptions);
        }
      };
    return ConsultationRoomServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ConsultationRoomServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ConsultationRoomServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ConsultationRoomServiceFutureStub>() {
        @java.lang.Override
        public ConsultationRoomServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ConsultationRoomServiceFutureStub(channel, callOptions);
        }
      };
    return ConsultationRoomServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ConsultationRoomServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取诊室列表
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
    public void create(apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public void update(apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除诊室
     * </pre>
     */
    public void delete(apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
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
                apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class ConsultationRoomServiceStub extends io.grpc.stub.AbstractAsyncStub<ConsultationRoomServiceStub> {
    private ConsultationRoomServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ConsultationRoomServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ConsultationRoomServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取诊室列表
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
    public void create(apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public void update(apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除诊室
     * </pre>
     */
    public void delete(apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ConsultationRoomServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ConsultationRoomServiceBlockingStub> {
    private ConsultationRoomServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ConsultationRoomServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ConsultationRoomServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取诊室列表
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
    public com.google.protobuf.Empty create(apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public com.google.protobuf.Empty update(apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除诊室
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ConsultationRoomServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ConsultationRoomServiceFutureStub> {
    private ConsultationRoomServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ConsultationRoomServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ConsultationRoomServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取诊室列表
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
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新诊室
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除诊室
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CHANGE_STATUS = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_UPDATE = 3;
  private static final int METHODID_DELETE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ConsultationRoomServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ConsultationRoomServiceImplBase serviceImpl, int methodId) {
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
          serviceImpl.create((apollo.consultation_room.ConsultationRoomOuterClass.CreateConsultationRoomRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.consultation_room.ConsultationRoomOuterClass.UpdateConsultationRoomRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.consultation_room.ConsultationRoomOuterClass.DeleteConsultationRoomRequest) request,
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

  private static abstract class ConsultationRoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ConsultationRoomServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.consultation_room.ConsultationRoomOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ConsultationRoomService");
    }
  }

  private static final class ConsultationRoomServiceFileDescriptorSupplier
      extends ConsultationRoomServiceBaseDescriptorSupplier {
    ConsultationRoomServiceFileDescriptorSupplier() {}
  }

  private static final class ConsultationRoomServiceMethodDescriptorSupplier
      extends ConsultationRoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ConsultationRoomServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ConsultationRoomServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ConsultationRoomServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
