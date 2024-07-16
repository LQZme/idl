package apollo.mechanism_info;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/mechanism_info/mechanism_info.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismInfoGrpc {

  private MechanismInfoGrpc() {}

  public static final String SERVICE_NAME = "apollo.mechanism_info.MechanismInfo";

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
    if ((getGetMechanismInfoMethod = MechanismInfoGrpc.getGetMechanismInfoMethod) == null) {
      synchronized (MechanismInfoGrpc.class) {
        if ((getGetMechanismInfoMethod = MechanismInfoGrpc.getGetMechanismInfoMethod) == null) {
          MechanismInfoGrpc.getGetMechanismInfoMethod = getGetMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismInfoMethodDescriptorSupplier("GetMechanismInfo"))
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
    if ((getSaveMechanismInfoMethod = MechanismInfoGrpc.getSaveMechanismInfoMethod) == null) {
      synchronized (MechanismInfoGrpc.class) {
        if ((getSaveMechanismInfoMethod = MechanismInfoGrpc.getSaveMechanismInfoMethod) == null) {
          MechanismInfoGrpc.getSaveMechanismInfoMethod = getSaveMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismInfoMethodDescriptorSupplier("SaveMechanismInfo"))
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
    if ((getQueryMechanismInfoMethod = MechanismInfoGrpc.getQueryMechanismInfoMethod) == null) {
      synchronized (MechanismInfoGrpc.class) {
        if ((getQueryMechanismInfoMethod = MechanismInfoGrpc.getQueryMechanismInfoMethod) == null) {
          MechanismInfoGrpc.getQueryMechanismInfoMethod = getQueryMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismInfoMethodDescriptorSupplier("QueryMechanismInfo"))
              .build();
        }
      }
    }
    return getQueryMechanismInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismInfoStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismInfoStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismInfoStub>() {
        @java.lang.Override
        public MechanismInfoStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismInfoStub(channel, callOptions);
        }
      };
    return MechanismInfoStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismInfoBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismInfoBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismInfoBlockingStub>() {
        @java.lang.Override
        public MechanismInfoBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismInfoBlockingStub(channel, callOptions);
        }
      };
    return MechanismInfoBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismInfoFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismInfoFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismInfoFutureStub>() {
        @java.lang.Override
        public MechanismInfoFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismInfoFutureStub(channel, callOptions);
        }
      };
    return MechanismInfoFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismInfoImplBase implements io.grpc.BindableService {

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
  public static final class MechanismInfoStub extends io.grpc.stub.AbstractAsyncStub<MechanismInfoStub> {
    private MechanismInfoStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismInfoStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismInfoStub(channel, callOptions);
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
  public static final class MechanismInfoBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismInfoBlockingStub> {
    private MechanismInfoBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismInfoBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismInfoBlockingStub(channel, callOptions);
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
  public static final class MechanismInfoFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismInfoFutureStub> {
    private MechanismInfoFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismInfoFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismInfoFutureStub(channel, callOptions);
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
    private final MechanismInfoImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismInfoImplBase serviceImpl, int methodId) {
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

  private static abstract class MechanismInfoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismInfoBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.mechanism_info.MechanismInfoClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismInfo");
    }
  }

  private static final class MechanismInfoFileDescriptorSupplier
      extends MechanismInfoBaseDescriptorSupplier {
    MechanismInfoFileDescriptorSupplier() {}
  }

  private static final class MechanismInfoMethodDescriptorSupplier
      extends MechanismInfoBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismInfoMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismInfoGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismInfoFileDescriptorSupplier())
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
