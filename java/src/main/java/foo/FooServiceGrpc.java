package foo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: example/foo/foo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FooServiceGrpc {

  private FooServiceGrpc() {}

  public static final String SERVICE_NAME = "foo.FooService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<foo.FooOuterClass.GetFooRequest,
      foo.FooOuterClass.Foo> getGetFooMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFoo",
      requestType = foo.FooOuterClass.GetFooRequest.class,
      responseType = foo.FooOuterClass.Foo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<foo.FooOuterClass.GetFooRequest,
      foo.FooOuterClass.Foo> getGetFooMethod() {
    io.grpc.MethodDescriptor<foo.FooOuterClass.GetFooRequest, foo.FooOuterClass.Foo> getGetFooMethod;
    if ((getGetFooMethod = FooServiceGrpc.getGetFooMethod) == null) {
      synchronized (FooServiceGrpc.class) {
        if ((getGetFooMethod = FooServiceGrpc.getGetFooMethod) == null) {
          FooServiceGrpc.getGetFooMethod = getGetFooMethod =
              io.grpc.MethodDescriptor.<foo.FooOuterClass.GetFooRequest, foo.FooOuterClass.Foo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFoo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.GetFooRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.Foo.getDefaultInstance()))
              .setSchemaDescriptor(new FooServiceMethodDescriptorSupplier("GetFoo"))
              .build();
        }
      }
    }
    return getGetFooMethod;
  }

  private static volatile io.grpc.MethodDescriptor<foo.FooOuterClass.Foo,
      com.google.protobuf.Empty> getSetFooMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetFoo",
      requestType = foo.FooOuterClass.Foo.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<foo.FooOuterClass.Foo,
      com.google.protobuf.Empty> getSetFooMethod() {
    io.grpc.MethodDescriptor<foo.FooOuterClass.Foo, com.google.protobuf.Empty> getSetFooMethod;
    if ((getSetFooMethod = FooServiceGrpc.getSetFooMethod) == null) {
      synchronized (FooServiceGrpc.class) {
        if ((getSetFooMethod = FooServiceGrpc.getSetFooMethod) == null) {
          FooServiceGrpc.getSetFooMethod = getSetFooMethod =
              io.grpc.MethodDescriptor.<foo.FooOuterClass.Foo, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetFoo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.Foo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new FooServiceMethodDescriptorSupplier("SetFoo"))
              .build();
        }
      }
    }
    return getSetFooMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      foo.FooOuterClass.FooList> getGetFooListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFooList",
      requestType = com.google.protobuf.Empty.class,
      responseType = foo.FooOuterClass.FooList.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      foo.FooOuterClass.FooList> getGetFooListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, foo.FooOuterClass.FooList> getGetFooListMethod;
    if ((getGetFooListMethod = FooServiceGrpc.getGetFooListMethod) == null) {
      synchronized (FooServiceGrpc.class) {
        if ((getGetFooListMethod = FooServiceGrpc.getGetFooListMethod) == null) {
          FooServiceGrpc.getGetFooListMethod = getGetFooListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, foo.FooOuterClass.FooList>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFooList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.FooList.getDefaultInstance()))
              .setSchemaDescriptor(new FooServiceMethodDescriptorSupplier("GetFooList"))
              .build();
        }
      }
    }
    return getGetFooListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      foo.FooOuterClass.Foo> getFooStreamServerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FooStreamServer",
      requestType = com.google.protobuf.Empty.class,
      responseType = foo.FooOuterClass.Foo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      foo.FooOuterClass.Foo> getFooStreamServerMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, foo.FooOuterClass.Foo> getFooStreamServerMethod;
    if ((getFooStreamServerMethod = FooServiceGrpc.getFooStreamServerMethod) == null) {
      synchronized (FooServiceGrpc.class) {
        if ((getFooStreamServerMethod = FooServiceGrpc.getFooStreamServerMethod) == null) {
          FooServiceGrpc.getFooStreamServerMethod = getFooStreamServerMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, foo.FooOuterClass.Foo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FooStreamServer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.Foo.getDefaultInstance()))
              .setSchemaDescriptor(new FooServiceMethodDescriptorSupplier("FooStreamServer"))
              .build();
        }
      }
    }
    return getFooStreamServerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<foo.FooOuterClass.Foo,
      com.google.protobuf.Empty> getFooStreamClientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FooStreamClient",
      requestType = foo.FooOuterClass.Foo.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<foo.FooOuterClass.Foo,
      com.google.protobuf.Empty> getFooStreamClientMethod() {
    io.grpc.MethodDescriptor<foo.FooOuterClass.Foo, com.google.protobuf.Empty> getFooStreamClientMethod;
    if ((getFooStreamClientMethod = FooServiceGrpc.getFooStreamClientMethod) == null) {
      synchronized (FooServiceGrpc.class) {
        if ((getFooStreamClientMethod = FooServiceGrpc.getFooStreamClientMethod) == null) {
          FooServiceGrpc.getFooStreamClientMethod = getFooStreamClientMethod =
              io.grpc.MethodDescriptor.<foo.FooOuterClass.Foo, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FooStreamClient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.Foo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new FooServiceMethodDescriptorSupplier("FooStreamClient"))
              .build();
        }
      }
    }
    return getFooStreamClientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<foo.FooOuterClass.Foo,
      foo.FooOuterClass.Foo> getFooStreamServerAndClientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FooStreamServerAndClient",
      requestType = foo.FooOuterClass.Foo.class,
      responseType = foo.FooOuterClass.Foo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<foo.FooOuterClass.Foo,
      foo.FooOuterClass.Foo> getFooStreamServerAndClientMethod() {
    io.grpc.MethodDescriptor<foo.FooOuterClass.Foo, foo.FooOuterClass.Foo> getFooStreamServerAndClientMethod;
    if ((getFooStreamServerAndClientMethod = FooServiceGrpc.getFooStreamServerAndClientMethod) == null) {
      synchronized (FooServiceGrpc.class) {
        if ((getFooStreamServerAndClientMethod = FooServiceGrpc.getFooStreamServerAndClientMethod) == null) {
          FooServiceGrpc.getFooStreamServerAndClientMethod = getFooStreamServerAndClientMethod =
              io.grpc.MethodDescriptor.<foo.FooOuterClass.Foo, foo.FooOuterClass.Foo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FooStreamServerAndClient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.Foo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  foo.FooOuterClass.Foo.getDefaultInstance()))
              .setSchemaDescriptor(new FooServiceMethodDescriptorSupplier("FooStreamServerAndClient"))
              .build();
        }
      }
    }
    return getFooStreamServerAndClientMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FooServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FooServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FooServiceStub>() {
        @java.lang.Override
        public FooServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FooServiceStub(channel, callOptions);
        }
      };
    return FooServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FooServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FooServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FooServiceBlockingStub>() {
        @java.lang.Override
        public FooServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FooServiceBlockingStub(channel, callOptions);
        }
      };
    return FooServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FooServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FooServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FooServiceFutureStub>() {
        @java.lang.Override
        public FooServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FooServiceFutureStub(channel, callOptions);
        }
      };
    return FooServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class FooServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *GetFoo
     * </pre>
     */
    public void getFoo(foo.FooOuterClass.GetFooRequest request,
        io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFooMethod(), responseObserver);
    }

    /**
     * <pre>
     *设置 Foo
     * </pre>
     */
    public void setFoo(foo.FooOuterClass.Foo request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetFooMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取 Foo 列表
     * </pre>
     */
    public void getFooList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<foo.FooOuterClass.FooList> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFooListMethod(), responseObserver);
    }

    /**
     * <pre>
     *server Foo stream //单向stream 由server端控制发送
     * </pre>
     */
    public void fooStreamServer(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFooStreamServerMethod(), responseObserver);
    }

    /**
     * <pre>
     *client Foo stream //单向stream 由client端控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> fooStreamClient(
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getFooStreamClientMethod(), responseObserver);
    }

    /**
     * <pre>
     *client Foo stream //双向stream server和client端可以全双工控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> fooStreamServerAndClient(
        io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getFooStreamServerAndClientMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetFooMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                foo.FooOuterClass.GetFooRequest,
                foo.FooOuterClass.Foo>(
                  this, METHODID_GET_FOO)))
          .addMethod(
            getSetFooMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                foo.FooOuterClass.Foo,
                com.google.protobuf.Empty>(
                  this, METHODID_SET_FOO)))
          .addMethod(
            getGetFooListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                foo.FooOuterClass.FooList>(
                  this, METHODID_GET_FOO_LIST)))
          .addMethod(
            getFooStreamServerMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                foo.FooOuterClass.Foo>(
                  this, METHODID_FOO_STREAM_SERVER)))
          .addMethod(
            getFooStreamClientMethod(),
            io.grpc.stub.ServerCalls.asyncClientStreamingCall(
              new MethodHandlers<
                foo.FooOuterClass.Foo,
                com.google.protobuf.Empty>(
                  this, METHODID_FOO_STREAM_CLIENT)))
          .addMethod(
            getFooStreamServerAndClientMethod(),
            io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
              new MethodHandlers<
                foo.FooOuterClass.Foo,
                foo.FooOuterClass.Foo>(
                  this, METHODID_FOO_STREAM_SERVER_AND_CLIENT)))
          .build();
    }
  }

  /**
   */
  public static final class FooServiceStub extends io.grpc.stub.AbstractAsyncStub<FooServiceStub> {
    private FooServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FooServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FooServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *GetFoo
     * </pre>
     */
    public void getFoo(foo.FooOuterClass.GetFooRequest request,
        io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFooMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *设置 Foo
     * </pre>
     */
    public void setFoo(foo.FooOuterClass.Foo request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetFooMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取 Foo 列表
     * </pre>
     */
    public void getFooList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<foo.FooOuterClass.FooList> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFooListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *server Foo stream //单向stream 由server端控制发送
     * </pre>
     */
    public void fooStreamServer(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getFooStreamServerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *client Foo stream //单向stream 由client端控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> fooStreamClient(
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getFooStreamClientMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     *client Foo stream //双向stream server和client端可以全双工控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> fooStreamServerAndClient(
        io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getFooStreamServerAndClientMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   */
  public static final class FooServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<FooServiceBlockingStub> {
    private FooServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FooServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FooServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *GetFoo
     * </pre>
     */
    public foo.FooOuterClass.Foo getFoo(foo.FooOuterClass.GetFooRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFooMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *设置 Foo
     * </pre>
     */
    public com.google.protobuf.Empty setFoo(foo.FooOuterClass.Foo request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetFooMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取 Foo 列表
     * </pre>
     */
    public foo.FooOuterClass.FooList getFooList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFooListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *server Foo stream //单向stream 由server端控制发送
     * </pre>
     */
    public java.util.Iterator<foo.FooOuterClass.Foo> fooStreamServer(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getFooStreamServerMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class FooServiceFutureStub extends io.grpc.stub.AbstractFutureStub<FooServiceFutureStub> {
    private FooServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FooServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FooServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *GetFoo
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<foo.FooOuterClass.Foo> getFoo(
        foo.FooOuterClass.GetFooRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFooMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *设置 Foo
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> setFoo(
        foo.FooOuterClass.Foo request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetFooMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取 Foo 列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<foo.FooOuterClass.FooList> getFooList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFooListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_FOO = 0;
  private static final int METHODID_SET_FOO = 1;
  private static final int METHODID_GET_FOO_LIST = 2;
  private static final int METHODID_FOO_STREAM_SERVER = 3;
  private static final int METHODID_FOO_STREAM_CLIENT = 4;
  private static final int METHODID_FOO_STREAM_SERVER_AND_CLIENT = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final FooServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(FooServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_FOO:
          serviceImpl.getFoo((foo.FooOuterClass.GetFooRequest) request,
              (io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo>) responseObserver);
          break;
        case METHODID_SET_FOO:
          serviceImpl.setFoo((foo.FooOuterClass.Foo) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_FOO_LIST:
          serviceImpl.getFooList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<foo.FooOuterClass.FooList>) responseObserver);
          break;
        case METHODID_FOO_STREAM_SERVER:
          serviceImpl.fooStreamServer((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo>) responseObserver);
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
        case METHODID_FOO_STREAM_CLIENT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.fooStreamClient(
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
        case METHODID_FOO_STREAM_SERVER_AND_CLIENT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.fooStreamServerAndClient(
              (io.grpc.stub.StreamObserver<foo.FooOuterClass.Foo>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class FooServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FooServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return foo.FooOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FooService");
    }
  }

  private static final class FooServiceFileDescriptorSupplier
      extends FooServiceBaseDescriptorSupplier {
    FooServiceFileDescriptorSupplier() {}
  }

  private static final class FooServiceMethodDescriptorSupplier
      extends FooServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    FooServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (FooServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FooServiceFileDescriptorSupplier())
              .addMethod(getGetFooMethod())
              .addMethod(getSetFooMethod())
              .addMethod(getGetFooListMethod())
              .addMethod(getFooStreamServerMethod())
              .addMethod(getFooStreamClientMethod())
              .addMethod(getFooStreamServerAndClientMethod())
              .build();
        }
      }
    }
    return result;
  }
}
