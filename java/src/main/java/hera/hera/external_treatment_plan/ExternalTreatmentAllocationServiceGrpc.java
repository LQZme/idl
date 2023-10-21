package hera.external_treatment_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 外治方案配置
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/external_treatment_plan/external_treatment_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentAllocationServiceGrpc {

  private ExternalTreatmentAllocationServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.external_treatment_plan.ExternalTreatmentAllocationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> getCreateMethod() {
    io.grpc.MethodDescriptor<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> getCreateMethod;
    if ((getCreateMethod = ExternalTreatmentAllocationServiceGrpc.getCreateMethod) == null) {
      synchronized (ExternalTreatmentAllocationServiceGrpc.class) {
        if ((getCreateMethod = ExternalTreatmentAllocationServiceGrpc.getCreateMethod) == null) {
          ExternalTreatmentAllocationServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentAllocationServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse> getListMethod;
    if ((getListMethod = ExternalTreatmentAllocationServiceGrpc.getListMethod) == null) {
      synchronized (ExternalTreatmentAllocationServiceGrpc.class) {
        if ((getListMethod = ExternalTreatmentAllocationServiceGrpc.getListMethod) == null) {
          ExternalTreatmentAllocationServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentAllocationServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = ExternalTreatmentAllocationServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (ExternalTreatmentAllocationServiceGrpc.class) {
        if ((getChangeStatusMethod = ExternalTreatmentAllocationServiceGrpc.getChangeStatusMethod) == null) {
          ExternalTreatmentAllocationServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentAllocationServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest,
      hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse> getListMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListMechanism",
      requestType = hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest.class,
      responseType = hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest,
      hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse> getListMechanismMethod() {
    io.grpc.MethodDescriptor<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest, hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse> getListMechanismMethod;
    if ((getListMechanismMethod = ExternalTreatmentAllocationServiceGrpc.getListMechanismMethod) == null) {
      synchronized (ExternalTreatmentAllocationServiceGrpc.class) {
        if ((getListMechanismMethod = ExternalTreatmentAllocationServiceGrpc.getListMechanismMethod) == null) {
          ExternalTreatmentAllocationServiceGrpc.getListMechanismMethod = getListMechanismMethod =
              io.grpc.MethodDescriptor.<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest, hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentAllocationServiceMethodDescriptorSupplier("ListMechanism"))
              .build();
        }
      }
    }
    return getListMechanismMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentAllocationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentAllocationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentAllocationServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentAllocationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentAllocationServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentAllocationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentAllocationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentAllocationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentAllocationServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentAllocationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentAllocationServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentAllocationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentAllocationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentAllocationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentAllocationServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentAllocationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentAllocationServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentAllocationServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static abstract class ExternalTreatmentAllocationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建外治方案配置
     * </pre>
     */
    public void create(hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构列表
     * </pre>
     */
    public void listMechanism(hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest request,
        io.grpc.stub.StreamObserver<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMechanismMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest>(
                  this, METHODID_CREATE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getListMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest,
                hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse>(
                  this, METHODID_LIST_MECHANISM)))
          .build();
    }
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static final class ExternalTreatmentAllocationServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentAllocationServiceStub> {
    private ExternalTreatmentAllocationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentAllocationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentAllocationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治方案配置
     * </pre>
     */
    public void create(hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构列表
     * </pre>
     */
    public void listMechanism(hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest request,
        io.grpc.stub.StreamObserver<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMechanismMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static final class ExternalTreatmentAllocationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentAllocationServiceBlockingStub> {
    private ExternalTreatmentAllocationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentAllocationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentAllocationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治方案配置
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest create(hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse list(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构列表
     * </pre>
     */
    public hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse listMechanism(hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMechanismMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static final class ExternalTreatmentAllocationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentAllocationServiceFutureStub> {
    private ExternalTreatmentAllocationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentAllocationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentAllocationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治方案配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> create(
        hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse> list(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse> listMechanism(
        hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMechanismMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_LIST = 1;
  private static final int METHODID_CHANGE_STATUS = 2;
  private static final int METHODID_LIST_MECHANISM = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentAllocationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentAllocationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST_MECHANISM:
          serviceImpl.listMechanism((hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismRequest) request,
              (io.grpc.stub.StreamObserver<hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListMechanismResponse>) responseObserver);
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

  private static abstract class ExternalTreatmentAllocationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentAllocationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentAllocationService");
    }
  }

  private static final class ExternalTreatmentAllocationServiceFileDescriptorSupplier
      extends ExternalTreatmentAllocationServiceBaseDescriptorSupplier {
    ExternalTreatmentAllocationServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentAllocationServiceMethodDescriptorSupplier
      extends ExternalTreatmentAllocationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentAllocationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentAllocationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentAllocationServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getListMechanismMethod())
              .build();
        }
      }
    }
    return result;
  }
}
