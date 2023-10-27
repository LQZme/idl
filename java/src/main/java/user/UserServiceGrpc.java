package user;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: user/zeus_user.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserServiceGrpc {

  private UserServiceGrpc() {}

  public static final String SERVICE_NAME = "user.UserService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<user.UserOuterClass.PasswordLoginRequest,
      user.UserOuterClass.Info> getPasswordLoginMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PasswordLogin",
      requestType = user.UserOuterClass.PasswordLoginRequest.class,
      responseType = user.UserOuterClass.Info.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<user.UserOuterClass.PasswordLoginRequest,
      user.UserOuterClass.Info> getPasswordLoginMethod() {
    io.grpc.MethodDescriptor<user.UserOuterClass.PasswordLoginRequest, user.UserOuterClass.Info> getPasswordLoginMethod;
    if ((getPasswordLoginMethod = UserServiceGrpc.getPasswordLoginMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getPasswordLoginMethod = UserServiceGrpc.getPasswordLoginMethod) == null) {
          UserServiceGrpc.getPasswordLoginMethod = getPasswordLoginMethod =
              io.grpc.MethodDescriptor.<user.UserOuterClass.PasswordLoginRequest, user.UserOuterClass.Info>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PasswordLogin"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  user.UserOuterClass.PasswordLoginRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  user.UserOuterClass.Info.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("PasswordLogin"))
              .build();
        }
      }
    }
    return getPasswordLoginMethod;
  }

  private static volatile io.grpc.MethodDescriptor<user.UserOuterClass.OidcCallbackRequest,
      user.UserOuterClass.Info> getOidcCallbackMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OidcCallback",
      requestType = user.UserOuterClass.OidcCallbackRequest.class,
      responseType = user.UserOuterClass.Info.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<user.UserOuterClass.OidcCallbackRequest,
      user.UserOuterClass.Info> getOidcCallbackMethod() {
    io.grpc.MethodDescriptor<user.UserOuterClass.OidcCallbackRequest, user.UserOuterClass.Info> getOidcCallbackMethod;
    if ((getOidcCallbackMethod = UserServiceGrpc.getOidcCallbackMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getOidcCallbackMethod = UserServiceGrpc.getOidcCallbackMethod) == null) {
          UserServiceGrpc.getOidcCallbackMethod = getOidcCallbackMethod =
              io.grpc.MethodDescriptor.<user.UserOuterClass.OidcCallbackRequest, user.UserOuterClass.Info>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OidcCallback"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  user.UserOuterClass.OidcCallbackRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  user.UserOuterClass.Info.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("OidcCallback"))
              .build();
        }
      }
    }
    return getOidcCallbackMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      user.UserOuterClass.Info> getUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UserInfo",
      requestType = com.google.protobuf.Empty.class,
      responseType = user.UserOuterClass.Info.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      user.UserOuterClass.Info> getUserInfoMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, user.UserOuterClass.Info> getUserInfoMethod;
    if ((getUserInfoMethod = UserServiceGrpc.getUserInfoMethod) == null) {
      synchronized (UserServiceGrpc.class) {
        if ((getUserInfoMethod = UserServiceGrpc.getUserInfoMethod) == null) {
          UserServiceGrpc.getUserInfoMethod = getUserInfoMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, user.UserOuterClass.Info>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  user.UserOuterClass.Info.getDefaultInstance()))
              .setSchemaDescriptor(new UserServiceMethodDescriptorSupplier("UserInfo"))
              .build();
        }
      }
    }
    return getUserInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UserServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceStub>() {
        @java.lang.Override
        public UserServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceStub(channel, callOptions);
        }
      };
    return UserServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UserServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceBlockingStub>() {
        @java.lang.Override
        public UserServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceBlockingStub(channel, callOptions);
        }
      };
    return UserServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UserServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserServiceFutureStub>() {
        @java.lang.Override
        public UserServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserServiceFutureStub(channel, callOptions);
        }
      };
    return UserServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class UserServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 账号密码登录接口
     * </pre>
     */
    public void passwordLogin(user.UserOuterClass.PasswordLoginRequest request,
        io.grpc.stub.StreamObserver<user.UserOuterClass.Info> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPasswordLoginMethod(), responseObserver);
    }

    /**
     * <pre>
     *oidc回调接口
     * </pre>
     */
    public void oidcCallback(user.UserOuterClass.OidcCallbackRequest request,
        io.grpc.stub.StreamObserver<user.UserOuterClass.Info> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOidcCallbackMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取当前登录用户详情
     * </pre>
     */
    public void userInfo(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<user.UserOuterClass.Info> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUserInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPasswordLoginMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                user.UserOuterClass.PasswordLoginRequest,
                user.UserOuterClass.Info>(
                  this, METHODID_PASSWORD_LOGIN)))
          .addMethod(
            getOidcCallbackMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                user.UserOuterClass.OidcCallbackRequest,
                user.UserOuterClass.Info>(
                  this, METHODID_OIDC_CALLBACK)))
          .addMethod(
            getUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                user.UserOuterClass.Info>(
                  this, METHODID_USER_INFO)))
          .build();
    }
  }

  /**
   */
  public static final class UserServiceStub extends io.grpc.stub.AbstractAsyncStub<UserServiceStub> {
    private UserServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 账号密码登录接口
     * </pre>
     */
    public void passwordLogin(user.UserOuterClass.PasswordLoginRequest request,
        io.grpc.stub.StreamObserver<user.UserOuterClass.Info> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPasswordLoginMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *oidc回调接口
     * </pre>
     */
    public void oidcCallback(user.UserOuterClass.OidcCallbackRequest request,
        io.grpc.stub.StreamObserver<user.UserOuterClass.Info> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOidcCallbackMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取当前登录用户详情
     * </pre>
     */
    public void userInfo(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<user.UserOuterClass.Info> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUserInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class UserServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<UserServiceBlockingStub> {
    private UserServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 账号密码登录接口
     * </pre>
     */
    public user.UserOuterClass.Info passwordLogin(user.UserOuterClass.PasswordLoginRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPasswordLoginMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *oidc回调接口
     * </pre>
     */
    public user.UserOuterClass.Info oidcCallback(user.UserOuterClass.OidcCallbackRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOidcCallbackMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取当前登录用户详情
     * </pre>
     */
    public user.UserOuterClass.Info userInfo(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUserInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class UserServiceFutureStub extends io.grpc.stub.AbstractFutureStub<UserServiceFutureStub> {
    private UserServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 账号密码登录接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<user.UserOuterClass.Info> passwordLogin(
        user.UserOuterClass.PasswordLoginRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPasswordLoginMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *oidc回调接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<user.UserOuterClass.Info> oidcCallback(
        user.UserOuterClass.OidcCallbackRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOidcCallbackMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取当前登录用户详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<user.UserOuterClass.Info> userInfo(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUserInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PASSWORD_LOGIN = 0;
  private static final int METHODID_OIDC_CALLBACK = 1;
  private static final int METHODID_USER_INFO = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final UserServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(UserServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PASSWORD_LOGIN:
          serviceImpl.passwordLogin((user.UserOuterClass.PasswordLoginRequest) request,
              (io.grpc.stub.StreamObserver<user.UserOuterClass.Info>) responseObserver);
          break;
        case METHODID_OIDC_CALLBACK:
          serviceImpl.oidcCallback((user.UserOuterClass.OidcCallbackRequest) request,
              (io.grpc.stub.StreamObserver<user.UserOuterClass.Info>) responseObserver);
          break;
        case METHODID_USER_INFO:
          serviceImpl.userInfo((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<user.UserOuterClass.Info>) responseObserver);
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

  private static abstract class UserServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UserServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return user.UserOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UserService");
    }
  }

  private static final class UserServiceFileDescriptorSupplier
      extends UserServiceBaseDescriptorSupplier {
    UserServiceFileDescriptorSupplier() {}
  }

  private static final class UserServiceMethodDescriptorSupplier
      extends UserServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    UserServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (UserServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UserServiceFileDescriptorSupplier())
              .addMethod(getPasswordLoginMethod())
              .addMethod(getOidcCallbackMethod())
              .addMethod(getUserInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
