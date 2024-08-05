package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/third.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ThirdServiceGrpc {

  private ThirdServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.ThirdService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest,
      com.google.protobuf.Empty> getCreateOrUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createOrUpdate",
      requestType = gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest,
      com.google.protobuf.Empty> getCreateOrUpdateMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest, com.google.protobuf.Empty> getCreateOrUpdateMethod;
    if ((getCreateOrUpdateMethod = ThirdServiceGrpc.getCreateOrUpdateMethod) == null) {
      synchronized (ThirdServiceGrpc.class) {
        if ((getCreateOrUpdateMethod = ThirdServiceGrpc.getCreateOrUpdateMethod) == null) {
          ThirdServiceGrpc.getCreateOrUpdateMethod = getCreateOrUpdateMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "createOrUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ThirdServiceMethodDescriptorSupplier("createOrUpdate"))
              .build();
        }
      }
    }
    return getCreateOrUpdateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ThirdServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ThirdServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ThirdServiceStub>() {
        @java.lang.Override
        public ThirdServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ThirdServiceStub(channel, callOptions);
        }
      };
    return ThirdServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ThirdServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ThirdServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ThirdServiceBlockingStub>() {
        @java.lang.Override
        public ThirdServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ThirdServiceBlockingStub(channel, callOptions);
        }
      };
    return ThirdServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ThirdServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ThirdServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ThirdServiceFutureStub>() {
        @java.lang.Override
        public ThirdServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ThirdServiceFutureStub(channel, callOptions);
        }
      };
    return ThirdServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ThirdServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *对接三方完成药品入库
     * </pre>
     */
    public void createOrUpdate(gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateOrUpdateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateOrUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_OR_UPDATE)))
          .build();
    }
  }

  /**
   */
  public static final class ThirdServiceStub extends io.grpc.stub.AbstractAsyncStub<ThirdServiceStub> {
    private ThirdServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThirdServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ThirdServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *对接三方完成药品入库
     * </pre>
     */
    public void createOrUpdate(gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateOrUpdateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ThirdServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ThirdServiceBlockingStub> {
    private ThirdServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThirdServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ThirdServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *对接三方完成药品入库
     * </pre>
     */
    public com.google.protobuf.Empty createOrUpdate(gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateOrUpdateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ThirdServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ThirdServiceFutureStub> {
    private ThirdServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ThirdServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ThirdServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *对接三方完成药品入库
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createOrUpdate(
        gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateOrUpdateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_OR_UPDATE = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ThirdServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ThirdServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_OR_UPDATE:
          serviceImpl.createOrUpdate((gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest) request,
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

  private static abstract class ThirdServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ThirdServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.GaeaThirdService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ThirdService");
    }
  }

  private static final class ThirdServiceFileDescriptorSupplier
      extends ThirdServiceBaseDescriptorSupplier {
    ThirdServiceFileDescriptorSupplier() {}
  }

  private static final class ThirdServiceMethodDescriptorSupplier
      extends ThirdServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ThirdServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ThirdServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ThirdServiceFileDescriptorSupplier())
              .addMethod(getCreateOrUpdateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
