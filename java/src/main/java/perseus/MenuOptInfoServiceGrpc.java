package perseus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: perseus/MenuOptInfoService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MenuOptInfoServiceGrpc {

  private MenuOptInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.MenuOptInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<perseus.MenuOptInfoServiceClass.mechanismQuery,
      perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse> getMechanismMenuListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuList",
      requestType = perseus.MenuOptInfoServiceClass.mechanismQuery.class,
      responseType = perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MenuOptInfoServiceClass.mechanismQuery,
      perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse> getMechanismMenuListMethod() {
    io.grpc.MethodDescriptor<perseus.MenuOptInfoServiceClass.mechanismQuery, perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse> getMechanismMenuListMethod;
    if ((getMechanismMenuListMethod = MenuOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
      synchronized (MenuOptInfoServiceGrpc.class) {
        if ((getMechanismMenuListMethod = MenuOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
          MenuOptInfoServiceGrpc.getMechanismMenuListMethod = getMechanismMenuListMethod =
              io.grpc.MethodDescriptor.<perseus.MenuOptInfoServiceClass.mechanismQuery, perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MenuOptInfoServiceClass.mechanismQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MenuOptInfoServiceMethodDescriptorSupplier("mechanismMenuList"))
              .build();
        }
      }
    }
    return getMechanismMenuListMethod;
  }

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
    if ((getMenuOptListMethod = MenuOptInfoServiceGrpc.getMenuOptListMethod) == null) {
      synchronized (MenuOptInfoServiceGrpc.class) {
        if ((getMenuOptListMethod = MenuOptInfoServiceGrpc.getMenuOptListMethod) == null) {
          MenuOptInfoServiceGrpc.getMenuOptListMethod = getMenuOptListMethod =
              io.grpc.MethodDescriptor.<perseus.MenuOptInfoServiceClass.menuOptListQuery, perseus.MenuOptInfoServiceClass.menuOptListQueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "menuOptList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MenuOptInfoServiceClass.menuOptListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MenuOptInfoServiceClass.menuOptListQueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MenuOptInfoServiceMethodDescriptorSupplier("menuOptList"))
              .build();
        }
      }
    }
    return getMenuOptListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MenuOptInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MenuOptInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MenuOptInfoServiceStub>() {
        @java.lang.Override
        public MenuOptInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MenuOptInfoServiceStub(channel, callOptions);
        }
      };
    return MenuOptInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MenuOptInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MenuOptInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MenuOptInfoServiceBlockingStub>() {
        @java.lang.Override
        public MenuOptInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MenuOptInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return MenuOptInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MenuOptInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MenuOptInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MenuOptInfoServiceFutureStub>() {
        @java.lang.Override
        public MenuOptInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MenuOptInfoServiceFutureStub(channel, callOptions);
        }
      };
    return MenuOptInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MenuOptInfoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *机构下菜单-功能模块展示
     * </pre>
     */
    public void mechanismMenuList(perseus.MenuOptInfoServiceClass.mechanismQuery request,
        io.grpc.stub.StreamObserver<perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuListMethod(), responseObserver);
    }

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
            getMechanismMenuListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MenuOptInfoServiceClass.mechanismQuery,
                perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse>(
                  this, METHODID_MECHANISM_MENU_LIST)))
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
  public static final class MenuOptInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<MenuOptInfoServiceStub> {
    private MenuOptInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MenuOptInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MenuOptInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构下菜单-功能模块展示
     * </pre>
     */
    public void mechanismMenuList(perseus.MenuOptInfoServiceClass.mechanismQuery request,
        io.grpc.stub.StreamObserver<perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request, responseObserver);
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
  public static final class MenuOptInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MenuOptInfoServiceBlockingStub> {
    private MenuOptInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MenuOptInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MenuOptInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构下菜单-功能模块展示
     * </pre>
     */
    public perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse mechanismMenuList(perseus.MenuOptInfoServiceClass.mechanismQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuListMethod(), getCallOptions(), request);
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
  public static final class MenuOptInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MenuOptInfoServiceFutureStub> {
    private MenuOptInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MenuOptInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MenuOptInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构下菜单-功能模块展示
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse> mechanismMenuList(
        perseus.MenuOptInfoServiceClass.mechanismQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request);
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

  private static final int METHODID_MECHANISM_MENU_LIST = 0;
  private static final int METHODID_MENU_OPT_LIST = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MenuOptInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MenuOptInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_MECHANISM_MENU_LIST:
          serviceImpl.mechanismMenuList((perseus.MenuOptInfoServiceClass.mechanismQuery) request,
              (io.grpc.stub.StreamObserver<perseus.MenuOptInfoServiceClass.zeusMechanismMenuListResponse>) responseObserver);
          break;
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

  private static abstract class MenuOptInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MenuOptInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return perseus.MenuOptInfoServiceClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MenuOptInfoService");
    }
  }

  private static final class MenuOptInfoServiceFileDescriptorSupplier
      extends MenuOptInfoServiceBaseDescriptorSupplier {
    MenuOptInfoServiceFileDescriptorSupplier() {}
  }

  private static final class MenuOptInfoServiceMethodDescriptorSupplier
      extends MenuOptInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MenuOptInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MenuOptInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MenuOptInfoServiceFileDescriptorSupplier())
              .addMethod(getMechanismMenuListMethod())
              .addMethod(getMenuOptListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
