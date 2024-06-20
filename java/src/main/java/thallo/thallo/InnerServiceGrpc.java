package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/inner/inner.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InnerServiceGrpc {

  private InnerServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.InnerService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest,
      com.google.protobuf.Empty> getModifyAcupuncturePointMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ModifyAcupuncturePoint",
      requestType = thallo.ThalloInner.InnerModifyRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest,
      com.google.protobuf.Empty> getModifyAcupuncturePointMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest, com.google.protobuf.Empty> getModifyAcupuncturePointMethod;
    if ((getModifyAcupuncturePointMethod = InnerServiceGrpc.getModifyAcupuncturePointMethod) == null) {
      synchronized (InnerServiceGrpc.class) {
        if ((getModifyAcupuncturePointMethod = InnerServiceGrpc.getModifyAcupuncturePointMethod) == null) {
          InnerServiceGrpc.getModifyAcupuncturePointMethod = getModifyAcupuncturePointMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloInner.InnerModifyRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ModifyAcupuncturePoint"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloInner.InnerModifyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InnerServiceMethodDescriptorSupplier("ModifyAcupuncturePoint"))
              .build();
        }
      }
    }
    return getModifyAcupuncturePointMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest,
      com.google.protobuf.Empty> getModifyPlanPinyinMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ModifyPlanPinyin",
      requestType = thallo.ThalloInner.InnerModifyRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest,
      com.google.protobuf.Empty> getModifyPlanPinyinMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest, com.google.protobuf.Empty> getModifyPlanPinyinMethod;
    if ((getModifyPlanPinyinMethod = InnerServiceGrpc.getModifyPlanPinyinMethod) == null) {
      synchronized (InnerServiceGrpc.class) {
        if ((getModifyPlanPinyinMethod = InnerServiceGrpc.getModifyPlanPinyinMethod) == null) {
          InnerServiceGrpc.getModifyPlanPinyinMethod = getModifyPlanPinyinMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloInner.InnerModifyRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ModifyPlanPinyin"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloInner.InnerModifyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InnerServiceMethodDescriptorSupplier("ModifyPlanPinyin"))
              .build();
        }
      }
    }
    return getModifyPlanPinyinMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest,
      com.google.protobuf.Empty> getModifyPlanNameMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ModifyPlanName",
      requestType = thallo.ThalloInner.InnerModifyRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest,
      com.google.protobuf.Empty> getModifyPlanNameMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloInner.InnerModifyRequest, com.google.protobuf.Empty> getModifyPlanNameMethod;
    if ((getModifyPlanNameMethod = InnerServiceGrpc.getModifyPlanNameMethod) == null) {
      synchronized (InnerServiceGrpc.class) {
        if ((getModifyPlanNameMethod = InnerServiceGrpc.getModifyPlanNameMethod) == null) {
          InnerServiceGrpc.getModifyPlanNameMethod = getModifyPlanNameMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloInner.InnerModifyRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ModifyPlanName"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloInner.InnerModifyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InnerServiceMethodDescriptorSupplier("ModifyPlanName"))
              .build();
        }
      }
    }
    return getModifyPlanNameMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InnerServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InnerServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InnerServiceStub>() {
        @java.lang.Override
        public InnerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InnerServiceStub(channel, callOptions);
        }
      };
    return InnerServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InnerServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InnerServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InnerServiceBlockingStub>() {
        @java.lang.Override
        public InnerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InnerServiceBlockingStub(channel, callOptions);
        }
      };
    return InnerServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InnerServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InnerServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InnerServiceFutureStub>() {
        @java.lang.Override
        public InnerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InnerServiceFutureStub(channel, callOptions);
        }
      };
    return InnerServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InnerServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 方案穴位清洗
     * </pre>
     */
    public void modifyAcupuncturePoint(thallo.ThalloInner.InnerModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getModifyAcupuncturePointMethod(), responseObserver);
    }

    /**
     * <pre>
     * 方案拼音补充
     * </pre>
     */
    public void modifyPlanPinyin(thallo.ThalloInner.InnerModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getModifyPlanPinyinMethod(), responseObserver);
    }

    /**
     * <pre>
     * 方案名称清洗
     * </pre>
     */
    public void modifyPlanName(thallo.ThalloInner.InnerModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getModifyPlanNameMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getModifyAcupuncturePointMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloInner.InnerModifyRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_MODIFY_ACUPUNCTURE_POINT)))
          .addMethod(
            getModifyPlanPinyinMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloInner.InnerModifyRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_MODIFY_PLAN_PINYIN)))
          .addMethod(
            getModifyPlanNameMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloInner.InnerModifyRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_MODIFY_PLAN_NAME)))
          .build();
    }
  }

  /**
   */
  public static final class InnerServiceStub extends io.grpc.stub.AbstractAsyncStub<InnerServiceStub> {
    private InnerServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InnerServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InnerServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 方案穴位清洗
     * </pre>
     */
    public void modifyAcupuncturePoint(thallo.ThalloInner.InnerModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getModifyAcupuncturePointMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 方案拼音补充
     * </pre>
     */
    public void modifyPlanPinyin(thallo.ThalloInner.InnerModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getModifyPlanPinyinMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 方案名称清洗
     * </pre>
     */
    public void modifyPlanName(thallo.ThalloInner.InnerModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getModifyPlanNameMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InnerServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InnerServiceBlockingStub> {
    private InnerServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InnerServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InnerServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 方案穴位清洗
     * </pre>
     */
    public com.google.protobuf.Empty modifyAcupuncturePoint(thallo.ThalloInner.InnerModifyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getModifyAcupuncturePointMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 方案拼音补充
     * </pre>
     */
    public com.google.protobuf.Empty modifyPlanPinyin(thallo.ThalloInner.InnerModifyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getModifyPlanPinyinMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 方案名称清洗
     * </pre>
     */
    public com.google.protobuf.Empty modifyPlanName(thallo.ThalloInner.InnerModifyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getModifyPlanNameMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InnerServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InnerServiceFutureStub> {
    private InnerServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InnerServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InnerServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 方案穴位清洗
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> modifyAcupuncturePoint(
        thallo.ThalloInner.InnerModifyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getModifyAcupuncturePointMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 方案拼音补充
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> modifyPlanPinyin(
        thallo.ThalloInner.InnerModifyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getModifyPlanPinyinMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 方案名称清洗
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> modifyPlanName(
        thallo.ThalloInner.InnerModifyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getModifyPlanNameMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MODIFY_ACUPUNCTURE_POINT = 0;
  private static final int METHODID_MODIFY_PLAN_PINYIN = 1;
  private static final int METHODID_MODIFY_PLAN_NAME = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InnerServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InnerServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_MODIFY_ACUPUNCTURE_POINT:
          serviceImpl.modifyAcupuncturePoint((thallo.ThalloInner.InnerModifyRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MODIFY_PLAN_PINYIN:
          serviceImpl.modifyPlanPinyin((thallo.ThalloInner.InnerModifyRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MODIFY_PLAN_NAME:
          serviceImpl.modifyPlanName((thallo.ThalloInner.InnerModifyRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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

  private static abstract class InnerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InnerServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloInner.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InnerService");
    }
  }

  private static final class InnerServiceFileDescriptorSupplier
      extends InnerServiceBaseDescriptorSupplier {
    InnerServiceFileDescriptorSupplier() {}
  }

  private static final class InnerServiceMethodDescriptorSupplier
      extends InnerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InnerServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InnerServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InnerServiceFileDescriptorSupplier())
              .addMethod(getModifyAcupuncturePointMethod())
              .addMethod(getModifyPlanPinyinMethod())
              .addMethod(getModifyPlanNameMethod())
              .build();
        }
      }
    }
    return result;
  }
}
