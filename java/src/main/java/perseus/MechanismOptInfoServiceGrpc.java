package perseus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: perseus/MechanismOptInfo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismOptInfoServiceGrpc {

  private MechanismOptInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.MechanismOptInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoInit,
      com.google.protobuf.Empty> getInitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "init",
      requestType = perseus.Perseus.MechanismOptInfoInit.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoInit,
      com.google.protobuf.Empty> getInitMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoInit, com.google.protobuf.Empty> getInitMethod;
    if ((getInitMethod = MechanismOptInfoServiceGrpc.getInitMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getInitMethod = MechanismOptInfoServiceGrpc.getInitMethod) == null) {
          MechanismOptInfoServiceGrpc.getInitMethod = getInitMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.MechanismOptInfoInit, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "init"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismOptInfoInit.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("init"))
              .build();
        }
      }
    }
    return getInitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoPageQuery,
      perseus.Perseus.MechanismOptInfoPageResponse> getMechanismOptPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismOptPage",
      requestType = perseus.Perseus.MechanismOptInfoPageQuery.class,
      responseType = perseus.Perseus.MechanismOptInfoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoPageQuery,
      perseus.Perseus.MechanismOptInfoPageResponse> getMechanismOptPageMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoPageQuery, perseus.Perseus.MechanismOptInfoPageResponse> getMechanismOptPageMethod;
    if ((getMechanismOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismOptPageMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismOptPageMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismOptPageMethod = getMechanismOptPageMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.MechanismOptInfoPageQuery, perseus.Perseus.MechanismOptInfoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismOptPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismOptInfoPageQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismOptInfoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismOptPage"))
              .build();
        }
      }
    }
    return getMechanismOptPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuList,
      perseus.Perseus.MechanismOptInfoPageResponse> getMechanismMenuListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuList",
      requestType = perseus.Perseus.MechanismMenuList.class,
      responseType = perseus.Perseus.MechanismOptInfoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuList,
      perseus.Perseus.MechanismOptInfoPageResponse> getMechanismMenuListMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuList, perseus.Perseus.MechanismOptInfoPageResponse> getMechanismMenuListMethod;
    if ((getMechanismMenuListMethod = MechanismOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuListMethod = MechanismOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuListMethod = getMechanismMenuListMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.MechanismMenuList, perseus.Perseus.MechanismOptInfoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismMenuList.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismOptInfoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuList"))
              .build();
        }
      }
    }
    return getMechanismMenuListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismOptInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceStub>() {
        @java.lang.Override
        public MechanismOptInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismOptInfoServiceStub(channel, callOptions);
        }
      };
    return MechanismOptInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismOptInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceBlockingStub>() {
        @java.lang.Override
        public MechanismOptInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismOptInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return MechanismOptInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismOptInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceFutureStub>() {
        @java.lang.Override
        public MechanismOptInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismOptInfoServiceFutureStub(channel, callOptions);
        }
      };
    return MechanismOptInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismOptInfoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public void init(perseus.Perseus.MechanismOptInfoInit request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitMethod(), responseObserver);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public void mechanismOptPage(perseus.Perseus.MechanismOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismOptPageMethod(), responseObserver);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public void mechanismMenuList(perseus.Perseus.MechanismMenuList request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getInitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.MechanismOptInfoInit,
                com.google.protobuf.Empty>(
                  this, METHODID_INIT)))
          .addMethod(
            getMechanismOptPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.MechanismOptInfoPageQuery,
                perseus.Perseus.MechanismOptInfoPageResponse>(
                  this, METHODID_MECHANISM_OPT_PAGE)))
          .addMethod(
            getMechanismMenuListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.MechanismMenuList,
                perseus.Perseus.MechanismOptInfoPageResponse>(
                  this, METHODID_MECHANISM_MENU_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class MechanismOptInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<MechanismOptInfoServiceStub> {
    private MechanismOptInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismOptInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismOptInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public void init(perseus.Perseus.MechanismOptInfoInit request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public void mechanismOptPage(perseus.Perseus.MechanismOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismOptPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public void mechanismMenuList(perseus.Perseus.MechanismMenuList request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MechanismOptInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismOptInfoServiceBlockingStub> {
    private MechanismOptInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismOptInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismOptInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public com.google.protobuf.Empty init(perseus.Perseus.MechanismOptInfoInit request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public perseus.Perseus.MechanismOptInfoPageResponse mechanismOptPage(perseus.Perseus.MechanismOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismOptPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public perseus.Perseus.MechanismOptInfoPageResponse mechanismMenuList(perseus.Perseus.MechanismMenuList request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MechanismOptInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismOptInfoServiceFutureStub> {
    private MechanismOptInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismOptInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismOptInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> init(
        perseus.Perseus.MechanismOptInfoInit request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.Perseus.MechanismOptInfoPageResponse> mechanismOptPage(
        perseus.Perseus.MechanismOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismOptPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.Perseus.MechanismOptInfoPageResponse> mechanismMenuList(
        perseus.Perseus.MechanismMenuList request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_INIT = 0;
  private static final int METHODID_MECHANISM_OPT_PAGE = 1;
  private static final int METHODID_MECHANISM_MENU_LIST = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MechanismOptInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismOptInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_INIT:
          serviceImpl.init((perseus.Perseus.MechanismOptInfoInit) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MECHANISM_OPT_PAGE:
          serviceImpl.mechanismOptPage((perseus.Perseus.MechanismOptInfoPageQuery) request,
              (io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_LIST:
          serviceImpl.mechanismMenuList((perseus.Perseus.MechanismMenuList) request,
              (io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse>) responseObserver);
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

  private static abstract class MechanismOptInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismOptInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return perseus.Perseus.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismOptInfoService");
    }
  }

  private static final class MechanismOptInfoServiceFileDescriptorSupplier
      extends MechanismOptInfoServiceBaseDescriptorSupplier {
    MechanismOptInfoServiceFileDescriptorSupplier() {}
  }

  private static final class MechanismOptInfoServiceMethodDescriptorSupplier
      extends MechanismOptInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismOptInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismOptInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismOptInfoServiceFileDescriptorSupplier())
              .addMethod(getInitMethod())
              .addMethod(getMechanismOptPageMethod())
              .addMethod(getMechanismMenuListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
