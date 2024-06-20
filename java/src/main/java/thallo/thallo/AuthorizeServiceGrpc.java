package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/external_authorize/external_authorize.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AuthorizeServiceGrpc {

  private AuthorizeServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.AuthorizeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest,
      thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest.class,
      responseType = thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest,
      thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse> getListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest, thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse> getListMethod;
    if ((getListMethod = AuthorizeServiceGrpc.getListMethod) == null) {
      synchronized (AuthorizeServiceGrpc.class) {
        if ((getListMethod = AuthorizeServiceGrpc.getListMethod) == null) {
          AuthorizeServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest, thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuthorizeServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest,
      thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> getDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Detail",
      requestType = thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest.class,
      responseType = thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest,
      thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> getDetailMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest, thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> getDetailMethod;
    if ((getDetailMethod = AuthorizeServiceGrpc.getDetailMethod) == null) {
      synchronized (AuthorizeServiceGrpc.class) {
        if ((getDetailMethod = AuthorizeServiceGrpc.getDetailMethod) == null) {
          AuthorizeServiceGrpc.getDetailMethod = getDetailMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest, thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Detail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize.getDefaultInstance()))
              .setSchemaDescriptor(new AuthorizeServiceMethodDescriptorSupplier("Detail"))
              .build();
        }
      }
    }
    return getDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest,
      thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> getGetByMechanismCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByMechanismCode",
      requestType = thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest.class,
      responseType = thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest,
      thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> getGetByMechanismCodeMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest, thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> getGetByMechanismCodeMethod;
    if ((getGetByMechanismCodeMethod = AuthorizeServiceGrpc.getGetByMechanismCodeMethod) == null) {
      synchronized (AuthorizeServiceGrpc.class) {
        if ((getGetByMechanismCodeMethod = AuthorizeServiceGrpc.getGetByMechanismCodeMethod) == null) {
          AuthorizeServiceGrpc.getGetByMechanismCodeMethod = getGetByMechanismCodeMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest, thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByMechanismCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize.getDefaultInstance()))
              .setSchemaDescriptor(new AuthorizeServiceMethodDescriptorSupplier("GetByMechanismCode"))
              .build();
        }
      }
    }
    return getGetByMechanismCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = AuthorizeServiceGrpc.getCreateMethod) == null) {
      synchronized (AuthorizeServiceGrpc.class) {
        if ((getCreateMethod = AuthorizeServiceGrpc.getCreateMethod) == null) {
          AuthorizeServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AuthorizeServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AuthorizeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthorizeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthorizeServiceStub>() {
        @java.lang.Override
        public AuthorizeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthorizeServiceStub(channel, callOptions);
        }
      };
    return AuthorizeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AuthorizeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthorizeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthorizeServiceBlockingStub>() {
        @java.lang.Override
        public AuthorizeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthorizeServiceBlockingStub(channel, callOptions);
        }
      };
    return AuthorizeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AuthorizeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthorizeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthorizeServiceFutureStub>() {
        @java.lang.Override
        public AuthorizeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthorizeServiceFutureStub(channel, callOptions);
        }
      };
    return AuthorizeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AuthorizeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public void detail(thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据机构代码获取授权信息
     * </pre>
     */
    public void getByMechanismCode(thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetByMechanismCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新增授权
     * </pre>
     */
    public void create(thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest,
                thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest,
                thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize>(
                  this, METHODID_DETAIL)))
          .addMethod(
            getGetByMechanismCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest,
                thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize>(
                  this, METHODID_GET_BY_MECHANISM_CODE)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .build();
    }
  }

  /**
   */
  public static final class AuthorizeServiceStub extends io.grpc.stub.AbstractAsyncStub<AuthorizeServiceStub> {
    private AuthorizeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthorizeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthorizeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public void detail(thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据机构代码获取授权信息
     * </pre>
     */
    public void getByMechanismCode(thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetByMechanismCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新增授权
     * </pre>
     */
    public void create(thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AuthorizeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AuthorizeServiceBlockingStub> {
    private AuthorizeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthorizeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthorizeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse list(thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize detail(thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据机构代码获取授权信息
     * </pre>
     */
    public thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize getByMechanismCode(thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetByMechanismCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新增授权
     * </pre>
     */
    public com.google.protobuf.Empty create(thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AuthorizeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AuthorizeServiceFutureStub> {
    private AuthorizeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthorizeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthorizeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse> list(
        thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> detail(
        thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据机构代码获取授权信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize> getByMechanismCode(
        thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetByMechanismCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新增授权
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_DETAIL = 1;
  private static final int METHODID_GET_BY_MECHANISM_CODE = 2;
  private static final int METHODID_CREATE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AuthorizeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AuthorizeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((thallo.ThalloMechanismExternalAuthorize.AuthorizeListRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.AuthorizeListResponse>) responseObserver);
          break;
        case METHODID_DETAIL:
          serviceImpl.detail((thallo.ThalloMechanismExternalAuthorize.AuthorizeDetailRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize>) responseObserver);
          break;
        case METHODID_GET_BY_MECHANISM_CODE:
          serviceImpl.getByMechanismCode((thallo.ThalloMechanismExternalAuthorize.AuthorizeGetByMechanismCodeRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMechanismExternalAuthorize.MechanismExternalAuthorize>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate) request,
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

  private static abstract class AuthorizeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AuthorizeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloMechanismExternalAuthorize.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AuthorizeService");
    }
  }

  private static final class AuthorizeServiceFileDescriptorSupplier
      extends AuthorizeServiceBaseDescriptorSupplier {
    AuthorizeServiceFileDescriptorSupplier() {}
  }

  private static final class AuthorizeServiceMethodDescriptorSupplier
      extends AuthorizeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AuthorizeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AuthorizeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AuthorizeServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getDetailMethod())
              .addMethod(getGetByMechanismCodeMethod())
              .addMethod(getCreateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
