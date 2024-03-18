package zeus.image_check;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/image_check/image_check.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ImageCheckServiceGrpc {

  private ImageCheckServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.image_check.ImageCheckService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.image_check.ImageCheckOuterClass.RetryRequest,
      zeus.image_check.ImageCheckOuterClass.RetryResponse> getRetryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Retry",
      requestType = zeus.image_check.ImageCheckOuterClass.RetryRequest.class,
      responseType = zeus.image_check.ImageCheckOuterClass.RetryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.image_check.ImageCheckOuterClass.RetryRequest,
      zeus.image_check.ImageCheckOuterClass.RetryResponse> getRetryMethod() {
    io.grpc.MethodDescriptor<zeus.image_check.ImageCheckOuterClass.RetryRequest, zeus.image_check.ImageCheckOuterClass.RetryResponse> getRetryMethod;
    if ((getRetryMethod = ImageCheckServiceGrpc.getRetryMethod) == null) {
      synchronized (ImageCheckServiceGrpc.class) {
        if ((getRetryMethod = ImageCheckServiceGrpc.getRetryMethod) == null) {
          ImageCheckServiceGrpc.getRetryMethod = getRetryMethod =
              io.grpc.MethodDescriptor.<zeus.image_check.ImageCheckOuterClass.RetryRequest, zeus.image_check.ImageCheckOuterClass.RetryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Retry"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.image_check.ImageCheckOuterClass.RetryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.image_check.ImageCheckOuterClass.RetryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ImageCheckServiceMethodDescriptorSupplier("Retry"))
              .build();
        }
      }
    }
    return getRetryMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ImageCheckServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ImageCheckServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ImageCheckServiceStub>() {
        @java.lang.Override
        public ImageCheckServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ImageCheckServiceStub(channel, callOptions);
        }
      };
    return ImageCheckServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ImageCheckServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ImageCheckServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ImageCheckServiceBlockingStub>() {
        @java.lang.Override
        public ImageCheckServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ImageCheckServiceBlockingStub(channel, callOptions);
        }
      };
    return ImageCheckServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ImageCheckServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ImageCheckServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ImageCheckServiceFutureStub>() {
        @java.lang.Override
        public ImageCheckServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ImageCheckServiceFutureStub(channel, callOptions);
        }
      };
    return ImageCheckServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ImageCheckServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void retry(zeus.image_check.ImageCheckOuterClass.RetryRequest request,
        io.grpc.stub.StreamObserver<zeus.image_check.ImageCheckOuterClass.RetryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRetryMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getRetryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.image_check.ImageCheckOuterClass.RetryRequest,
                zeus.image_check.ImageCheckOuterClass.RetryResponse>(
                  this, METHODID_RETRY)))
          .build();
    }
  }

  /**
   */
  public static final class ImageCheckServiceStub extends io.grpc.stub.AbstractAsyncStub<ImageCheckServiceStub> {
    private ImageCheckServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ImageCheckServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ImageCheckServiceStub(channel, callOptions);
    }

    /**
     */
    public void retry(zeus.image_check.ImageCheckOuterClass.RetryRequest request,
        io.grpc.stub.StreamObserver<zeus.image_check.ImageCheckOuterClass.RetryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRetryMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ImageCheckServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ImageCheckServiceBlockingStub> {
    private ImageCheckServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ImageCheckServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ImageCheckServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public zeus.image_check.ImageCheckOuterClass.RetryResponse retry(zeus.image_check.ImageCheckOuterClass.RetryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRetryMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ImageCheckServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ImageCheckServiceFutureStub> {
    private ImageCheckServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ImageCheckServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ImageCheckServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.image_check.ImageCheckOuterClass.RetryResponse> retry(
        zeus.image_check.ImageCheckOuterClass.RetryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRetryMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_RETRY = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ImageCheckServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ImageCheckServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_RETRY:
          serviceImpl.retry((zeus.image_check.ImageCheckOuterClass.RetryRequest) request,
              (io.grpc.stub.StreamObserver<zeus.image_check.ImageCheckOuterClass.RetryResponse>) responseObserver);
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

  private static abstract class ImageCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ImageCheckServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.image_check.ImageCheckOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ImageCheckService");
    }
  }

  private static final class ImageCheckServiceFileDescriptorSupplier
      extends ImageCheckServiceBaseDescriptorSupplier {
    ImageCheckServiceFileDescriptorSupplier() {}
  }

  private static final class ImageCheckServiceMethodDescriptorSupplier
      extends ImageCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ImageCheckServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ImageCheckServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ImageCheckServiceFileDescriptorSupplier())
              .addMethod(getRetryMethod())
              .build();
        }
      }
    }
    return result;
  }
}
