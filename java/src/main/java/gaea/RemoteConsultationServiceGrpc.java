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

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationMechanismsRequest,
      gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getGetConsultationMechanismsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationMechanisms",
      requestType = gaea.RemoteConsultation.GetConsultationMechanismsRequest.class,
      responseType = gaea.RemoteConsultation.RemoteConsultationOrgListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationMechanismsRequest,
      gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getGetConsultationMechanismsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationMechanismsRequest, gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getGetConsultationMechanismsMethod;
    if ((getGetConsultationMechanismsMethod = RemoteConsultationServiceGrpc.getGetConsultationMechanismsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetConsultationMechanismsMethod = RemoteConsultationServiceGrpc.getGetConsultationMechanismsMethod) == null) {
          RemoteConsultationServiceGrpc.getGetConsultationMechanismsMethod = getGetConsultationMechanismsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetConsultationMechanismsRequest, gaea.RemoteConsultation.RemoteConsultationOrgListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationMechanisms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationMechanismsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.RemoteConsultationOrgListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetConsultationMechanisms"))
              .build();
        }
      }
    }
    return getGetConsultationMechanismsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetApplyMechanismsRequest,
      gaea.RemoteConsultation.GetApplyMechanismsResponse> getGetApplyMechanismsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetApplyMechanisms",
      requestType = gaea.RemoteConsultation.GetApplyMechanismsRequest.class,
      responseType = gaea.RemoteConsultation.GetApplyMechanismsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetApplyMechanismsRequest,
      gaea.RemoteConsultation.GetApplyMechanismsResponse> getGetApplyMechanismsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetApplyMechanismsRequest, gaea.RemoteConsultation.GetApplyMechanismsResponse> getGetApplyMechanismsMethod;
    if ((getGetApplyMechanismsMethod = RemoteConsultationServiceGrpc.getGetApplyMechanismsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetApplyMechanismsMethod = RemoteConsultationServiceGrpc.getGetApplyMechanismsMethod) == null) {
          RemoteConsultationServiceGrpc.getGetApplyMechanismsMethod = getGetApplyMechanismsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetApplyMechanismsRequest, gaea.RemoteConsultation.GetApplyMechanismsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetApplyMechanisms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetApplyMechanismsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetApplyMechanismsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetApplyMechanisms"))
              .build();
        }
      }
    }
    return getGetApplyMechanismsMethod;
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
      gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> getPageApplyConsultationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PageApplyConsultations",
      requestType = gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest.class,
      responseType = gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest,
      gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> getPageApplyConsultationsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> getPageApplyConsultationsMethod;
    if ((getPageApplyConsultationsMethod = RemoteConsultationServiceGrpc.getPageApplyConsultationsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getPageApplyConsultationsMethod = RemoteConsultationServiceGrpc.getPageApplyConsultationsMethod) == null) {
          RemoteConsultationServiceGrpc.getPageApplyConsultationsMethod = getPageApplyConsultationsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PageApplyConsultations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("PageApplyConsultations"))
              .build();
        }
      }
    }
    return getPageApplyConsultationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest,
      gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> getPageParticipatingConsultationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PageParticipatingConsultations",
      requestType = gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest.class,
      responseType = gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest,
      gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> getPageParticipatingConsultationsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> getPageParticipatingConsultationsMethod;
    if ((getPageParticipatingConsultationsMethod = RemoteConsultationServiceGrpc.getPageParticipatingConsultationsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getPageParticipatingConsultationsMethod = RemoteConsultationServiceGrpc.getPageParticipatingConsultationsMethod) == null) {
          RemoteConsultationServiceGrpc.getPageParticipatingConsultationsMethod = getPageParticipatingConsultationsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest, gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PageParticipatingConsultations"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("PageParticipatingConsultations"))
              .build();
        }
      }
    }
    return getPageParticipatingConsultationsMethod;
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

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.ExistUnfinishedConsultationRequest,
      gaea.RemoteConsultation.ExistUnfinishedConsultationResponse> getExistUnfinishedConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExistUnfinishedConsultation",
      requestType = gaea.RemoteConsultation.ExistUnfinishedConsultationRequest.class,
      responseType = gaea.RemoteConsultation.ExistUnfinishedConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.ExistUnfinishedConsultationRequest,
      gaea.RemoteConsultation.ExistUnfinishedConsultationResponse> getExistUnfinishedConsultationMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.ExistUnfinishedConsultationRequest, gaea.RemoteConsultation.ExistUnfinishedConsultationResponse> getExistUnfinishedConsultationMethod;
    if ((getExistUnfinishedConsultationMethod = RemoteConsultationServiceGrpc.getExistUnfinishedConsultationMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getExistUnfinishedConsultationMethod = RemoteConsultationServiceGrpc.getExistUnfinishedConsultationMethod) == null) {
          RemoteConsultationServiceGrpc.getExistUnfinishedConsultationMethod = getExistUnfinishedConsultationMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.ExistUnfinishedConsultationRequest, gaea.RemoteConsultation.ExistUnfinishedConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExistUnfinishedConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ExistUnfinishedConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.ExistUnfinishedConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("ExistUnfinishedConsultation"))
              .build();
        }
      }
    }
    return getExistUnfinishedConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.IsSentConsultationSummaryRequest,
      gaea.RemoteConsultation.IsSentConsultationSummaryResponse> getIsSentConsultationSummaryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsSentConsultationSummary",
      requestType = gaea.RemoteConsultation.IsSentConsultationSummaryRequest.class,
      responseType = gaea.RemoteConsultation.IsSentConsultationSummaryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.IsSentConsultationSummaryRequest,
      gaea.RemoteConsultation.IsSentConsultationSummaryResponse> getIsSentConsultationSummaryMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.IsSentConsultationSummaryRequest, gaea.RemoteConsultation.IsSentConsultationSummaryResponse> getIsSentConsultationSummaryMethod;
    if ((getIsSentConsultationSummaryMethod = RemoteConsultationServiceGrpc.getIsSentConsultationSummaryMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getIsSentConsultationSummaryMethod = RemoteConsultationServiceGrpc.getIsSentConsultationSummaryMethod) == null) {
          RemoteConsultationServiceGrpc.getIsSentConsultationSummaryMethod = getIsSentConsultationSummaryMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.IsSentConsultationSummaryRequest, gaea.RemoteConsultation.IsSentConsultationSummaryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsSentConsultationSummary"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.IsSentConsultationSummaryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.IsSentConsultationSummaryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("IsSentConsultationSummary"))
              .build();
        }
      }
    }
    return getIsSentConsultationSummaryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetApplyDoctorsRequest,
      gaea.RemoteConsultation.GetApplyDoctorsResponse> getGetApplyDoctorsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetApplyDoctors",
      requestType = gaea.RemoteConsultation.GetApplyDoctorsRequest.class,
      responseType = gaea.RemoteConsultation.GetApplyDoctorsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetApplyDoctorsRequest,
      gaea.RemoteConsultation.GetApplyDoctorsResponse> getGetApplyDoctorsMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetApplyDoctorsRequest, gaea.RemoteConsultation.GetApplyDoctorsResponse> getGetApplyDoctorsMethod;
    if ((getGetApplyDoctorsMethod = RemoteConsultationServiceGrpc.getGetApplyDoctorsMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetApplyDoctorsMethod = RemoteConsultationServiceGrpc.getGetApplyDoctorsMethod) == null) {
          RemoteConsultationServiceGrpc.getGetApplyDoctorsMethod = getGetApplyDoctorsMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetApplyDoctorsRequest, gaea.RemoteConsultation.GetApplyDoctorsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetApplyDoctors"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetApplyDoctorsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetApplyDoctorsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetApplyDoctors"))
              .build();
        }
      }
    }
    return getGetApplyDoctorsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationBasicInfoRequest,
      gaea.RemoteConsultation.GetConsultationBasicInfoResponse> getGetConsultationBasicInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationBasicInfo",
      requestType = gaea.RemoteConsultation.GetConsultationBasicInfoRequest.class,
      responseType = gaea.RemoteConsultation.GetConsultationBasicInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationBasicInfoRequest,
      gaea.RemoteConsultation.GetConsultationBasicInfoResponse> getGetConsultationBasicInfoMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationBasicInfoRequest, gaea.RemoteConsultation.GetConsultationBasicInfoResponse> getGetConsultationBasicInfoMethod;
    if ((getGetConsultationBasicInfoMethod = RemoteConsultationServiceGrpc.getGetConsultationBasicInfoMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetConsultationBasicInfoMethod = RemoteConsultationServiceGrpc.getGetConsultationBasicInfoMethod) == null) {
          RemoteConsultationServiceGrpc.getGetConsultationBasicInfoMethod = getGetConsultationBasicInfoMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetConsultationBasicInfoRequest, gaea.RemoteConsultation.GetConsultationBasicInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationBasicInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationBasicInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationBasicInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetConsultationBasicInfo"))
              .build();
        }
      }
    }
    return getGetConsultationBasicInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationDetailRequest,
      gaea.RemoteConsultation.GetConsultationDetailResponse> getGetConsultationDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationDetail",
      requestType = gaea.RemoteConsultation.GetConsultationDetailRequest.class,
      responseType = gaea.RemoteConsultation.GetConsultationDetailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationDetailRequest,
      gaea.RemoteConsultation.GetConsultationDetailResponse> getGetConsultationDetailMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationDetailRequest, gaea.RemoteConsultation.GetConsultationDetailResponse> getGetConsultationDetailMethod;
    if ((getGetConsultationDetailMethod = RemoteConsultationServiceGrpc.getGetConsultationDetailMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetConsultationDetailMethod = RemoteConsultationServiceGrpc.getGetConsultationDetailMethod) == null) {
          RemoteConsultationServiceGrpc.getGetConsultationDetailMethod = getGetConsultationDetailMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetConsultationDetailRequest, gaea.RemoteConsultation.GetConsultationDetailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationDetailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetConsultationDetail"))
              .build();
        }
      }
    }
    return getGetConsultationDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest,
      gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse> getGetConsultationInvitationNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationInvitationNotification",
      requestType = gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest.class,
      responseType = gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest,
      gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse> getGetConsultationInvitationNotificationMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest, gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse> getGetConsultationInvitationNotificationMethod;
    if ((getGetConsultationInvitationNotificationMethod = RemoteConsultationServiceGrpc.getGetConsultationInvitationNotificationMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetConsultationInvitationNotificationMethod = RemoteConsultationServiceGrpc.getGetConsultationInvitationNotificationMethod) == null) {
          RemoteConsultationServiceGrpc.getGetConsultationInvitationNotificationMethod = getGetConsultationInvitationNotificationMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest, gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationInvitationNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetConsultationInvitationNotification"))
              .build();
        }
      }
    }
    return getGetConsultationInvitationNotificationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationRecordsNumberRequest,
      gaea.RemoteConsultation.GetConsultationRecordsNumberResponse> getGetConsultationRecordsNumberMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationRecordsNumber",
      requestType = gaea.RemoteConsultation.GetConsultationRecordsNumberRequest.class,
      responseType = gaea.RemoteConsultation.GetConsultationRecordsNumberResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationRecordsNumberRequest,
      gaea.RemoteConsultation.GetConsultationRecordsNumberResponse> getGetConsultationRecordsNumberMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.GetConsultationRecordsNumberRequest, gaea.RemoteConsultation.GetConsultationRecordsNumberResponse> getGetConsultationRecordsNumberMethod;
    if ((getGetConsultationRecordsNumberMethod = RemoteConsultationServiceGrpc.getGetConsultationRecordsNumberMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getGetConsultationRecordsNumberMethod = RemoteConsultationServiceGrpc.getGetConsultationRecordsNumberMethod) == null) {
          RemoteConsultationServiceGrpc.getGetConsultationRecordsNumberMethod = getGetConsultationRecordsNumberMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.GetConsultationRecordsNumberRequest, gaea.RemoteConsultation.GetConsultationRecordsNumberResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationRecordsNumber"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationRecordsNumberRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.GetConsultationRecordsNumberResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("GetConsultationRecordsNumber"))
              .build();
        }
      }
    }
    return getGetConsultationRecordsNumberMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultation.CheckConsultationOnlineRequest,
      gaea.RemoteConsultation.CheckConsultationOnlineResponse> getCheckConsultationOnlineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckConsultationOnline",
      requestType = gaea.RemoteConsultation.CheckConsultationOnlineRequest.class,
      responseType = gaea.RemoteConsultation.CheckConsultationOnlineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultation.CheckConsultationOnlineRequest,
      gaea.RemoteConsultation.CheckConsultationOnlineResponse> getCheckConsultationOnlineMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultation.CheckConsultationOnlineRequest, gaea.RemoteConsultation.CheckConsultationOnlineResponse> getCheckConsultationOnlineMethod;
    if ((getCheckConsultationOnlineMethod = RemoteConsultationServiceGrpc.getCheckConsultationOnlineMethod) == null) {
      synchronized (RemoteConsultationServiceGrpc.class) {
        if ((getCheckConsultationOnlineMethod = RemoteConsultationServiceGrpc.getCheckConsultationOnlineMethod) == null) {
          RemoteConsultationServiceGrpc.getCheckConsultationOnlineMethod = getCheckConsultationOnlineMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultation.CheckConsultationOnlineRequest, gaea.RemoteConsultation.CheckConsultationOnlineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckConsultationOnline"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.CheckConsultationOnlineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultation.CheckConsultationOnlineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationServiceMethodDescriptorSupplier("CheckConsultationOnline"))
              .build();
        }
      }
    }
    return getCheckConsultationOnlineMethod;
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
     * 获取会诊机构列表
     * </pre>
     */
    public void getConsultationMechanisms(gaea.RemoteConsultation.GetConsultationMechanismsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationOrgListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationMechanismsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取申请机构列表
     * </pre>
     */
    public void getApplyMechanisms(gaea.RemoteConsultation.GetApplyMechanismsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetApplyMechanismsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetApplyMechanismsMethod(), responseObserver);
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
    public void pageApplyConsultations(gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPageApplyConsultationsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public void pageParticipatingConsultations(gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPageParticipatingConsultationsMethod(), responseObserver);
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

    /**
     * <pre>
     * 检查是否存在未完成的会诊
     * </pre>
     */
    public void existUnfinishedConsultation(gaea.RemoteConsultation.ExistUnfinishedConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ExistUnfinishedConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExistUnfinishedConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 检查是否已发送会诊小结
     * </pre>
     */
    public void isSentConsultationSummary(gaea.RemoteConsultation.IsSentConsultationSummaryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.IsSentConsultationSummaryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsSentConsultationSummaryMethod(), responseObserver);
    }

    /**
     * <pre>
     * 申请医生列表
     * </pre>
     */
    public void getApplyDoctors(gaea.RemoteConsultation.GetApplyDoctorsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetApplyDoctorsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetApplyDoctorsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 会诊基本信息
     * </pre>
     */
    public void getConsultationBasicInfo(gaea.RemoteConsultation.GetConsultationBasicInfoRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationBasicInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationBasicInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 会诊明细详情
     * </pre>
     */
    public void getConsultationDetail(gaea.RemoteConsultation.GetConsultationDetailRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationDetailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     * 会诊通知弹窗
     * </pre>
     */
    public void getConsultationInvitationNotification(gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationInvitationNotificationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取会诊数
     * </pre>
     */
    public void getConsultationRecordsNumber(gaea.RemoteConsultation.GetConsultationRecordsNumberRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationRecordsNumberResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationRecordsNumberMethod(), responseObserver);
    }

    /**
     * <pre>
     * 校验是否在线
     * </pre>
     */
    public void checkConsultationOnline(gaea.RemoteConsultation.CheckConsultationOnlineRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.CheckConsultationOnlineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckConsultationOnlineMethod(), responseObserver);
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
                gaea.RemoteConsultation.GetConsultationMechanismsRequest,
                gaea.RemoteConsultation.RemoteConsultationOrgListResponse>(
                  this, METHODID_GET_CONSULTATION_MECHANISMS)))
          .addMethod(
            getGetApplyMechanismsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.GetApplyMechanismsRequest,
                gaea.RemoteConsultation.GetApplyMechanismsResponse>(
                  this, METHODID_GET_APPLY_MECHANISMS)))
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
            getPageApplyConsultationsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest,
                gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse>(
                  this, METHODID_PAGE_APPLY_CONSULTATIONS)))
          .addMethod(
            getPageParticipatingConsultationsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest,
                gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse>(
                  this, METHODID_PAGE_PARTICIPATING_CONSULTATIONS)))
          .addMethod(
            getSmsRemindApplyMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.SmsRemindApplyMechanismRequest,
                gaea.RemoteConsultation.SmsRemindApplyMechanismResponse>(
                  this, METHODID_SMS_REMIND_APPLY_MECHANISM)))
          .addMethod(
            getExistUnfinishedConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.ExistUnfinishedConsultationRequest,
                gaea.RemoteConsultation.ExistUnfinishedConsultationResponse>(
                  this, METHODID_EXIST_UNFINISHED_CONSULTATION)))
          .addMethod(
            getIsSentConsultationSummaryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.IsSentConsultationSummaryRequest,
                gaea.RemoteConsultation.IsSentConsultationSummaryResponse>(
                  this, METHODID_IS_SENT_CONSULTATION_SUMMARY)))
          .addMethod(
            getGetApplyDoctorsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.GetApplyDoctorsRequest,
                gaea.RemoteConsultation.GetApplyDoctorsResponse>(
                  this, METHODID_GET_APPLY_DOCTORS)))
          .addMethod(
            getGetConsultationBasicInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.GetConsultationBasicInfoRequest,
                gaea.RemoteConsultation.GetConsultationBasicInfoResponse>(
                  this, METHODID_GET_CONSULTATION_BASIC_INFO)))
          .addMethod(
            getGetConsultationDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.GetConsultationDetailRequest,
                gaea.RemoteConsultation.GetConsultationDetailResponse>(
                  this, METHODID_GET_CONSULTATION_DETAIL)))
          .addMethod(
            getGetConsultationInvitationNotificationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest,
                gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse>(
                  this, METHODID_GET_CONSULTATION_INVITATION_NOTIFICATION)))
          .addMethod(
            getGetConsultationRecordsNumberMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.GetConsultationRecordsNumberRequest,
                gaea.RemoteConsultation.GetConsultationRecordsNumberResponse>(
                  this, METHODID_GET_CONSULTATION_RECORDS_NUMBER)))
          .addMethod(
            getCheckConsultationOnlineMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultation.CheckConsultationOnlineRequest,
                gaea.RemoteConsultation.CheckConsultationOnlineResponse>(
                  this, METHODID_CHECK_CONSULTATION_ONLINE)))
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
     * 获取会诊机构列表
     * </pre>
     */
    public void getConsultationMechanisms(gaea.RemoteConsultation.GetConsultationMechanismsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationOrgListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationMechanismsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取申请机构列表
     * </pre>
     */
    public void getApplyMechanisms(gaea.RemoteConsultation.GetApplyMechanismsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetApplyMechanismsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetApplyMechanismsMethod(), getCallOptions()), request, responseObserver);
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
    public void pageApplyConsultations(gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPageApplyConsultationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public void pageParticipatingConsultations(gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPageParticipatingConsultationsMethod(), getCallOptions()), request, responseObserver);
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

    /**
     * <pre>
     * 检查是否存在未完成的会诊
     * </pre>
     */
    public void existUnfinishedConsultation(gaea.RemoteConsultation.ExistUnfinishedConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ExistUnfinishedConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExistUnfinishedConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 检查是否已发送会诊小结
     * </pre>
     */
    public void isSentConsultationSummary(gaea.RemoteConsultation.IsSentConsultationSummaryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.IsSentConsultationSummaryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsSentConsultationSummaryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 申请医生列表
     * </pre>
     */
    public void getApplyDoctors(gaea.RemoteConsultation.GetApplyDoctorsRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetApplyDoctorsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetApplyDoctorsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 会诊基本信息
     * </pre>
     */
    public void getConsultationBasicInfo(gaea.RemoteConsultation.GetConsultationBasicInfoRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationBasicInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationBasicInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 会诊明细详情
     * </pre>
     */
    public void getConsultationDetail(gaea.RemoteConsultation.GetConsultationDetailRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationDetailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 会诊通知弹窗
     * </pre>
     */
    public void getConsultationInvitationNotification(gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationInvitationNotificationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取会诊数
     * </pre>
     */
    public void getConsultationRecordsNumber(gaea.RemoteConsultation.GetConsultationRecordsNumberRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationRecordsNumberResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationRecordsNumberMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 校验是否在线
     * </pre>
     */
    public void checkConsultationOnline(gaea.RemoteConsultation.CheckConsultationOnlineRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultation.CheckConsultationOnlineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckConsultationOnlineMethod(), getCallOptions()), request, responseObserver);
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
     * 获取会诊机构列表
     * </pre>
     */
    public gaea.RemoteConsultation.RemoteConsultationOrgListResponse getConsultationMechanisms(gaea.RemoteConsultation.GetConsultationMechanismsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationMechanismsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取申请机构列表
     * </pre>
     */
    public gaea.RemoteConsultation.GetApplyMechanismsResponse getApplyMechanisms(gaea.RemoteConsultation.GetApplyMechanismsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetApplyMechanismsMethod(), getCallOptions(), request);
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
    public gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse pageApplyConsultations(gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPageApplyConsultationsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse pageParticipatingConsultations(gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPageParticipatingConsultationsMethod(), getCallOptions(), request);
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

    /**
     * <pre>
     * 检查是否存在未完成的会诊
     * </pre>
     */
    public gaea.RemoteConsultation.ExistUnfinishedConsultationResponse existUnfinishedConsultation(gaea.RemoteConsultation.ExistUnfinishedConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExistUnfinishedConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 检查是否已发送会诊小结
     * </pre>
     */
    public gaea.RemoteConsultation.IsSentConsultationSummaryResponse isSentConsultationSummary(gaea.RemoteConsultation.IsSentConsultationSummaryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsSentConsultationSummaryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 申请医生列表
     * </pre>
     */
    public gaea.RemoteConsultation.GetApplyDoctorsResponse getApplyDoctors(gaea.RemoteConsultation.GetApplyDoctorsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetApplyDoctorsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 会诊基本信息
     * </pre>
     */
    public gaea.RemoteConsultation.GetConsultationBasicInfoResponse getConsultationBasicInfo(gaea.RemoteConsultation.GetConsultationBasicInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationBasicInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 会诊明细详情
     * </pre>
     */
    public gaea.RemoteConsultation.GetConsultationDetailResponse getConsultationDetail(gaea.RemoteConsultation.GetConsultationDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 会诊通知弹窗
     * </pre>
     */
    public gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse getConsultationInvitationNotification(gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationInvitationNotificationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取会诊数
     * </pre>
     */
    public gaea.RemoteConsultation.GetConsultationRecordsNumberResponse getConsultationRecordsNumber(gaea.RemoteConsultation.GetConsultationRecordsNumberRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationRecordsNumberMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 校验是否在线
     * </pre>
     */
    public gaea.RemoteConsultation.CheckConsultationOnlineResponse checkConsultationOnline(gaea.RemoteConsultation.CheckConsultationOnlineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckConsultationOnlineMethod(), getCallOptions(), request);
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
     * 获取会诊机构列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.RemoteConsultationOrgListResponse> getConsultationMechanisms(
        gaea.RemoteConsultation.GetConsultationMechanismsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationMechanismsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取申请机构列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.GetApplyMechanismsResponse> getApplyMechanisms(
        gaea.RemoteConsultation.GetApplyMechanismsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetApplyMechanismsMethod(), getCallOptions()), request);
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
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse> pageApplyConsultations(
        gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPageApplyConsultationsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 会诊参与端--会诊信息列表分页查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse> pageParticipatingConsultations(
        gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPageParticipatingConsultationsMethod(), getCallOptions()), request);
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

    /**
     * <pre>
     * 检查是否存在未完成的会诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.ExistUnfinishedConsultationResponse> existUnfinishedConsultation(
        gaea.RemoteConsultation.ExistUnfinishedConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExistUnfinishedConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 检查是否已发送会诊小结
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.IsSentConsultationSummaryResponse> isSentConsultationSummary(
        gaea.RemoteConsultation.IsSentConsultationSummaryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsSentConsultationSummaryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 申请医生列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.GetApplyDoctorsResponse> getApplyDoctors(
        gaea.RemoteConsultation.GetApplyDoctorsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetApplyDoctorsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 会诊基本信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.GetConsultationBasicInfoResponse> getConsultationBasicInfo(
        gaea.RemoteConsultation.GetConsultationBasicInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationBasicInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 会诊明细详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.GetConsultationDetailResponse> getConsultationDetail(
        gaea.RemoteConsultation.GetConsultationDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 会诊通知弹窗
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse> getConsultationInvitationNotification(
        gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationInvitationNotificationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取会诊数
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.GetConsultationRecordsNumberResponse> getConsultationRecordsNumber(
        gaea.RemoteConsultation.GetConsultationRecordsNumberRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationRecordsNumberMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 校验是否在线
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultation.CheckConsultationOnlineResponse> checkConsultationOnline(
        gaea.RemoteConsultation.CheckConsultationOnlineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckConsultationOnlineMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_APPLY_REMOTE_CONSULTATION = 0;
  private static final int METHODID_GET_CONSULTATION_MECHANISMS = 1;
  private static final int METHODID_GET_APPLY_MECHANISMS = 2;
  private static final int METHODID_GET_MEDICAL_RECORDS = 3;
  private static final int METHODID_REVOKE_REMOTE_CONSULTATION = 4;
  private static final int METHODID_PAGE_APPLY_CONSULTATIONS = 5;
  private static final int METHODID_PAGE_PARTICIPATING_CONSULTATIONS = 6;
  private static final int METHODID_SMS_REMIND_APPLY_MECHANISM = 7;
  private static final int METHODID_EXIST_UNFINISHED_CONSULTATION = 8;
  private static final int METHODID_IS_SENT_CONSULTATION_SUMMARY = 9;
  private static final int METHODID_GET_APPLY_DOCTORS = 10;
  private static final int METHODID_GET_CONSULTATION_BASIC_INFO = 11;
  private static final int METHODID_GET_CONSULTATION_DETAIL = 12;
  private static final int METHODID_GET_CONSULTATION_INVITATION_NOTIFICATION = 13;
  private static final int METHODID_GET_CONSULTATION_RECORDS_NUMBER = 14;
  private static final int METHODID_CHECK_CONSULTATION_ONLINE = 15;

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
          serviceImpl.getConsultationMechanisms((gaea.RemoteConsultation.GetConsultationMechanismsRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RemoteConsultationOrgListResponse>) responseObserver);
          break;
        case METHODID_GET_APPLY_MECHANISMS:
          serviceImpl.getApplyMechanisms((gaea.RemoteConsultation.GetApplyMechanismsRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetApplyMechanismsResponse>) responseObserver);
          break;
        case METHODID_GET_MEDICAL_RECORDS:
          serviceImpl.getMedicalRecords((gaea.RemoteConsultation.GetMedicalRecordsRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetMedicalRecordsResponse>) responseObserver);
          break;
        case METHODID_REVOKE_REMOTE_CONSULTATION:
          serviceImpl.revokeRemoteConsultation((gaea.RemoteConsultation.RevokeRemoteConsultationRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.RevokeRemoteConsultationResponse>) responseObserver);
          break;
        case METHODID_PAGE_APPLY_CONSULTATIONS:
          serviceImpl.pageApplyConsultations((gaea.RemoteConsultation.ApplyRemoteConsultationPageQueryRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ApplyRemoteConsultationPageResponse>) responseObserver);
          break;
        case METHODID_PAGE_PARTICIPATING_CONSULTATIONS:
          serviceImpl.pageParticipatingConsultations((gaea.RemoteConsultation.ParticipatingRemoteConsultationPageQueryRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ParticipatingRemoteConsultationPageResponse>) responseObserver);
          break;
        case METHODID_SMS_REMIND_APPLY_MECHANISM:
          serviceImpl.smsRemindApplyMechanism((gaea.RemoteConsultation.SmsRemindApplyMechanismRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.SmsRemindApplyMechanismResponse>) responseObserver);
          break;
        case METHODID_EXIST_UNFINISHED_CONSULTATION:
          serviceImpl.existUnfinishedConsultation((gaea.RemoteConsultation.ExistUnfinishedConsultationRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.ExistUnfinishedConsultationResponse>) responseObserver);
          break;
        case METHODID_IS_SENT_CONSULTATION_SUMMARY:
          serviceImpl.isSentConsultationSummary((gaea.RemoteConsultation.IsSentConsultationSummaryRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.IsSentConsultationSummaryResponse>) responseObserver);
          break;
        case METHODID_GET_APPLY_DOCTORS:
          serviceImpl.getApplyDoctors((gaea.RemoteConsultation.GetApplyDoctorsRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetApplyDoctorsResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_BASIC_INFO:
          serviceImpl.getConsultationBasicInfo((gaea.RemoteConsultation.GetConsultationBasicInfoRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationBasicInfoResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_DETAIL:
          serviceImpl.getConsultationDetail((gaea.RemoteConsultation.GetConsultationDetailRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationDetailResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_INVITATION_NOTIFICATION:
          serviceImpl.getConsultationInvitationNotification((gaea.RemoteConsultation.GetConsultationInvitationNotificationRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationInvitationNotificationResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_RECORDS_NUMBER:
          serviceImpl.getConsultationRecordsNumber((gaea.RemoteConsultation.GetConsultationRecordsNumberRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.GetConsultationRecordsNumberResponse>) responseObserver);
          break;
        case METHODID_CHECK_CONSULTATION_ONLINE:
          serviceImpl.checkConsultationOnline((gaea.RemoteConsultation.CheckConsultationOnlineRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultation.CheckConsultationOnlineResponse>) responseObserver);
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
              .addMethod(getGetApplyMechanismsMethod())
              .addMethod(getGetMedicalRecordsMethod())
              .addMethod(getRevokeRemoteConsultationMethod())
              .addMethod(getPageApplyConsultationsMethod())
              .addMethod(getPageParticipatingConsultationsMethod())
              .addMethod(getSmsRemindApplyMechanismMethod())
              .addMethod(getExistUnfinishedConsultationMethod())
              .addMethod(getIsSentConsultationSummaryMethod())
              .addMethod(getGetApplyDoctorsMethod())
              .addMethod(getGetConsultationBasicInfoMethod())
              .addMethod(getGetConsultationDetailMethod())
              .addMethod(getGetConsultationInvitationNotificationMethod())
              .addMethod(getGetConsultationRecordsNumberMethod())
              .addMethod(getCheckConsultationOnlineMethod())
              .build();
        }
      }
    }
    return result;
  }
}
