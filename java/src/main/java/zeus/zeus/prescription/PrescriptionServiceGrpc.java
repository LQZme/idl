package zeus.prescription;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/prescription/prescription.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PrescriptionServiceGrpc {

  private PrescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.prescription.PrescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest,
      zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> getCreatePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreatePrescription",
      requestType = zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest.class,
      responseType = zeus.prescription.PrescriptionOuterClass.PrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest,
      zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> getCreatePrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest, zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> getCreatePrescriptionMethod;
    if ((getCreatePrescriptionMethod = PrescriptionServiceGrpc.getCreatePrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getCreatePrescriptionMethod = PrescriptionServiceGrpc.getCreatePrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getCreatePrescriptionMethod = getCreatePrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest, zeus.prescription.PrescriptionOuterClass.PrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreatePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.PrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("CreatePrescription"))
              .build();
        }
      }
    }
    return getCreatePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse,
      zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> getUpdatePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePrescription",
      requestType = zeus.prescription.PrescriptionOuterClass.PrescriptionResponse.class,
      responseType = zeus.prescription.PrescriptionOuterClass.PrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse,
      zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> getUpdatePrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse, zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> getUpdatePrescriptionMethod;
    if ((getUpdatePrescriptionMethod = PrescriptionServiceGrpc.getUpdatePrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getUpdatePrescriptionMethod = PrescriptionServiceGrpc.getUpdatePrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getUpdatePrescriptionMethod = getUpdatePrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse, zeus.prescription.PrescriptionOuterClass.PrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.PrescriptionResponse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.PrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("UpdatePrescription"))
              .build();
        }
      }
    }
    return getUpdatePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest,
      zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPrescription",
      requestType = zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest.class,
      responseType = zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest,
      zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest, zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod;
    if ((getGetPrescriptionMethod = PrescriptionServiceGrpc.getGetPrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetPrescriptionMethod = PrescriptionServiceGrpc.getGetPrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getGetPrescriptionMethod = getGetPrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest, zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetPrescription"))
              .build();
        }
      }
    }
    return getGetPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePrescription",
      requestType = zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest, com.google.protobuf.Empty> getDeletePrescriptionMethod;
    if ((getDeletePrescriptionMethod = PrescriptionServiceGrpc.getDeletePrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getDeletePrescriptionMethod = PrescriptionServiceGrpc.getDeletePrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getDeletePrescriptionMethod = getDeletePrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("DeletePrescription"))
              .build();
        }
      }
    }
    return getDeletePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest,
      com.google.protobuf.Empty> getDeletePrescriptionDrugMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePrescriptionDrug",
      requestType = zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest,
      com.google.protobuf.Empty> getDeletePrescriptionDrugMethod() {
    io.grpc.MethodDescriptor<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest, com.google.protobuf.Empty> getDeletePrescriptionDrugMethod;
    if ((getDeletePrescriptionDrugMethod = PrescriptionServiceGrpc.getDeletePrescriptionDrugMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getDeletePrescriptionDrugMethod = PrescriptionServiceGrpc.getDeletePrescriptionDrugMethod) == null) {
          PrescriptionServiceGrpc.getDeletePrescriptionDrugMethod = getDeletePrescriptionDrugMethod =
              io.grpc.MethodDescriptor.<zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePrescriptionDrug"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("DeletePrescriptionDrug"))
              .build();
        }
      }
    }
    return getDeletePrescriptionDrugMethod;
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
     * 新建处方
     * </pre>
     */
    public void createPrescription(zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public void updatePrescription(zeus.prescription.PrescriptionOuterClass.PrescriptionResponse request,
        io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public void getPrescription(zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public void deletePrescriptionDrug(zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePrescriptionDrugMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreatePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest,
                zeus.prescription.PrescriptionOuterClass.PrescriptionResponse>(
                  this, METHODID_CREATE_PRESCRIPTION)))
          .addMethod(
            getUpdatePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.prescription.PrescriptionOuterClass.PrescriptionResponse,
                zeus.prescription.PrescriptionOuterClass.PrescriptionResponse>(
                  this, METHODID_UPDATE_PRESCRIPTION)))
          .addMethod(
            getGetPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest,
                zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse>(
                  this, METHODID_GET_PRESCRIPTION)))
          .addMethod(
            getDeletePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PRESCRIPTION)))
          .addMethod(
            getDeletePrescriptionDrugMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PRESCRIPTION_DRUG)))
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
     * 新建处方
     * </pre>
     */
    public void createPrescription(zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public void updatePrescription(zeus.prescription.PrescriptionOuterClass.PrescriptionResponse request,
        io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public void getPrescription(zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public void deletePrescriptionDrug(zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePrescriptionDrugMethod(), getCallOptions()), request, responseObserver);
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
     * 新建处方
     * </pre>
     */
    public zeus.prescription.PrescriptionOuterClass.PrescriptionResponse createPrescription(zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public zeus.prescription.PrescriptionOuterClass.PrescriptionResponse updatePrescription(zeus.prescription.PrescriptionOuterClass.PrescriptionResponse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse getPrescription(zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.protobuf.Empty deletePrescription(zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public com.google.protobuf.Empty deletePrescriptionDrug(zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePrescriptionDrugMethod(), getCallOptions(), request);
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
     * 新建处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> createPrescription(
        zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse> updatePrescription(
        zeus.prescription.PrescriptionOuterClass.PrescriptionResponse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse> getPrescription(
        zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePrescription(
        zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePrescriptionDrug(
        zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePrescriptionDrugMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_PRESCRIPTION = 0;
  private static final int METHODID_UPDATE_PRESCRIPTION = 1;
  private static final int METHODID_GET_PRESCRIPTION = 2;
  private static final int METHODID_DELETE_PRESCRIPTION = 3;
  private static final int METHODID_DELETE_PRESCRIPTION_DRUG = 4;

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
        case METHODID_CREATE_PRESCRIPTION:
          serviceImpl.createPrescription((zeus.prescription.PrescriptionOuterClass.CreatePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse>) responseObserver);
          break;
        case METHODID_UPDATE_PRESCRIPTION:
          serviceImpl.updatePrescription((zeus.prescription.PrescriptionOuterClass.PrescriptionResponse) request,
              (io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.PrescriptionResponse>) responseObserver);
          break;
        case METHODID_GET_PRESCRIPTION:
          serviceImpl.getPrescription((zeus.prescription.PrescriptionOuterClass.GetPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<zeus.prescription.PrescriptionOuterClass.GetPrescriptionResponse>) responseObserver);
          break;
        case METHODID_DELETE_PRESCRIPTION:
          serviceImpl.deletePrescription((zeus.prescription.PrescriptionOuterClass.DeletePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_PRESCRIPTION_DRUG:
          serviceImpl.deletePrescriptionDrug((zeus.prescription.PrescriptionOuterClass.DeletePrescriptionDrugRequest) request,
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

  private static abstract class PrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PrescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.prescription.PrescriptionOuterClass.getDescriptor();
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
              .addMethod(getCreatePrescriptionMethod())
              .addMethod(getUpdatePrescriptionMethod())
              .addMethod(getGetPrescriptionMethod())
              .addMethod(getDeletePrescriptionMethod())
              .addMethod(getDeletePrescriptionDrugMethod())
              .build();
        }
      }
    }
    return result;
  }
}
