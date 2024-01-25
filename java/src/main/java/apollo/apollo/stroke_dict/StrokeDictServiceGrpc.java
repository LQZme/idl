package apollo.stroke_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/stroke_dict/stroke_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class StrokeDictServiceGrpc {

  private StrokeDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.stroke_dict.StrokeDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.stroke_dict.StrokeDictClass.StrokeDictResponse> getStrokeDictMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StrokeDict",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.stroke_dict.StrokeDictClass.StrokeDictResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.stroke_dict.StrokeDictClass.StrokeDictResponse> getStrokeDictMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.stroke_dict.StrokeDictClass.StrokeDictResponse> getStrokeDictMethod;
    if ((getStrokeDictMethod = StrokeDictServiceGrpc.getStrokeDictMethod) == null) {
      synchronized (StrokeDictServiceGrpc.class) {
        if ((getStrokeDictMethod = StrokeDictServiceGrpc.getStrokeDictMethod) == null) {
          StrokeDictServiceGrpc.getStrokeDictMethod = getStrokeDictMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.stroke_dict.StrokeDictClass.StrokeDictResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StrokeDict"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.stroke_dict.StrokeDictClass.StrokeDictResponse.getDefaultInstance()))
              .setSchemaDescriptor(new StrokeDictServiceMethodDescriptorSupplier("StrokeDict"))
              .build();
        }
      }
    }
    return getStrokeDictMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static StrokeDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StrokeDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StrokeDictServiceStub>() {
        @java.lang.Override
        public StrokeDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StrokeDictServiceStub(channel, callOptions);
        }
      };
    return StrokeDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static StrokeDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StrokeDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StrokeDictServiceBlockingStub>() {
        @java.lang.Override
        public StrokeDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StrokeDictServiceBlockingStub(channel, callOptions);
        }
      };
    return StrokeDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static StrokeDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StrokeDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StrokeDictServiceFutureStub>() {
        @java.lang.Override
        public StrokeDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StrokeDictServiceFutureStub(channel, callOptions);
        }
      };
    return StrokeDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class StrokeDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public void strokeDict(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.stroke_dict.StrokeDictClass.StrokeDictResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStrokeDictMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getStrokeDictMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.stroke_dict.StrokeDictClass.StrokeDictResponse>(
                  this, METHODID_STROKE_DICT)))
          .build();
    }
  }

  /**
   */
  public static final class StrokeDictServiceStub extends io.grpc.stub.AbstractAsyncStub<StrokeDictServiceStub> {
    private StrokeDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StrokeDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StrokeDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public void strokeDict(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.stroke_dict.StrokeDictClass.StrokeDictResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStrokeDictMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class StrokeDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<StrokeDictServiceBlockingStub> {
    private StrokeDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StrokeDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StrokeDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public apollo.stroke_dict.StrokeDictClass.StrokeDictResponse strokeDict(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStrokeDictMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class StrokeDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<StrokeDictServiceFutureStub> {
    private StrokeDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StrokeDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StrokeDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.stroke_dict.StrokeDictClass.StrokeDictResponse> strokeDict(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStrokeDictMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_STROKE_DICT = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final StrokeDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(StrokeDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_STROKE_DICT:
          serviceImpl.strokeDict((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.stroke_dict.StrokeDictClass.StrokeDictResponse>) responseObserver);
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

  private static abstract class StrokeDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    StrokeDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.stroke_dict.StrokeDictClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("StrokeDictService");
    }
  }

  private static final class StrokeDictServiceFileDescriptorSupplier
      extends StrokeDictServiceBaseDescriptorSupplier {
    StrokeDictServiceFileDescriptorSupplier() {}
  }

  private static final class StrokeDictServiceMethodDescriptorSupplier
      extends StrokeDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    StrokeDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (StrokeDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new StrokeDictServiceFileDescriptorSupplier())
              .addMethod(getStrokeDictMethod())
              .build();
        }
      }
    }
    return result;
  }
}
