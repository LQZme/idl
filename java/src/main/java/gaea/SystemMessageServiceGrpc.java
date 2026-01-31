package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/system_message.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SystemMessageServiceGrpc {

  private SystemMessageServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.SystemMessageService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.SystemMessage.SystemMessageRequest,
      com.google.protobuf.Empty> getMarkAsReadMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "markAsRead",
      requestType = gaea.SystemMessage.SystemMessageRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.SystemMessage.SystemMessageRequest,
      com.google.protobuf.Empty> getMarkAsReadMethod() {
    io.grpc.MethodDescriptor<gaea.SystemMessage.SystemMessageRequest, com.google.protobuf.Empty> getMarkAsReadMethod;
    if ((getMarkAsReadMethod = SystemMessageServiceGrpc.getMarkAsReadMethod) == null) {
      synchronized (SystemMessageServiceGrpc.class) {
        if ((getMarkAsReadMethod = SystemMessageServiceGrpc.getMarkAsReadMethod) == null) {
          SystemMessageServiceGrpc.getMarkAsReadMethod = getMarkAsReadMethod =
              io.grpc.MethodDescriptor.<gaea.SystemMessage.SystemMessageRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "markAsRead"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.SystemMessage.SystemMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemMessageServiceMethodDescriptorSupplier("markAsRead"))
              .build();
        }
      }
    }
    return getMarkAsReadMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.SystemMessage.SystemMessageListRequest,
      gaea.SystemMessage.SystemMessageResponse> getGetMessageListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getMessageList",
      requestType = gaea.SystemMessage.SystemMessageListRequest.class,
      responseType = gaea.SystemMessage.SystemMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.SystemMessage.SystemMessageListRequest,
      gaea.SystemMessage.SystemMessageResponse> getGetMessageListMethod() {
    io.grpc.MethodDescriptor<gaea.SystemMessage.SystemMessageListRequest, gaea.SystemMessage.SystemMessageResponse> getGetMessageListMethod;
    if ((getGetMessageListMethod = SystemMessageServiceGrpc.getGetMessageListMethod) == null) {
      synchronized (SystemMessageServiceGrpc.class) {
        if ((getGetMessageListMethod = SystemMessageServiceGrpc.getGetMessageListMethod) == null) {
          SystemMessageServiceGrpc.getGetMessageListMethod = getGetMessageListMethod =
              io.grpc.MethodDescriptor.<gaea.SystemMessage.SystemMessageListRequest, gaea.SystemMessage.SystemMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getMessageList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.SystemMessage.SystemMessageListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.SystemMessage.SystemMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SystemMessageServiceMethodDescriptorSupplier("getMessageList"))
              .build();
        }
      }
    }
    return getGetMessageListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SystemMessageServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemMessageServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemMessageServiceStub>() {
        @java.lang.Override
        public SystemMessageServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemMessageServiceStub(channel, callOptions);
        }
      };
    return SystemMessageServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SystemMessageServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemMessageServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemMessageServiceBlockingStub>() {
        @java.lang.Override
        public SystemMessageServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemMessageServiceBlockingStub(channel, callOptions);
        }
      };
    return SystemMessageServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SystemMessageServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemMessageServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemMessageServiceFutureStub>() {
        @java.lang.Override
        public SystemMessageServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemMessageServiceFutureStub(channel, callOptions);
        }
      };
    return SystemMessageServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SystemMessageServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *标记为已读
     * </pre>
     */
    public void markAsRead(gaea.SystemMessage.SystemMessageRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMarkAsReadMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取消息列表
     * </pre>
     */
    public void getMessageList(gaea.SystemMessage.SystemMessageListRequest request,
        io.grpc.stub.StreamObserver<gaea.SystemMessage.SystemMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMessageListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getMarkAsReadMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.SystemMessage.SystemMessageRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_MARK_AS_READ)))
          .addMethod(
            getGetMessageListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.SystemMessage.SystemMessageListRequest,
                gaea.SystemMessage.SystemMessageResponse>(
                  this, METHODID_GET_MESSAGE_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class SystemMessageServiceStub extends io.grpc.stub.AbstractAsyncStub<SystemMessageServiceStub> {
    private SystemMessageServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemMessageServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemMessageServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *标记为已读
     * </pre>
     */
    public void markAsRead(gaea.SystemMessage.SystemMessageRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMarkAsReadMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取消息列表
     * </pre>
     */
    public void getMessageList(gaea.SystemMessage.SystemMessageListRequest request,
        io.grpc.stub.StreamObserver<gaea.SystemMessage.SystemMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMessageListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SystemMessageServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SystemMessageServiceBlockingStub> {
    private SystemMessageServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemMessageServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemMessageServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *标记为已读
     * </pre>
     */
    public com.google.protobuf.Empty markAsRead(gaea.SystemMessage.SystemMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMarkAsReadMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取消息列表
     * </pre>
     */
    public gaea.SystemMessage.SystemMessageResponse getMessageList(gaea.SystemMessage.SystemMessageListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMessageListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SystemMessageServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SystemMessageServiceFutureStub> {
    private SystemMessageServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemMessageServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemMessageServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *标记为已读
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> markAsRead(
        gaea.SystemMessage.SystemMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMarkAsReadMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取消息列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.SystemMessage.SystemMessageResponse> getMessageList(
        gaea.SystemMessage.SystemMessageListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMessageListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MARK_AS_READ = 0;
  private static final int METHODID_GET_MESSAGE_LIST = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SystemMessageServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SystemMessageServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_MARK_AS_READ:
          serviceImpl.markAsRead((gaea.SystemMessage.SystemMessageRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_MESSAGE_LIST:
          serviceImpl.getMessageList((gaea.SystemMessage.SystemMessageListRequest) request,
              (io.grpc.stub.StreamObserver<gaea.SystemMessage.SystemMessageResponse>) responseObserver);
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

  private static abstract class SystemMessageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SystemMessageServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.SystemMessage.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SystemMessageService");
    }
  }

  private static final class SystemMessageServiceFileDescriptorSupplier
      extends SystemMessageServiceBaseDescriptorSupplier {
    SystemMessageServiceFileDescriptorSupplier() {}
  }

  private static final class SystemMessageServiceMethodDescriptorSupplier
      extends SystemMessageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SystemMessageServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SystemMessageServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SystemMessageServiceFileDescriptorSupplier())
              .addMethod(getMarkAsReadMethod())
              .addMethod(getGetMessageListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
