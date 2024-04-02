package apollo.prescription;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/prescription/prescription.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PrescriptionServiceGrpc {

  private PrescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.prescription.PrescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo,
      apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse> getCreateUpdatePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePrescription",
      requestType = apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo.class,
      responseType = apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo,
      apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse> getCreateUpdatePrescriptionMethod() {
    io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo, apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse> getCreateUpdatePrescriptionMethod;
    if ((getCreateUpdatePrescriptionMethod = PrescriptionServiceGrpc.getCreateUpdatePrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getCreateUpdatePrescriptionMethod = PrescriptionServiceGrpc.getCreateUpdatePrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getCreateUpdatePrescriptionMethod = getCreateUpdatePrescriptionMethod =
              io.grpc.MethodDescriptor.<apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo, apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("CreateUpdatePrescription"))
              .build();
        }
      }
    }
    return getCreateUpdatePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest,
      apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPrescription",
      requestType = apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest.class,
      responseType = apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest,
      apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod() {
    io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest, apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod;
    if ((getGetPrescriptionMethod = PrescriptionServiceGrpc.getGetPrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetPrescriptionMethod = PrescriptionServiceGrpc.getGetPrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getGetPrescriptionMethod = getGetPrescriptionMethod =
              io.grpc.MethodDescriptor.<apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest, apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetPrescription"))
              .build();
        }
      }
    }
    return getGetPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePrescription",
      requestType = apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod() {
    io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest, com.google.protobuf.Empty> getDeletePrescriptionMethod;
    if ((getDeletePrescriptionMethod = PrescriptionServiceGrpc.getDeletePrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getDeletePrescriptionMethod = PrescriptionServiceGrpc.getDeletePrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getDeletePrescriptionMethod = getDeletePrescriptionMethod =
              io.grpc.MethodDescriptor.<apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("DeletePrescription"))
              .build();
        }
      }
    }
    return getDeletePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest,
      com.google.protobuf.Empty> getCollectPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CollectPrescription",
      requestType = apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest,
      com.google.protobuf.Empty> getCollectPrescriptionMethod() {
    io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest, com.google.protobuf.Empty> getCollectPrescriptionMethod;
    if ((getCollectPrescriptionMethod = PrescriptionServiceGrpc.getCollectPrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getCollectPrescriptionMethod = PrescriptionServiceGrpc.getCollectPrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getCollectPrescriptionMethod = getCollectPrescriptionMethod =
              io.grpc.MethodDescriptor.<apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CollectPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("CollectPrescription"))
              .build();
        }
      }
    }
    return getCollectPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest,
      apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse> getGetCollectedPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCollectedPrescription",
      requestType = apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest.class,
      responseType = apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest,
      apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse> getGetCollectedPrescriptionMethod() {
    io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest, apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse> getGetCollectedPrescriptionMethod;
    if ((getGetCollectedPrescriptionMethod = PrescriptionServiceGrpc.getGetCollectedPrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetCollectedPrescriptionMethod = PrescriptionServiceGrpc.getGetCollectedPrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getGetCollectedPrescriptionMethod = getGetCollectedPrescriptionMethod =
              io.grpc.MethodDescriptor.<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest, apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCollectedPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetCollectedPrescription"))
              .build();
        }
      }
    }
    return getGetCollectedPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest,
      apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse> getGetCompatibilityMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCompatibility",
      requestType = apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest.class,
      responseType = apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest,
      apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse> getGetCompatibilityMethod() {
    io.grpc.MethodDescriptor<apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest, apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse> getGetCompatibilityMethod;
    if ((getGetCompatibilityMethod = PrescriptionServiceGrpc.getGetCompatibilityMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetCompatibilityMethod = PrescriptionServiceGrpc.getGetCompatibilityMethod) == null) {
          PrescriptionServiceGrpc.getGetCompatibilityMethod = getGetCompatibilityMethod =
              io.grpc.MethodDescriptor.<apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest, apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCompatibility"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetCompatibility"))
              .build();
        }
      }
    }
    return getGetCompatibilityMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PrescriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceStub>() {
        @java.lang.Override
        public PrescriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceStub(channel, callOptions);
        }
      };
    return PrescriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PrescriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceBlockingStub>() {
        @java.lang.Override
        public PrescriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return PrescriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PrescriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceFutureStub>() {
        @java.lang.Override
        public PrescriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceFutureStub(channel, callOptions);
        }
      };
    return PrescriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PrescriptionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public void createUpdatePrescription(apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public void getPrescription(apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public void collectPrescription(apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCollectPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public void getCollectedPrescription(apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCollectedPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取所有药材配伍情况
     * </pre>
     */
    public void getCompatibility(apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCompatibilityMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdatePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo,
                apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse>(
                  this, METHODID_CREATE_UPDATE_PRESCRIPTION)))
          .addMethod(
            getGetPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest,
                apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse>(
                  this, METHODID_GET_PRESCRIPTION)))
          .addMethod(
            getDeletePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PRESCRIPTION)))
          .addMethod(
            getCollectPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_COLLECT_PRESCRIPTION)))
          .addMethod(
            getGetCollectedPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest,
                apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse>(
                  this, METHODID_GET_COLLECTED_PRESCRIPTION)))
          .addMethod(
            getGetCompatibilityMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest,
                apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse>(
                  this, METHODID_GET_COMPATIBILITY)))
          .build();
    }
  }

  /**
   */
  public static final class PrescriptionServiceStub extends io.grpc.stub.AbstractAsyncStub<PrescriptionServiceStub> {
    private PrescriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public void createUpdatePrescription(apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public void getPrescription(apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public void collectPrescription(apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCollectPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public void getCollectedPrescription(apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCollectedPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取所有药材配伍情况
     * </pre>
     */
    public void getCompatibility(apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest request,
        io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCompatibilityMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PrescriptionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PrescriptionServiceBlockingStub> {
    private PrescriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse createUpdatePrescription(apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse getPrescription(apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.protobuf.Empty deletePrescription(apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public com.google.protobuf.Empty collectPrescription(apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCollectPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse getCollectedPrescription(apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCollectedPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取所有药材配伍情况
     * </pre>
     */
    public apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse getCompatibility(apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCompatibilityMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PrescriptionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PrescriptionServiceFutureStub> {
    private PrescriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse> createUpdatePrescription(
        apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getPrescription(
        apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePrescription(
        apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> collectPrescription(
        apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCollectPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse> getCollectedPrescription(
        apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCollectedPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取所有药材配伍情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse> getCompatibility(
        apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCompatibilityMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE_PRESCRIPTION = 0;
  private static final int METHODID_GET_PRESCRIPTION = 1;
  private static final int METHODID_DELETE_PRESCRIPTION = 2;
  private static final int METHODID_COLLECT_PRESCRIPTION = 3;
  private static final int METHODID_GET_COLLECTED_PRESCRIPTION = 4;
  private static final int METHODID_GET_COMPATIBILITY = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PrescriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PrescriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE_PRESCRIPTION:
          serviceImpl.createUpdatePrescription((apollo.prescription.PrescriptionOuterClass.PrescriptionBasicAndDrugInfo) request,
              (io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.CreateUpdateResponse>) responseObserver);
          break;
        case METHODID_GET_PRESCRIPTION:
          serviceImpl.getPrescription((apollo.prescription.PrescriptionOuterClass.GetPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetPrescriptionResponse>) responseObserver);
          break;
        case METHODID_DELETE_PRESCRIPTION:
          serviceImpl.deletePrescription((apollo.prescription.PrescriptionOuterClass.DeletePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_COLLECT_PRESCRIPTION:
          serviceImpl.collectPrescription((apollo.prescription.PrescriptionOuterClass.CollectPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_COLLECTED_PRESCRIPTION:
          serviceImpl.getCollectedPrescription((apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetCollectedPrescriptionResponse>) responseObserver);
          break;
        case METHODID_GET_COMPATIBILITY:
          serviceImpl.getCompatibility((apollo.prescription.PrescriptionOuterClass.GetCompatibilityRequest) request,
              (io.grpc.stub.StreamObserver<apollo.prescription.PrescriptionOuterClass.GetCompatibilityResponse>) responseObserver);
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

  private static abstract class PrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PrescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.prescription.PrescriptionOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PrescriptionService");
    }
  }

  private static final class PrescriptionServiceFileDescriptorSupplier
      extends PrescriptionServiceBaseDescriptorSupplier {
    PrescriptionServiceFileDescriptorSupplier() {}
  }

  private static final class PrescriptionServiceMethodDescriptorSupplier
      extends PrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PrescriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PrescriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PrescriptionServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdatePrescriptionMethod())
              .addMethod(getGetPrescriptionMethod())
              .addMethod(getDeletePrescriptionMethod())
              .addMethod(getCollectPrescriptionMethod())
              .addMethod(getGetCollectedPrescriptionMethod())
              .addMethod(getGetCompatibilityMethod())
              .build();
        }
      }
    }
    return result;
  }
}
