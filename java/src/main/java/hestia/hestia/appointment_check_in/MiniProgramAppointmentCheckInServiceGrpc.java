package hestia.appointment_check_in;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 小程序预约登记
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hestia/appointment_check_in/appointment_check_in.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MiniProgramAppointmentCheckInServiceGrpc {

  private MiniProgramAppointmentCheckInServiceGrpc() {}

  public static final String SERVICE_NAME = "hestia.appointment_check_in.MiniProgramAppointmentCheckInService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListOwnMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListOwn",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListOwnMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListOwnMethod;
    if ((getListOwnMethod = MiniProgramAppointmentCheckInServiceGrpc.getListOwnMethod) == null) {
      synchronized (MiniProgramAppointmentCheckInServiceGrpc.class) {
        if ((getListOwnMethod = MiniProgramAppointmentCheckInServiceGrpc.getListOwnMethod) == null) {
          MiniProgramAppointmentCheckInServiceGrpc.getListOwnMethod = getListOwnMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListOwn"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramAppointmentCheckInServiceMethodDescriptorSupplier("ListOwn"))
              .build();
        }
      }
    }
    return getListOwnMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MiniProgramAppointmentCheckInServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MiniProgramAppointmentCheckInServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MiniProgramAppointmentCheckInServiceStub>() {
        @java.lang.Override
        public MiniProgramAppointmentCheckInServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MiniProgramAppointmentCheckInServiceStub(channel, callOptions);
        }
      };
    return MiniProgramAppointmentCheckInServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MiniProgramAppointmentCheckInServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MiniProgramAppointmentCheckInServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MiniProgramAppointmentCheckInServiceBlockingStub>() {
        @java.lang.Override
        public MiniProgramAppointmentCheckInServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MiniProgramAppointmentCheckInServiceBlockingStub(channel, callOptions);
        }
      };
    return MiniProgramAppointmentCheckInServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MiniProgramAppointmentCheckInServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MiniProgramAppointmentCheckInServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MiniProgramAppointmentCheckInServiceFutureStub>() {
        @java.lang.Override
        public MiniProgramAppointmentCheckInServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MiniProgramAppointmentCheckInServiceFutureStub(channel, callOptions);
        }
      };
    return MiniProgramAppointmentCheckInServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 小程序预约登记
   * </pre>
   */
  public static abstract class MiniProgramAppointmentCheckInServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public void listOwn(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListOwnMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListOwnMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_LIST_OWN)))
          .build();
    }
  }

  /**
   * <pre>
   * 小程序预约登记
   * </pre>
   */
  public static final class MiniProgramAppointmentCheckInServiceStub extends io.grpc.stub.AbstractAsyncStub<MiniProgramAppointmentCheckInServiceStub> {
    private MiniProgramAppointmentCheckInServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MiniProgramAppointmentCheckInServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MiniProgramAppointmentCheckInServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public void listOwn(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListOwnMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 小程序预约登记
   * </pre>
   */
  public static final class MiniProgramAppointmentCheckInServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MiniProgramAppointmentCheckInServiceBlockingStub> {
    private MiniProgramAppointmentCheckInServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MiniProgramAppointmentCheckInServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MiniProgramAppointmentCheckInServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse listOwn(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListOwnMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 小程序预约登记
   * </pre>
   */
  public static final class MiniProgramAppointmentCheckInServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MiniProgramAppointmentCheckInServiceFutureStub> {
    private MiniProgramAppointmentCheckInServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MiniProgramAppointmentCheckInServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MiniProgramAppointmentCheckInServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> listOwn(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListOwnMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_OWN = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MiniProgramAppointmentCheckInServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MiniProgramAppointmentCheckInServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_OWN:
          serviceImpl.listOwn((zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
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

  private static abstract class MiniProgramAppointmentCheckInServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MiniProgramAppointmentCheckInServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hestia.appointment_check_in.AppointmentCheckInOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MiniProgramAppointmentCheckInService");
    }
  }

  private static final class MiniProgramAppointmentCheckInServiceFileDescriptorSupplier
      extends MiniProgramAppointmentCheckInServiceBaseDescriptorSupplier {
    MiniProgramAppointmentCheckInServiceFileDescriptorSupplier() {}
  }

  private static final class MiniProgramAppointmentCheckInServiceMethodDescriptorSupplier
      extends MiniProgramAppointmentCheckInServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MiniProgramAppointmentCheckInServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MiniProgramAppointmentCheckInServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MiniProgramAppointmentCheckInServiceFileDescriptorSupplier())
              .addMethod(getListOwnMethod())
              .build();
        }
      }
    }
    return result;
  }
}
