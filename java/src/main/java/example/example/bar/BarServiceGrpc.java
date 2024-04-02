package example.bar;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: example/bar/bar.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BarServiceGrpc {

  private BarServiceGrpc() {}

  public static final String SERVICE_NAME = "bar.BarService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<example.bar.BarOuterClass.GetBarRequest,
      example.bar.BarOuterClass.Bar> getGetBarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBar",
      requestType = example.bar.BarOuterClass.GetBarRequest.class,
      responseType = example.bar.BarOuterClass.Bar.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<example.bar.BarOuterClass.GetBarRequest,
      example.bar.BarOuterClass.Bar> getGetBarMethod() {
    io.grpc.MethodDescriptor<example.bar.BarOuterClass.GetBarRequest, example.bar.BarOuterClass.Bar> getGetBarMethod;
    if ((getGetBarMethod = BarServiceGrpc.getGetBarMethod) == null) {
      synchronized (BarServiceGrpc.class) {
        if ((getGetBarMethod = BarServiceGrpc.getGetBarMethod) == null) {
          BarServiceGrpc.getGetBarMethod = getGetBarMethod =
              io.grpc.MethodDescriptor.<example.bar.BarOuterClass.GetBarRequest, example.bar.BarOuterClass.Bar>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.GetBarRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.Bar.getDefaultInstance()))
              .setSchemaDescriptor(new BarServiceMethodDescriptorSupplier("GetBar"))
              .build();
        }
      }
    }
    return getGetBarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar,
      com.google.protobuf.Empty> getSetBarMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetBar",
      requestType = example.bar.BarOuterClass.Bar.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar,
      com.google.protobuf.Empty> getSetBarMethod() {
    io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar, com.google.protobuf.Empty> getSetBarMethod;
    if ((getSetBarMethod = BarServiceGrpc.getSetBarMethod) == null) {
      synchronized (BarServiceGrpc.class) {
        if ((getSetBarMethod = BarServiceGrpc.getSetBarMethod) == null) {
          BarServiceGrpc.getSetBarMethod = getSetBarMethod =
              io.grpc.MethodDescriptor.<example.bar.BarOuterClass.Bar, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetBar"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.Bar.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new BarServiceMethodDescriptorSupplier("SetBar"))
              .build();
        }
      }
    }
    return getSetBarMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      example.bar.BarOuterClass.BarList> getGetBarListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBarList",
      requestType = com.google.protobuf.Empty.class,
      responseType = example.bar.BarOuterClass.BarList.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      example.bar.BarOuterClass.BarList> getGetBarListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, example.bar.BarOuterClass.BarList> getGetBarListMethod;
    if ((getGetBarListMethod = BarServiceGrpc.getGetBarListMethod) == null) {
      synchronized (BarServiceGrpc.class) {
        if ((getGetBarListMethod = BarServiceGrpc.getGetBarListMethod) == null) {
          BarServiceGrpc.getGetBarListMethod = getGetBarListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, example.bar.BarOuterClass.BarList>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBarList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.BarList.getDefaultInstance()))
              .setSchemaDescriptor(new BarServiceMethodDescriptorSupplier("GetBarList"))
              .build();
        }
      }
    }
    return getGetBarListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      example.bar.BarOuterClass.Bar> getBarStreamServerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BarStreamServer",
      requestType = com.google.protobuf.Empty.class,
      responseType = example.bar.BarOuterClass.Bar.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      example.bar.BarOuterClass.Bar> getBarStreamServerMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, example.bar.BarOuterClass.Bar> getBarStreamServerMethod;
    if ((getBarStreamServerMethod = BarServiceGrpc.getBarStreamServerMethod) == null) {
      synchronized (BarServiceGrpc.class) {
        if ((getBarStreamServerMethod = BarServiceGrpc.getBarStreamServerMethod) == null) {
          BarServiceGrpc.getBarStreamServerMethod = getBarStreamServerMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, example.bar.BarOuterClass.Bar>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BarStreamServer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.Bar.getDefaultInstance()))
              .setSchemaDescriptor(new BarServiceMethodDescriptorSupplier("BarStreamServer"))
              .build();
        }
      }
    }
    return getBarStreamServerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar,
      com.google.protobuf.Empty> getBarStreamClientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BarStreamClient",
      requestType = example.bar.BarOuterClass.Bar.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar,
      com.google.protobuf.Empty> getBarStreamClientMethod() {
    io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar, com.google.protobuf.Empty> getBarStreamClientMethod;
    if ((getBarStreamClientMethod = BarServiceGrpc.getBarStreamClientMethod) == null) {
      synchronized (BarServiceGrpc.class) {
        if ((getBarStreamClientMethod = BarServiceGrpc.getBarStreamClientMethod) == null) {
          BarServiceGrpc.getBarStreamClientMethod = getBarStreamClientMethod =
              io.grpc.MethodDescriptor.<example.bar.BarOuterClass.Bar, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BarStreamClient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.Bar.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new BarServiceMethodDescriptorSupplier("BarStreamClient"))
              .build();
        }
      }
    }
    return getBarStreamClientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar,
      example.bar.BarOuterClass.Bar> getBarStreamServerAndClientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BarStreamServerAndClient",
      requestType = example.bar.BarOuterClass.Bar.class,
      responseType = example.bar.BarOuterClass.Bar.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar,
      example.bar.BarOuterClass.Bar> getBarStreamServerAndClientMethod() {
    io.grpc.MethodDescriptor<example.bar.BarOuterClass.Bar, example.bar.BarOuterClass.Bar> getBarStreamServerAndClientMethod;
    if ((getBarStreamServerAndClientMethod = BarServiceGrpc.getBarStreamServerAndClientMethod) == null) {
      synchronized (BarServiceGrpc.class) {
        if ((getBarStreamServerAndClientMethod = BarServiceGrpc.getBarStreamServerAndClientMethod) == null) {
          BarServiceGrpc.getBarStreamServerAndClientMethod = getBarStreamServerAndClientMethod =
              io.grpc.MethodDescriptor.<example.bar.BarOuterClass.Bar, example.bar.BarOuterClass.Bar>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BarStreamServerAndClient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.Bar.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  example.bar.BarOuterClass.Bar.getDefaultInstance()))
              .setSchemaDescriptor(new BarServiceMethodDescriptorSupplier("BarStreamServerAndClient"))
              .build();
        }
      }
    }
    return getBarStreamServerAndClientMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BarServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BarServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BarServiceStub>() {
        @java.lang.Override
        public BarServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BarServiceStub(channel, callOptions);
        }
      };
    return BarServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BarServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BarServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BarServiceBlockingStub>() {
        @java.lang.Override
        public BarServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BarServiceBlockingStub(channel, callOptions);
        }
      };
    return BarServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BarServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BarServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BarServiceFutureStub>() {
        @java.lang.Override
        public BarServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BarServiceFutureStub(channel, callOptions);
        }
      };
    return BarServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class BarServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *获取 bar
     * </pre>
     */
    public void getBar(example.bar.BarOuterClass.GetBarRequest request,
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBarMethod(), responseObserver);
    }

    /**
     * <pre>
     *设置 bar
     * </pre>
     */
    public void setBar(example.bar.BarOuterClass.Bar request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetBarMethod(), responseObserver);
    }

    /**
     * <pre>
     *可以在方法上边编写注释，会生成进文档
     * </pre>
     */
    public void getBarList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.BarList> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBarListMethod(), responseObserver);
    }

    /**
     * <pre>
     *server bar stream //单向stream 由server端控制发送
     * </pre>
     */
    public void barStreamServer(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBarStreamServerMethod(), responseObserver);
    }

    /**
     * <pre>
     *client bar stream //单向stream 由client端控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> barStreamClient(
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getBarStreamClientMethod(), responseObserver);
    }

    /**
     * <pre>
     *client bar stream //双向stream server和client端可以全双工控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> barStreamServerAndClient(
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getBarStreamServerAndClientMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetBarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                example.bar.BarOuterClass.GetBarRequest,
                example.bar.BarOuterClass.Bar>(
                  this, METHODID_GET_BAR)))
          .addMethod(
            getSetBarMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                example.bar.BarOuterClass.Bar,
                com.google.protobuf.Empty>(
                  this, METHODID_SET_BAR)))
          .addMethod(
            getGetBarListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                example.bar.BarOuterClass.BarList>(
                  this, METHODID_GET_BAR_LIST)))
          .addMethod(
            getBarStreamServerMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                example.bar.BarOuterClass.Bar>(
                  this, METHODID_BAR_STREAM_SERVER)))
          .addMethod(
            getBarStreamClientMethod(),
            io.grpc.stub.ServerCalls.asyncClientStreamingCall(
              new MethodHandlers<
                example.bar.BarOuterClass.Bar,
                com.google.protobuf.Empty>(
                  this, METHODID_BAR_STREAM_CLIENT)))
          .addMethod(
            getBarStreamServerAndClientMethod(),
            io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
              new MethodHandlers<
                example.bar.BarOuterClass.Bar,
                example.bar.BarOuterClass.Bar>(
                  this, METHODID_BAR_STREAM_SERVER_AND_CLIENT)))
          .build();
    }
  }

  /**
   */
  public static final class BarServiceStub extends io.grpc.stub.AbstractAsyncStub<BarServiceStub> {
    private BarServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BarServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BarServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取 bar
     * </pre>
     */
    public void getBar(example.bar.BarOuterClass.GetBarRequest request,
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *设置 bar
     * </pre>
     */
    public void setBar(example.bar.BarOuterClass.Bar request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetBarMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *可以在方法上边编写注释，会生成进文档
     * </pre>
     */
    public void getBarList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.BarList> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBarListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *server bar stream //单向stream 由server端控制发送
     * </pre>
     */
    public void barStreamServer(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getBarStreamServerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *client bar stream //单向stream 由client端控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> barStreamClient(
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getBarStreamClientMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     *client bar stream //双向stream server和client端可以全双工控制发送
     * </pre>
     */
    public io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> barStreamServerAndClient(
        io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getBarStreamServerAndClientMethod(), getCallOptions()), responseObserver);
    }
  }

  /**
   */
  public static final class BarServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<BarServiceBlockingStub> {
    private BarServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BarServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BarServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取 bar
     * </pre>
     */
    public example.bar.BarOuterClass.Bar getBar(example.bar.BarOuterClass.GetBarRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *设置 bar
     * </pre>
     */
    public com.google.protobuf.Empty setBar(example.bar.BarOuterClass.Bar request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetBarMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *可以在方法上边编写注释，会生成进文档
     * </pre>
     */
    public example.bar.BarOuterClass.BarList getBarList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBarListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *server bar stream //单向stream 由server端控制发送
     * </pre>
     */
    public java.util.Iterator<example.bar.BarOuterClass.Bar> barStreamServer(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getBarStreamServerMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BarServiceFutureStub extends io.grpc.stub.AbstractFutureStub<BarServiceFutureStub> {
    private BarServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BarServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BarServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取 bar
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<example.bar.BarOuterClass.Bar> getBar(
        example.bar.BarOuterClass.GetBarRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *设置 bar
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> setBar(
        example.bar.BarOuterClass.Bar request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetBarMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *可以在方法上边编写注释，会生成进文档
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<example.bar.BarOuterClass.BarList> getBarList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBarListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_BAR = 0;
  private static final int METHODID_SET_BAR = 1;
  private static final int METHODID_GET_BAR_LIST = 2;
  private static final int METHODID_BAR_STREAM_SERVER = 3;
  private static final int METHODID_BAR_STREAM_CLIENT = 4;
  private static final int METHODID_BAR_STREAM_SERVER_AND_CLIENT = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BarServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BarServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_BAR:
          serviceImpl.getBar((example.bar.BarOuterClass.GetBarRequest) request,
              (io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar>) responseObserver);
          break;
        case METHODID_SET_BAR:
          serviceImpl.setBar((example.bar.BarOuterClass.Bar) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_BAR_LIST:
          serviceImpl.getBarList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<example.bar.BarOuterClass.BarList>) responseObserver);
          break;
        case METHODID_BAR_STREAM_SERVER:
          serviceImpl.barStreamServer((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar>) responseObserver);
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
        case METHODID_BAR_STREAM_CLIENT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.barStreamClient(
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
        case METHODID_BAR_STREAM_SERVER_AND_CLIENT:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.barStreamServerAndClient(
              (io.grpc.stub.StreamObserver<example.bar.BarOuterClass.Bar>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class BarServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BarServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return example.bar.BarOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BarService");
    }
  }

  private static final class BarServiceFileDescriptorSupplier
      extends BarServiceBaseDescriptorSupplier {
    BarServiceFileDescriptorSupplier() {}
  }

  private static final class BarServiceMethodDescriptorSupplier
      extends BarServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BarServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (BarServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BarServiceFileDescriptorSupplier())
              .addMethod(getGetBarMethod())
              .addMethod(getSetBarMethod())
              .addMethod(getGetBarListMethod())
              .addMethod(getBarStreamServerMethod())
              .addMethod(getBarStreamClientMethod())
              .addMethod(getBarStreamServerAndClientMethod())
              .build();
        }
      }
    }
    return result;
  }
}
