package zeus.appointment_check_in;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/appointment_check_in/appointment_check_in.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AppointmentCheckInServiceGrpc {

  private AppointmentCheckInServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.appointment_check_in.AppointmentCheckInService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListMethod;
    if ((getListMethod = AppointmentCheckInServiceGrpc.getListMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getListMethod = AppointmentCheckInServiceGrpc.getListMethod) == null) {
          AppointmentCheckInServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsAppointment",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentMethod;
    if ((getIsAppointmentMethod = AppointmentCheckInServiceGrpc.getIsAppointmentMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getIsAppointmentMethod = AppointmentCheckInServiceGrpc.getIsAppointmentMethod) == null) {
          AppointmentCheckInServiceGrpc.getIsAppointmentMethod = getIsAppointmentMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsAppointment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("IsAppointment"))
              .build();
        }
      }
    }
    return getIsAppointmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> getRemainingTicketsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemainingTickets",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> getRemainingTicketsMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> getRemainingTicketsMethod;
    if ((getRemainingTicketsMethod = AppointmentCheckInServiceGrpc.getRemainingTicketsMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getRemainingTicketsMethod = AppointmentCheckInServiceGrpc.getRemainingTicketsMethod) == null) {
          AppointmentCheckInServiceGrpc.getRemainingTicketsMethod = getRemainingTicketsMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemainingTickets"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("RemainingTickets"))
              .build();
        }
      }
    }
    return getRemainingTicketsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = AppointmentCheckInServiceGrpc.getCreateMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getCreateMethod = AppointmentCheckInServiceGrpc.getCreateMethod) == null) {
          AppointmentCheckInServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn> getUpdateStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateStatus",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn> getUpdateStatusMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn> getUpdateStatusMethod;
    if ((getUpdateStatusMethod = AppointmentCheckInServiceGrpc.getUpdateStatusMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getUpdateStatusMethod = AppointmentCheckInServiceGrpc.getUpdateStatusMethod) == null) {
          AppointmentCheckInServiceGrpc.getUpdateStatusMethod = getUpdateStatusMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("UpdateStatus"))
              .build();
        }
      }
    }
    return getUpdateStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AppointmentCheckInServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceStub>() {
        @java.lang.Override
        public AppointmentCheckInServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AppointmentCheckInServiceStub(channel, callOptions);
        }
      };
    return AppointmentCheckInServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AppointmentCheckInServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceBlockingStub>() {
        @java.lang.Override
        public AppointmentCheckInServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AppointmentCheckInServiceBlockingStub(channel, callOptions);
        }
      };
    return AppointmentCheckInServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AppointmentCheckInServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceFutureStub>() {
        @java.lang.Override
        public AppointmentCheckInServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AppointmentCheckInServiceFutureStub(channel, callOptions);
        }
      };
    return AppointmentCheckInServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AppointmentCheckInServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public void list(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 是否被预约
     * </pre>
     */
    public void isAppointment(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsAppointmentMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public void remainingTickets(zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemainingTicketsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public void create(zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public void updateStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getIsAppointmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_IS_APPOINTMENT)))
          .addMethod(
            getRemainingTicketsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse>(
                  this, METHODID_REMAINING_TICKETS)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn>(
                  this, METHODID_UPDATE_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class AppointmentCheckInServiceStub extends io.grpc.stub.AbstractAsyncStub<AppointmentCheckInServiceStub> {
    private AppointmentCheckInServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AppointmentCheckInServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AppointmentCheckInServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public void list(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 是否被预约
     * </pre>
     */
    public void isAppointment(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsAppointmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public void remainingTickets(zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemainingTicketsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public void create(zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public void updateStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AppointmentCheckInServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AppointmentCheckInServiceBlockingStub> {
    private AppointmentCheckInServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AppointmentCheckInServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AppointmentCheckInServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse list(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 是否被预约
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse isAppointment(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsAppointmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse remainingTickets(zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemainingTicketsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public com.google.protobuf.Empty create(zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn updateStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AppointmentCheckInServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AppointmentCheckInServiceFutureStub> {
    private AppointmentCheckInServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AppointmentCheckInServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AppointmentCheckInServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> list(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 是否被预约
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> isAppointment(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsAppointmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> remainingTickets(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemainingTicketsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn> updateStatus(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_IS_APPOINTMENT = 1;
  private static final int METHODID_REMAINING_TICKETS = 2;
  private static final int METHODID_CREATE = 3;
  private static final int METHODID_UPDATE_STATUS = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AppointmentCheckInServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AppointmentCheckInServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_IS_APPOINTMENT:
          serviceImpl.isAppointment((zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_REMAINING_TICKETS:
          serviceImpl.remainingTickets((zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_STATUS:
          serviceImpl.updateStatus((zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.AppointmentCheckIn>) responseObserver);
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

  private static abstract class AppointmentCheckInServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AppointmentCheckInServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.appointment_check_in.AppointmentCheckInOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AppointmentCheckInService");
    }
  }

  private static final class AppointmentCheckInServiceFileDescriptorSupplier
      extends AppointmentCheckInServiceBaseDescriptorSupplier {
    AppointmentCheckInServiceFileDescriptorSupplier() {}
  }

  private static final class AppointmentCheckInServiceMethodDescriptorSupplier
      extends AppointmentCheckInServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AppointmentCheckInServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AppointmentCheckInServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AppointmentCheckInServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getIsAppointmentMethod())
              .addMethod(getRemainingTicketsMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
