package apollo.risk_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/stroke_dict/stroke_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RiskDictServiceGrpc {

  private RiskDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.risk_dict.RiskDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.risk_dict.RiskDictClass.RiskDictRequest,
      apollo.risk_dict.RiskDictClass.RiskDictResponse> getRiskDictMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RiskDict",
      requestType = apollo.risk_dict.RiskDictClass.RiskDictRequest.class,
      responseType = apollo.risk_dict.RiskDictClass.RiskDictResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.risk_dict.RiskDictClass.RiskDictRequest,
      apollo.risk_dict.RiskDictClass.RiskDictResponse> getRiskDictMethod() {
    io.grpc.MethodDescriptor<apollo.risk_dict.RiskDictClass.RiskDictRequest, apollo.risk_dict.RiskDictClass.RiskDictResponse> getRiskDictMethod;
    if ((getRiskDictMethod = RiskDictServiceGrpc.getRiskDictMethod) == null) {
      synchronized (RiskDictServiceGrpc.class) {
        if ((getRiskDictMethod = RiskDictServiceGrpc.getRiskDictMethod) == null) {
          RiskDictServiceGrpc.getRiskDictMethod = getRiskDictMethod =
              io.grpc.MethodDescriptor.<apollo.risk_dict.RiskDictClass.RiskDictRequest, apollo.risk_dict.RiskDictClass.RiskDictResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RiskDict"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.risk_dict.RiskDictClass.RiskDictRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.risk_dict.RiskDictClass.RiskDictResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RiskDictServiceMethodDescriptorSupplier("RiskDict"))
              .build();
        }
      }
    }
    return getRiskDictMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RiskDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RiskDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RiskDictServiceStub>() {
        @java.lang.Override
        public RiskDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RiskDictServiceStub(channel, callOptions);
        }
      };
    return RiskDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RiskDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RiskDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RiskDictServiceBlockingStub>() {
        @java.lang.Override
        public RiskDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RiskDictServiceBlockingStub(channel, callOptions);
        }
      };
    return RiskDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RiskDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RiskDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RiskDictServiceFutureStub>() {
        @java.lang.Override
        public RiskDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RiskDictServiceFutureStub(channel, callOptions);
        }
      };
    return RiskDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RiskDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public void riskDict(apollo.risk_dict.RiskDictClass.RiskDictRequest request,
        io.grpc.stub.StreamObserver<apollo.risk_dict.RiskDictClass.RiskDictResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRiskDictMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getRiskDictMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.risk_dict.RiskDictClass.RiskDictRequest,
                apollo.risk_dict.RiskDictClass.RiskDictResponse>(
                  this, METHODID_RISK_DICT)))
          .build();
    }
  }

  /**
   */
  public static final class RiskDictServiceStub extends io.grpc.stub.AbstractAsyncStub<RiskDictServiceStub> {
    private RiskDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RiskDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RiskDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public void riskDict(apollo.risk_dict.RiskDictClass.RiskDictRequest request,
        io.grpc.stub.StreamObserver<apollo.risk_dict.RiskDictClass.RiskDictResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRiskDictMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RiskDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RiskDictServiceBlockingStub> {
    private RiskDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RiskDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RiskDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public apollo.risk_dict.RiskDictClass.RiskDictResponse riskDict(apollo.risk_dict.RiskDictClass.RiskDictRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRiskDictMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RiskDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RiskDictServiceFutureStub> {
    private RiskDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RiskDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RiskDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.risk_dict.RiskDictClass.RiskDictResponse> riskDict(
        apollo.risk_dict.RiskDictClass.RiskDictRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRiskDictMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_RISK_DICT = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RiskDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RiskDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_RISK_DICT:
          serviceImpl.riskDict((apollo.risk_dict.RiskDictClass.RiskDictRequest) request,
              (io.grpc.stub.StreamObserver<apollo.risk_dict.RiskDictClass.RiskDictResponse>) responseObserver);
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

  private static abstract class RiskDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RiskDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.risk_dict.RiskDictClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RiskDictService");
    }
  }

  private static final class RiskDictServiceFileDescriptorSupplier
      extends RiskDictServiceBaseDescriptorSupplier {
    RiskDictServiceFileDescriptorSupplier() {}
  }

  private static final class RiskDictServiceMethodDescriptorSupplier
      extends RiskDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RiskDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RiskDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RiskDictServiceFileDescriptorSupplier())
              .addMethod(getRiskDictMethod())
              .build();
        }
      }
    }
    return result;
  }
}
