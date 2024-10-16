package apollo.mammary_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/mammary_dict/mammary_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MammaryDictServiceGrpc {

  private MammaryDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.mammary_dict.MammaryDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse> getMammaryRiskMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MammaryRisk",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse> getMammaryRiskMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse> getMammaryRiskMethod;
    if ((getMammaryRiskMethod = MammaryDictServiceGrpc.getMammaryRiskMethod) == null) {
      synchronized (MammaryDictServiceGrpc.class) {
        if ((getMammaryRiskMethod = MammaryDictServiceGrpc.getMammaryRiskMethod) == null) {
          MammaryDictServiceGrpc.getMammaryRiskMethod = getMammaryRiskMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MammaryRisk"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MammaryDictServiceMethodDescriptorSupplier("MammaryRisk"))
              .build();
        }
      }
    }
    return getMammaryRiskMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mammary_dict.MammaryDictClass.HeatSourceResponse> getHeatSourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "HeatSource",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.mammary_dict.MammaryDictClass.HeatSourceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mammary_dict.MammaryDictClass.HeatSourceResponse> getHeatSourceMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.mammary_dict.MammaryDictClass.HeatSourceResponse> getHeatSourceMethod;
    if ((getHeatSourceMethod = MammaryDictServiceGrpc.getHeatSourceMethod) == null) {
      synchronized (MammaryDictServiceGrpc.class) {
        if ((getHeatSourceMethod = MammaryDictServiceGrpc.getHeatSourceMethod) == null) {
          MammaryDictServiceGrpc.getHeatSourceMethod = getHeatSourceMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.mammary_dict.MammaryDictClass.HeatSourceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "HeatSource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mammary_dict.MammaryDictClass.HeatSourceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MammaryDictServiceMethodDescriptorSupplier("HeatSource"))
              .build();
        }
      }
    }
    return getHeatSourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mammary_dict.MammaryDictClass.ArterySourceResponse> getArterySourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ArterySource",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.mammary_dict.MammaryDictClass.ArterySourceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.mammary_dict.MammaryDictClass.ArterySourceResponse> getArterySourceMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.mammary_dict.MammaryDictClass.ArterySourceResponse> getArterySourceMethod;
    if ((getArterySourceMethod = MammaryDictServiceGrpc.getArterySourceMethod) == null) {
      synchronized (MammaryDictServiceGrpc.class) {
        if ((getArterySourceMethod = MammaryDictServiceGrpc.getArterySourceMethod) == null) {
          MammaryDictServiceGrpc.getArterySourceMethod = getArterySourceMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.mammary_dict.MammaryDictClass.ArterySourceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ArterySource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mammary_dict.MammaryDictClass.ArterySourceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MammaryDictServiceMethodDescriptorSupplier("ArterySource"))
              .build();
        }
      }
    }
    return getArterySourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest,
      apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse> getAbnormalHeatSourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AbnormalHeatSource",
      requestType = apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest.class,
      responseType = apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest,
      apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse> getAbnormalHeatSourceMethod() {
    io.grpc.MethodDescriptor<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest, apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse> getAbnormalHeatSourceMethod;
    if ((getAbnormalHeatSourceMethod = MammaryDictServiceGrpc.getAbnormalHeatSourceMethod) == null) {
      synchronized (MammaryDictServiceGrpc.class) {
        if ((getAbnormalHeatSourceMethod = MammaryDictServiceGrpc.getAbnormalHeatSourceMethod) == null) {
          MammaryDictServiceGrpc.getAbnormalHeatSourceMethod = getAbnormalHeatSourceMethod =
              io.grpc.MethodDescriptor.<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest, apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AbnormalHeatSource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MammaryDictServiceMethodDescriptorSupplier("AbnormalHeatSource"))
              .build();
        }
      }
    }
    return getAbnormalHeatSourceMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MammaryDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MammaryDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MammaryDictServiceStub>() {
        @java.lang.Override
        public MammaryDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MammaryDictServiceStub(channel, callOptions);
        }
      };
    return MammaryDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MammaryDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MammaryDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MammaryDictServiceBlockingStub>() {
        @java.lang.Override
        public MammaryDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MammaryDictServiceBlockingStub(channel, callOptions);
        }
      };
    return MammaryDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MammaryDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MammaryDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MammaryDictServiceFutureStub>() {
        @java.lang.Override
        public MammaryDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MammaryDictServiceFutureStub(channel, callOptions);
        }
      };
    return MammaryDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MammaryDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 分险等级列表
     * </pre>
     */
    public void mammaryRisk(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMammaryRiskMethod(), responseObserver);
    }

    /**
     * <pre>
     * 热源列表列表
     * </pre>
     */
    public void heatSource(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.HeatSourceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getHeatSourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 血管列表
     * </pre>
     */
    public void arterySource(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.ArterySourceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getArterySourceMethod(), responseObserver);
    }

    /**
     * <pre>
     *异常热源
     * </pre>
     */
    public void abnormalHeatSource(apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAbnormalHeatSourceMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getMammaryRiskMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse>(
                  this, METHODID_MAMMARY_RISK)))
          .addMethod(
            getHeatSourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.mammary_dict.MammaryDictClass.HeatSourceResponse>(
                  this, METHODID_HEAT_SOURCE)))
          .addMethod(
            getArterySourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.mammary_dict.MammaryDictClass.ArterySourceResponse>(
                  this, METHODID_ARTERY_SOURCE)))
          .addMethod(
            getAbnormalHeatSourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest,
                apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse>(
                  this, METHODID_ABNORMAL_HEAT_SOURCE)))
          .build();
    }
  }

  /**
   */
  public static final class MammaryDictServiceStub extends io.grpc.stub.AbstractAsyncStub<MammaryDictServiceStub> {
    private MammaryDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MammaryDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MammaryDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分险等级列表
     * </pre>
     */
    public void mammaryRisk(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMammaryRiskMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 热源列表列表
     * </pre>
     */
    public void heatSource(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.HeatSourceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getHeatSourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 血管列表
     * </pre>
     */
    public void arterySource(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.ArterySourceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getArterySourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *异常热源
     * </pre>
     */
    public void abnormalHeatSource(apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest request,
        io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAbnormalHeatSourceMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MammaryDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MammaryDictServiceBlockingStub> {
    private MammaryDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MammaryDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MammaryDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分险等级列表
     * </pre>
     */
    public apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse mammaryRisk(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMammaryRiskMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 热源列表列表
     * </pre>
     */
    public apollo.mammary_dict.MammaryDictClass.HeatSourceResponse heatSource(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getHeatSourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 血管列表
     * </pre>
     */
    public apollo.mammary_dict.MammaryDictClass.ArterySourceResponse arterySource(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getArterySourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *异常热源
     * </pre>
     */
    public apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse abnormalHeatSource(apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAbnormalHeatSourceMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MammaryDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MammaryDictServiceFutureStub> {
    private MammaryDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MammaryDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MammaryDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分险等级列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse> mammaryRisk(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMammaryRiskMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 热源列表列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mammary_dict.MammaryDictClass.HeatSourceResponse> heatSource(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getHeatSourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 血管列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mammary_dict.MammaryDictClass.ArterySourceResponse> arterySource(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getArterySourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *异常热源
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse> abnormalHeatSource(
        apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAbnormalHeatSourceMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MAMMARY_RISK = 0;
  private static final int METHODID_HEAT_SOURCE = 1;
  private static final int METHODID_ARTERY_SOURCE = 2;
  private static final int METHODID_ABNORMAL_HEAT_SOURCE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MammaryDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MammaryDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_MAMMARY_RISK:
          serviceImpl.mammaryRisk((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.MammaryRiskResponse>) responseObserver);
          break;
        case METHODID_HEAT_SOURCE:
          serviceImpl.heatSource((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.HeatSourceResponse>) responseObserver);
          break;
        case METHODID_ARTERY_SOURCE:
          serviceImpl.arterySource((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.ArterySourceResponse>) responseObserver);
          break;
        case METHODID_ABNORMAL_HEAT_SOURCE:
          serviceImpl.abnormalHeatSource((apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mammary_dict.MammaryDictClass.AbnormalHeatSourceResponse>) responseObserver);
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

  private static abstract class MammaryDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MammaryDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.mammary_dict.MammaryDictClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MammaryDictService");
    }
  }

  private static final class MammaryDictServiceFileDescriptorSupplier
      extends MammaryDictServiceBaseDescriptorSupplier {
    MammaryDictServiceFileDescriptorSupplier() {}
  }

  private static final class MammaryDictServiceMethodDescriptorSupplier
      extends MammaryDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MammaryDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MammaryDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MammaryDictServiceFileDescriptorSupplier())
              .addMethod(getMammaryRiskMethod())
              .addMethod(getHeatSourceMethod())
              .addMethod(getArterySourceMethod())
              .addMethod(getAbnormalHeatSourceMethod())
              .build();
        }
      }
    }
    return result;
  }
}
