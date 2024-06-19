package apollo.doctor_scheduling;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/doctor_scheduling/doctor_scheduling.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DoctorSchedulingServiceGrpc {

  private DoctorSchedulingServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.doctor_scheduling.DoctorSchedulingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest,
      apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest.class,
      responseType = apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest,
      apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest, apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse> getListMethod;
    if ((getListMethod = DoctorSchedulingServiceGrpc.getListMethod) == null) {
      synchronized (DoctorSchedulingServiceGrpc.class) {
        if ((getListMethod = DoctorSchedulingServiceGrpc.getListMethod) == null) {
          DoctorSchedulingServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest, apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorSchedulingServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = DoctorSchedulingServiceGrpc.getCreateMethod) == null) {
      synchronized (DoctorSchedulingServiceGrpc.class) {
        if ((getCreateMethod = DoctorSchedulingServiceGrpc.getCreateMethod) == null) {
          DoctorSchedulingServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorSchedulingServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest,
      apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse> getDashboardListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DashboardList",
      requestType = apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest.class,
      responseType = apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest,
      apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse> getDashboardListMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest, apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse> getDashboardListMethod;
    if ((getDashboardListMethod = DoctorSchedulingServiceGrpc.getDashboardListMethod) == null) {
      synchronized (DoctorSchedulingServiceGrpc.class) {
        if ((getDashboardListMethod = DoctorSchedulingServiceGrpc.getDashboardListMethod) == null) {
          DoctorSchedulingServiceGrpc.getDashboardListMethod = getDashboardListMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest, apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DashboardList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorSchedulingServiceMethodDescriptorSupplier("DashboardList"))
              .build();
        }
      }
    }
    return getDashboardListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest,
      apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse> getAppointmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Appointment",
      requestType = apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest.class,
      responseType = apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest,
      apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse> getAppointmentMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest, apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse> getAppointmentMethod;
    if ((getAppointmentMethod = DoctorSchedulingServiceGrpc.getAppointmentMethod) == null) {
      synchronized (DoctorSchedulingServiceGrpc.class) {
        if ((getAppointmentMethod = DoctorSchedulingServiceGrpc.getAppointmentMethod) == null) {
          DoctorSchedulingServiceGrpc.getAppointmentMethod = getAppointmentMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest, apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Appointment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorSchedulingServiceMethodDescriptorSupplier("Appointment"))
              .build();
        }
      }
    }
    return getAppointmentMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DoctorSchedulingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DoctorSchedulingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DoctorSchedulingServiceStub>() {
        @java.lang.Override
        public DoctorSchedulingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DoctorSchedulingServiceStub(channel, callOptions);
        }
      };
    return DoctorSchedulingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DoctorSchedulingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DoctorSchedulingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DoctorSchedulingServiceBlockingStub>() {
        @java.lang.Override
        public DoctorSchedulingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DoctorSchedulingServiceBlockingStub(channel, callOptions);
        }
      };
    return DoctorSchedulingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DoctorSchedulingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DoctorSchedulingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DoctorSchedulingServiceFutureStub>() {
        @java.lang.Override
        public DoctorSchedulingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DoctorSchedulingServiceFutureStub(channel, callOptions);
        }
      };
    return DoctorSchedulingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class DoctorSchedulingServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public void list(apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public void create(apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public void dashboardList(apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDashboardListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public void appointment(apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAppointmentMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest,
                apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getDashboardListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest,
                apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse>(
                  this, METHODID_DASHBOARD_LIST)))
          .addMethod(
            getAppointmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest,
                apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse>(
                  this, METHODID_APPOINTMENT)))
          .build();
    }
  }

  /**
   */
  public static final class DoctorSchedulingServiceStub extends io.grpc.stub.AbstractAsyncStub<DoctorSchedulingServiceStub> {
    private DoctorSchedulingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoctorSchedulingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DoctorSchedulingServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public void list(apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public void create(apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public void dashboardList(apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDashboardListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public void appointment(apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAppointmentMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DoctorSchedulingServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DoctorSchedulingServiceBlockingStub> {
    private DoctorSchedulingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoctorSchedulingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DoctorSchedulingServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse list(apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public com.google.protobuf.Empty create(apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse dashboardList(apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDashboardListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse appointment(apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAppointmentMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DoctorSchedulingServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DoctorSchedulingServiceFutureStub> {
    private DoctorSchedulingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoctorSchedulingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DoctorSchedulingServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse> list(
        apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse> dashboardList(
        apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDashboardListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse> appointment(
        apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAppointmentMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_DASHBOARD_LIST = 2;
  private static final int METHODID_APPOINTMENT = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DoctorSchedulingServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DoctorSchedulingServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.doctor_scheduling.DoctorSchedulingClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.doctor_scheduling.DoctorSchedulingClass.CreateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DASHBOARD_LIST:
          serviceImpl.dashboardList((apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.DashboardListResponse>) responseObserver);
          break;
        case METHODID_APPOINTMENT:
          serviceImpl.appointment((apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_scheduling.DoctorSchedulingClass.AppointmentResponse>) responseObserver);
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

  private static abstract class DoctorSchedulingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DoctorSchedulingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.doctor_scheduling.DoctorSchedulingClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DoctorSchedulingService");
    }
  }

  private static final class DoctorSchedulingServiceFileDescriptorSupplier
      extends DoctorSchedulingServiceBaseDescriptorSupplier {
    DoctorSchedulingServiceFileDescriptorSupplier() {}
  }

  private static final class DoctorSchedulingServiceMethodDescriptorSupplier
      extends DoctorSchedulingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DoctorSchedulingServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DoctorSchedulingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DoctorSchedulingServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getDashboardListMethod())
              .addMethod(getAppointmentMethod())
              .build();
        }
      }
    }
    return result;
  }
}
