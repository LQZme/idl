package zeus.medicine_oral;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/medicine_oral/medicine_oral.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicineOralServiceGrpc {

  private MedicineOralServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.medicine_oral.MedicineOralService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getCreateMedicineOralMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateMedicineOral",
      requestType = apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.class,
      responseType = apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getCreateMedicineOralMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> getCreateMedicineOralMethod;
    if ((getCreateMedicineOralMethod = MedicineOralServiceGrpc.getCreateMedicineOralMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getCreateMedicineOralMethod = MedicineOralServiceGrpc.getCreateMedicineOralMethod) == null) {
          MedicineOralServiceGrpc.getCreateMedicineOralMethod = getCreateMedicineOralMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateMedicineOral"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("CreateMedicineOral"))
              .build();
        }
      }
    }
    return getCreateMedicineOralMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      com.google.protobuf.Empty> getUpdateMedicineOralMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMedicineOral",
      requestType = apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
      com.google.protobuf.Empty> getUpdateMedicineOralMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, com.google.protobuf.Empty> getUpdateMedicineOralMethod;
    if ((getUpdateMedicineOralMethod = MedicineOralServiceGrpc.getUpdateMedicineOralMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getUpdateMedicineOralMethod = MedicineOralServiceGrpc.getUpdateMedicineOralMethod) == null) {
          MedicineOralServiceGrpc.getUpdateMedicineOralMethod = getUpdateMedicineOralMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMedicineOral"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.MedicineOral.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("UpdateMedicineOral"))
              .build();
        }
      }
    }
    return getUpdateMedicineOralMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDelMedicineOralMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DelMedicineOral",
      requestType = apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDelMedicineOralMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest, com.google.protobuf.Empty> getDelMedicineOralMethod;
    if ((getDelMedicineOralMethod = MedicineOralServiceGrpc.getDelMedicineOralMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getDelMedicineOralMethod = MedicineOralServiceGrpc.getDelMedicineOralMethod) == null) {
          MedicineOralServiceGrpc.getDelMedicineOralMethod = getDelMedicineOralMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DelMedicineOral"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("DelMedicineOral"))
              .build();
        }
      }
    }
    return getDelMedicineOralMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_oral.MedicineOralOuterClass.ListResponse> getGetMedicineOralListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMedicineOralList",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.medicine_oral.MedicineOralOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicine_oral.MedicineOralOuterClass.ListResponse> getGetMedicineOralListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.medicine_oral.MedicineOralOuterClass.ListResponse> getGetMedicineOralListMethod;
    if ((getGetMedicineOralListMethod = MedicineOralServiceGrpc.getGetMedicineOralListMethod) == null) {
      synchronized (MedicineOralServiceGrpc.class) {
        if ((getGetMedicineOralListMethod = MedicineOralServiceGrpc.getGetMedicineOralListMethod) == null) {
          MedicineOralServiceGrpc.getGetMedicineOralListMethod = getGetMedicineOralListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.medicine_oral.MedicineOralOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMedicineOralList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_oral.MedicineOralOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineOralServiceMethodDescriptorSupplier("GetMedicineOralList"))
              .build();
        }
      }
    }
    return getGetMedicineOralListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicineOralServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceStub>() {
        @java.lang.Override
        public MedicineOralServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineOralServiceStub(channel, callOptions);
        }
      };
    return MedicineOralServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicineOralServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceBlockingStub>() {
        @java.lang.Override
        public MedicineOralServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineOralServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicineOralServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicineOralServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineOralServiceFutureStub>() {
        @java.lang.Override
        public MedicineOralServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineOralServiceFutureStub(channel, callOptions);
        }
      };
    return MedicineOralServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicineOralServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public void createMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMedicineOralMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public void updateMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMedicineOralMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public void delMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDelMedicineOralMethod(), responseObserver);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public void getMedicineOralList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicineOralListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMedicineOralMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
                apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>(
                  this, METHODID_CREATE_MEDICINE_ORAL)))
          .addMethod(
            getUpdateMedicineOralMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_oral.MedicineOralOuterClass.MedicineOral,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_MEDICINE_ORAL)))
          .addMethod(
            getDelMedicineOralMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DEL_MEDICINE_ORAL)))
          .addMethod(
            getGetMedicineOralListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.medicine_oral.MedicineOralOuterClass.ListResponse>(
                  this, METHODID_GET_MEDICINE_ORAL_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class MedicineOralServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicineOralServiceStub> {
    private MedicineOralServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineOralServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineOralServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public void createMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMedicineOralMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public void updateMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMedicineOralMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public void delMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDelMedicineOralMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public void getMedicineOralList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMedicineOralListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicineOralServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicineOralServiceBlockingStub> {
    private MedicineOralServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineOralServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineOralServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public apollo.medicine_oral.MedicineOralOuterClass.MedicineOral createMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMedicineOralMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public com.google.protobuf.Empty updateMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMedicineOralMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public com.google.protobuf.Empty delMedicineOral(apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDelMedicineOralMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public apollo.medicine_oral.MedicineOralOuterClass.ListResponse getMedicineOralList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicineOralListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicineOralServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicineOralServiceFutureStub> {
    private MedicineOralServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineOralServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineOralServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建中药煎法
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral> createMedicineOral(
        apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMedicineOralMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新中药煎法
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateMedicineOral(
        apollo.medicine_oral.MedicineOralOuterClass.MedicineOral request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMedicineOralMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除中药煎法详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delMedicineOral(
        apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDelMedicineOralMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 中药煎法列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_oral.MedicineOralOuterClass.ListResponse> getMedicineOralList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMedicineOralListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_MEDICINE_ORAL = 0;
  private static final int METHODID_UPDATE_MEDICINE_ORAL = 1;
  private static final int METHODID_DEL_MEDICINE_ORAL = 2;
  private static final int METHODID_GET_MEDICINE_ORAL_LIST = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicineOralServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicineOralServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_MEDICINE_ORAL:
          serviceImpl.createMedicineOral((apollo.medicine_oral.MedicineOralOuterClass.MedicineOral) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.MedicineOral>) responseObserver);
          break;
        case METHODID_UPDATE_MEDICINE_ORAL:
          serviceImpl.updateMedicineOral((apollo.medicine_oral.MedicineOralOuterClass.MedicineOral) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DEL_MEDICINE_ORAL:
          serviceImpl.delMedicineOral((apollo.medicine_oral.MedicineOralOuterClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_MEDICINE_ORAL_LIST:
          serviceImpl.getMedicineOralList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_oral.MedicineOralOuterClass.ListResponse>) responseObserver);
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

  private static abstract class MedicineOralServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicineOralServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.medicine_oral.MedicineOralOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicineOralService");
    }
  }

  private static final class MedicineOralServiceFileDescriptorSupplier
      extends MedicineOralServiceBaseDescriptorSupplier {
    MedicineOralServiceFileDescriptorSupplier() {}
  }

  private static final class MedicineOralServiceMethodDescriptorSupplier
      extends MedicineOralServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicineOralServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicineOralServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicineOralServiceFileDescriptorSupplier())
              .addMethod(getCreateMedicineOralMethod())
              .addMethod(getUpdateMedicineOralMethod())
              .addMethod(getDelMedicineOralMethod())
              .addMethod(getGetMedicineOralListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
