package apollo.assisted_consultation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/assisted_consultation/assisted_consultation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AssistedConsultationServiceGrpc {

  private AssistedConsultationServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.assisted_consultation.AssistedConsultationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse> getGetDiseaseListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseList",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse> getGetDiseaseListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse> getGetDiseaseListMethod;
    if ((getGetDiseaseListMethod = AssistedConsultationServiceGrpc.getGetDiseaseListMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getGetDiseaseListMethod = AssistedConsultationServiceGrpc.getGetDiseaseListMethod) == null) {
          AssistedConsultationServiceGrpc.getGetDiseaseListMethod = getGetDiseaseListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("GetDiseaseList"))
              .build();
        }
      }
    }
    return getGetDiseaseListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.Disease,
      apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse> getGetConsultationListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationList",
      requestType = apollo.assisted_consultation.AssistedConsultationOuterClass.Disease.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.Disease,
      apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse> getGetConsultationListMethod() {
    io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.Disease, apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse> getGetConsultationListMethod;
    if ((getGetConsultationListMethod = AssistedConsultationServiceGrpc.getGetConsultationListMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getGetConsultationListMethod = AssistedConsultationServiceGrpc.getGetConsultationListMethod) == null) {
          AssistedConsultationServiceGrpc.getGetConsultationListMethod = getGetConsultationListMethod =
              io.grpc.MethodDescriptor.<apollo.assisted_consultation.AssistedConsultationOuterClass.Disease, apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.Disease.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("GetConsultationList"))
              .build();
        }
      }
    }
    return getGetConsultationListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse> getGetDiseaseInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseInfo",
      requestType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse> getGetDiseaseInfoMethod() {
    io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse> getGetDiseaseInfoMethod;
    if ((getGetDiseaseInfoMethod = AssistedConsultationServiceGrpc.getGetDiseaseInfoMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getGetDiseaseInfoMethod = AssistedConsultationServiceGrpc.getGetDiseaseInfoMethod) == null) {
          AssistedConsultationServiceGrpc.getGetDiseaseInfoMethod = getGetDiseaseInfoMethod =
              io.grpc.MethodDescriptor.<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("GetDiseaseInfo"))
              .build();
        }
      }
    }
    return getGetDiseaseInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetTreatmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTreatmentPlan",
      requestType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetTreatmentPlanMethod() {
    io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetTreatmentPlanMethod;
    if ((getGetTreatmentPlanMethod = AssistedConsultationServiceGrpc.getGetTreatmentPlanMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getGetTreatmentPlanMethod = AssistedConsultationServiceGrpc.getGetTreatmentPlanMethod) == null) {
          AssistedConsultationServiceGrpc.getGetTreatmentPlanMethod = getGetTreatmentPlanMethod =
              io.grpc.MethodDescriptor.<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTreatmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("GetTreatmentPlan"))
              .build();
        }
      }
    }
    return getGetTreatmentPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getMultipleDiagnosticMergingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MultipleDiagnosticMerging",
      requestType = apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getMultipleDiagnosticMergingMethod() {
    io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getMultipleDiagnosticMergingMethod;
    if ((getMultipleDiagnosticMergingMethod = AssistedConsultationServiceGrpc.getMultipleDiagnosticMergingMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getMultipleDiagnosticMergingMethod = AssistedConsultationServiceGrpc.getMultipleDiagnosticMergingMethod) == null) {
          AssistedConsultationServiceGrpc.getMultipleDiagnosticMergingMethod = getMultipleDiagnosticMergingMethod =
              io.grpc.MethodDescriptor.<apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MultipleDiagnosticMerging"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("MultipleDiagnosticMerging"))
              .build();
        }
      }
    }
    return getMultipleDiagnosticMergingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode,
      apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp> getGetSingleConsultationTreatmentAdviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSingleConsultationTreatmentAdvice",
      requestType = apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode,
      apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp> getGetSingleConsultationTreatmentAdviceMethod() {
    io.grpc.MethodDescriptor<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode, apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp> getGetSingleConsultationTreatmentAdviceMethod;
    if ((getGetSingleConsultationTreatmentAdviceMethod = AssistedConsultationServiceGrpc.getGetSingleConsultationTreatmentAdviceMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getGetSingleConsultationTreatmentAdviceMethod = AssistedConsultationServiceGrpc.getGetSingleConsultationTreatmentAdviceMethod) == null) {
          AssistedConsultationServiceGrpc.getGetSingleConsultationTreatmentAdviceMethod = getGetSingleConsultationTreatmentAdviceMethod =
              io.grpc.MethodDescriptor.<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode, apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSingleConsultationTreatmentAdvice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("GetSingleConsultationTreatmentAdvice"))
              .build();
        }
      }
    }
    return getGetSingleConsultationTreatmentAdviceMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AssistedConsultationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceStub>() {
        @java.lang.Override
        public AssistedConsultationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AssistedConsultationServiceStub(channel, callOptions);
        }
      };
    return AssistedConsultationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AssistedConsultationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceBlockingStub>() {
        @java.lang.Override
        public AssistedConsultationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AssistedConsultationServiceBlockingStub(channel, callOptions);
        }
      };
    return AssistedConsultationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AssistedConsultationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceFutureStub>() {
        @java.lang.Override
        public AssistedConsultationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AssistedConsultationServiceFutureStub(channel, callOptions);
        }
      };
    return AssistedConsultationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AssistedConsultationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public void getDiseaseList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public void getConsultationList(apollo.assisted_consultation.AssistedConsultationOuterClass.Disease request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public void getDiseaseInfo(apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public void getTreatmentPlan(apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTreatmentPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public void multipleDiagnosticMerging(apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMultipleDiagnosticMergingMethod(), responseObserver);
    }

    /**
     * <pre>
     *单纯问诊
     * </pre>
     */
    public void getSingleConsultationTreatmentAdvice(apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSingleConsultationTreatmentAdviceMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetDiseaseListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse>(
                  this, METHODID_GET_DISEASE_LIST)))
          .addMethod(
            getGetConsultationListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.assisted_consultation.AssistedConsultationOuterClass.Disease,
                apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse>(
                  this, METHODID_GET_CONSULTATION_LIST)))
          .addMethod(
            getGetDiseaseInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest,
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse>(
                  this, METHODID_GET_DISEASE_INFO)))
          .addMethod(
            getGetTreatmentPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse,
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>(
                  this, METHODID_GET_TREATMENT_PLAN)))
          .addMethod(
            getMultipleDiagnosticMergingMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest,
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>(
                  this, METHODID_MULTIPLE_DIAGNOSTIC_MERGING)))
          .addMethod(
            getGetSingleConsultationTreatmentAdviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode,
                apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp>(
                  this, METHODID_GET_SINGLE_CONSULTATION_TREATMENT_ADVICE)))
          .build();
    }
  }

  /**
   */
  public static final class AssistedConsultationServiceStub extends io.grpc.stub.AbstractAsyncStub<AssistedConsultationServiceStub> {
    private AssistedConsultationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AssistedConsultationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AssistedConsultationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public void getDiseaseList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public void getConsultationList(apollo.assisted_consultation.AssistedConsultationOuterClass.Disease request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public void getDiseaseInfo(apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public void getTreatmentPlan(apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTreatmentPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public void multipleDiagnosticMerging(apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMultipleDiagnosticMergingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *单纯问诊
     * </pre>
     */
    public void getSingleConsultationTreatmentAdvice(apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSingleConsultationTreatmentAdviceMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AssistedConsultationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AssistedConsultationServiceBlockingStub> {
    private AssistedConsultationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AssistedConsultationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AssistedConsultationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse getDiseaseList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse getConsultationList(apollo.assisted_consultation.AssistedConsultationOuterClass.Disease request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse getDiseaseInfo(apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse getTreatmentPlan(apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTreatmentPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse multipleDiagnosticMerging(apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMultipleDiagnosticMergingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *单纯问诊
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp getSingleConsultationTreatmentAdvice(apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSingleConsultationTreatmentAdviceMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AssistedConsultationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AssistedConsultationServiceFutureStub> {
    private AssistedConsultationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AssistedConsultationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AssistedConsultationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse> getDiseaseList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse> getConsultationList(
        apollo.assisted_consultation.AssistedConsultationOuterClass.Disease request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse> getDiseaseInfo(
        apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getTreatmentPlan(
        apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTreatmentPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> multipleDiagnosticMerging(
        apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMultipleDiagnosticMergingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *单纯问诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp> getSingleConsultationTreatmentAdvice(
        apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSingleConsultationTreatmentAdviceMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_DISEASE_LIST = 0;
  private static final int METHODID_GET_CONSULTATION_LIST = 1;
  private static final int METHODID_GET_DISEASE_INFO = 2;
  private static final int METHODID_GET_TREATMENT_PLAN = 3;
  private static final int METHODID_MULTIPLE_DIAGNOSTIC_MERGING = 4;
  private static final int METHODID_GET_SINGLE_CONSULTATION_TREATMENT_ADVICE = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AssistedConsultationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AssistedConsultationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_DISEASE_LIST:
          serviceImpl.getDiseaseList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.DiseaseListResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_LIST:
          serviceImpl.getConsultationList((apollo.assisted_consultation.AssistedConsultationOuterClass.Disease) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.ConsultationListResponse>) responseObserver);
          break;
        case METHODID_GET_DISEASE_INFO:
          serviceImpl.getDiseaseInfo((apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoRequest) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse>) responseObserver);
          break;
        case METHODID_GET_TREATMENT_PLAN:
          serviceImpl.getTreatmentPlan((apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoResponse) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>) responseObserver);
          break;
        case METHODID_MULTIPLE_DIAGNOSTIC_MERGING:
          serviceImpl.multipleDiagnosticMerging((apollo.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingRequest) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>) responseObserver);
          break;
        case METHODID_GET_SINGLE_CONSULTATION_TREATMENT_ADVICE:
          serviceImpl.getSingleConsultationTreatmentAdvice((apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationCode) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.SingleConsultationResp>) responseObserver);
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

  private static abstract class AssistedConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AssistedConsultationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.assisted_consultation.AssistedConsultationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AssistedConsultationService");
    }
  }

  private static final class AssistedConsultationServiceFileDescriptorSupplier
      extends AssistedConsultationServiceBaseDescriptorSupplier {
    AssistedConsultationServiceFileDescriptorSupplier() {}
  }

  private static final class AssistedConsultationServiceMethodDescriptorSupplier
      extends AssistedConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AssistedConsultationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AssistedConsultationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AssistedConsultationServiceFileDescriptorSupplier())
              .addMethod(getGetDiseaseListMethod())
              .addMethod(getGetConsultationListMethod())
              .addMethod(getGetDiseaseInfoMethod())
              .addMethod(getGetTreatmentPlanMethod())
              .addMethod(getMultipleDiagnosticMergingMethod())
              .addMethod(getGetSingleConsultationTreatmentAdviceMethod())
              .build();
        }
      }
    }
    return result;
  }
}
