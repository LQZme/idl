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

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest,
      zeus.zeus.ZeusOuterClass.MedicalRecord> getCreateMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateMedicalRecord",
      requestType = zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.MedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest,
      zeus.zeus.ZeusOuterClass.MedicalRecord> getCreateMedicalRecordMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest, zeus.zeus.ZeusOuterClass.MedicalRecord> getCreateMedicalRecordMethod;
    if ((getCreateMedicalRecordMethod = ZeusServiceGrpc.getCreateMedicalRecordMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getCreateMedicalRecordMethod = ZeusServiceGrpc.getCreateMedicalRecordMethod) == null) {
          ZeusServiceGrpc.getCreateMedicalRecordMethod = getCreateMedicalRecordMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest, zeus.zeus.ZeusOuterClass.MedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.MedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("CreateMedicalRecord"))
              .build();
        }
      }
    }
    return getCreateMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest,
      zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse> getGetMedicalRecordListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMedicalRecordList",
      requestType = zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest,
      zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse> getGetMedicalRecordListMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest, zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse> getGetMedicalRecordListMethod;
    if ((getGetMedicalRecordListMethod = ZeusServiceGrpc.getGetMedicalRecordListMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetMedicalRecordListMethod = ZeusServiceGrpc.getGetMedicalRecordListMethod) == null) {
          ZeusServiceGrpc.getGetMedicalRecordListMethod = getGetMedicalRecordListMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest, zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMedicalRecordList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetMedicalRecordList"))
              .build();
        }
      }
    }
    return getGetMedicalRecordListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.MedicalRecord,
      zeus.zeus.ZeusOuterClass.MedicalRecord> getUpdateMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMedicalRecord",
      requestType = zeus.zeus.ZeusOuterClass.MedicalRecord.class,
      responseType = zeus.zeus.ZeusOuterClass.MedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.MedicalRecord,
      zeus.zeus.ZeusOuterClass.MedicalRecord> getUpdateMedicalRecordMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.MedicalRecord, zeus.zeus.ZeusOuterClass.MedicalRecord> getUpdateMedicalRecordMethod;
    if ((getUpdateMedicalRecordMethod = ZeusServiceGrpc.getUpdateMedicalRecordMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getUpdateMedicalRecordMethod = ZeusServiceGrpc.getUpdateMedicalRecordMethod) == null) {
          ZeusServiceGrpc.getUpdateMedicalRecordMethod = getUpdateMedicalRecordMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.MedicalRecord, zeus.zeus.ZeusOuterClass.MedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.MedicalRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.MedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("UpdateMedicalRecord"))
              .build();
        }
      }
    }
    return getUpdateMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest,
      com.google.protobuf.Empty> getDeleteMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteMedicalRecord",
      requestType = zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest,
      com.google.protobuf.Empty> getDeleteMedicalRecordMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest, com.google.protobuf.Empty> getDeleteMedicalRecordMethod;
    if ((getDeleteMedicalRecordMethod = ZeusServiceGrpc.getDeleteMedicalRecordMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getDeleteMedicalRecordMethod = ZeusServiceGrpc.getDeleteMedicalRecordMethod) == null) {
          ZeusServiceGrpc.getDeleteMedicalRecordMethod = getDeleteMedicalRecordMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("DeleteMedicalRecord"))
              .build();
        }
      }
    }
    return getDeleteMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest,
      zeus.zeus.ZeusOuterClass.PrescriptionResponse> getCreatePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreatePrescription",
      requestType = zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.PrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest,
      zeus.zeus.ZeusOuterClass.PrescriptionResponse> getCreatePrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest, zeus.zeus.ZeusOuterClass.PrescriptionResponse> getCreatePrescriptionMethod;
    if ((getCreatePrescriptionMethod = ZeusServiceGrpc.getCreatePrescriptionMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getCreatePrescriptionMethod = ZeusServiceGrpc.getCreatePrescriptionMethod) == null) {
          ZeusServiceGrpc.getCreatePrescriptionMethod = getCreatePrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest, zeus.zeus.ZeusOuterClass.PrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreatePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.PrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("CreatePrescription"))
              .build();
        }
      }
    }
    return getCreatePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.PrescriptionResponse,
      zeus.zeus.ZeusOuterClass.PrescriptionResponse> getUpdatePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePrescription",
      requestType = zeus.zeus.ZeusOuterClass.PrescriptionResponse.class,
      responseType = zeus.zeus.ZeusOuterClass.PrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.PrescriptionResponse,
      zeus.zeus.ZeusOuterClass.PrescriptionResponse> getUpdatePrescriptionMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.PrescriptionResponse, zeus.zeus.ZeusOuterClass.PrescriptionResponse> getUpdatePrescriptionMethod;
    if ((getUpdatePrescriptionMethod = ZeusServiceGrpc.getUpdatePrescriptionMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getUpdatePrescriptionMethod = ZeusServiceGrpc.getUpdatePrescriptionMethod) == null) {
          ZeusServiceGrpc.getUpdatePrescriptionMethod = getUpdatePrescriptionMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.PrescriptionResponse, zeus.zeus.ZeusOuterClass.PrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.PrescriptionResponse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.PrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("UpdatePrescription"))
              .build();
        }
      }
    }
    return getUpdatePrescriptionMethod;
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
     * 新建病历
     * </pre>
     */
    public void createMedicalRecord(zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public void getMedicalRecordList(zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicalRecordListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public void updateMedicalRecord(zeus.zeus.ZeusOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public void deleteMedicalRecord(zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 新建处方
     * </pre>
     */
    public void createPrescription(zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public void updatePrescription(zeus.zeus.ZeusOuterClass.PrescriptionResponse request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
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
            getCreateMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest,
                zeus.zeus.ZeusOuterClass.MedicalRecord>(
                  this, METHODID_CREATE_MEDICAL_RECORD)))
          .addMethod(
            getGetMedicalRecordListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest,
                zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse>(
                  this, METHODID_GET_MEDICAL_RECORD_LIST)))
          .addMethod(
            getUpdateMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.MedicalRecord,
                zeus.zeus.ZeusOuterClass.MedicalRecord>(
                  this, METHODID_UPDATE_MEDICAL_RECORD)))
          .addMethod(
            getDeleteMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_MEDICAL_RECORD)))
          .addMethod(
            getCreatePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest,
                zeus.zeus.ZeusOuterClass.PrescriptionResponse>(
                  this, METHODID_CREATE_PRESCRIPTION)))
          .addMethod(
            getUpdatePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.PrescriptionResponse,
                zeus.zeus.ZeusOuterClass.PrescriptionResponse>(
                  this, METHODID_UPDATE_PRESCRIPTION)))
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
     * 新建病历
     * </pre>
     */
    public void createMedicalRecord(zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public void getMedicalRecordList(zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMedicalRecordListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public void updateMedicalRecord(zeus.zeus.ZeusOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public void deleteMedicalRecord(zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 新建处方
     * </pre>
     */
    public void createPrescription(zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public void updatePrescription(zeus.zeus.ZeusOuterClass.PrescriptionResponse request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.PrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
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
     * 新建病历
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.MedicalRecord createMedicalRecord(zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse getMedicalRecordList(zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicalRecordListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.MedicalRecord updateMedicalRecord(zeus.zeus.ZeusOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public com.google.protobuf.Empty deleteMedicalRecord(zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 新建处方
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.PrescriptionResponse createPrescription(zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.PrescriptionResponse updatePrescription(zeus.zeus.ZeusOuterClass.PrescriptionResponse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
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
     * 新建病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.MedicalRecord> createMedicalRecord(
        zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse> getMedicalRecordList(
        zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMedicalRecordListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.MedicalRecord> updateMedicalRecord(
        zeus.zeus.ZeusOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteMedicalRecord(
        zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 新建处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.PrescriptionResponse> createPrescription(
        zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.PrescriptionResponse> updatePrescription(
        zeus.zeus.ZeusOuterClass.PrescriptionResponse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取病历下的处方列表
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
  private static final int METHODID_CREATE_MEDICAL_RECORD = 3;
  private static final int METHODID_GET_MEDICAL_RECORD_LIST = 4;
  private static final int METHODID_UPDATE_MEDICAL_RECORD = 5;
  private static final int METHODID_DELETE_MEDICAL_RECORD = 6;
  private static final int METHODID_CREATE_PRESCRIPTION = 7;
  private static final int METHODID_UPDATE_PRESCRIPTION = 8;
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
        case METHODID_CREATE_MEDICAL_RECORD:
          serviceImpl.createMedicalRecord((zeus.zeus.ZeusOuterClass.CreateMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.MedicalRecord>) responseObserver);
          break;
        case METHODID_GET_MEDICAL_RECORD_LIST:
          serviceImpl.getMedicalRecordList((zeus.zeus.ZeusOuterClass.GetMedicalRecordListRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetMedicalRecordListResponse>) responseObserver);
          break;
        case METHODID_UPDATE_MEDICAL_RECORD:
          serviceImpl.updateMedicalRecord((zeus.zeus.ZeusOuterClass.MedicalRecord) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.MedicalRecord>) responseObserver);
          break;
        case METHODID_DELETE_MEDICAL_RECORD:
          serviceImpl.deleteMedicalRecord((zeus.zeus.ZeusOuterClass.DeleteMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_PRESCRIPTION:
          serviceImpl.createPrescription((zeus.zeus.ZeusOuterClass.CreatePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.PrescriptionResponse>) responseObserver);
          break;
        case METHODID_UPDATE_PRESCRIPTION:
          serviceImpl.updatePrescription((zeus.zeus.ZeusOuterClass.PrescriptionResponse) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.PrescriptionResponse>) responseObserver);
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
              .addMethod(getCreateMedicalRecordMethod())
              .addMethod(getGetMedicalRecordListMethod())
              .addMethod(getUpdateMedicalRecordMethod())
              .addMethod(getDeleteMedicalRecordMethod())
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
