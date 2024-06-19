package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/syndrome/syndrome.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SyndromeServiceGrpc {

  private SyndromeServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.SyndromeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloSyndrome.SyndromeListResponse> getGetListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetList",
      requestType = com.google.protobuf.Empty.class,
      responseType = thallo.ThalloSyndrome.SyndromeListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloSyndrome.SyndromeListResponse> getGetListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, thallo.ThalloSyndrome.SyndromeListResponse> getGetListMethod;
    if ((getGetListMethod = SyndromeServiceGrpc.getGetListMethod) == null) {
      synchronized (SyndromeServiceGrpc.class) {
        if ((getGetListMethod = SyndromeServiceGrpc.getGetListMethod) == null) {
          SyndromeServiceGrpc.getGetListMethod = getGetListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, thallo.ThalloSyndrome.SyndromeListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloSyndrome.SyndromeListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SyndromeServiceMethodDescriptorSupplier("GetList"))
              .build();
        }
      }
    }
    return getGetListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SyndromeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceStub>() {
        @java.lang.Override
        public SyndromeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SyndromeServiceStub(channel, callOptions);
        }
      };
    return SyndromeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SyndromeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceBlockingStub>() {
        @java.lang.Override
        public SyndromeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SyndromeServiceBlockingStub(channel, callOptions);
        }
      };
    return SyndromeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SyndromeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceFutureStub>() {
        @java.lang.Override
        public SyndromeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SyndromeServiceFutureStub(channel, callOptions);
        }
      };
    return SyndromeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SyndromeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *标准证型列表
     * </pre>
     */
    public void getList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloSyndrome.SyndromeListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                thallo.ThalloSyndrome.SyndromeListResponse>(
                  this, METHODID_GET_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class SyndromeServiceStub extends io.grpc.stub.AbstractAsyncStub<SyndromeServiceStub> {
    private SyndromeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SyndromeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SyndromeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *标准证型列表
     * </pre>
     */
    public void getList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloSyndrome.SyndromeListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SyndromeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SyndromeServiceBlockingStub> {
    private SyndromeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SyndromeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SyndromeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *标准证型列表
     * </pre>
     */
    public thallo.ThalloSyndrome.SyndromeListResponse getList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SyndromeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SyndromeServiceFutureStub> {
    private SyndromeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SyndromeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SyndromeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *标准证型列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloSyndrome.SyndromeListResponse> getList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_LIST = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SyndromeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SyndromeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_LIST:
          serviceImpl.getList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloSyndrome.SyndromeListResponse>) responseObserver);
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

  private static abstract class SyndromeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SyndromeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloSyndrome.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SyndromeService");
    }
  }

  private static final class SyndromeServiceFileDescriptorSupplier
      extends SyndromeServiceBaseDescriptorSupplier {
    SyndromeServiceFileDescriptorSupplier() {}
  }

  private static final class SyndromeServiceMethodDescriptorSupplier
      extends SyndromeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SyndromeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SyndromeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SyndromeServiceFileDescriptorSupplier())
              .addMethod(getGetListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
