package apollo.mechanism_info;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/mechanism_info/mechanism_info.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismInfoServiceGrpc {

  private MechanismInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.mechanism_info.MechanismInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getGetMechanismInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMechanismInfo",
      requestType = apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams.class,
      responseType = apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getGetMechanismInfoMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getGetMechanismInfoMethod;
    if ((getGetMechanismInfoMethod = MechanismInfoServiceGrpc.getGetMechanismInfoMethod) == null) {
      synchronized (MechanismInfoServiceGrpc.class) {
        if ((getGetMechanismInfoMethod = MechanismInfoServiceGrpc.getGetMechanismInfoMethod) == null) {
          MechanismInfoServiceGrpc.getGetMechanismInfoMethod = getGetMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismInfoServiceMethodDescriptorSupplier("GetMechanismInfo"))
              .build();
        }
      }
    }
    return getGetMechanismInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams,
      com.google.protobuf.Empty> getSaveMechanismInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveMechanismInfo",
      requestType = apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams,
      com.google.protobuf.Empty> getSaveMechanismInfoMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams, com.google.protobuf.Empty> getSaveMechanismInfoMethod;
    if ((getSaveMechanismInfoMethod = MechanismInfoServiceGrpc.getSaveMechanismInfoMethod) == null) {
      synchronized (MechanismInfoServiceGrpc.class) {
        if ((getSaveMechanismInfoMethod = MechanismInfoServiceGrpc.getSaveMechanismInfoMethod) == null) {
          MechanismInfoServiceGrpc.getSaveMechanismInfoMethod = getSaveMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismInfoServiceMethodDescriptorSupplier("SaveMechanismInfo"))
              .build();
        }
      }
    }
    return getSaveMechanismInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> getQueryMechanismInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryMechanismInfo",
      requestType = apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams.class,
      responseType = apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> getQueryMechanismInfoMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> getQueryMechanismInfoMethod;
    if ((getQueryMechanismInfoMethod = MechanismInfoServiceGrpc.getQueryMechanismInfoMethod) == null) {
      synchronized (MechanismInfoServiceGrpc.class) {
        if ((getQueryMechanismInfoMethod = MechanismInfoServiceGrpc.getQueryMechanismInfoMethod) == null) {
          MechanismInfoServiceGrpc.getQueryMechanismInfoMethod = getQueryMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismInfoServiceMethodDescriptorSupplier("QueryMechanismInfo"))
              .build();
        }
      }
    }
    return getQueryMechanismInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismInfoServiceStub>() {
        @java.lang.Override
        public MechanismInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismInfoServiceStub(channel, callOptions);
        }
      };
    return MechanismInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismInfoServiceBlockingStub>() {
        @java.lang.Override
        public MechanismInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return MechanismInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismInfoServiceFutureStub>() {
        @java.lang.Override
        public MechanismInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismInfoServiceFutureStub(channel, callOptions);
        }
      };
    return MechanismInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismInfoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *获取机构信息列表
     * </pre>
     */
    public void getMechanismInfo(apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMechanismInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public void saveMechanismInfo(apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMechanismInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public void queryMechanismInfo(apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryMechanismInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetMechanismInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams,
                apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse>(
                  this, METHODID_GET_MECHANISM_INFO)))
          .addMethod(
            getSaveMechanismInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE_MECHANISM_INFO)))
          .addMethod(
            getQueryMechanismInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams,
                apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem>(
                  this, METHODID_QUERY_MECHANISM_INFO)))
          .build();
    }
  }

  /**
   */
  public static final class MechanismInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<MechanismInfoServiceStub> {
    private MechanismInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取机构信息列表
     * </pre>
     */
    public void getMechanismInfo(apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMechanismInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public void saveMechanismInfo(apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMechanismInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public void queryMechanismInfo(apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryMechanismInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MechanismInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismInfoServiceBlockingStub> {
    private MechanismInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取机构信息列表
     * </pre>
     */
    public apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse getMechanismInfo(apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMechanismInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public com.google.protobuf.Empty saveMechanismInfo(apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMechanismInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem queryMechanismInfo(apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryMechanismInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MechanismInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismInfoServiceFutureStub> {
    private MechanismInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取机构信息列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getMechanismInfo(
        apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMechanismInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> saveMechanismInfo(
        apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMechanismInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加编辑机构信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> queryMechanismInfo(
        apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryMechanismInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_MECHANISM_INFO = 0;
  private static final int METHODID_SAVE_MECHANISM_INFO = 1;
  private static final int METHODID_QUERY_MECHANISM_INFO = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MechanismInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_MECHANISM_INFO:
          serviceImpl.getMechanismInfo((apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse>) responseObserver);
          break;
        case METHODID_SAVE_MECHANISM_INFO:
          serviceImpl.saveMechanismInfo((apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_QUERY_MECHANISM_INFO:
          serviceImpl.queryMechanismInfo((apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem>) responseObserver);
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

  private static abstract class MechanismInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.mechanism_info.MechanismInfoClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismInfoService");
    }
  }

  private static final class MechanismInfoServiceFileDescriptorSupplier
      extends MechanismInfoServiceBaseDescriptorSupplier {
    MechanismInfoServiceFileDescriptorSupplier() {}
  }

  private static final class MechanismInfoServiceMethodDescriptorSupplier
      extends MechanismInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismInfoServiceFileDescriptorSupplier())
              .addMethod(getGetMechanismInfoMethod())
              .addMethod(getSaveMechanismInfoMethod())
              .addMethod(getQueryMechanismInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
