package zeus.zeus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/zeus.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ZeusServiceGrpc {

  private ZeusServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.ZeusService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.zeus.ZeusOuterClass.DiseaseListResponse> getGetDiseaseListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseList",
      requestType = com.google.protobuf.Empty.class,
      responseType = zeus.zeus.ZeusOuterClass.DiseaseListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.zeus.ZeusOuterClass.DiseaseListResponse> getGetDiseaseListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, zeus.zeus.ZeusOuterClass.DiseaseListResponse> getGetDiseaseListMethod;
    if ((getGetDiseaseListMethod = ZeusServiceGrpc.getGetDiseaseListMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetDiseaseListMethod = ZeusServiceGrpc.getGetDiseaseListMethod) == null) {
          ZeusServiceGrpc.getGetDiseaseListMethod = getGetDiseaseListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, zeus.zeus.ZeusOuterClass.DiseaseListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.DiseaseListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetDiseaseList"))
              .build();
        }
      }
    }
    return getGetDiseaseListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Disease,
      zeus.zeus.ZeusOuterClass.ConsultationListResponse> getGetConsultationListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationList",
      requestType = zeus.zeus.ZeusOuterClass.Disease.class,
      responseType = zeus.zeus.ZeusOuterClass.ConsultationListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Disease,
      zeus.zeus.ZeusOuterClass.ConsultationListResponse> getGetConsultationListMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Disease, zeus.zeus.ZeusOuterClass.ConsultationListResponse> getGetConsultationListMethod;
    if ((getGetConsultationListMethod = ZeusServiceGrpc.getGetConsultationListMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetConsultationListMethod = ZeusServiceGrpc.getGetConsultationListMethod) == null) {
          ZeusServiceGrpc.getGetConsultationListMethod = getGetConsultationListMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.Disease, zeus.zeus.ZeusOuterClass.ConsultationListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.Disease.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.ConsultationListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetConsultationList"))
              .build();
        }
      }
    }
    return getGetConsultationListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest,
      zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetDiseaseInfoAndTreatmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseInfoAndTreatmentPlan",
      requestType = zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest,
      zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetDiseaseInfoAndTreatmentPlanMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest, zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetDiseaseInfoAndTreatmentPlanMethod;
    if ((getGetDiseaseInfoAndTreatmentPlanMethod = ZeusServiceGrpc.getGetDiseaseInfoAndTreatmentPlanMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetDiseaseInfoAndTreatmentPlanMethod = ZeusServiceGrpc.getGetDiseaseInfoAndTreatmentPlanMethod) == null) {
          ZeusServiceGrpc.getGetDiseaseInfoAndTreatmentPlanMethod = getGetDiseaseInfoAndTreatmentPlanMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest, zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseInfoAndTreatmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetDiseaseInfoAndTreatmentPlan"))
              .build();
        }
      }
    }
    return getGetDiseaseInfoAndTreatmentPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateVisitRequest,
      zeus.zeus.ZeusOuterClass.Visit> getCreateVisitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateVisit",
      requestType = zeus.zeus.ZeusOuterClass.CreateVisitRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.Visit.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateVisitRequest,
      zeus.zeus.ZeusOuterClass.Visit> getCreateVisitMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateVisitRequest, zeus.zeus.ZeusOuterClass.Visit> getCreateVisitMethod;
    if ((getCreateVisitMethod = ZeusServiceGrpc.getCreateVisitMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getCreateVisitMethod = ZeusServiceGrpc.getCreateVisitMethod) == null) {
          ZeusServiceGrpc.getCreateVisitMethod = getCreateVisitMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.CreateVisitRequest, zeus.zeus.ZeusOuterClass.Visit>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateVisit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.CreateVisitRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.Visit.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("CreateVisit"))
              .build();
        }
      }
    }
    return getCreateVisitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetVisitListRequest,
      zeus.zeus.ZeusOuterClass.GetVisitListResponse> getGetVisitListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetVisitList",
      requestType = zeus.zeus.ZeusOuterClass.GetVisitListRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.GetVisitListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetVisitListRequest,
      zeus.zeus.ZeusOuterClass.GetVisitListResponse> getGetVisitListMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetVisitListRequest, zeus.zeus.ZeusOuterClass.GetVisitListResponse> getGetVisitListMethod;
    if ((getGetVisitListMethod = ZeusServiceGrpc.getGetVisitListMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetVisitListMethod = ZeusServiceGrpc.getGetVisitListMethod) == null) {
          ZeusServiceGrpc.getGetVisitListMethod = getGetVisitListMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.GetVisitListRequest, zeus.zeus.ZeusOuterClass.GetVisitListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetVisitList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetVisitListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetVisitListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetVisitList"))
              .build();
        }
      }
    }
    return getGetVisitListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest,
      com.google.protobuf.Empty> getReceiveOrEndVisitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReceiveOrEndVisit",
      requestType = zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest,
      com.google.protobuf.Empty> getReceiveOrEndVisitMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest, com.google.protobuf.Empty> getReceiveOrEndVisitMethod;
    if ((getReceiveOrEndVisitMethod = ZeusServiceGrpc.getReceiveOrEndVisitMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getReceiveOrEndVisitMethod = ZeusServiceGrpc.getReceiveOrEndVisitMethod) == null) {
          ZeusServiceGrpc.getReceiveOrEndVisitMethod = getReceiveOrEndVisitMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReceiveOrEndVisit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("ReceiveOrEndVisit"))
              .build();
        }
      }
    }
    return getReceiveOrEndVisitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Visit,
      zeus.zeus.ZeusOuterClass.Visit> getUpdateVisitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateVisit",
      requestType = zeus.zeus.ZeusOuterClass.Visit.class,
      responseType = zeus.zeus.ZeusOuterClass.Visit.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Visit,
      zeus.zeus.ZeusOuterClass.Visit> getUpdateVisitMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Visit, zeus.zeus.ZeusOuterClass.Visit> getUpdateVisitMethod;
    if ((getUpdateVisitMethod = ZeusServiceGrpc.getUpdateVisitMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getUpdateVisitMethod = ZeusServiceGrpc.getUpdateVisitMethod) == null) {
          ZeusServiceGrpc.getUpdateVisitMethod = getUpdateVisitMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.Visit, zeus.zeus.ZeusOuterClass.Visit>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateVisit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.Visit.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.Visit.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("UpdateVisit"))
              .build();
        }
      }
    }
    return getUpdateVisitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeleteVisitRequest,
      com.google.protobuf.Empty> getDeleteVisitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteVisit",
      requestType = zeus.zeus.ZeusOuterClass.DeleteVisitRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeleteVisitRequest,
      com.google.protobuf.Empty> getDeleteVisitMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeleteVisitRequest, com.google.protobuf.Empty> getDeleteVisitMethod;
    if ((getDeleteVisitMethod = ZeusServiceGrpc.getDeleteVisitMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getDeleteVisitMethod = ZeusServiceGrpc.getDeleteVisitMethod) == null) {
          ZeusServiceGrpc.getDeleteVisitMethod = getDeleteVisitMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.DeleteVisitRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteVisit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.DeleteVisitRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("DeleteVisit"))
              .build();
        }
      }
    }
    return getDeleteVisitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest,
      com.google.protobuf.Empty> getCreateUpdatePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePrescription",
      requestType = zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest,
      com.google.protobuf.Empty> getCreateUpdatePrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest, com.google.protobuf.Empty> getCreateUpdatePrescriptionMethod;
    if ((getCreateUpdatePrescriptionMethod = ZeusServiceGrpc.getCreateUpdatePrescriptionMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getCreateUpdatePrescriptionMethod = ZeusServiceGrpc.getCreateUpdatePrescriptionMethod) == null) {
          ZeusServiceGrpc.getCreateUpdatePrescriptionMethod = getCreateUpdatePrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("CreateUpdatePrescription"))
              .build();
        }
      }
    }
    return getCreateUpdatePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetPrescriptionRequest,
      zeus.zeus.ZeusOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPrescription",
      requestType = zeus.zeus.ZeusOuterClass.GetPrescriptionRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.GetPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetPrescriptionRequest,
      zeus.zeus.ZeusOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetPrescriptionRequest, zeus.zeus.ZeusOuterClass.GetPrescriptionResponse> getGetPrescriptionMethod;
    if ((getGetPrescriptionMethod = ZeusServiceGrpc.getGetPrescriptionMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetPrescriptionMethod = ZeusServiceGrpc.getGetPrescriptionMethod) == null) {
          ZeusServiceGrpc.getGetPrescriptionMethod = getGetPrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.GetPrescriptionRequest, zeus.zeus.ZeusOuterClass.GetPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetPrescription"))
              .build();
        }
      }
    }
    return getGetPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePrescription",
      requestType = zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest, com.google.protobuf.Empty> getDeletePrescriptionMethod;
    if ((getDeletePrescriptionMethod = ZeusServiceGrpc.getDeletePrescriptionMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getDeletePrescriptionMethod = ZeusServiceGrpc.getDeletePrescriptionMethod) == null) {
          ZeusServiceGrpc.getDeletePrescriptionMethod = getDeletePrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("DeletePrescription"))
              .build();
        }
      }
    }
    return getDeletePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest,
      com.google.protobuf.Empty> getDeletePrescriptionDrugMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePrescriptionDrug",
      requestType = zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest,
      com.google.protobuf.Empty> getDeletePrescriptionDrugMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest, com.google.protobuf.Empty> getDeletePrescriptionDrugMethod;
    if ((getDeletePrescriptionDrugMethod = ZeusServiceGrpc.getDeletePrescriptionDrugMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getDeletePrescriptionDrugMethod = ZeusServiceGrpc.getDeletePrescriptionDrugMethod) == null) {
          ZeusServiceGrpc.getDeletePrescriptionDrugMethod = getDeletePrescriptionDrugMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePrescriptionDrug"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("DeletePrescriptionDrug"))
              .build();
        }
      }
    }
    return getDeletePrescriptionDrugMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ZeusServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusServiceStub>() {
        @java.lang.Override
        public ZeusServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusServiceStub(channel, callOptions);
        }
      };
    return ZeusServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ZeusServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusServiceBlockingStub>() {
        @java.lang.Override
        public ZeusServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusServiceBlockingStub(channel, callOptions);
        }
      };
    return ZeusServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ZeusServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusServiceFutureStub>() {
        @java.lang.Override
        public ZeusServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusServiceFutureStub(channel, callOptions);
        }
      };
    return ZeusServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ZeusServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public void getDiseaseList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.DiseaseListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public void getConsultationList(zeus.zeus.ZeusOuterClass.Disease request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.ConsultationListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public void getDiseaseInfoAndTreatmentPlan(zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseInfoAndTreatmentPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新建就诊
     * </pre>
     */
    public void createVisit(zeus.zeus.ZeusOuterClass.CreateVisitRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.Visit> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateVisitMethod(), responseObserver);
    }

    /**
     * <pre>
     * 就诊列表
     * </pre>
     */
    public void getVisitList(zeus.zeus.ZeusOuterClass.GetVisitListRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetVisitListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetVisitListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 接诊或结束就诊
     * </pre>
     */
    public void receiveOrEndVisit(zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReceiveOrEndVisitMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新就诊信息
     * </pre>
     */
    public void updateVisit(zeus.zeus.ZeusOuterClass.Visit request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.Visit> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateVisitMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除就诊
     * </pre>
     */
    public void deleteVisit(zeus.zeus.ZeusOuterClass.DeleteVisitRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteVisitMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新建/更新处方
     * </pre>
     */
    public void createUpdatePrescription(zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取处方
     * </pre>
     */
    public void getPrescription(zeus.zeus.ZeusOuterClass.GetPrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public void deletePrescriptionDrug(zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePrescriptionDrugMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetDiseaseListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                zeus.zeus.ZeusOuterClass.DiseaseListResponse>(
                  this, METHODID_GET_DISEASE_LIST)))
          .addMethod(
            getGetConsultationListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.Disease,
                zeus.zeus.ZeusOuterClass.ConsultationListResponse>(
                  this, METHODID_GET_CONSULTATION_LIST)))
          .addMethod(
            getGetDiseaseInfoAndTreatmentPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest,
                zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>(
                  this, METHODID_GET_DISEASE_INFO_AND_TREATMENT_PLAN)))
          .addMethod(
            getCreateVisitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.CreateVisitRequest,
                zeus.zeus.ZeusOuterClass.Visit>(
                  this, METHODID_CREATE_VISIT)))
          .addMethod(
            getGetVisitListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.GetVisitListRequest,
                zeus.zeus.ZeusOuterClass.GetVisitListResponse>(
                  this, METHODID_GET_VISIT_LIST)))
          .addMethod(
            getReceiveOrEndVisitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_RECEIVE_OR_END_VISIT)))
          .addMethod(
            getUpdateVisitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.Visit,
                zeus.zeus.ZeusOuterClass.Visit>(
                  this, METHODID_UPDATE_VISIT)))
          .addMethod(
            getDeleteVisitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.DeleteVisitRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_VISIT)))
          .addMethod(
            getCreateUpdatePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_UPDATE_PRESCRIPTION)))
          .addMethod(
            getGetPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.GetPrescriptionRequest,
                zeus.zeus.ZeusOuterClass.GetPrescriptionResponse>(
                  this, METHODID_GET_PRESCRIPTION)))
          .addMethod(
            getDeletePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PRESCRIPTION)))
          .addMethod(
            getDeletePrescriptionDrugMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PRESCRIPTION_DRUG)))
          .build();
    }
  }

  /**
   */
  public static final class ZeusServiceStub extends io.grpc.stub.AbstractAsyncStub<ZeusServiceStub> {
    private ZeusServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public void getDiseaseList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.DiseaseListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public void getConsultationList(zeus.zeus.ZeusOuterClass.Disease request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.ConsultationListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public void getDiseaseInfoAndTreatmentPlan(zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseInfoAndTreatmentPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新建就诊
     * </pre>
     */
    public void createVisit(zeus.zeus.ZeusOuterClass.CreateVisitRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.Visit> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateVisitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 就诊列表
     * </pre>
     */
    public void getVisitList(zeus.zeus.ZeusOuterClass.GetVisitListRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetVisitListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetVisitListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 接诊或结束就诊
     * </pre>
     */
    public void receiveOrEndVisit(zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReceiveOrEndVisitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新就诊信息
     * </pre>
     */
    public void updateVisit(zeus.zeus.ZeusOuterClass.Visit request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.Visit> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateVisitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除就诊
     * </pre>
     */
    public void deleteVisit(zeus.zeus.ZeusOuterClass.DeleteVisitRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteVisitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新建/更新处方
     * </pre>
     */
    public void createUpdatePrescription(zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取处方
     * </pre>
     */
    public void getPrescription(zeus.zeus.ZeusOuterClass.GetPrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public void deletePrescriptionDrug(zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePrescriptionDrugMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ZeusServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ZeusServiceBlockingStub> {
    private ZeusServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.DiseaseListResponse getDiseaseList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.ConsultationListResponse getConsultationList(zeus.zeus.ZeusOuterClass.Disease request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse getDiseaseInfoAndTreatmentPlan(zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseInfoAndTreatmentPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新建就诊
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.Visit createVisit(zeus.zeus.ZeusOuterClass.CreateVisitRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateVisitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 就诊列表
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.GetVisitListResponse getVisitList(zeus.zeus.ZeusOuterClass.GetVisitListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetVisitListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 接诊或结束就诊
     * </pre>
     */
    public com.google.protobuf.Empty receiveOrEndVisit(zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReceiveOrEndVisitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新就诊信息
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.Visit updateVisit(zeus.zeus.ZeusOuterClass.Visit request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateVisitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除就诊
     * </pre>
     */
    public com.google.protobuf.Empty deleteVisit(zeus.zeus.ZeusOuterClass.DeleteVisitRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteVisitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新建/更新处方
     * </pre>
     */
    public com.google.protobuf.Empty createUpdatePrescription(zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取处方
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.GetPrescriptionResponse getPrescription(zeus.zeus.ZeusOuterClass.GetPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.protobuf.Empty deletePrescription(zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public com.google.protobuf.Empty deletePrescriptionDrug(zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePrescriptionDrugMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ZeusServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ZeusServiceFutureStub> {
    private ZeusServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.DiseaseListResponse> getDiseaseList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.ConsultationListResponse> getConsultationList(
        zeus.zeus.ZeusOuterClass.Disease request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getDiseaseInfoAndTreatmentPlan(
        zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseInfoAndTreatmentPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新建就诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.Visit> createVisit(
        zeus.zeus.ZeusOuterClass.CreateVisitRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateVisitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 就诊列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.GetVisitListResponse> getVisitList(
        zeus.zeus.ZeusOuterClass.GetVisitListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetVisitListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 接诊或结束就诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> receiveOrEndVisit(
        zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReceiveOrEndVisitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新就诊信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.Visit> updateVisit(
        zeus.zeus.ZeusOuterClass.Visit request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateVisitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除就诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteVisit(
        zeus.zeus.ZeusOuterClass.DeleteVisitRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteVisitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新建/更新处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUpdatePrescription(
        zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.GetPrescriptionResponse> getPrescription(
        zeus.zeus.ZeusOuterClass.GetPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePrescription(
        zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除某个处方的某药材
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePrescriptionDrug(
        zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePrescriptionDrugMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_DISEASE_LIST = 0;
  private static final int METHODID_GET_CONSULTATION_LIST = 1;
  private static final int METHODID_GET_DISEASE_INFO_AND_TREATMENT_PLAN = 2;
  private static final int METHODID_CREATE_VISIT = 3;
  private static final int METHODID_GET_VISIT_LIST = 4;
  private static final int METHODID_RECEIVE_OR_END_VISIT = 5;
  private static final int METHODID_UPDATE_VISIT = 6;
  private static final int METHODID_DELETE_VISIT = 7;
  private static final int METHODID_CREATE_UPDATE_PRESCRIPTION = 8;
  private static final int METHODID_GET_PRESCRIPTION = 9;
  private static final int METHODID_DELETE_PRESCRIPTION = 10;
  private static final int METHODID_DELETE_PRESCRIPTION_DRUG = 11;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ZeusServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ZeusServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_DISEASE_LIST:
          serviceImpl.getDiseaseList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.DiseaseListResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_LIST:
          serviceImpl.getConsultationList((zeus.zeus.ZeusOuterClass.Disease) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.ConsultationListResponse>) responseObserver);
          break;
        case METHODID_GET_DISEASE_INFO_AND_TREATMENT_PLAN:
          serviceImpl.getDiseaseInfoAndTreatmentPlan((zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>) responseObserver);
          break;
        case METHODID_CREATE_VISIT:
          serviceImpl.createVisit((zeus.zeus.ZeusOuterClass.CreateVisitRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.Visit>) responseObserver);
          break;
        case METHODID_GET_VISIT_LIST:
          serviceImpl.getVisitList((zeus.zeus.ZeusOuterClass.GetVisitListRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetVisitListResponse>) responseObserver);
          break;
        case METHODID_RECEIVE_OR_END_VISIT:
          serviceImpl.receiveOrEndVisit((zeus.zeus.ZeusOuterClass.ReceiveOrEndVisitRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_VISIT:
          serviceImpl.updateVisit((zeus.zeus.ZeusOuterClass.Visit) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.Visit>) responseObserver);
          break;
        case METHODID_DELETE_VISIT:
          serviceImpl.deleteVisit((zeus.zeus.ZeusOuterClass.DeleteVisitRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_PRESCRIPTION:
          serviceImpl.createUpdatePrescription((zeus.zeus.ZeusOuterClass.CreateUpdatePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_PRESCRIPTION:
          serviceImpl.getPrescription((zeus.zeus.ZeusOuterClass.GetPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetPrescriptionResponse>) responseObserver);
          break;
        case METHODID_DELETE_PRESCRIPTION:
          serviceImpl.deletePrescription((zeus.zeus.ZeusOuterClass.DeletePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_PRESCRIPTION_DRUG:
          serviceImpl.deletePrescriptionDrug((zeus.zeus.ZeusOuterClass.DeletePrescriptionDrugRequest) request,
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

  private static abstract class ZeusServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ZeusServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.zeus.ZeusOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ZeusService");
    }
  }

  private static final class ZeusServiceFileDescriptorSupplier
      extends ZeusServiceBaseDescriptorSupplier {
    ZeusServiceFileDescriptorSupplier() {}
  }

  private static final class ZeusServiceMethodDescriptorSupplier
      extends ZeusServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ZeusServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ZeusServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ZeusServiceFileDescriptorSupplier())
              .addMethod(getGetDiseaseListMethod())
              .addMethod(getGetConsultationListMethod())
              .addMethod(getGetDiseaseInfoAndTreatmentPlanMethod())
              .addMethod(getCreateVisitMethod())
              .addMethod(getGetVisitListMethod())
              .addMethod(getReceiveOrEndVisitMethod())
              .addMethod(getUpdateVisitMethod())
              .addMethod(getDeleteVisitMethod())
              .addMethod(getCreateUpdatePrescriptionMethod())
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
