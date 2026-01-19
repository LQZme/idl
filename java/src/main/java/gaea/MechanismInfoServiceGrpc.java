package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/mechanism_info.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismInfoServiceGrpc {

  private MechanismInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MechanismInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MechanismInfo.GetMechanismInfoRequest,
      gaea.MechanismInfo.GetMechanismInfoResponse> getGetMechanismInfoListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMechanismInfoList",
      requestType = gaea.MechanismInfo.GetMechanismInfoRequest.class,
      responseType = gaea.MechanismInfo.GetMechanismInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MechanismInfo.GetMechanismInfoRequest,
      gaea.MechanismInfo.GetMechanismInfoResponse> getGetMechanismInfoListMethod() {
    io.grpc.MethodDescriptor<gaea.MechanismInfo.GetMechanismInfoRequest, gaea.MechanismInfo.GetMechanismInfoResponse> getGetMechanismInfoListMethod;
    if ((getGetMechanismInfoListMethod = MechanismInfoServiceGrpc.getGetMechanismInfoListMethod) == null) {
      synchronized (MechanismInfoServiceGrpc.class) {
        if ((getGetMechanismInfoListMethod = MechanismInfoServiceGrpc.getGetMechanismInfoListMethod) == null) {
          MechanismInfoServiceGrpc.getGetMechanismInfoListMethod = getGetMechanismInfoListMethod =
              io.grpc.MethodDescriptor.<gaea.MechanismInfo.GetMechanismInfoRequest, gaea.MechanismInfo.GetMechanismInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMechanismInfoList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MechanismInfo.GetMechanismInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MechanismInfo.GetMechanismInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismInfoServiceMethodDescriptorSupplier("GetMechanismInfoList"))
              .build();
        }
      }
    }
    return getGetMechanismInfoListMethod;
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
     * 获取机构列表信息
     * </pre>
     */
    public void getMechanismInfoList(gaea.MechanismInfo.GetMechanismInfoRequest request,
        io.grpc.stub.StreamObserver<gaea.MechanismInfo.GetMechanismInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMechanismInfoListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetMechanismInfoListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MechanismInfo.GetMechanismInfoRequest,
                gaea.MechanismInfo.GetMechanismInfoResponse>(
                  this, METHODID_GET_MECHANISM_INFO_LIST)))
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
     * 获取机构列表信息
     * </pre>
     */
    public void getMechanismInfoList(gaea.MechanismInfo.GetMechanismInfoRequest request,
        io.grpc.stub.StreamObserver<gaea.MechanismInfo.GetMechanismInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMechanismInfoListMethod(), getCallOptions()), request, responseObserver);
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
     * 获取机构列表信息
     * </pre>
     */
    public gaea.MechanismInfo.GetMechanismInfoResponse getMechanismInfoList(gaea.MechanismInfo.GetMechanismInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMechanismInfoListMethod(), getCallOptions(), request);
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
     * 获取机构列表信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MechanismInfo.GetMechanismInfoResponse> getMechanismInfoList(
        gaea.MechanismInfo.GetMechanismInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMechanismInfoListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_MECHANISM_INFO_LIST = 0;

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
        case METHODID_GET_MECHANISM_INFO_LIST:
          serviceImpl.getMechanismInfoList((gaea.MechanismInfo.GetMechanismInfoRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MechanismInfo.GetMechanismInfoResponse>) responseObserver);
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
      return gaea.MechanismInfo.getDescriptor();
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
              .addMethod(getGetMechanismInfoListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
