package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/remote_consultation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RemoteConsultationServiceGrpc {

  private RemoteConsultationServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.RemoteConsultationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.RemoteConsultationApplyRequest,
      gaea.RemoteConsultation.RemoteConsultationApplyResponse> getApplyRemoteConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ApplyRemoteConsultation",
      requestType = gaea.RemoteConsultation.RemoteConsultationApplyRequest.class,
      responseType = gaea.RemoteConsultation.RemoteConsultationApplyResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.RemoteConsultationApplyRequest,
      gaea.RemoteConsultation.RemoteConsultationApplyResponse> getApplyRemoteConsultationMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.RemoteConsultationApplyRequest, gaea.RemoteConsultation.RemoteConsultationApplyResponse> getApplyRemoteConsultationMethod;
    if ((getApplyRemoteConsultationMethod = RemoteConsultationServiceGrpc.getApplyRemoteConsultationMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getApplyRemoteConsultationMethod = RemoteConsultationServiceGrpc.getApplyRemoteConsultationMethod) == null) {
          RemoteConsultationServiceGrpc.getApplyRemoteConsultationMethod = getApplyRemoteConsultationMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.RemoteConsultationApplyRequest, gaea.RemoteConsultation.RemoteConsultationApplyResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ApplyRemoteConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.RemoteConsultationApplyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.RemoteConsultationApplyResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("ApplyRemoteConsultation"))
              .build();
        }
      }
    }
    return getApplyRemoteConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.RemoteConsultationOrgListRequest,
      gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getGetConsultationMechanismsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationMechanisms",
      requestType = gaea.RemoteConsultation.RemoteConsultationOrgListRequest.class,
      responseType = gaea.RemoteConsultation.RemoteConsultationOrgListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.RemoteConsultationOrgListRequest,
      gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getGetConsultationMechanismsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.RemoteConsultationOrgListRequest, gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getGetConsultationMechanismsMethod;
    if ((getGetConsultationMechanismsMethod = RemoteConsultationServiceGrpc.getGetConsultationMechanismsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetConsultationMechanismsMethod = RemoteConsultationServiceGrpc.getGetConsultationMechanismsMethod) == null) {
          RemoteConsultationServiceGrpc.getGetConsultationMechanismsMethod = getGetConsultationMechanismsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.RemoteConsultationOrgListRequest, gaea.RemoteConsultation.RemoteConsultationOrgListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationMechanisms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.RemoteConsultationOrgListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.RemoteConsultationOrgListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetConsultationMechanisms"))
              .build();
        }
      }
    }
    return getGetConsultationMechanismsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetMedicalRecordsRequest,
      gaea.RemoteConsultation.GetMedicalRecordsResponse> getGetMedicalRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMedicalRecords",
      requestType = gaea.RemoteConsultation.GetMedicalRecordsRequest.class,
      responseType = gaea.RemoteConsultation.GetMedicalRecordsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetMedicalRecordsRequest,
      gaea.RemoteConsultation.GetMedicalRecordsResponse> getGetMedicalRecordsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetMedicalRecordsRequest, gaea.RemoteConsultation.GetMedicalRecordsResponse> getGetMedicalRecordsMethod;
    if ((getGetMedicalRecordsMethod = RemoteConsultationServiceGrpc.getGetMedicalRecordsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetMedicalRecordsMethod = RemoteConsultationServiceGrpc.getGetMedicalRecordsMethod) == null) {
          RemoteConsultationServiceGrpc.getGetMedicalRecordsMethod = getGetMedicalRecordsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetMedicalRecordsRequest, gaea.RemoteConsultation.GetMedicalRecordsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMedicalRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetMedicalRecordsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetMedicalRecordsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetMedicalRecords"))
              .build();
        }
      }
    }
    return getGetMedicalRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.RevokeRemoteConsultationRequest,
      gaea.RemoteConsultation.RevokeRemoteConsultationResponse> getRevokeRemoteConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeRemoteConsultation",
      requestType = gaea.RemoteConsultation.RevokeRemoteConsultationRequest.class,
      responseType = gaea.RemoteConsultation.RevokeRemoteConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.RevokeRemoteConsultationRequest,
      gaea.RemoteConsultation.RevokeRemoteConsultationResponse> getRevokeRemoteConsultationMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.RevokeRemoteConsultationRequest, gaea.RemoteConsultation.RevokeRemoteConsultationResponse> getRevokeRemoteConsultationMethod;
    if ((getRevokeRemoteConsultationMethod = RemoteConsultationServiceGrpc.getRevokeRemoteConsultationMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getRevokeRemoteConsultationMethod = RemoteConsultationServiceGrpc.getRevokeRemoteConsultationMethod) == null) {
          RemoteConsultationServiceGrpc.getRevokeRemoteConsultationMethod = getRevokeRemoteConsultationMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.RevokeRemoteConsultationRequest, gaea.RemoteConsultation.RevokeRemoteConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeRemoteConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.RevokeRemoteConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.RevokeRemoteConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("RevokeRemoteConsultation"))
              .build();
        }
      }
    }
    return getRevokeRemoteConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest,
      gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> getGetApplyConsultationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetApplyConsultations",
      requestType = gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest.class,
      responseType = gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest,
      gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> getGetApplyConsultationsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> getGetApplyConsultationsMethod;
    if ((getGetApplyConsultationsMethod = RemoteConsultationServiceGrpc.getGetApplyConsultationsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetApplyConsultationsMethod = RemoteConsultationServiceGrpc.getGetApplyConsultationsMethod) == null) {
          RemoteConsultationServiceGrpc.getGetApplyConsultationsMethod = getGetApplyConsultationsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetApplyConsultations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetApplyConsultations"))
              .build();
        }
      }
    }
    return getGetApplyConsultationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest,
      gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> getGetParticipatingConsultationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetParticipatingConsultations",
      requestType = gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest.class,
      responseType = gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest,
      gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> getGetParticipatingConsultationsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> getGetParticipatingConsultationsMethod;
    if ((getGetParticipatingConsultationsMethod = RemoteConsultationServiceGrpc.getGetParticipatingConsultationsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetParticipatingConsultationsMethod = RemoteConsultationServiceGrpc.getGetParticipatingConsultationsMethod) == null) {
          RemoteConsultationServiceGrpc.getGetParticipatingConsultationsMethod = getGetParticipatingConsultationsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetParticipatingConsultations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetParticipatingConsultations"))
              .build();
        }
      }
    }
    return getGetParticipatingConsultationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.SmsRemindApplyMechanismRequest,
      gaea.RemoteConsultation.SmsRemindApplyMechanismResponse> getSmsRemindApplyMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SmsRemindApplyMechanism",
      requestType = gaea.RemoteConsultation.SmsRemindApplyMechanismRequest.class,
      responseType = gaea.RemoteConsultation.SmsRemindApplyMechanismResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.SmsRemindApplyMechanismRequest,
      gaea.RemoteConsultation.SmsRemindApplyMechanismResponse> getSmsRemindApplyMechanismMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.SmsRemindApplyMechanismRequest, gaea.RemoteConsultation.SmsRemindApplyMechanismResponse> getSmsRemindApplyMechanismMethod;
    if ((getSmsRemindApplyMechanismMethod = RemoteConsultationServiceGrpc.getSmsRemindApplyMechanismMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getSmsRemindApplyMechanismMethod = RemoteConsultationServiceGrpc.getSmsRemindApplyMechanismMethod) == null) {
          RemoteConsultationServiceGrpc.getSmsRemindApplyMechanismMethod = getSmsRemindApplyMechanismMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.SmsRemindApplyMechanismRequest, gaea.RemoteConsultation.SmsRemindApplyMechanismResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SmsRemindApplyMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.SmsRemindApplyMechanismRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.SmsRemindApplyMechanismResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("SmsRemindApplyMechanism"))
              .build();
        }
      }
    }
    return getSmsRemindApplyMechanismMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RemoteConsultationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationServiceStub>() {
        @java.lang.Override
        public RemoteConsultationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RemoteConsultationServiceStub(channel, callOptions);
        }
      };
    return RemoteConsultationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RemoteConsultationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationServiceBlockingStub>() {
        @java.lang.Override
        public RemoteConsultationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RemoteConsultationServiceBlockingStub(channel, callOptions);
        }
      };
    return RemoteConsultationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RemoteConsultationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationServiceFutureStub>() {
        @java.lang.Override
        public RemoteConsultationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RemoteConsultationServiceFutureStub(channel, callOptions);
        }
      };
    return RemoteConsultationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RemoteConsultationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 申请会诊
     * </pre>
     */
    public void applyRemoteConsultation(gaea.RemoteConsultation.RemoteConsultationApplyRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationApplyResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getApplyRemoteConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 机构列表（除了自身这个机构本身）
     * </pre>
     */
    public void getConsultationMechanisms(gaea.RemoteConsultation.RemoteConsultationOrgListRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationOrgListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationMechanismsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 就诊记录列表
     * </pre>
     */
    public void getMedicalRecords(gaea.RemoteConsultation.GetMedicalRecordsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetMedicalRecordsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicalRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 撤销会诊
     * </pre>
     */
    public void revokeRemoteConsultation(gaea.RemoteConsultation.RevokeRemoteConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RevokeRemoteConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeRemoteConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 会诊发起端--会诊信息列表分页查询
     * </pre>
     */
    public void getApplyConsultations(gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetApplyConsultationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public void getParticipatingConsultations(gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetParticipatingConsultationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 短信提醒申请机构
     * </pre>
     */
    public void smsRemindApplyMechanism(gaea.RemoteConsultation.SmsRemindApplyMechanismRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.SmsRemindApplyMechanismResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSmsRemindApplyMechanismMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getApplyRemoteConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.RemoteConsultationApplyRequest,
                gaea.RemoteConsultation.RemoteConsultationApplyResponse>(
                  this, METHODID_APPLY_REMOTE_CONSULTATION)))
          .addMethod(
            getGetConsultationMechanismsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.RemoteConsultationOrgListRequest,
                gaea.RemoteConsultation.RemoteConsultationOrgListResponse>(
                  this, METHODID_GET_CONSULTATION_MECHANISMS)))
          .addMethod(
            getGetMedicalRecordsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.GetMedicalRecordsRequest,
                gaea.RemoteConsultation.GetMedicalRecordsResponse>(
                  this, METHODID_GET_MEDICAL_RECORDS)))
          .addMethod(
            getRevokeRemoteConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.RevokeRemoteConsultationRequest,
                gaea.RemoteConsultation.RevokeRemoteConsultationResponse>(
                  this, METHODID_REVOKE_REMOTE_CONSULTATION)))
          .addMethod(
            getGetApplyConsultationsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest,
                gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse>(
                  this, METHODID_GET_APPLY_CONSULTATIONS)))
          .addMethod(
            getGetParticipatingConsultationsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest,
                gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse>(
                  this, METHODID_GET_PARTICIPATING_CONSULTATIONS)))
          .addMethod(
            getSmsRemindApplyMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.SmsRemindApplyMechanismRequest,
                gaea.RemoteConsultation.SmsRemindApplyMechanismResponse>(
                  this, METHODID_SMS_REMIND_APPLY_MECHANISM)))
          .build();
    }
  }

  /**
   */
  public static final class RemoteConsultationServiceStub extends io.grpc.stub.AbstractAsyncStub<RemoteConsultationServiceStub> {
    private RemoteConsultationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RemoteConsultationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RemoteConsultationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 申请会诊
     * </pre>
     */
    public void applyRemoteConsultation(gaea.RemoteConsultation.RemoteConsultationApplyRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationApplyResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getApplyRemoteConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 机构列表（除了自身这个机构本身）
     * </pre>
     */
    public void getConsultationMechanisms(gaea.RemoteConsultation.RemoteConsultationOrgListRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationOrgListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationMechanismsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 就诊记录列表
     * </pre>
     */
    public void getMedicalRecords(gaea.RemoteConsultation.GetMedicalRecordsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetMedicalRecordsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMedicalRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 撤销会诊
     * </pre>
     */
    public void revokeRemoteConsultation(gaea.RemoteConsultation.RevokeRemoteConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RevokeRemoteConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeRemoteConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 会诊发起端--会诊信息列表分页查询
     * </pre>
     */
    public void getApplyConsultations(gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetApplyConsultationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public void getParticipatingConsultations(gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetParticipatingConsultationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 短信提醒申请机构
     * </pre>
     */
    public void smsRemindApplyMechanism(gaea.RemoteConsultation.SmsRemindApplyMechanismRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.SmsRemindApplyMechanismResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSmsRemindApplyMechanismMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RemoteConsultationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RemoteConsultationServiceBlockingStub> {
    private RemoteConsultationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RemoteConsultationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RemoteConsultationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 申请会诊
     * </pre>
     */
    public gaea.RemoteConsultation.RemoteConsultationApplyResponse applyRemoteConsultation(gaea.RemoteConsultation.RemoteConsultationApplyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getApplyRemoteConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 机构列表（除了自身这个机构本身）
     * </pre>
     */
    public gaea.RemoteConsultation.RemoteConsultationOrgListResponse getConsultationMechanisms(gaea.RemoteConsultation.RemoteConsultationOrgListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationMechanismsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 就诊记录列表
     * </pre>
     */
    public gaea.RemoteConsultation.GetMedicalRecordsResponse getMedicalRecords(gaea.RemoteConsultation.GetMedicalRecordsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicalRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 撤销会诊
     * </pre>
     */
    public gaea.RemoteConsultation.RevokeRemoteConsultationResponse revokeRemoteConsultation(gaea.RemoteConsultation.RevokeRemoteConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeRemoteConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 会诊发起端--会诊信息列表分页查询
     * </pre>
     */
    public gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse getApplyConsultations(gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetApplyConsultationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse getParticipatingConsultations(gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetParticipatingConsultationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 短信提醒申请机构
     * </pre>
     */
    public gaea.RemoteConsultation.SmsRemindApplyMechanismResponse smsRemindApplyMechanism(gaea.RemoteConsultation.SmsRemindApplyMechanismRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSmsRemindApplyMechanismMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RemoteConsultationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RemoteConsultationServiceFutureStub> {
    private RemoteConsultationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RemoteConsultationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RemoteConsultationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 申请会诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.RemoteConsultationApplyResponse> applyRemoteConsultation(
        gaea.RemoteConsultation.RemoteConsultationApplyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getApplyRemoteConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 机构列表（除了自身这个机构本身）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getConsultationMechanisms(
        gaea.RemoteConsultation.RemoteConsultationOrgListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationMechanismsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 就诊记录列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.GetMedicalRecordsResponse> getMedicalRecords(
        gaea.RemoteConsultation.GetMedicalRecordsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMedicalRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 撤销会诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.RevokeRemoteConsultationResponse> revokeRemoteConsultation(
        gaea.RemoteConsultation.RevokeRemoteConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeRemoteConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 会诊发起端--会诊信息列表分页查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> getApplyConsultations(
        gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetApplyConsultationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> getParticipatingConsultations(
        gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetParticipatingConsultationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 短信提醒申请机构
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.SmsRemindApplyMechanismResponse> smsRemindApplyMechanism(
        gaea.RemoteConsultation.SmsRemindApplyMechanismRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSmsRemindApplyMechanismMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_APPLY_REMOTE_CONSULTATION = 0;
  private static final int METHODID_GET_CONSULTATION_MECHANISMS = 1;
  private static final int METHODID_GET_MEDICAL_RECORDS = 2;
  private static final int METHODID_REVOKE_REMOTE_CONSULTATION = 3;
  private static final int METHODID_GET_APPLY_CONSULTATIONS = 4;
  private static final int METHODID_GET_PARTICIPATING_CONSULTATIONS = 5;
  private static final int METHODID_SMS_REMIND_APPLY_MECHANISM = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RemoteConsultationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RemoteConsultationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_APPLY_REMOTE_CONSULTATION:
          serviceImpl.applyRemoteConsultation((gaea.RemoteConsultation.RemoteConsultationApplyRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationApplyResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_MECHANISMS:
          serviceImpl.getConsultationMechanisms((gaea.RemoteConsultation.RemoteConsultationOrgListRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationOrgListResponse>) responseObserver);
          break;
        case METHODID_GET_MEDICAL_RECORDS:
          serviceImpl.getMedicalRecords((gaea.RemoteConsultation.GetMedicalRecordsRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetMedicalRecordsResponse>) responseObserver);
          break;
        case METHODID_REVOKE_REMOTE_CONSULTATION:
          serviceImpl.revokeRemoteConsultation((gaea.RemoteConsultation.RevokeRemoteConsultationRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RevokeRemoteConsultationResponse>) responseObserver);
          break;
        case METHODID_GET_APPLY_CONSULTATIONS:
          serviceImpl.getApplyConsultations((gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse>) responseObserver);
          break;
        case METHODID_GET_PARTICIPATING_CONSULTATIONS:
          serviceImpl.getParticipatingConsultations((gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse>) responseObserver);
          break;
        case METHODID_SMS_REMIND_APPLY_MECHANISM:
          serviceImpl.smsRemindApplyMechanism((gaea.RemoteConsultation.SmsRemindApplyMechanismRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.SmsRemindApplyMechanismResponse>) responseObserver);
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

  private static abstract class RemoteConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RemoteConsultationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.RemoteConsultation.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RemoteConsultationService");
    }
  }

  private static final class RemoteConsultationServiceFileDescriptorSupplier
      extends RemoteConsultationServiceBaseDescriptorSupplier {
    RemoteConsultationServiceFileDescriptorSupplier() {}
  }

  private static final class RemoteConsultationServiceMethodDescriptorSupplier
      extends RemoteConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RemoteConsultationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RemoteConsultationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RemoteConsultationServiceFileDescriptorSupplier())
              .addMethod(getApplyRemoteConsultationMethod())
              .addMethod(getGetConsultationMechanismsMethod())
              .addMethod(getGetMedicalRecordsMethod())
              .addMethod(getRevokeRemoteConsultationMethod())
              .addMethod(getGetApplyConsultationsMethod())
              .addMethod(getGetParticipatingConsultationsMethod())
              .addMethod(getSmsRemindApplyMechanismMethod())
              .build();
        }
      }
    }
    return result;
  }
}
