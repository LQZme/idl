package gaia;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaia/user_sig.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserSigServiceGrpc {

  private UserSigServiceGrpc() {}

  public static final String SERVICE_NAME = "gaia.UserSigService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaia.UserSig.GenerateUserSigRequest,
      gaia.UserSig.UserSigResDTO> getGenerateUserSigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GenerateUserSig",
      requestType = gaia.UserSig.GenerateUserSigRequest.class,
      responseType = gaia.UserSig.UserSigResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserSig.GenerateUserSigRequest,
      gaia.UserSig.UserSigResDTO> getGenerateUserSigMethod() {
    io.grpc.MethodDescriptor<gaia.UserSig.GenerateUserSigRequest, gaia.UserSig.UserSigResDTO> getGenerateUserSigMethod;
    if ((getGenerateUserSigMethod = UserSigServiceGrpc.getGenerateUserSigMethod) == null) {
      synchronized (UserSigServiceGrpc.class) {
        if ((getGenerateUserSigMethod = UserSigServiceGrpc.getGenerateUserSigMethod) == null) {
          UserSigServiceGrpc.getGenerateUserSigMethod = getGenerateUserSigMethod =
              io.grpc.MethodDescriptor.<gaia.UserSig.GenerateUserSigRequest, gaia.UserSig.UserSigResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateUserSig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserSig.GenerateUserSigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserSig.UserSigResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new UserSigServiceMethodDescriptorSupplier("GenerateUserSig"))
              .build();
        }
      }
    }
    return getGenerateUserSigMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UserSigServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserSigServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserSigServiceStub>() {
        @java.lang.Override
        public UserSigServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserSigServiceStub(channel, callOptions);
        }
      };
    return UserSigServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UserSigServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserSigServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserSigServiceBlockingStub>() {
        @java.lang.Override
        public UserSigServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserSigServiceBlockingStub(channel, callOptions);
        }
      };
    return UserSigServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UserSigServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserSigServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserSigServiceFutureStub>() {
        @java.lang.Override
        public UserSigServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserSigServiceFutureStub(channel, callOptions);
        }
      };
    return UserSigServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class UserSigServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 生成秘钥
     * </pre>
     */
    public void generateUserSig(gaia.UserSig.GenerateUserSigRequest request,
        io.grpc.stub.StreamObserver<gaia.UserSig.UserSigResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateUserSigMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGenerateUserSigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserSig.GenerateUserSigRequest,
                gaia.UserSig.UserSigResDTO>(
                  this, METHODID_GENERATE_USER_SIG)))
          .build();
    }
  }

  /**
   */
  public static final class UserSigServiceStub extends io.grpc.stub.AbstractAsyncStub<UserSigServiceStub> {
    private UserSigServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserSigServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserSigServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 生成秘钥
     * </pre>
     */
    public void generateUserSig(gaia.UserSig.GenerateUserSigRequest request,
        io.grpc.stub.StreamObserver<gaia.UserSig.UserSigResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGenerateUserSigMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class UserSigServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<UserSigServiceBlockingStub> {
    private UserSigServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserSigServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserSigServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 生成秘钥
     * </pre>
     */
    public gaia.UserSig.UserSigResDTO generateUserSig(gaia.UserSig.GenerateUserSigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGenerateUserSigMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class UserSigServiceFutureStub extends io.grpc.stub.AbstractFutureStub<UserSigServiceFutureStub> {
    private UserSigServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserSigServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserSigServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 生成秘钥
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.UserSig.UserSigResDTO> generateUserSig(
        gaia.UserSig.GenerateUserSigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGenerateUserSigMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GENERATE_USER_SIG = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final UserSigServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(UserSigServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GENERATE_USER_SIG:
          serviceImpl.generateUserSig((gaia.UserSig.GenerateUserSigRequest) request,
              (io.grpc.stub.StreamObserver<gaia.UserSig.UserSigResDTO>) responseObserver);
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

  private static abstract class UserSigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UserSigServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaia.UserSig.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UserSigService");
    }
  }

  private static final class UserSigServiceFileDescriptorSupplier
      extends UserSigServiceBaseDescriptorSupplier {
    UserSigServiceFileDescriptorSupplier() {}
  }

  private static final class UserSigServiceMethodDescriptorSupplier
      extends UserSigServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    UserSigServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (UserSigServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UserSigServiceFileDescriptorSupplier())
              .addMethod(getGenerateUserSigMethod())
              .build();
        }
      }
    }
    return result;
  }
}
