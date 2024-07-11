package zeus.retry_check;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/retry_check/retry_check.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RetryCheckServiceGrpc {

  private RetryCheckServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.retry_check.RetryCheckService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.retry_check.RetryCheckOuterClass.RetryRequest,
      com.google.protobuf.Empty> getRetryCheckImagesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RetryCheckImages",
      requestType = zeus.retry_check.RetryCheckOuterClass.RetryRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.retry_check.RetryCheckOuterClass.RetryRequest,
      com.google.protobuf.Empty> getRetryCheckImagesMethod() {
    io.grpc.MethodDescriptor<zeus.retry_check.RetryCheckOuterClass.RetryRequest, com.google.protobuf.Empty> getRetryCheckImagesMethod;
    if ((getRetryCheckImagesMethod = RetryCheckServiceGrpc.getRetryCheckImagesMethod) == null) {
      synchronized (RetryCheckServiceGrpc.class) {
        if ((getRetryCheckImagesMethod = RetryCheckServiceGrpc.getRetryCheckImagesMethod) == null) {
          RetryCheckServiceGrpc.getRetryCheckImagesMethod = getRetryCheckImagesMethod =
              io.grpc.MethodDescriptor.<zeus.retry_check.RetryCheckOuterClass.RetryRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RetryCheckImages"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.retry_check.RetryCheckOuterClass.RetryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new RetryCheckServiceMethodDescriptorSupplier("RetryCheckImages"))
              .build();
        }
      }
    }
    return getRetryCheckImagesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RetryCheckServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RetryCheckServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RetryCheckServiceStub>() {
        @java.lang.Override
        public RetryCheckServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RetryCheckServiceStub(channel, callOptions);
        }
      };
    return RetryCheckServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RetryCheckServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RetryCheckServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RetryCheckServiceBlockingStub>() {
        @java.lang.Override
        public RetryCheckServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RetryCheckServiceBlockingStub(channel, callOptions);
        }
      };
    return RetryCheckServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RetryCheckServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RetryCheckServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RetryCheckServiceFutureStub>() {
        @java.lang.Override
        public RetryCheckServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RetryCheckServiceFutureStub(channel, callOptions);
        }
      };
    return RetryCheckServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RetryCheckServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 检查图片重传
     * </pre>
     */
    public void retryCheckImages(zeus.retry_check.RetryCheckOuterClass.RetryRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRetryCheckImagesMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getRetryCheckImagesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.retry_check.RetryCheckOuterClass.RetryRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_RETRY_CHECK_IMAGES)))
          .build();
    }
  }

  /**
   */
  public static final class RetryCheckServiceStub extends io.grpc.stub.AbstractAsyncStub<RetryCheckServiceStub> {
    private RetryCheckServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RetryCheckServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RetryCheckServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 检查图片重传
     * </pre>
     */
    public void retryCheckImages(zeus.retry_check.RetryCheckOuterClass.RetryRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRetryCheckImagesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RetryCheckServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RetryCheckServiceBlockingStub> {
    private RetryCheckServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RetryCheckServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RetryCheckServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 检查图片重传
     * </pre>
     */
    public com.google.protobuf.Empty retryCheckImages(zeus.retry_check.RetryCheckOuterClass.RetryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRetryCheckImagesMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RetryCheckServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RetryCheckServiceFutureStub> {
    private RetryCheckServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RetryCheckServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RetryCheckServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 检查图片重传
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> retryCheckImages(
        zeus.retry_check.RetryCheckOuterClass.RetryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRetryCheckImagesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_RETRY_CHECK_IMAGES = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RetryCheckServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RetryCheckServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_RETRY_CHECK_IMAGES:
          serviceImpl.retryCheckImages((zeus.retry_check.RetryCheckOuterClass.RetryRequest) request,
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

  private static abstract class RetryCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RetryCheckServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.retry_check.RetryCheckOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RetryCheckService");
    }
  }

  private static final class RetryCheckServiceFileDescriptorSupplier
      extends RetryCheckServiceBaseDescriptorSupplier {
    RetryCheckServiceFileDescriptorSupplier() {}
  }

  private static final class RetryCheckServiceMethodDescriptorSupplier
      extends RetryCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RetryCheckServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RetryCheckServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RetryCheckServiceFileDescriptorSupplier())
              .addMethod(getRetryCheckImagesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
