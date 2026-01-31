package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medical_record.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordServiceGrpc {

  private MedicalRecordServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicalRecordService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MedicalRecord.SubmitReviewRequest,
      gaea.MedicalRecord.SubmitReviewResponse> getSubmitReviewMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubmitReview",
      requestType = gaea.MedicalRecord.SubmitReviewRequest.class,
      responseType = gaea.MedicalRecord.SubmitReviewResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicalRecord.SubmitReviewRequest,
      gaea.MedicalRecord.SubmitReviewResponse> getSubmitReviewMethod() {
    io.grpc.MethodDescriptor<gaea.MedicalRecord.SubmitReviewRequest, gaea.MedicalRecord.SubmitReviewResponse> getSubmitReviewMethod;
    if ((getSubmitReviewMethod = MedicalRecordServiceGrpc.getSubmitReviewMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getSubmitReviewMethod = MedicalRecordServiceGrpc.getSubmitReviewMethod) == null) {
          MedicalRecordServiceGrpc.getSubmitReviewMethod = getSubmitReviewMethod =
              io.grpc.MethodDescriptor.<gaea.MedicalRecord.SubmitReviewRequest, gaea.MedicalRecord.SubmitReviewResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubmitReview"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.SubmitReviewRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.SubmitReviewResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("SubmitReview"))
              .build();
        }
      }
    }
    return getSubmitReviewMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicalRecord.RevokeAuditRequest,
      gaea.MedicalRecord.RevokeAuditResponse> getRevokeAuditMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeAudit",
      requestType = gaea.MedicalRecord.RevokeAuditRequest.class,
      responseType = gaea.MedicalRecord.RevokeAuditResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicalRecord.RevokeAuditRequest,
      gaea.MedicalRecord.RevokeAuditResponse> getRevokeAuditMethod() {
    io.grpc.MethodDescriptor<gaea.MedicalRecord.RevokeAuditRequest, gaea.MedicalRecord.RevokeAuditResponse> getRevokeAuditMethod;
    if ((getRevokeAuditMethod = MedicalRecordServiceGrpc.getRevokeAuditMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getRevokeAuditMethod = MedicalRecordServiceGrpc.getRevokeAuditMethod) == null) {
          MedicalRecordServiceGrpc.getRevokeAuditMethod = getRevokeAuditMethod =
              io.grpc.MethodDescriptor.<gaea.MedicalRecord.RevokeAuditRequest, gaea.MedicalRecord.RevokeAuditResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeAudit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.RevokeAuditRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.RevokeAuditResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("RevokeAudit"))
              .build();
        }
      }
    }
    return getRevokeAuditMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicalRecord.AuditMedicalRecordRequest,
      gaea.MedicalRecord.AuditMedicalRecordResponse> getAuditMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AuditMedicalRecord",
      requestType = gaea.MedicalRecord.AuditMedicalRecordRequest.class,
      responseType = gaea.MedicalRecord.AuditMedicalRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicalRecord.AuditMedicalRecordRequest,
      gaea.MedicalRecord.AuditMedicalRecordResponse> getAuditMedicalRecordMethod() {
    io.grpc.MethodDescriptor<gaea.MedicalRecord.AuditMedicalRecordRequest, gaea.MedicalRecord.AuditMedicalRecordResponse> getAuditMedicalRecordMethod;
    if ((getAuditMedicalRecordMethod = MedicalRecordServiceGrpc.getAuditMedicalRecordMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getAuditMedicalRecordMethod = MedicalRecordServiceGrpc.getAuditMedicalRecordMethod) == null) {
          MedicalRecordServiceGrpc.getAuditMedicalRecordMethod = getAuditMedicalRecordMethod =
              io.grpc.MethodDescriptor.<gaea.MedicalRecord.AuditMedicalRecordRequest, gaea.MedicalRecord.AuditMedicalRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AuditMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.AuditMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.AuditMedicalRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("AuditMedicalRecord"))
              .build();
        }
      }
    }
    return getAuditMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicalRecord.OperationUpstreamPrescriptionRequest,
      gaea.MedicalRecord.OperationUpstreamPrescriptionResponse> getOperationUpstreamPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "operationUpstreamPrescription",
      requestType = gaea.MedicalRecord.OperationUpstreamPrescriptionRequest.class,
      responseType = gaea.MedicalRecord.OperationUpstreamPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicalRecord.OperationUpstreamPrescriptionRequest,
      gaea.MedicalRecord.OperationUpstreamPrescriptionResponse> getOperationUpstreamPrescriptionMethod() {
    io.grpc.MethodDescriptor<gaea.MedicalRecord.OperationUpstreamPrescriptionRequest, gaea.MedicalRecord.OperationUpstreamPrescriptionResponse> getOperationUpstreamPrescriptionMethod;
    if ((getOperationUpstreamPrescriptionMethod = MedicalRecordServiceGrpc.getOperationUpstreamPrescriptionMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getOperationUpstreamPrescriptionMethod = MedicalRecordServiceGrpc.getOperationUpstreamPrescriptionMethod) == null) {
          MedicalRecordServiceGrpc.getOperationUpstreamPrescriptionMethod = getOperationUpstreamPrescriptionMethod =
              io.grpc.MethodDescriptor.<gaea.MedicalRecord.OperationUpstreamPrescriptionRequest, gaea.MedicalRecord.OperationUpstreamPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "operationUpstreamPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.OperationUpstreamPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.OperationUpstreamPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("operationUpstreamPrescription"))
              .build();
        }
      }
    }
    return getOperationUpstreamPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicalRecord.CancelPrescriptionChargeRequest,
      gaea.MedicalRecord.CancelPrescriptionChargeResponse> getCancelPrescriptionChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelPrescriptionCharge",
      requestType = gaea.MedicalRecord.CancelPrescriptionChargeRequest.class,
      responseType = gaea.MedicalRecord.CancelPrescriptionChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicalRecord.CancelPrescriptionChargeRequest,
      gaea.MedicalRecord.CancelPrescriptionChargeResponse> getCancelPrescriptionChargeMethod() {
    io.grpc.MethodDescriptor<gaea.MedicalRecord.CancelPrescriptionChargeRequest, gaea.MedicalRecord.CancelPrescriptionChargeResponse> getCancelPrescriptionChargeMethod;
    if ((getCancelPrescriptionChargeMethod = MedicalRecordServiceGrpc.getCancelPrescriptionChargeMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getCancelPrescriptionChargeMethod = MedicalRecordServiceGrpc.getCancelPrescriptionChargeMethod) == null) {
          MedicalRecordServiceGrpc.getCancelPrescriptionChargeMethod = getCancelPrescriptionChargeMethod =
              io.grpc.MethodDescriptor.<gaea.MedicalRecord.CancelPrescriptionChargeRequest, gaea.MedicalRecord.CancelPrescriptionChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelPrescriptionCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.CancelPrescriptionChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicalRecord.CancelPrescriptionChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("CancelPrescriptionCharge"))
              .build();
        }
      }
    }
    return getCancelPrescriptionChargeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceStub>() {
        @java.lang.Override
        public MedicalRecordServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalRecordServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 提交审核
     * </pre>
     */
    public void submitReview(gaea.MedicalRecord.SubmitReviewRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.SubmitReviewResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubmitReviewMethod(), responseObserver);
    }

    /**
     * <pre>
     * 撤回审核
     * </pre>
     */
    public void revokeAudit(gaea.MedicalRecord.RevokeAuditRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.RevokeAuditResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeAuditMethod(), responseObserver);
    }

    /**
     * <pre>
     * 审核病历处方
     * </pre>
     */
    public void auditMedicalRecord(gaea.MedicalRecord.AuditMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.AuditMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuditMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 操作上游机构处方
     * </pre>
     */
    public void operationUpstreamPrescription(gaea.MedicalRecord.OperationUpstreamPrescriptionRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.OperationUpstreamPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOperationUpstreamPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 结束问诊取消不需要收费的处方订单
     * </pre>
     */
    public void cancelPrescriptionCharge(gaea.MedicalRecord.CancelPrescriptionChargeRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.CancelPrescriptionChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelPrescriptionChargeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSubmitReviewMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicalRecord.SubmitReviewRequest,
                gaea.MedicalRecord.SubmitReviewResponse>(
                  this, METHODID_SUBMIT_REVIEW)))
          .addMethod(
            getRevokeAuditMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicalRecord.RevokeAuditRequest,
                gaea.MedicalRecord.RevokeAuditResponse>(
                  this, METHODID_REVOKE_AUDIT)))
          .addMethod(
            getAuditMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicalRecord.AuditMedicalRecordRequest,
                gaea.MedicalRecord.AuditMedicalRecordResponse>(
                  this, METHODID_AUDIT_MEDICAL_RECORD)))
          .addMethod(
            getOperationUpstreamPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicalRecord.OperationUpstreamPrescriptionRequest,
                gaea.MedicalRecord.OperationUpstreamPrescriptionResponse>(
                  this, METHODID_OPERATION_UPSTREAM_PRESCRIPTION)))
          .addMethod(
            getCancelPrescriptionChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicalRecord.CancelPrescriptionChargeRequest,
                gaea.MedicalRecord.CancelPrescriptionChargeResponse>(
                  this, METHODID_CANCEL_PRESCRIPTION_CHARGE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalRecordServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordServiceStub> {
    private MedicalRecordServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 提交审核
     * </pre>
     */
    public void submitReview(gaea.MedicalRecord.SubmitReviewRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.SubmitReviewResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSubmitReviewMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 撤回审核
     * </pre>
     */
    public void revokeAudit(gaea.MedicalRecord.RevokeAuditRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.RevokeAuditResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeAuditMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 审核病历处方
     * </pre>
     */
    public void auditMedicalRecord(gaea.MedicalRecord.AuditMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.AuditMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuditMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 操作上游机构处方
     * </pre>
     */
    public void operationUpstreamPrescription(gaea.MedicalRecord.OperationUpstreamPrescriptionRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.OperationUpstreamPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOperationUpstreamPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 结束问诊取消不需要收费的处方订单
     * </pre>
     */
    public void cancelPrescriptionCharge(gaea.MedicalRecord.CancelPrescriptionChargeRequest request,
        io.grpc.stub.StreamObserver<gaea.MedicalRecord.CancelPrescriptionChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelPrescriptionChargeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalRecordServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordServiceBlockingStub> {
    private MedicalRecordServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 提交审核
     * </pre>
     */
    public gaea.MedicalRecord.SubmitReviewResponse submitReview(gaea.MedicalRecord.SubmitReviewRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSubmitReviewMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 撤回审核
     * </pre>
     */
    public gaea.MedicalRecord.RevokeAuditResponse revokeAudit(gaea.MedicalRecord.RevokeAuditRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeAuditMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 审核病历处方
     * </pre>
     */
    public gaea.MedicalRecord.AuditMedicalRecordResponse auditMedicalRecord(gaea.MedicalRecord.AuditMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuditMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 操作上游机构处方
     * </pre>
     */
    public gaea.MedicalRecord.OperationUpstreamPrescriptionResponse operationUpstreamPrescription(gaea.MedicalRecord.OperationUpstreamPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOperationUpstreamPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 结束问诊取消不需要收费的处方订单
     * </pre>
     */
    public gaea.MedicalRecord.CancelPrescriptionChargeResponse cancelPrescriptionCharge(gaea.MedicalRecord.CancelPrescriptionChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelPrescriptionChargeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalRecordServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordServiceFutureStub> {
    private MedicalRecordServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 提交审核
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicalRecord.SubmitReviewResponse> submitReview(
        gaea.MedicalRecord.SubmitReviewRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSubmitReviewMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 撤回审核
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicalRecord.RevokeAuditResponse> revokeAudit(
        gaea.MedicalRecord.RevokeAuditRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeAuditMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 审核病历处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicalRecord.AuditMedicalRecordResponse> auditMedicalRecord(
        gaea.MedicalRecord.AuditMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuditMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 操作上游机构处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicalRecord.OperationUpstreamPrescriptionResponse> operationUpstreamPrescription(
        gaea.MedicalRecord.OperationUpstreamPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOperationUpstreamPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 结束问诊取消不需要收费的处方订单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicalRecord.CancelPrescriptionChargeResponse> cancelPrescriptionCharge(
        gaea.MedicalRecord.CancelPrescriptionChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelPrescriptionChargeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SUBMIT_REVIEW = 0;
  private static final int METHODID_REVOKE_AUDIT = 1;
  private static final int METHODID_AUDIT_MEDICAL_RECORD = 2;
  private static final int METHODID_OPERATION_UPSTREAM_PRESCRIPTION = 3;
  private static final int METHODID_CANCEL_PRESCRIPTION_CHARGE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SUBMIT_REVIEW:
          serviceImpl.submitReview((gaea.MedicalRecord.SubmitReviewRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicalRecord.SubmitReviewResponse>) responseObserver);
          break;
        case METHODID_REVOKE_AUDIT:
          serviceImpl.revokeAudit((gaea.MedicalRecord.RevokeAuditRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicalRecord.RevokeAuditResponse>) responseObserver);
          break;
        case METHODID_AUDIT_MEDICAL_RECORD:
          serviceImpl.auditMedicalRecord((gaea.MedicalRecord.AuditMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicalRecord.AuditMedicalRecordResponse>) responseObserver);
          break;
        case METHODID_OPERATION_UPSTREAM_PRESCRIPTION:
          serviceImpl.operationUpstreamPrescription((gaea.MedicalRecord.OperationUpstreamPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicalRecord.OperationUpstreamPrescriptionResponse>) responseObserver);
          break;
        case METHODID_CANCEL_PRESCRIPTION_CHARGE:
          serviceImpl.cancelPrescriptionCharge((gaea.MedicalRecord.CancelPrescriptionChargeRequest) request,
              (io.grpc.stub.StreamObserver<gaea.MedicalRecord.CancelPrescriptionChargeResponse>) responseObserver);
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

  private static abstract class MedicalRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.MedicalRecord.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordService");
    }
  }

  private static final class MedicalRecordServiceFileDescriptorSupplier
      extends MedicalRecordServiceBaseDescriptorSupplier {
    MedicalRecordServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordServiceMethodDescriptorSupplier
      extends MedicalRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordServiceFileDescriptorSupplier())
              .addMethod(getSubmitReviewMethod())
              .addMethod(getRevokeAuditMethod())
              .addMethod(getAuditMedicalRecordMethod())
              .addMethod(getOperationUpstreamPrescriptionMethod())
              .addMethod(getCancelPrescriptionChargeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
