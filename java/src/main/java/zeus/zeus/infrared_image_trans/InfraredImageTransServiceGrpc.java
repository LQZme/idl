package zeus.infrared_image_trans;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *转换检查项的温度、灰度数组
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/infrared_image_trans/infrared_image_trans.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InfraredImageTransServiceGrpc {

  private InfraredImageTransServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.infrared_image_trans.InfraredImageTransService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest,
      zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse> getTransOneMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TransOne",
      requestType = zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest.class,
      responseType = zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest,
      zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse> getTransOneMethod() {
    io.grpc.MethodDescriptor<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest, zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse> getTransOneMethod;
    if ((getTransOneMethod = InfraredImageTransServiceGrpc.getTransOneMethod) == null) {
      synchronized (InfraredImageTransServiceGrpc.class) {
        if ((getTransOneMethod = InfraredImageTransServiceGrpc.getTransOneMethod) == null) {
          InfraredImageTransServiceGrpc.getTransOneMethod = getTransOneMethod =
              io.grpc.MethodDescriptor.<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest, zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TransOne"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredImageTransServiceMethodDescriptorSupplier("TransOne"))
              .build();
        }
      }
    }
    return getTransOneMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest,
      zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse> getGetTempInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTempInfo",
      requestType = zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest.class,
      responseType = zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest,
      zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse> getGetTempInfoMethod() {
    io.grpc.MethodDescriptor<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest, zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse> getGetTempInfoMethod;
    if ((getGetTempInfoMethod = InfraredImageTransServiceGrpc.getGetTempInfoMethod) == null) {
      synchronized (InfraredImageTransServiceGrpc.class) {
        if ((getGetTempInfoMethod = InfraredImageTransServiceGrpc.getGetTempInfoMethod) == null) {
          InfraredImageTransServiceGrpc.getGetTempInfoMethod = getGetTempInfoMethod =
              io.grpc.MethodDescriptor.<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest, zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTempInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredImageTransServiceMethodDescriptorSupplier("GetTempInfo"))
              .build();
        }
      }
    }
    return getGetTempInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InfraredImageTransServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredImageTransServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredImageTransServiceStub>() {
        @java.lang.Override
        public InfraredImageTransServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredImageTransServiceStub(channel, callOptions);
        }
      };
    return InfraredImageTransServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InfraredImageTransServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredImageTransServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredImageTransServiceBlockingStub>() {
        @java.lang.Override
        public InfraredImageTransServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredImageTransServiceBlockingStub(channel, callOptions);
        }
      };
    return InfraredImageTransServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InfraredImageTransServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredImageTransServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredImageTransServiceFutureStub>() {
        @java.lang.Override
        public InfraredImageTransServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredImageTransServiceFutureStub(channel, callOptions);
        }
      };
    return InfraredImageTransServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *转换检查项的温度、灰度数组
   * </pre>
   */
  public static abstract class InfraredImageTransServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 转换检查项的温度、灰度数组
     * </pre>
     */
    public void transOne(zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest request,
        io.grpc.stub.StreamObserver<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTransOneMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据图像数据获取矩形or圆形区域的最高温度、最低温度、平均温度
     * </pre>
     */
    public void getTempInfo(zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTempInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getTransOneMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest,
                zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse>(
                  this, METHODID_TRANS_ONE)))
          .addMethod(
            getGetTempInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest,
                zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse>(
                  this, METHODID_GET_TEMP_INFO)))
          .build();
    }
  }

  /**
   * <pre>
   *转换检查项的温度、灰度数组
   * </pre>
   */
  public static final class InfraredImageTransServiceStub extends io.grpc.stub.AbstractAsyncStub<InfraredImageTransServiceStub> {
    private InfraredImageTransServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredImageTransServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredImageTransServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 转换检查项的温度、灰度数组
     * </pre>
     */
    public void transOne(zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest request,
        io.grpc.stub.StreamObserver<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTransOneMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据图像数据获取矩形or圆形区域的最高温度、最低温度、平均温度
     * </pre>
     */
    public void getTempInfo(zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTempInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *转换检查项的温度、灰度数组
   * </pre>
   */
  public static final class InfraredImageTransServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InfraredImageTransServiceBlockingStub> {
    private InfraredImageTransServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredImageTransServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredImageTransServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 转换检查项的温度、灰度数组
     * </pre>
     */
    public zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse transOne(zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTransOneMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据图像数据获取矩形or圆形区域的最高温度、最低温度、平均温度
     * </pre>
     */
    public zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse getTempInfo(zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTempInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *转换检查项的温度、灰度数组
   * </pre>
   */
  public static final class InfraredImageTransServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InfraredImageTransServiceFutureStub> {
    private InfraredImageTransServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredImageTransServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredImageTransServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 转换检查项的温度、灰度数组
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse> transOne(
        zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTransOneMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据图像数据获取矩形or圆形区域的最高温度、最低温度、平均温度
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse> getTempInfo(
        zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTempInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_TRANS_ONE = 0;
  private static final int METHODID_GET_TEMP_INFO = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InfraredImageTransServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InfraredImageTransServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_TRANS_ONE:
          serviceImpl.transOne((zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneRequest) request,
              (io.grpc.stub.StreamObserver<zeus.infrared_image_trans.InfraredImageTransOuterClass.TransOneResponse>) responseObserver);
          break;
        case METHODID_GET_TEMP_INFO:
          serviceImpl.getTempInfo((zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoRequest) request,
              (io.grpc.stub.StreamObserver<zeus.infrared_image_trans.InfraredImageTransOuterClass.GetTempInfoResponse>) responseObserver);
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

  private static abstract class InfraredImageTransServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InfraredImageTransServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.infrared_image_trans.InfraredImageTransOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InfraredImageTransService");
    }
  }

  private static final class InfraredImageTransServiceFileDescriptorSupplier
      extends InfraredImageTransServiceBaseDescriptorSupplier {
    InfraredImageTransServiceFileDescriptorSupplier() {}
  }

  private static final class InfraredImageTransServiceMethodDescriptorSupplier
      extends InfraredImageTransServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InfraredImageTransServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InfraredImageTransServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InfraredImageTransServiceFileDescriptorSupplier())
              .addMethod(getTransOneMethod())
              .addMethod(getGetTempInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
