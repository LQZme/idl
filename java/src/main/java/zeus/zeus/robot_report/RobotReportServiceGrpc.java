package zeus.robot_report;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/robot_report/robot_report.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RobotReportServiceGrpc {

  private RobotReportServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.robot_report.RobotReportService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.robot_report.RobotReportOuterClass.ListRequest,
      zeus.robot_report.RobotReportOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = zeus.robot_report.RobotReportOuterClass.ListRequest.class,
      responseType = zeus.robot_report.RobotReportOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.robot_report.RobotReportOuterClass.ListRequest,
      zeus.robot_report.RobotReportOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<zeus.robot_report.RobotReportOuterClass.ListRequest, zeus.robot_report.RobotReportOuterClass.ListResponse> getListMethod;
    if ((getListMethod = RobotReportServiceGrpc.getListMethod) == null) {
      synchronized (RobotReportServiceGrpc.class) {
        if ((getListMethod = RobotReportServiceGrpc.getListMethod) == null) {
          RobotReportServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<zeus.robot_report.RobotReportOuterClass.ListRequest, zeus.robot_report.RobotReportOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.robot_report.RobotReportOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.robot_report.RobotReportOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RobotReportServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.robot_report.RobotReportOuterClass.GetRequest,
      zeus.robot_report.RobotReportOuterClass.GetResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = zeus.robot_report.RobotReportOuterClass.GetRequest.class,
      responseType = zeus.robot_report.RobotReportOuterClass.GetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.robot_report.RobotReportOuterClass.GetRequest,
      zeus.robot_report.RobotReportOuterClass.GetResponse> getGetMethod() {
    io.grpc.MethodDescriptor<zeus.robot_report.RobotReportOuterClass.GetRequest, zeus.robot_report.RobotReportOuterClass.GetResponse> getGetMethod;
    if ((getGetMethod = RobotReportServiceGrpc.getGetMethod) == null) {
      synchronized (RobotReportServiceGrpc.class) {
        if ((getGetMethod = RobotReportServiceGrpc.getGetMethod) == null) {
          RobotReportServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<zeus.robot_report.RobotReportOuterClass.GetRequest, zeus.robot_report.RobotReportOuterClass.GetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.robot_report.RobotReportOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.robot_report.RobotReportOuterClass.GetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RobotReportServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RobotReportServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RobotReportServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RobotReportServiceStub>() {
        @java.lang.Override
        public RobotReportServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RobotReportServiceStub(channel, callOptions);
        }
      };
    return RobotReportServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RobotReportServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RobotReportServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RobotReportServiceBlockingStub>() {
        @java.lang.Override
        public RobotReportServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RobotReportServiceBlockingStub(channel, callOptions);
        }
      };
    return RobotReportServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RobotReportServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RobotReportServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RobotReportServiceFutureStub>() {
        @java.lang.Override
        public RobotReportServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RobotReportServiceFutureStub(channel, callOptions);
        }
      };
    return RobotReportServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RobotReportServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void list(zeus.robot_report.RobotReportOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<zeus.robot_report.RobotReportOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     */
    public void get(zeus.robot_report.RobotReportOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<zeus.robot_report.RobotReportOuterClass.GetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.robot_report.RobotReportOuterClass.ListRequest,
                zeus.robot_report.RobotReportOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.robot_report.RobotReportOuterClass.GetRequest,
                zeus.robot_report.RobotReportOuterClass.GetResponse>(
                  this, METHODID_GET)))
          .build();
    }
  }

  /**
   */
  public static final class RobotReportServiceStub extends io.grpc.stub.AbstractAsyncStub<RobotReportServiceStub> {
    private RobotReportServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RobotReportServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RobotReportServiceStub(channel, callOptions);
    }

    /**
     */
    public void list(zeus.robot_report.RobotReportOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<zeus.robot_report.RobotReportOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void get(zeus.robot_report.RobotReportOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<zeus.robot_report.RobotReportOuterClass.GetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RobotReportServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RobotReportServiceBlockingStub> {
    private RobotReportServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RobotReportServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RobotReportServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public zeus.robot_report.RobotReportOuterClass.ListResponse list(zeus.robot_report.RobotReportOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     */
    public zeus.robot_report.RobotReportOuterClass.GetResponse get(zeus.robot_report.RobotReportOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RobotReportServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RobotReportServiceFutureStub> {
    private RobotReportServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RobotReportServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RobotReportServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.robot_report.RobotReportOuterClass.ListResponse> list(
        zeus.robot_report.RobotReportOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.robot_report.RobotReportOuterClass.GetResponse> get(
        zeus.robot_report.RobotReportOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_GET = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RobotReportServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RobotReportServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((zeus.robot_report.RobotReportOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<zeus.robot_report.RobotReportOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((zeus.robot_report.RobotReportOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<zeus.robot_report.RobotReportOuterClass.GetResponse>) responseObserver);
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

  private static abstract class RobotReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RobotReportServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.robot_report.RobotReportOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RobotReportService");
    }
  }

  private static final class RobotReportServiceFileDescriptorSupplier
      extends RobotReportServiceBaseDescriptorSupplier {
    RobotReportServiceFileDescriptorSupplier() {}
  }

  private static final class RobotReportServiceMethodDescriptorSupplier
      extends RobotReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RobotReportServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RobotReportServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RobotReportServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getGetMethod())
              .build();
        }
      }
    }
    return result;
  }
}
