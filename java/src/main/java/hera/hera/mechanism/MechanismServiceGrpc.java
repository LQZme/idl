package hera.mechanism;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/mechanism/mechanism.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismServiceGrpc {

  private MechanismServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.mechanism.MechanismService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<hera.mechanism.MechanismOuterClass.ListMechanismRequest,
      hera.mechanism.MechanismOuterClass.ListMechanismResponse> getListMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMechanism",
      requestType = hera.mechanism.MechanismOuterClass.ListMechanismRequest.class,
      responseType = hera.mechanism.MechanismOuterClass.ListMechanismResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hera.mechanism.MechanismOuterClass.ListMechanismRequest,
      hera.mechanism.MechanismOuterClass.ListMechanismResponse> getListMechanismMethod() {
    io.grpc.MethodDescriptor<hera.mechanism.MechanismOuterClass.ListMechanismRequest, hera.mechanism.MechanismOuterClass.ListMechanismResponse> getListMechanismMethod;
    if ((getListMechanismMethod = MechanismServiceGrpc.getListMechanismMethod) == null) {
      synchronized (MechanismServiceGrpc.class) {
        if ((getListMechanismMethod = MechanismServiceGrpc.getListMechanismMethod) == null) {
          MechanismServiceGrpc.getListMechanismMethod = getListMechanismMethod =
              io.grpc.MethodDescriptor.<hera.mechanism.MechanismOuterClass.ListMechanismRequest, hera.mechanism.MechanismOuterClass.ListMechanismResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hera.mechanism.MechanismOuterClass.ListMechanismRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hera.mechanism.MechanismOuterClass.ListMechanismResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismServiceMethodDescriptorSupplier("ListMechanism"))
              .build();
        }
      }
    }
    return getListMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hera.mechanism.MechanismOuterClass.ListMechanismRequest,
      hera.mechanism.MechanismOuterClass.ListMechanismResponse> getListMechanismAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMechanismAll",
      requestType = hera.mechanism.MechanismOuterClass.ListMechanismRequest.class,
      responseType = hera.mechanism.MechanismOuterClass.ListMechanismResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hera.mechanism.MechanismOuterClass.ListMechanismRequest,
      hera.mechanism.MechanismOuterClass.ListMechanismResponse> getListMechanismAllMethod() {
    io.grpc.MethodDescriptor<hera.mechanism.MechanismOuterClass.ListMechanismRequest, hera.mechanism.MechanismOuterClass.ListMechanismResponse> getListMechanismAllMethod;
    if ((getListMechanismAllMethod = MechanismServiceGrpc.getListMechanismAllMethod) == null) {
      synchronized (MechanismServiceGrpc.class) {
        if ((getListMechanismAllMethod = MechanismServiceGrpc.getListMechanismAllMethod) == null) {
          MechanismServiceGrpc.getListMechanismAllMethod = getListMechanismAllMethod =
              io.grpc.MethodDescriptor.<hera.mechanism.MechanismOuterClass.ListMechanismRequest, hera.mechanism.MechanismOuterClass.ListMechanismResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMechanismAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hera.mechanism.MechanismOuterClass.ListMechanismRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hera.mechanism.MechanismOuterClass.ListMechanismResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismServiceMethodDescriptorSupplier("ListMechanismAll"))
              .build();
        }
      }
    }
    return getListMechanismAllMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismServiceStub>() {
        @java.lang.Override
        public MechanismServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismServiceStub(channel, callOptions);
        }
      };
    return MechanismServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismServiceBlockingStub>() {
        @java.lang.Override
        public MechanismServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismServiceBlockingStub(channel, callOptions);
        }
      };
    return MechanismServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismServiceFutureStub>() {
        @java.lang.Override
        public MechanismServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismServiceFutureStub(channel, callOptions);
        }
      };
    return MechanismServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取当前用户下的机构列表
     * </pre>
     */
    public void listMechanism(hera.mechanism.MechanismOuterClass.ListMechanismRequest request,
        io.grpc.stub.StreamObserver<hera.mechanism.MechanismOuterClass.ListMechanismResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取全部机构列表
     * </pre>
     */
    public void listMechanismAll(hera.mechanism.MechanismOuterClass.ListMechanismRequest request,
        io.grpc.stub.StreamObserver<hera.mechanism.MechanismOuterClass.ListMechanismResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMechanismAllMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hera.mechanism.MechanismOuterClass.ListMechanismRequest,
                hera.mechanism.MechanismOuterClass.ListMechanismResponse>(
                  this, METHODID_LIST_MECHANISM)))
          .addMethod(
            getListMechanismAllMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hera.mechanism.MechanismOuterClass.ListMechanismRequest,
                hera.mechanism.MechanismOuterClass.ListMechanismResponse>(
                  this, METHODID_LIST_MECHANISM_ALL)))
          .build();
    }
  }

  /**
   */
  public static final class MechanismServiceStub extends io.grpc.stub.AbstractAsyncStub<MechanismServiceStub> {
    private MechanismServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取当前用户下的机构列表
     * </pre>
     */
    public void listMechanism(hera.mechanism.MechanismOuterClass.ListMechanismRequest request,
        io.grpc.stub.StreamObserver<hera.mechanism.MechanismOuterClass.ListMechanismResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取全部机构列表
     * </pre>
     */
    public void listMechanismAll(hera.mechanism.MechanismOuterClass.ListMechanismRequest request,
        io.grpc.stub.StreamObserver<hera.mechanism.MechanismOuterClass.ListMechanismResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMechanismAllMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MechanismServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismServiceBlockingStub> {
    private MechanismServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取当前用户下的机构列表
     * </pre>
     */
    public hera.mechanism.MechanismOuterClass.ListMechanismResponse listMechanism(hera.mechanism.MechanismOuterClass.ListMechanismRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取全部机构列表
     * </pre>
     */
    public hera.mechanism.MechanismOuterClass.ListMechanismResponse listMechanismAll(hera.mechanism.MechanismOuterClass.ListMechanismRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMechanismAllMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MechanismServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismServiceFutureStub> {
    private MechanismServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取当前用户下的机构列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hera.mechanism.MechanismOuterClass.ListMechanismResponse> listMechanism(
        hera.mechanism.MechanismOuterClass.ListMechanismRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取全部机构列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hera.mechanism.MechanismOuterClass.ListMechanismResponse> listMechanismAll(
        hera.mechanism.MechanismOuterClass.ListMechanismRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMechanismAllMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_MECHANISM = 0;
  private static final int METHODID_LIST_MECHANISM_ALL = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MechanismServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_MECHANISM:
          serviceImpl.listMechanism((hera.mechanism.MechanismOuterClass.ListMechanismRequest) request,
              (io.grpc.stub.StreamObserver<hera.mechanism.MechanismOuterClass.ListMechanismResponse>) responseObserver);
          break;
        case METHODID_LIST_MECHANISM_ALL:
          serviceImpl.listMechanismAll((hera.mechanism.MechanismOuterClass.ListMechanismRequest) request,
              (io.grpc.stub.StreamObserver<hera.mechanism.MechanismOuterClass.ListMechanismResponse>) responseObserver);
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

  private static abstract class MechanismServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.mechanism.MechanismOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismService");
    }
  }

  private static final class MechanismServiceFileDescriptorSupplier
      extends MechanismServiceBaseDescriptorSupplier {
    MechanismServiceFileDescriptorSupplier() {}
  }

  private static final class MechanismServiceMethodDescriptorSupplier
      extends MechanismServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismServiceFileDescriptorSupplier())
              .addMethod(getListMechanismMethod())
              .addMethod(getListMechanismAllMethod())
              .build();
        }
      }
    }
    return result;
  }
}
