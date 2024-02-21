package apollo.stroke_description;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/stroke_description/stroke_description.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class StrokeDescriptionServiceGrpc {

  private StrokeDescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.stroke_description.StrokeDescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse> getStrokeDescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StrokeDescription",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse> getStrokeDescriptionMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse> getStrokeDescriptionMethod;
    if ((getStrokeDescriptionMethod = StrokeDescriptionServiceGrpc.getStrokeDescriptionMethod) == null) {
      synchronized (StrokeDescriptionServiceGrpc.class) {
        if ((getStrokeDescriptionMethod = StrokeDescriptionServiceGrpc.getStrokeDescriptionMethod) == null) {
          StrokeDescriptionServiceGrpc.getStrokeDescriptionMethod = getStrokeDescriptionMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StrokeDescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new StrokeDescriptionServiceMethodDescriptorSupplier("StrokeDescription"))
              .build();
        }
      }
    }
    return getStrokeDescriptionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static StrokeDescriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StrokeDescriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StrokeDescriptionServiceStub>() {
        @java.lang.Override
        public StrokeDescriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StrokeDescriptionServiceStub(channel, callOptions);
        }
      };
    return StrokeDescriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static StrokeDescriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StrokeDescriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StrokeDescriptionServiceBlockingStub>() {
        @java.lang.Override
        public StrokeDescriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StrokeDescriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return StrokeDescriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static StrokeDescriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<StrokeDescriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<StrokeDescriptionServiceFutureStub>() {
        @java.lang.Override
        public StrokeDescriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new StrokeDescriptionServiceFutureStub(channel, callOptions);
        }
      };
    return StrokeDescriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class StrokeDescriptionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 脑卒中描述列表
     * </pre>
     */
    public void strokeDescription(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStrokeDescriptionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getStrokeDescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse>(
                  this, METHODID_STROKE_DESCRIPTION)))
          .build();
    }
  }

  /**
   */
  public static final class StrokeDescriptionServiceStub extends io.grpc.stub.AbstractAsyncStub<StrokeDescriptionServiceStub> {
    private StrokeDescriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StrokeDescriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StrokeDescriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中描述列表
     * </pre>
     */
    public void strokeDescription(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStrokeDescriptionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class StrokeDescriptionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<StrokeDescriptionServiceBlockingStub> {
    private StrokeDescriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StrokeDescriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StrokeDescriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中描述列表
     * </pre>
     */
    public apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse strokeDescription(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStrokeDescriptionMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class StrokeDescriptionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<StrokeDescriptionServiceFutureStub> {
    private StrokeDescriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected StrokeDescriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new StrokeDescriptionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中描述列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse> strokeDescription(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStrokeDescriptionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_STROKE_DESCRIPTION = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final StrokeDescriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(StrokeDescriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_STROKE_DESCRIPTION:
          serviceImpl.strokeDescription((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.stroke_description.StrokeDescriptionClass.StrokeDescriptionResponse>) responseObserver);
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

  private static abstract class StrokeDescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    StrokeDescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.stroke_description.StrokeDescriptionClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("StrokeDescriptionService");
    }
  }

  private static final class StrokeDescriptionServiceFileDescriptorSupplier
      extends StrokeDescriptionServiceBaseDescriptorSupplier {
    StrokeDescriptionServiceFileDescriptorSupplier() {}
  }

  private static final class StrokeDescriptionServiceMethodDescriptorSupplier
      extends StrokeDescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    StrokeDescriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (StrokeDescriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new StrokeDescriptionServiceFileDescriptorSupplier())
              .addMethod(getStrokeDescriptionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
