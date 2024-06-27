package zeus.check;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/check/check.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CheckServiceGrpc {

  private CheckServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.check.CheckService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.check.CheckOuterClass.QueryBatchCheckRequest,
      zeus.check.CheckOuterClass.QueryBatchCheckResponse> getQueryBatchCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryBatchCheck",
      requestType = zeus.check.CheckOuterClass.QueryBatchCheckRequest.class,
      responseType = zeus.check.CheckOuterClass.QueryBatchCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.check.CheckOuterClass.QueryBatchCheckRequest,
      zeus.check.CheckOuterClass.QueryBatchCheckResponse> getQueryBatchCheckMethod() {
    io.grpc.MethodDescriptor<zeus.check.CheckOuterClass.QueryBatchCheckRequest, zeus.check.CheckOuterClass.QueryBatchCheckResponse> getQueryBatchCheckMethod;
    if ((getQueryBatchCheckMethod = CheckServiceGrpc.getQueryBatchCheckMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getQueryBatchCheckMethod = CheckServiceGrpc.getQueryBatchCheckMethod) == null) {
          CheckServiceGrpc.getQueryBatchCheckMethod = getQueryBatchCheckMethod =
              io.grpc.MethodDescriptor.<zeus.check.CheckOuterClass.QueryBatchCheckRequest, zeus.check.CheckOuterClass.QueryBatchCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryBatchCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.check.CheckOuterClass.QueryBatchCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.check.CheckOuterClass.QueryBatchCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("QueryBatchCheck"))
              .build();
        }
      }
    }
    return getQueryBatchCheckMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CheckServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceStub>() {
        @java.lang.Override
        public CheckServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceStub(channel, callOptions);
        }
      };
    return CheckServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CheckServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceBlockingStub>() {
        @java.lang.Override
        public CheckServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceBlockingStub(channel, callOptions);
        }
      };
    return CheckServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CheckServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceFutureStub>() {
        @java.lang.Override
        public CheckServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceFutureStub(channel, callOptions);
        }
      };
    return CheckServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class CheckServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 批量获取检查
     * </pre>
     */
    public void queryBatchCheck(zeus.check.CheckOuterClass.QueryBatchCheckRequest request,
        io.grpc.stub.StreamObserver<zeus.check.CheckOuterClass.QueryBatchCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryBatchCheckMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryBatchCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.check.CheckOuterClass.QueryBatchCheckRequest,
                zeus.check.CheckOuterClass.QueryBatchCheckResponse>(
                  this, METHODID_QUERY_BATCH_CHECK)))
          .build();
    }
  }

  /**
   */
  public static final class CheckServiceStub extends io.grpc.stub.AbstractAsyncStub<CheckServiceStub> {
    private CheckServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 批量获取检查
     * </pre>
     */
    public void queryBatchCheck(zeus.check.CheckOuterClass.QueryBatchCheckRequest request,
        io.grpc.stub.StreamObserver<zeus.check.CheckOuterClass.QueryBatchCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryBatchCheckMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CheckServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CheckServiceBlockingStub> {
    private CheckServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 批量获取检查
     * </pre>
     */
    public zeus.check.CheckOuterClass.QueryBatchCheckResponse queryBatchCheck(zeus.check.CheckOuterClass.QueryBatchCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryBatchCheckMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CheckServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CheckServiceFutureStub> {
    private CheckServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 批量获取检查
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.check.CheckOuterClass.QueryBatchCheckResponse> queryBatchCheck(
        zeus.check.CheckOuterClass.QueryBatchCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryBatchCheckMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_BATCH_CHECK = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CheckServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CheckServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_BATCH_CHECK:
          serviceImpl.queryBatchCheck((zeus.check.CheckOuterClass.QueryBatchCheckRequest) request,
              (io.grpc.stub.StreamObserver<zeus.check.CheckOuterClass.QueryBatchCheckResponse>) responseObserver);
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

  private static abstract class CheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CheckServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.check.CheckOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CheckService");
    }
  }

  private static final class CheckServiceFileDescriptorSupplier
      extends CheckServiceBaseDescriptorSupplier {
    CheckServiceFileDescriptorSupplier() {}
  }

  private static final class CheckServiceMethodDescriptorSupplier
      extends CheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CheckServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CheckServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CheckServiceFileDescriptorSupplier())
              .addMethod(getQueryBatchCheckMethod())
              .build();
        }
      }
    }
    return result;
  }
}
