package apollo.tongueAiDict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/tongue_ai_dict/tongue_ai_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TongueAiDictServiceGrpc {

  private TongueAiDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.tongue_ai_dict.TongueAiDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest,
      apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest.class,
      responseType = apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest,
      apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest, apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict> getGetMethod;
    if ((getGetMethod = TongueAiDictServiceGrpc.getGetMethod) == null) {
      synchronized (TongueAiDictServiceGrpc.class) {
        if ((getGetMethod = TongueAiDictServiceGrpc.getGetMethod) == null) {
          TongueAiDictServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest, apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict.getDefaultInstance()))
              .setSchemaDescriptor(new TongueAiDictServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse> getListMethod;
    if ((getListMethod = TongueAiDictServiceGrpc.getListMethod) == null) {
      synchronized (TongueAiDictServiceGrpc.class) {
        if ((getListMethod = TongueAiDictServiceGrpc.getListMethod) == null) {
          TongueAiDictServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TongueAiDictServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TongueAiDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TongueAiDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TongueAiDictServiceStub>() {
        @java.lang.Override
        public TongueAiDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TongueAiDictServiceStub(channel, callOptions);
        }
      };
    return TongueAiDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TongueAiDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TongueAiDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TongueAiDictServiceBlockingStub>() {
        @java.lang.Override
        public TongueAiDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TongueAiDictServiceBlockingStub(channel, callOptions);
        }
      };
    return TongueAiDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TongueAiDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TongueAiDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TongueAiDictServiceFutureStub>() {
        @java.lang.Override
        public TongueAiDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TongueAiDictServiceFutureStub(channel, callOptions);
        }
      };
    return TongueAiDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TongueAiDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public void get(apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest,
                apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict>(
                  this, METHODID_GET)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class TongueAiDictServiceStub extends io.grpc.stub.AbstractAsyncStub<TongueAiDictServiceStub> {
    private TongueAiDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TongueAiDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TongueAiDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public void get(apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TongueAiDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TongueAiDictServiceBlockingStub> {
    private TongueAiDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TongueAiDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TongueAiDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict get(apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 列表
     * </pre>
     */
    public apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TongueAiDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TongueAiDictServiceFutureStub> {
    private TongueAiDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TongueAiDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TongueAiDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict> get(
        apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET = 0;
  private static final int METHODID_LIST = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TongueAiDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TongueAiDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET:
          serviceImpl.get((apollo.tongueAiDict.TongueAiDictOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.tongueAiDict.TongueAiDictOuterClass.TongueAiDict>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.tongueAiDict.TongueAiDictOuterClass.ListResponse>) responseObserver);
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

  private static abstract class TongueAiDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TongueAiDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.tongueAiDict.TongueAiDictOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TongueAiDictService");
    }
  }

  private static final class TongueAiDictServiceFileDescriptorSupplier
      extends TongueAiDictServiceBaseDescriptorSupplier {
    TongueAiDictServiceFileDescriptorSupplier() {}
  }

  private static final class TongueAiDictServiceMethodDescriptorSupplier
      extends TongueAiDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TongueAiDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TongueAiDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TongueAiDictServiceFileDescriptorSupplier())
              .addMethod(getGetMethod())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
