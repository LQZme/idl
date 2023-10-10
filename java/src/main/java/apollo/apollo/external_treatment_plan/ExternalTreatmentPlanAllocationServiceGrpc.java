package apollo.external_treatment_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 外治方案配置
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_treatment_plan/external_treatment_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentPlanAllocationServiceGrpc {

  private ExternalTreatmentPlanAllocationServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_treatment_plan.ExternalTreatmentPlanAllocationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> getCreateMethod;
    if ((getCreateMethod = ExternalTreatmentPlanAllocationServiceGrpc.getCreateMethod) == null) {
      synchronized (ExternalTreatmentPlanAllocationServiceGrpc.class) {
        if ((getCreateMethod = ExternalTreatmentPlanAllocationServiceGrpc.getCreateMethod) == null) {
          ExternalTreatmentPlanAllocationServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanAllocationServiceMethodDescriptorSupplier("Create"))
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
    if ((getListMethod = ExternalTreatmentPlanAllocationServiceGrpc.getListMethod) == null) {
      synchronized (ExternalTreatmentPlanAllocationServiceGrpc.class) {
        if ((getListMethod = ExternalTreatmentPlanAllocationServiceGrpc.getListMethod) == null) {
          ExternalTreatmentPlanAllocationServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanAllocationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanAllocationServiceMethodDescriptorSupplier("List"))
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
    if ((getChangeStatusMethod = ExternalTreatmentPlanAllocationServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (ExternalTreatmentPlanAllocationServiceGrpc.class) {
        if ((getChangeStatusMethod = ExternalTreatmentPlanAllocationServiceGrpc.getChangeStatusMethod) == null) {
          ExternalTreatmentPlanAllocationServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanAllocationServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest,
      com.google.protobuf.Empty> getUpdatePlanAllocationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePlanAllocation",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest,
      com.google.protobuf.Empty> getUpdatePlanAllocationMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest, com.google.protobuf.Empty> getUpdatePlanAllocationMethod;
    if ((getUpdatePlanAllocationMethod = ExternalTreatmentPlanAllocationServiceGrpc.getUpdatePlanAllocationMethod) == null) {
      synchronized (ExternalTreatmentPlanAllocationServiceGrpc.class) {
        if ((getUpdatePlanAllocationMethod = ExternalTreatmentPlanAllocationServiceGrpc.getUpdatePlanAllocationMethod) == null) {
          ExternalTreatmentPlanAllocationServiceGrpc.getUpdatePlanAllocationMethod = getUpdatePlanAllocationMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePlanAllocation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanAllocationServiceMethodDescriptorSupplier("UpdatePlanAllocation"))
              .build();
        }
      }
    }
    return getUpdatePlanAllocationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp> getUploadImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadImage",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp> getUploadImageMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp> getUploadImageMethod;
    if ((getUploadImageMethod = ExternalTreatmentPlanAllocationServiceGrpc.getUploadImageMethod) == null) {
      synchronized (ExternalTreatmentPlanAllocationServiceGrpc.class) {
        if ((getUploadImageMethod = ExternalTreatmentPlanAllocationServiceGrpc.getUploadImageMethod) == null) {
          ExternalTreatmentPlanAllocationServiceGrpc.getUploadImageMethod = getUploadImageMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanAllocationServiceMethodDescriptorSupplier("UploadImage"))
              .build();
        }
      }
    }
    return getUploadImageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentPlanAllocationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanAllocationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanAllocationServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanAllocationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanAllocationServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanAllocationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentPlanAllocationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanAllocationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanAllocationServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanAllocationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanAllocationServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanAllocationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentPlanAllocationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanAllocationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanAllocationServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanAllocationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanAllocationServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanAllocationServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static abstract class ExternalTreatmentPlanAllocationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public void create(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request,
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
     * 更新授权配置
     * </pre>
     */
    public void updatePlanAllocation(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePlanAllocationMethod(), responseObserver);
    }

    /**
     */
    public void uploadImage(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUploadImageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest,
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
            getUpdatePlanAllocationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_PLAN_ALLOCATION)))
          .addMethod(
            getUploadImageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp>(
                  this, METHODID_UPLOAD_IMAGE)))
          .build();
    }
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static final class ExternalTreatmentPlanAllocationServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentPlanAllocationServiceStub> {
    private ExternalTreatmentPlanAllocationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanAllocationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanAllocationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public void create(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request,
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
     * 更新授权配置
     * </pre>
     */
    public void updatePlanAllocation(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePlanAllocationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void uploadImage(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUploadImageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static final class ExternalTreatmentPlanAllocationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentPlanAllocationServiceBlockingStub> {
    private ExternalTreatmentPlanAllocationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanAllocationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanAllocationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest create(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request) {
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
     * 更新授权配置
     * </pre>
     */
    public com.google.protobuf.Empty updatePlanAllocation(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePlanAllocationMethod(), getCallOptions(), request);
    }

    /**
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp uploadImage(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUploadImageMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 外治方案配置
   * </pre>
   */
  public static final class ExternalTreatmentPlanAllocationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentPlanAllocationServiceFutureStub> {
    private ExternalTreatmentPlanAllocationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanAllocationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanAllocationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest> create(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest request) {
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
     * 更新授权配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updatePlanAllocation(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePlanAllocationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp> uploadImage(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUploadImageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_LIST = 1;
  private static final int METHODID_CHANGE_STATUS = 2;
  private static final int METHODID_UPDATE_PLAN_ALLOCATION = 3;
  private static final int METHODID_UPLOAD_IMAGE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentPlanAllocationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentPlanAllocationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.CreatePlanAllocationRequest) request,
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
        case METHODID_UPDATE_PLAN_ALLOCATION:
          serviceImpl.updatePlanAllocation((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UpdatePlanAllocationRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPLOAD_IMAGE:
          serviceImpl.uploadImage((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageParam) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.UploadImageResp>) responseObserver);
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

  private static abstract class ExternalTreatmentPlanAllocationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentPlanAllocationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentPlanAllocationService");
    }
  }

  private static final class ExternalTreatmentPlanAllocationServiceFileDescriptorSupplier
      extends ExternalTreatmentPlanAllocationServiceBaseDescriptorSupplier {
    ExternalTreatmentPlanAllocationServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentPlanAllocationServiceMethodDescriptorSupplier
      extends ExternalTreatmentPlanAllocationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentPlanAllocationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentPlanAllocationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentPlanAllocationServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getUpdatePlanAllocationMethod())
              .addMethod(getUploadImageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
