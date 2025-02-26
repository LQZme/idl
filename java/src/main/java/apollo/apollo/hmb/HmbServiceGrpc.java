package apollo.hmb;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/hmb/hmb.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class HmbServiceGrpc {

  private HmbServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.hmb.HmbService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.hmb.HmbClass.Request,
      apollo.hmb.HmbClass.Response> getGetInsuredStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInsuredStatus",
      requestType = apollo.hmb.HmbClass.Request.class,
      responseType = apollo.hmb.HmbClass.Response.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.hmb.HmbClass.Request,
      apollo.hmb.HmbClass.Response> getGetInsuredStatusMethod() {
    io.grpc.MethodDescriptor<apollo.hmb.HmbClass.Request, apollo.hmb.HmbClass.Response> getGetInsuredStatusMethod;
    if ((getGetInsuredStatusMethod = HmbServiceGrpc.getGetInsuredStatusMethod) == null) {
      synchronized (HmbServiceGrpc.class) {
        if ((getGetInsuredStatusMethod = HmbServiceGrpc.getGetInsuredStatusMethod) == null) {
          HmbServiceGrpc.getGetInsuredStatusMethod = getGetInsuredStatusMethod =
              io.grpc.MethodDescriptor.<apollo.hmb.HmbClass.Request, apollo.hmb.HmbClass.Response>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInsuredStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.hmb.HmbClass.Request.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.hmb.HmbClass.Response.getDefaultInstance()))
              .setSchemaDescriptor(new HmbServiceMethodDescriptorSupplier("GetInsuredStatus"))
              .build();
        }
      }
    }
    return getGetInsuredStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HmbServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HmbServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HmbServiceStub>() {
        @java.lang.Override
        public HmbServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HmbServiceStub(channel, callOptions);
        }
      };
    return HmbServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HmbServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HmbServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HmbServiceBlockingStub>() {
        @java.lang.Override
        public HmbServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HmbServiceBlockingStub(channel, callOptions);
        }
      };
    return HmbServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HmbServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HmbServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HmbServiceFutureStub>() {
        @java.lang.Override
        public HmbServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HmbServiceFutureStub(channel, callOptions);
        }
      };
    return HmbServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class HmbServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getInsuredStatus(apollo.hmb.HmbClass.Request request,
        io.grpc.stub.StreamObserver<apollo.hmb.HmbClass.Response> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInsuredStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetInsuredStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.hmb.HmbClass.Request,
                apollo.hmb.HmbClass.Response>(
                  this, METHODID_GET_INSURED_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class HmbServiceStub extends io.grpc.stub.AbstractAsyncStub<HmbServiceStub> {
    private HmbServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HmbServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HmbServiceStub(channel, callOptions);
    }

    /**
     */
    public void getInsuredStatus(apollo.hmb.HmbClass.Request request,
        io.grpc.stub.StreamObserver<apollo.hmb.HmbClass.Response> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInsuredStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HmbServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<HmbServiceBlockingStub> {
    private HmbServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HmbServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HmbServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public apollo.hmb.HmbClass.Response getInsuredStatus(apollo.hmb.HmbClass.Request request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInsuredStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HmbServiceFutureStub extends io.grpc.stub.AbstractFutureStub<HmbServiceFutureStub> {
    private HmbServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HmbServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HmbServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.hmb.HmbClass.Response> getInsuredStatus(
        apollo.hmb.HmbClass.Request request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInsuredStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_INSURED_STATUS = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HmbServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HmbServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_INSURED_STATUS:
          serviceImpl.getInsuredStatus((apollo.hmb.HmbClass.Request) request,
              (io.grpc.stub.StreamObserver<apollo.hmb.HmbClass.Response>) responseObserver);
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

  private static abstract class HmbServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HmbServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.hmb.HmbClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HmbService");
    }
  }

  private static final class HmbServiceFileDescriptorSupplier
      extends HmbServiceBaseDescriptorSupplier {
    HmbServiceFileDescriptorSupplier() {}
  }

  private static final class HmbServiceMethodDescriptorSupplier
      extends HmbServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HmbServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (HmbServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HmbServiceFileDescriptorSupplier())
              .addMethod(getGetInsuredStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
