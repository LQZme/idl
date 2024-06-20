package apollo.qibo_consultation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 岐伯问诊服务
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/qibo_consultation/qibo_consultation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class QiboConsultationServiceGrpc {

  private QiboConsultationServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.qibo_consultation.QiboConsultationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
      apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse> getConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Consultation",
      requestType = apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest.class,
      responseType = apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
      apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse> getConsultationMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest, apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse> getConsultationMethod;
    if ((getConsultationMethod = QiboConsultationServiceGrpc.getConsultationMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getConsultationMethod = QiboConsultationServiceGrpc.getConsultationMethod) == null) {
          QiboConsultationServiceGrpc.getConsultationMethod = getConsultationMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest, apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Consultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("Consultation"))
              .build();
        }
      }
    }
    return getConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest,
      apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse> getMainSuitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MainSuit",
      requestType = apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest.class,
      responseType = apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest,
      apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse> getMainSuitMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest, apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse> getMainSuitMethod;
    if ((getMainSuitMethod = QiboConsultationServiceGrpc.getMainSuitMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getMainSuitMethod = QiboConsultationServiceGrpc.getMainSuitMethod) == null) {
          QiboConsultationServiceGrpc.getMainSuitMethod = getMainSuitMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest, apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MainSuit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("MainSuit"))
              .build();
        }
      }
    }
    return getMainSuitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getDiagnosisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Diagnosis",
      requestType = apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getDiagnosisMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getDiagnosisMethod;
    if ((getDiagnosisMethod = QiboConsultationServiceGrpc.getDiagnosisMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getDiagnosisMethod = QiboConsultationServiceGrpc.getDiagnosisMethod) == null) {
          QiboConsultationServiceGrpc.getDiagnosisMethod = getDiagnosisMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Diagnosis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("Diagnosis"))
              .build();
        }
      }
    }
    return getDiagnosisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
      apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse> getTreatmentRecommendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TreatmentRecommend",
      requestType = apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest.class,
      responseType = apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
      apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse> getTreatmentRecommendMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest, apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse> getTreatmentRecommendMethod;
    if ((getTreatmentRecommendMethod = QiboConsultationServiceGrpc.getTreatmentRecommendMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getTreatmentRecommendMethod = QiboConsultationServiceGrpc.getTreatmentRecommendMethod) == null) {
          QiboConsultationServiceGrpc.getTreatmentRecommendMethod = getTreatmentRecommendMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest, apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TreatmentRecommend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("TreatmentRecommend"))
              .build();
        }
      }
    }
    return getTreatmentRecommendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord,
      apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord> getFeedbackMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Feedback",
      requestType = apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord.class,
      responseType = apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord,
      apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord> getFeedbackMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord, apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord> getFeedbackMethod;
    if ((getFeedbackMethod = QiboConsultationServiceGrpc.getFeedbackMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getFeedbackMethod = QiboConsultationServiceGrpc.getFeedbackMethod) == null) {
          QiboConsultationServiceGrpc.getFeedbackMethod = getFeedbackMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord, apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Feedback"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("Feedback"))
              .build();
        }
      }
    }
    return getFeedbackMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest,
      apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse> getGetLastChecksMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLastChecks",
      requestType = apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest.class,
      responseType = apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest,
      apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse> getGetLastChecksMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest, apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse> getGetLastChecksMethod;
    if ((getGetLastChecksMethod = QiboConsultationServiceGrpc.getGetLastChecksMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getGetLastChecksMethod = QiboConsultationServiceGrpc.getGetLastChecksMethod) == null) {
          QiboConsultationServiceGrpc.getGetLastChecksMethod = getGetLastChecksMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest, apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLastChecks"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("GetLastChecks"))
              .build();
        }
      }
    }
    return getGetLastChecksMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest,
      apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse> getParticipleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Participle",
      requestType = apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest.class,
      responseType = apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest,
      apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse> getParticipleMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest, apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse> getParticipleMethod;
    if ((getParticipleMethod = QiboConsultationServiceGrpc.getParticipleMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getParticipleMethod = QiboConsultationServiceGrpc.getParticipleMethod) == null) {
          QiboConsultationServiceGrpc.getParticipleMethod = getParticipleMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest, apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Participle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("Participle"))
              .build();
        }
      }
    }
    return getParticipleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest,
      apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse> getChiefComplaintSplitWordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChiefComplaintSplitWord",
      requestType = apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest.class,
      responseType = apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest,
      apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse> getChiefComplaintSplitWordMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest, apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse> getChiefComplaintSplitWordMethod;
    if ((getChiefComplaintSplitWordMethod = QiboConsultationServiceGrpc.getChiefComplaintSplitWordMethod) == null) {
      synchronized (QiboConsultationServiceGrpc.class) {
        if ((getChiefComplaintSplitWordMethod = QiboConsultationServiceGrpc.getChiefComplaintSplitWordMethod) == null) {
          QiboConsultationServiceGrpc.getChiefComplaintSplitWordMethod = getChiefComplaintSplitWordMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest, apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChiefComplaintSplitWord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QiboConsultationServiceMethodDescriptorSupplier("ChiefComplaintSplitWord"))
              .build();
        }
      }
    }
    return getChiefComplaintSplitWordMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static QiboConsultationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QiboConsultationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QiboConsultationServiceStub>() {
        @java.lang.Override
        public QiboConsultationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QiboConsultationServiceStub(channel, callOptions);
        }
      };
    return QiboConsultationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static QiboConsultationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QiboConsultationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QiboConsultationServiceBlockingStub>() {
        @java.lang.Override
        public QiboConsultationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QiboConsultationServiceBlockingStub(channel, callOptions);
        }
      };
    return QiboConsultationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static QiboConsultationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QiboConsultationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QiboConsultationServiceFutureStub>() {
        @java.lang.Override
        public QiboConsultationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QiboConsultationServiceFutureStub(channel, callOptions);
        }
      };
    return QiboConsultationServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 岐伯问诊服务
   * </pre>
   */
  public static abstract class QiboConsultationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 问诊
     * </pre>
     */
    public void consultation(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConsultationMethod(), responseObserver);
    }

    /**
     */
    public void mainSuit(apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMainSuitMethod(), responseObserver);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public void diagnosis(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDiagnosisMethod(), responseObserver);
    }

    /**
     * <pre>
     * 治疗推荐
     * </pre>
     */
    public void treatmentRecommend(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTreatmentRecommendMethod(), responseObserver);
    }

    /**
     * <pre>
     * 点赞/点踩
     * </pre>
     */
    public void feedback(apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFeedbackMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public void getLastChecks(apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLastChecksMethod(), responseObserver);
    }

    /**
     * <pre>
     * 主诉、现病史分词，自己分的
     * </pre>
     */
    public void participle(apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getParticipleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 主诉拆词，算法分的
     * </pre>
     */
    public void chiefComplaintSplitWord(apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChiefComplaintSplitWordMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
                apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse>(
                  this, METHODID_CONSULTATION)))
          .addMethod(
            getMainSuitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest,
                apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse>(
                  this, METHODID_MAIN_SUIT)))
          .addMethod(
            getDiagnosisMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>(
                  this, METHODID_DIAGNOSIS)))
          .addMethod(
            getTreatmentRecommendMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest,
                apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse>(
                  this, METHODID_TREATMENT_RECOMMEND)))
          .addMethod(
            getFeedbackMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord,
                apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord>(
                  this, METHODID_FEEDBACK)))
          .addMethod(
            getGetLastChecksMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest,
                apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse>(
                  this, METHODID_GET_LAST_CHECKS)))
          .addMethod(
            getParticipleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest,
                apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse>(
                  this, METHODID_PARTICIPLE)))
          .addMethod(
            getChiefComplaintSplitWordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest,
                apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse>(
                  this, METHODID_CHIEF_COMPLAINT_SPLIT_WORD)))
          .build();
    }
  }

  /**
   * <pre>
   * 岐伯问诊服务
   * </pre>
   */
  public static final class QiboConsultationServiceStub extends io.grpc.stub.AbstractAsyncStub<QiboConsultationServiceStub> {
    private QiboConsultationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QiboConsultationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QiboConsultationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 问诊
     * </pre>
     */
    public void consultation(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void mainSuit(apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMainSuitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public void diagnosis(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDiagnosisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 治疗推荐
     * </pre>
     */
    public void treatmentRecommend(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTreatmentRecommendMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 点赞/点踩
     * </pre>
     */
    public void feedback(apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFeedbackMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public void getLastChecks(apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLastChecksMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 主诉、现病史分词，自己分的
     * </pre>
     */
    public void participle(apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getParticipleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 主诉拆词，算法分的
     * </pre>
     */
    public void chiefComplaintSplitWord(apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest request,
        io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChiefComplaintSplitWordMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 岐伯问诊服务
   * </pre>
   */
  public static final class QiboConsultationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<QiboConsultationServiceBlockingStub> {
    private QiboConsultationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QiboConsultationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QiboConsultationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 问诊
     * </pre>
     */
    public apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse consultation(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getConsultationMethod(), getCallOptions(), request);
    }

    /**
     */
    public apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse mainSuit(apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMainSuitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse diagnosis(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDiagnosisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 治疗推荐
     * </pre>
     */
    public apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse treatmentRecommend(apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTreatmentRecommendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 点赞/点踩
     * </pre>
     */
    public apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord feedback(apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFeedbackMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse getLastChecks(apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLastChecksMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 主诉、现病史分词，自己分的
     * </pre>
     */
    public apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse participle(apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getParticipleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 主诉拆词，算法分的
     * </pre>
     */
    public apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse chiefComplaintSplitWord(apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChiefComplaintSplitWordMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 岐伯问诊服务
   * </pre>
   */
  public static final class QiboConsultationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<QiboConsultationServiceFutureStub> {
    private QiboConsultationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QiboConsultationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QiboConsultationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 问诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse> consultation(
        apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getConsultationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse> mainSuit(
        apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMainSuitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> diagnosis(
        apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDiagnosisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 治疗推荐
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse> treatmentRecommend(
        apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTreatmentRecommendMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 点赞/点踩
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord> feedback(
        apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFeedbackMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse> getLastChecks(
        apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLastChecksMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 主诉、现病史分词，自己分的
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse> participle(
        apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getParticipleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 主诉拆词，算法分的
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse> chiefComplaintSplitWord(
        apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChiefComplaintSplitWordMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CONSULTATION = 0;
  private static final int METHODID_MAIN_SUIT = 1;
  private static final int METHODID_DIAGNOSIS = 2;
  private static final int METHODID_TREATMENT_RECOMMEND = 3;
  private static final int METHODID_FEEDBACK = 4;
  private static final int METHODID_GET_LAST_CHECKS = 5;
  private static final int METHODID_PARTICIPLE = 6;
  private static final int METHODID_CHIEF_COMPLAINT_SPLIT_WORD = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final QiboConsultationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(QiboConsultationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CONSULTATION:
          serviceImpl.consultation((apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ConsultationResponse>) responseObserver);
          break;
        case METHODID_MAIN_SUIT:
          serviceImpl.mainSuit((apollo.qibo_consultation.QiboConsultationClass.MainSuitRequest) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.MainSuitResponse>) responseObserver);
          break;
        case METHODID_DIAGNOSIS:
          serviceImpl.diagnosis((apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>) responseObserver);
          break;
        case METHODID_TREATMENT_RECOMMEND:
          serviceImpl.treatmentRecommend((apollo.qibo_consultation.QiboConsultationClass.ConsultationRequest) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.TreatmentRecommendResponse>) responseObserver);
          break;
        case METHODID_FEEDBACK:
          serviceImpl.feedback((apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.QiboFeedbackRecord>) responseObserver);
          break;
        case METHODID_GET_LAST_CHECKS:
          serviceImpl.getLastChecks((apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusRequest) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.GetLastChecksStatusResponse>) responseObserver);
          break;
        case METHODID_PARTICIPLE:
          serviceImpl.participle((apollo.qibo_consultation.QiboConsultationClass.ParticipleRequest) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ParticipleResponse>) responseObserver);
          break;
        case METHODID_CHIEF_COMPLAINT_SPLIT_WORD:
          serviceImpl.chiefComplaintSplitWord((apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordRequest) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_consultation.QiboConsultationClass.ChiefComplaintSplitWordResponse>) responseObserver);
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

  private static abstract class QiboConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    QiboConsultationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.qibo_consultation.QiboConsultationClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("QiboConsultationService");
    }
  }

  private static final class QiboConsultationServiceFileDescriptorSupplier
      extends QiboConsultationServiceBaseDescriptorSupplier {
    QiboConsultationServiceFileDescriptorSupplier() {}
  }

  private static final class QiboConsultationServiceMethodDescriptorSupplier
      extends QiboConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    QiboConsultationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (QiboConsultationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new QiboConsultationServiceFileDescriptorSupplier())
              .addMethod(getConsultationMethod())
              .addMethod(getMainSuitMethod())
              .addMethod(getDiagnosisMethod())
              .addMethod(getTreatmentRecommendMethod())
              .addMethod(getFeedbackMethod())
              .addMethod(getGetLastChecksMethod())
              .addMethod(getParticipleMethod())
              .addMethod(getChiefComplaintSplitWordMethod())
              .build();
        }
      }
    }
    return result;
  }
}
