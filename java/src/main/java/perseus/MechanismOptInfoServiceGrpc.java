package perseus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: perseus/MenuOptInfoService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismOptInfoServiceGrpc {

  private MechanismOptInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.MechanismOptInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<perseus.MenuOptInfoServiceClass.menuOptListQuery,
      perseus.MenuOptInfoServiceClass.menuOptListQueryResponse> getMenuOptListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "menuOptList",
      requestType = perseus.MenuOptInfoServiceClass.menuOptListQuery.class,
      responseType = perseus.MenuOptInfoServiceClass.menuOptListQueryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MenuOptInfoServiceClass.menuOptListQuery,
      perseus.MenuOptInfoServiceClass.menuOptListQueryResponse> getMenuOptListMethod() {
    io.grpc.MethodDescriptor<perseus.MenuOptInfoServiceClass.menuOptListQuery, perseus.MenuOptInfoServiceClass.menuOptListQueryResponse> getMenuOptListMethod;
    if ((getMenuOptListMethod = MechanismOptInfoServiceGrpc.getMenuOptListMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMenuOptListMethod = MechanismOptInfoServiceGrpc.getMenuOptListMethod) == null) {
          MechanismOptInfoServiceGrpc.getMenuOptListMethod = getMenuOptListMethod =
              io.grpc.MethodDescriptor.<perseus.MenuOptInfoServiceClass.menuOptListQuery, perseus.MenuOptInfoServiceClass.menuOptListQueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "menuOptList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MenuOptInfoServiceClass.menuOptListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MenuOptInfoServiceClass.menuOptListQueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("menuOptList"))
              .build();
        }
      }
    }
    return getMenuOptListMethod;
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
     * 菜单下模块展示控制
     * </pre>
     */
    public void menuOptList(perseus.MenuOptInfoServiceClass.menuOptListQuery request,
        io.grpc.stub.StreamObserver<perseus.MenuOptInfoServiceClass.menuOptListQueryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMenuOptListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getMenuOptListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MenuOptInfoServiceClass.menuOptListQuery,
                perseus.MenuOptInfoServiceClass.menuOptListQueryResponse>(
                  this, METHODID_MENU_OPT_LIST)))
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
     * 菜单下模块展示控制
     * </pre>
     */
    public void menuOptList(perseus.MenuOptInfoServiceClass.menuOptListQuery request,
        io.grpc.stub.StreamObserver<perseus.MenuOptInfoServiceClass.menuOptListQueryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMenuOptListMethod(), getCallOptions()), request, responseObserver);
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
     * 菜单下模块展示控制
     * </pre>
     */
    public perseus.MenuOptInfoServiceClass.menuOptListQueryResponse menuOptList(perseus.MenuOptInfoServiceClass.menuOptListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMenuOptListMethod(), getCallOptions(), request);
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
     * 菜单下模块展示控制
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.MenuOptInfoServiceClass.menuOptListQueryResponse> menuOptList(
        perseus.MenuOptInfoServiceClass.menuOptListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMenuOptListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MENU_OPT_LIST = 0;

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
        case METHODID_MENU_OPT_LIST:
          serviceImpl.menuOptList((perseus.MenuOptInfoServiceClass.menuOptListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.MenuOptInfoServiceClass.menuOptListQueryResponse>) responseObserver);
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
      return perseus.MenuOptInfoServiceClass.getDescriptor();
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
              .addMethod(getMenuOptListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
