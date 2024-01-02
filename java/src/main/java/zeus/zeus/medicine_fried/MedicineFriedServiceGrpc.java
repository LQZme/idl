package zeus.medicine_fried;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/medicine_fried/medicine_fried.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicineFriedServiceGrpc {

  private MedicineFriedServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.medicine_fried.MedicineFriedService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getCreateMedicineFriedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateMedicineFried",
      requestType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      responseType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getCreateMedicineFriedMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> getCreateMedicineFriedMethod;
    if ((getCreateMedicineFriedMethod = MedicineFriedServiceGrpc.getCreateMedicineFriedMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getCreateMedicineFriedMethod = MedicineFriedServiceGrpc.getCreateMedicineFriedMethod) == null) {
          MedicineFriedServiceGrpc.getCreateMedicineFriedMethod = getCreateMedicineFriedMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateMedicineFried"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("CreateMedicineFried"))
              .build();
        }
      }
    }
    return getCreateMedicineFriedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      com.google.protobuf.Empty> getUpdateMedicineFriedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMedicineFried",
      requestType = apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
      com.google.protobuf.Empty> getUpdateMedicineFriedMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, com.google.protobuf.Empty> getUpdateMedicineFriedMethod;
    if ((getUpdateMedicineFriedMethod = MedicineFriedServiceGrpc.getUpdateMedicineFriedMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getUpdateMedicineFriedMethod = MedicineFriedServiceGrpc.getUpdateMedicineFriedMethod) == null) {
          MedicineFriedServiceGrpc.getUpdateMedicineFriedMethod = getUpdateMedicineFriedMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMedicineFried"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("UpdateMedicineFried"))
              .build();
        }
      }
    }
    return getUpdateMedicineFriedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDelMedicineFriedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DelMedicineFried",
      requestType = apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDelMedicineFriedMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest, com.google.protobuf.Empty> getDelMedicineFriedMethod;
    if ((getDelMedicineFriedMethod = MedicineFriedServiceGrpc.getDelMedicineFriedMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getDelMedicineFriedMethod = MedicineFriedServiceGrpc.getDelMedicineFriedMethod) == null) {
          MedicineFriedServiceGrpc.getDelMedicineFriedMethod = getDelMedicineFriedMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DelMedicineFried"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("DelMedicineFried"))
              .build();
        }
      }
    }
    return getDelMedicineFriedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_fried.MedicineFriedOuterClass.ListResponse> getGetMedicineFriedListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMedicineFriedList",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.medicine_fried.MedicineFriedOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_fried.MedicineFriedOuterClass.ListResponse> getGetMedicineFriedListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.medicine_fried.MedicineFriedOuterClass.ListResponse> getGetMedicineFriedListMethod;
    if ((getGetMedicineFriedListMethod = MedicineFriedServiceGrpc.getGetMedicineFriedListMethod) == null) {
      synchronized (MedicineFriedServiceGrpc.class) {
        if ((getGetMedicineFriedListMethod = MedicineFriedServiceGrpc.getGetMedicineFriedListMethod) == null) {
          MedicineFriedServiceGrpc.getGetMedicineFriedListMethod = getGetMedicineFriedListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.medicine_fried.MedicineFriedOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMedicineFriedList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_fried.MedicineFriedOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineFriedServiceMethodDescriptorSupplier("GetMedicineFriedList"))
              .build();
        }
      }
    }
    return getGetMedicineFriedListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicineFriedServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceStub>() {
        @java.lang.Override
        public MedicineFriedServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineFriedServiceStub(channel, callOptions);
        }
      };
    return MedicineFriedServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicineFriedServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceBlockingStub>() {
        @java.lang.Override
        public MedicineFriedServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineFriedServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicineFriedServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicineFriedServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineFriedServiceFutureStub>() {
        @java.lang.Override
        public MedicineFriedServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineFriedServiceFutureStub(channel, callOptions);
        }
      };
    return MedicineFriedServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicineFriedServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public void createMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMedicineFriedMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public void updateMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMedicineFriedMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public void delMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDelMedicineFriedMethod(), responseObserver);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public void getMedicineFriedList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicineFriedListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMedicineFriedMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>(
                  this, METHODID_CREATE_MEDICINE_FRIED)))
          .addMethod(
            getUpdateMedicineFriedMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_MEDICINE_FRIED)))
          .addMethod(
            getDelMedicineFriedMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DEL_MEDICINE_FRIED)))
          .addMethod(
            getGetMedicineFriedListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.medicine_fried.MedicineFriedOuterClass.ListResponse>(
                  this, METHODID_GET_MEDICINE_FRIED_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class MedicineFriedServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicineFriedServiceStub> {
    private MedicineFriedServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineFriedServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineFriedServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public void createMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMedicineFriedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public void updateMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMedicineFriedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public void delMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDelMedicineFriedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public void getMedicineFriedList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMedicineFriedListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicineFriedServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicineFriedServiceBlockingStub> {
    private MedicineFriedServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineFriedServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineFriedServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried createMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMedicineFriedMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public com.google.protobuf.Empty updateMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMedicineFriedMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public com.google.protobuf.Empty delMedicineFried(apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDelMedicineFriedMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public apollo.medicine_fried.MedicineFriedOuterClass.ListResponse getMedicineFriedList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicineFriedListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicineFriedServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicineFriedServiceFutureStub> {
    private MedicineFriedServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineFriedServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineFriedServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried> createMedicineFried(
        apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMedicineFriedMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateMedicineFried(
        apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMedicineFriedMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delMedicineFried(
        apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDelMedicineFriedMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_fried.MedicineFriedOuterClass.ListResponse> getMedicineFriedList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMedicineFriedListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_MEDICINE_FRIED = 0;
  private static final int METHODID_UPDATE_MEDICINE_FRIED = 1;
  private static final int METHODID_DEL_MEDICINE_FRIED = 2;
  private static final int METHODID_GET_MEDICINE_FRIED_LIST = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicineFriedServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicineFriedServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_MEDICINE_FRIED:
          serviceImpl.createMedicineFried((apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried>) responseObserver);
          break;
        case METHODID_UPDATE_MEDICINE_FRIED:
          serviceImpl.updateMedicineFried((apollo.medicine_fried.MedicineFriedOuterClass.MedicineFried) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DEL_MEDICINE_FRIED:
          serviceImpl.delMedicineFried((apollo.medicine_fried.MedicineFriedOuterClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_MEDICINE_FRIED_LIST:
          serviceImpl.getMedicineFriedList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_fried.MedicineFriedOuterClass.ListResponse>) responseObserver);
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

  private static abstract class MedicineFriedServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicineFriedServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.medicine_fried.MedicineFriedOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicineFriedService");
    }
  }

  private static final class MedicineFriedServiceFileDescriptorSupplier
      extends MedicineFriedServiceBaseDescriptorSupplier {
    MedicineFriedServiceFileDescriptorSupplier() {}
  }

  private static final class MedicineFriedServiceMethodDescriptorSupplier
      extends MedicineFriedServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicineFriedServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicineFriedServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicineFriedServiceFileDescriptorSupplier())
              .addMethod(getCreateMedicineFriedMethod())
              .addMethod(getUpdateMedicineFriedMethod())
              .addMethod(getDelMedicineFriedMethod())
              .addMethod(getGetMedicineFriedListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
