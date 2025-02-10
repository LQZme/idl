package openapiV1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: openapi/v1/openapi.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OpenapiGrpc {

  private OpenapiGrpc() {}

  public static final String SERVICE_NAME = "openapi.v1.Openapi";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AuthRequest,
      openapiV1.OpenapiV1Class.AuthResponse> getAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Auth",
      requestType = openapiV1.OpenapiV1Class.AuthRequest.class,
      responseType = openapiV1.OpenapiV1Class.AuthResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AuthRequest,
      openapiV1.OpenapiV1Class.AuthResponse> getAuthMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AuthRequest, openapiV1.OpenapiV1Class.AuthResponse> getAuthMethod;
    if ((getAuthMethod = OpenapiGrpc.getAuthMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getAuthMethod = OpenapiGrpc.getAuthMethod) == null) {
          OpenapiGrpc.getAuthMethod = getAuthMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.AuthRequest, openapiV1.OpenapiV1Class.AuthResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Auth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.AuthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.AuthResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("Auth"))
              .build();
        }
      }
    }
    return getAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest,
      openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse> getGetAuthCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAuthCode",
      requestType = openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest.class,
      responseType = openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest,
      openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse> getGetAuthCodeMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest, openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse> getGetAuthCodeMethod;
    if ((getGetAuthCodeMethod = OpenapiGrpc.getGetAuthCodeMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetAuthCodeMethod = OpenapiGrpc.getGetAuthCodeMethod) == null) {
          OpenapiGrpc.getGetAuthCodeMethod = getGetAuthCodeMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest, openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAuthCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetAuthCode"))
              .build();
        }
      }
    }
    return getGetAuthCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.CreateOrganizationReq,
      com.google.protobuf.Empty> getCreateOrganizationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateOrganization",
      requestType = openapiV1.OpenapiV1Class.CreateOrganizationReq.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.CreateOrganizationReq,
      com.google.protobuf.Empty> getCreateOrganizationMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.CreateOrganizationReq, com.google.protobuf.Empty> getCreateOrganizationMethod;
    if ((getCreateOrganizationMethod = OpenapiGrpc.getCreateOrganizationMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCreateOrganizationMethod = OpenapiGrpc.getCreateOrganizationMethod) == null) {
          OpenapiGrpc.getCreateOrganizationMethod = getCreateOrganizationMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.CreateOrganizationReq, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateOrganization"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.CreateOrganizationReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CreateOrganization"))
              .build();
        }
      }
    }
    return getCreateOrganizationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.UpdateOrganizationNameReq,
      com.google.protobuf.Empty> getUpdateOrganizationNameMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateOrganizationName",
      requestType = openapiV1.OpenapiV1Class.UpdateOrganizationNameReq.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.UpdateOrganizationNameReq,
      com.google.protobuf.Empty> getUpdateOrganizationNameMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.UpdateOrganizationNameReq, com.google.protobuf.Empty> getUpdateOrganizationNameMethod;
    if ((getUpdateOrganizationNameMethod = OpenapiGrpc.getUpdateOrganizationNameMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getUpdateOrganizationNameMethod = OpenapiGrpc.getUpdateOrganizationNameMethod) == null) {
          OpenapiGrpc.getUpdateOrganizationNameMethod = getUpdateOrganizationNameMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.UpdateOrganizationNameReq, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateOrganizationName"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.UpdateOrganizationNameReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("UpdateOrganizationName"))
              .build();
        }
      }
    }
    return getUpdateOrganizationNameMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getPatientCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientCreate",
      requestType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getPatientCreateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getPatientCreateMethod;
    if ((getPatientCreateMethod = OpenapiGrpc.getPatientCreateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientCreateMethod = OpenapiGrpc.getPatientCreateMethod) == null) {
          OpenapiGrpc.getPatientCreateMethod = getPatientCreateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientCreate"))
              .build();
        }
      }
    }
    return getPatientCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getPatientUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientUpdate",
      requestType = data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getPatientUpdateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getPatientUpdateMethod;
    if ((getPatientUpdateMethod = OpenapiGrpc.getPatientUpdateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientUpdateMethod = OpenapiGrpc.getPatientUpdateMethod) == null) {
          OpenapiGrpc.getPatientUpdateMethod = getPatientUpdateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientUpdate"))
              .build();
        }
      }
    }
    return getPatientUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getPatientGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientGet",
      requestType = data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getPatientGetMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getPatientGetMethod;
    if ((getPatientGetMethod = OpenapiGrpc.getPatientGetMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientGetMethod = OpenapiGrpc.getPatientGetMethod) == null) {
          OpenapiGrpc.getPatientGetMethod = getPatientGetMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientGet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientGet"))
              .build();
        }
      }
    }
    return getPatientGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getPatientListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientList",
      requestType = data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getPatientListMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getPatientListMethod;
    if ((getPatientListMethod = OpenapiGrpc.getPatientListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientListMethod = OpenapiGrpc.getPatientListMethod) == null) {
          OpenapiGrpc.getPatientListMethod = getPatientListMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientList"))
              .build();
        }
      }
    }
    return getPatientListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getPatientMedicalRecordCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordCreate",
      requestType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getPatientMedicalRecordCreateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getPatientMedicalRecordCreateMethod;
    if ((getPatientMedicalRecordCreateMethod = OpenapiGrpc.getPatientMedicalRecordCreateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordCreateMethod = OpenapiGrpc.getPatientMedicalRecordCreateMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordCreateMethod = getPatientMedicalRecordCreateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordCreate"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getPatientMedicalRecordUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordUpdate",
      requestType = data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getPatientMedicalRecordUpdateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getPatientMedicalRecordUpdateMethod;
    if ((getPatientMedicalRecordUpdateMethod = OpenapiGrpc.getPatientMedicalRecordUpdateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordUpdateMethod = OpenapiGrpc.getPatientMedicalRecordUpdateMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordUpdateMethod = getPatientMedicalRecordUpdateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordUpdate"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getPatientMedicalRecordGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordGet",
      requestType = data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getPatientMedicalRecordGetMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getPatientMedicalRecordGetMethod;
    if ((getPatientMedicalRecordGetMethod = OpenapiGrpc.getPatientMedicalRecordGetMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordGetMethod = OpenapiGrpc.getPatientMedicalRecordGetMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordGetMethod = getPatientMedicalRecordGetMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordGet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordGet"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getPatientMedicalRecordListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordList",
      requestType = data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getPatientMedicalRecordListMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getPatientMedicalRecordListMethod;
    if ((getPatientMedicalRecordListMethod = OpenapiGrpc.getPatientMedicalRecordListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordListMethod = OpenapiGrpc.getPatientMedicalRecordListMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordListMethod = getPatientMedicalRecordListMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordList"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest,
      com.google.protobuf.Empty> getMedicalRecordFileMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MedicalRecordFile",
      requestType = zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest,
      com.google.protobuf.Empty> getMedicalRecordFileMethod() {
    io.grpc.MethodDescriptor<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest, com.google.protobuf.Empty> getMedicalRecordFileMethod;
    if ((getMedicalRecordFileMethod = OpenapiGrpc.getMedicalRecordFileMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getMedicalRecordFileMethod = OpenapiGrpc.getMedicalRecordFileMethod) == null) {
          OpenapiGrpc.getMedicalRecordFileMethod = getMedicalRecordFileMethod =
              io.grpc.MethodDescriptor.<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MedicalRecordFile"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("MedicalRecordFile"))
              .build();
        }
      }
    }
    return getMedicalRecordFileMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
      com.google.protobuf.Empty> getUpdateMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMedicalRecord",
      requestType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
      com.google.protobuf.Empty> getUpdateMedicalRecordMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord, com.google.protobuf.Empty> getUpdateMedicalRecordMethod;
    if ((getUpdateMedicalRecordMethod = OpenapiGrpc.getUpdateMedicalRecordMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getUpdateMedicalRecordMethod = OpenapiGrpc.getUpdateMedicalRecordMethod) == null) {
          OpenapiGrpc.getUpdateMedicalRecordMethod = getUpdateMedicalRecordMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("UpdateMedicalRecord"))
              .build();
        }
      }
    }
    return getUpdateMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest,
      apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> getCheckTypeFromMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckTypeFromMechanism",
      requestType = apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest.class,
      responseType = apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest,
      apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> getCheckTypeFromMechanismMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest, apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> getCheckTypeFromMechanismMethod;
    if ((getCheckTypeFromMechanismMethod = OpenapiGrpc.getCheckTypeFromMechanismMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCheckTypeFromMechanismMethod = OpenapiGrpc.getCheckTypeFromMechanismMethod) == null) {
          OpenapiGrpc.getCheckTypeFromMechanismMethod = getCheckTypeFromMechanismMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest, apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckTypeFromMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CheckTypeFromMechanism"))
              .build();
        }
      }
    }
    return getCheckTypeFromMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.report.ReportOuterClass.MechanismCheckReq,
      apollo.report.ReportOuterClass.ListResponse> getCheckReportFromMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckReportFromMechanism",
      requestType = apollo.report.ReportOuterClass.MechanismCheckReq.class,
      responseType = apollo.report.ReportOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.report.ReportOuterClass.MechanismCheckReq,
      apollo.report.ReportOuterClass.ListResponse> getCheckReportFromMechanismMethod() {
    io.grpc.MethodDescriptor<apollo.report.ReportOuterClass.MechanismCheckReq, apollo.report.ReportOuterClass.ListResponse> getCheckReportFromMechanismMethod;
    if ((getCheckReportFromMechanismMethod = OpenapiGrpc.getCheckReportFromMechanismMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCheckReportFromMechanismMethod = OpenapiGrpc.getCheckReportFromMechanismMethod) == null) {
          OpenapiGrpc.getCheckReportFromMechanismMethod = getCheckReportFromMechanismMethod =
              io.grpc.MethodDescriptor.<apollo.report.ReportOuterClass.MechanismCheckReq, apollo.report.ReportOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckReportFromMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.report.ReportOuterClass.MechanismCheckReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.report.ReportOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CheckReportFromMechanism"))
              .build();
        }
      }
    }
    return getCheckReportFromMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> getCreatePatientCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreatePatientCheck",
      requestType = data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest.class,
      responseType = data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> getCreatePatientCheckMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> getCreatePatientCheckMethod;
    if ((getCreatePatientCheckMethod = OpenapiGrpc.getCreatePatientCheckMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCreatePatientCheckMethod = OpenapiGrpc.getCreatePatientCheckMethod) == null) {
          OpenapiGrpc.getCreatePatientCheckMethod = getCreatePatientCheckMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreatePatientCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CreatePatientCheck"))
              .build();
        }
      }
    }
    return getCreatePatientCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckIdStatusRequest,
      device.Check.CheckIdStatusResponse> getCancelPatientCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelPatientCheck",
      requestType = device.Check.CheckIdStatusRequest.class,
      responseType = device.Check.CheckIdStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckIdStatusRequest,
      device.Check.CheckIdStatusResponse> getCancelPatientCheckMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckIdStatusRequest, device.Check.CheckIdStatusResponse> getCancelPatientCheckMethod;
    if ((getCancelPatientCheckMethod = OpenapiGrpc.getCancelPatientCheckMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCancelPatientCheckMethod = OpenapiGrpc.getCancelPatientCheckMethod) == null) {
          OpenapiGrpc.getCancelPatientCheckMethod = getCancelPatientCheckMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckIdStatusRequest, device.Check.CheckIdStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelPatientCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CancelPatientCheck"))
              .build();
        }
      }
    }
    return getCancelPatientCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckIdRequest,
      device.Check.CheckRecordVo> getCheckInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckInfo",
      requestType = device.Check.CheckIdRequest.class,
      responseType = device.Check.CheckRecordVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckIdRequest,
      device.Check.CheckRecordVo> getCheckInfoMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckIdRequest, device.Check.CheckRecordVo> getCheckInfoMethod;
    if ((getCheckInfoMethod = OpenapiGrpc.getCheckInfoMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCheckInfoMethod = OpenapiGrpc.getCheckInfoMethod) == null) {
          OpenapiGrpc.getCheckInfoMethod = getCheckInfoMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckIdRequest, device.Check.CheckRecordVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckRecordVo.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CheckInfo"))
              .build();
        }
      }
    }
    return getCheckInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getCheckListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckList",
      requestType = device.Check.ClinicCheckQueryDtoRequest.class,
      responseType = device.Check.CheckInfoListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getCheckListMethod() {
    io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse> getCheckListMethod;
    if ((getCheckListMethod = OpenapiGrpc.getCheckListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCheckListMethod = OpenapiGrpc.getCheckListMethod) == null) {
          OpenapiGrpc.getCheckListMethod = getCheckListMethod =
              io.grpc.MethodDescriptor.<device.Check.ClinicCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.ClinicCheckQueryDtoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckInfoListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CheckList"))
              .build();
        }
      }
    }
    return getCheckListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest,
      device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryEnableDeviceModelByTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryEnableDeviceModelByType",
      requestType = device.DeviceModel.QueryDeviceModelByTypeRequest.class,
      responseType = device.DeviceModel.QueryDeviceModelByTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest,
      device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryEnableDeviceModelByTypeMethod() {
    io.grpc.MethodDescriptor<device.DeviceModel.QueryDeviceModelByTypeRequest, device.DeviceModel.QueryDeviceModelByTypeResponse> getQueryEnableDeviceModelByTypeMethod;
    if ((getQueryEnableDeviceModelByTypeMethod = OpenapiGrpc.getQueryEnableDeviceModelByTypeMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getQueryEnableDeviceModelByTypeMethod = OpenapiGrpc.getQueryEnableDeviceModelByTypeMethod) == null) {
          OpenapiGrpc.getQueryEnableDeviceModelByTypeMethod = getQueryEnableDeviceModelByTypeMethod =
              io.grpc.MethodDescriptor.<device.DeviceModel.QueryDeviceModelByTypeRequest, device.DeviceModel.QueryDeviceModelByTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryEnableDeviceModelByType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelByTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.DeviceModel.QueryDeviceModelByTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("QueryEnableDeviceModelByType"))
              .build();
        }
      }
    }
    return getQueryEnableDeviceModelByTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest,
      data.medical.InfraredMedicalReportClass.GetListResponse> getGetListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetList",
      requestType = data.medical.InfraredMedicalReportClass.GetListRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest,
      data.medical.InfraredMedicalReportClass.GetListResponse> getGetListMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest, data.medical.InfraredMedicalReportClass.GetListResponse> getGetListMethod;
    if ((getGetListMethod = OpenapiGrpc.getGetListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetListMethod = OpenapiGrpc.getGetListMethod) == null) {
          OpenapiGrpc.getGetListMethod = getGetListMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetListRequest, data.medical.InfraredMedicalReportClass.GetListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetList"))
              .build();
        }
      }
    }
    return getGetListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest,
      data.medical.InfraredCheck.ListInfraredCheckResponse> getInfraredImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InfraredImage",
      requestType = data.medical.InfraredCheck.GetTInfraredCheckRequest.class,
      responseType = data.medical.InfraredCheck.ListInfraredCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest,
      data.medical.InfraredCheck.ListInfraredCheckResponse> getInfraredImageMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest, data.medical.InfraredCheck.ListInfraredCheckResponse> getInfraredImageMethod;
    if ((getInfraredImageMethod = OpenapiGrpc.getInfraredImageMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getInfraredImageMethod = OpenapiGrpc.getInfraredImageMethod) == null) {
          OpenapiGrpc.getInfraredImageMethod = getInfraredImageMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredCheck.GetTInfraredCheckRequest, data.medical.InfraredCheck.ListInfraredCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InfraredImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.GetTInfraredCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.ListInfraredCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("InfraredImage"))
              .build();
        }
      }
    }
    return getInfraredImageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.PatientImage.GetTPatientImageRequest,
      data.medical.PatientImage.TPatientImage> getTPatientImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TPatientImage",
      requestType = data.medical.PatientImage.GetTPatientImageRequest.class,
      responseType = data.medical.PatientImage.TPatientImage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.PatientImage.GetTPatientImageRequest,
      data.medical.PatientImage.TPatientImage> getTPatientImageMethod() {
    io.grpc.MethodDescriptor<data.medical.PatientImage.GetTPatientImageRequest, data.medical.PatientImage.TPatientImage> getTPatientImageMethod;
    if ((getTPatientImageMethod = OpenapiGrpc.getTPatientImageMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getTPatientImageMethod = OpenapiGrpc.getTPatientImageMethod) == null) {
          OpenapiGrpc.getTPatientImageMethod = getTPatientImageMethod =
              io.grpc.MethodDescriptor.<data.medical.PatientImage.GetTPatientImageRequest, data.medical.PatientImage.TPatientImage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TPatientImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.GetTPatientImageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.TPatientImage.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("TPatientImage"))
              .build();
        }
      }
    }
    return getTPatientImageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTAlgoRecord",
      requestType = data.medical.AlgoRecord.GetTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.TAlgoRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest, data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod;
    if ((getGetTAlgoRecordMethod = OpenapiGrpc.getGetTAlgoRecordMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetTAlgoRecordMethod = OpenapiGrpc.getGetTAlgoRecordMethod) == null) {
          OpenapiGrpc.getGetTAlgoRecordMethod = getGetTAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.GetTAlgoRecordRequest, data.medical.AlgoRecord.TAlgoRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.GetTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.TAlgoRecord.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetTAlgoRecord"))
              .build();
        }
      }
    }
    return getGetTAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
      openapiV1.OpenapiV1Class.InfraredDetectionReportListResp> getGetInfraredDetectionReportByOutpatientNoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInfraredDetectionReportByOutpatientNo",
      requestType = apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest.class,
      responseType = openapiV1.OpenapiV1Class.InfraredDetectionReportListResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
      openapiV1.OpenapiV1Class.InfraredDetectionReportListResp> getGetInfraredDetectionReportByOutpatientNoMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest, openapiV1.OpenapiV1Class.InfraredDetectionReportListResp> getGetInfraredDetectionReportByOutpatientNoMethod;
    if ((getGetInfraredDetectionReportByOutpatientNoMethod = OpenapiGrpc.getGetInfraredDetectionReportByOutpatientNoMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetInfraredDetectionReportByOutpatientNoMethod = OpenapiGrpc.getGetInfraredDetectionReportByOutpatientNoMethod) == null) {
          OpenapiGrpc.getGetInfraredDetectionReportByOutpatientNoMethod = getGetInfraredDetectionReportByOutpatientNoMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest, openapiV1.OpenapiV1Class.InfraredDetectionReportListResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInfraredDetectionReportByOutpatientNo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.InfraredDetectionReportListResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetInfraredDetectionReportByOutpatientNo"))
              .build();
        }
      }
    }
    return getGetInfraredDetectionReportByOutpatientNoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp> getGetTAlgoRecordDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTAlgoRecordData",
      requestType = data.medical.AlgoRecord.GetTAlgoRecordRequest.class,
      responseType = openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp> getGetTAlgoRecordDataMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest, openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp> getGetTAlgoRecordDataMethod;
    if ((getGetTAlgoRecordDataMethod = OpenapiGrpc.getGetTAlgoRecordDataMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetTAlgoRecordDataMethod = OpenapiGrpc.getGetTAlgoRecordDataMethod) == null) {
          OpenapiGrpc.getGetTAlgoRecordDataMethod = getGetTAlgoRecordDataMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.GetTAlgoRecordRequest, openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTAlgoRecordData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.GetTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetTAlgoRecordData"))
              .build();
        }
      }
    }
    return getGetTAlgoRecordDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getExternalTreatmentPlanTypeGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanTypeGet",
      requestType = com.google.protobuf.Empty.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getExternalTreatmentPlanTypeGetMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getExternalTreatmentPlanTypeGetMethod;
    if ((getExternalTreatmentPlanTypeGetMethod = OpenapiGrpc.getExternalTreatmentPlanTypeGetMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentPlanTypeGetMethod = OpenapiGrpc.getExternalTreatmentPlanTypeGetMethod) == null) {
          OpenapiGrpc.getExternalTreatmentPlanTypeGetMethod = getExternalTreatmentPlanTypeGetMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanTypeGet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentPlanTypeGet"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanTypeGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest,
      thallo.ThalloMedicalAdvice.SearchPlanResponse> getExternalTreatmentPlanMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanMechanism",
      requestType = thallo.ThalloMedicalAdvice.SearchPlanRequest.class,
      responseType = thallo.ThalloMedicalAdvice.SearchPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest,
      thallo.ThalloMedicalAdvice.SearchPlanResponse> getExternalTreatmentPlanMechanismMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest, thallo.ThalloMedicalAdvice.SearchPlanResponse> getExternalTreatmentPlanMechanismMethod;
    if ((getExternalTreatmentPlanMechanismMethod = OpenapiGrpc.getExternalTreatmentPlanMechanismMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentPlanMechanismMethod = OpenapiGrpc.getExternalTreatmentPlanMechanismMethod) == null) {
          OpenapiGrpc.getExternalTreatmentPlanMechanismMethod = getExternalTreatmentPlanMechanismMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.SearchPlanRequest, thallo.ThalloMedicalAdvice.SearchPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.SearchPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.SearchPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentPlanMechanism"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanList",
      requestType = thallo.ThalloExternalTreatmentPlan.ListPlanRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanListMethod;
    if ((getExternalTreatmentPlanListMethod = OpenapiGrpc.getExternalTreatmentPlanListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentPlanListMethod = OpenapiGrpc.getExternalTreatmentPlanListMethod) == null) {
          OpenapiGrpc.getExternalTreatmentPlanListMethod = getExternalTreatmentPlanListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ListPlanRequest, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentPlanList"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanInfo",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanInfoMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanInfoMethod;
    if ((getExternalTreatmentPlanInfoMethod = OpenapiGrpc.getExternalTreatmentPlanInfoMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentPlanInfoMethod = OpenapiGrpc.getExternalTreatmentPlanInfoMethod) == null) {
          OpenapiGrpc.getExternalTreatmentPlanInfoMethod = getExternalTreatmentPlanInfoMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentPlanInfo"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getExternalTreatmentPlanCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanCreate",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getExternalTreatmentPlanCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getExternalTreatmentPlanCreateMethod;
    if ((getExternalTreatmentPlanCreateMethod = OpenapiGrpc.getExternalTreatmentPlanCreateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentPlanCreateMethod = OpenapiGrpc.getExternalTreatmentPlanCreateMethod) == null) {
          OpenapiGrpc.getExternalTreatmentPlanCreateMethod = getExternalTreatmentPlanCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentPlanCreate"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq,
      com.google.protobuf.Empty> getExternalTreatmentPlanCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanCancel",
      requestType = thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq,
      com.google.protobuf.Empty> getExternalTreatmentPlanCancelMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq, com.google.protobuf.Empty> getExternalTreatmentPlanCancelMethod;
    if ((getExternalTreatmentPlanCancelMethod = OpenapiGrpc.getExternalTreatmentPlanCancelMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentPlanCancelMethod = OpenapiGrpc.getExternalTreatmentPlanCancelMethod) == null) {
          OpenapiGrpc.getExternalTreatmentPlanCancelMethod = getExternalTreatmentPlanCancelMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanCancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentPlanCancel"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanCancelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate,
      com.google.protobuf.Empty> getExternalTreatmentEmpowerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentEmpower",
      requestType = thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate,
      com.google.protobuf.Empty> getExternalTreatmentEmpowerMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate, com.google.protobuf.Empty> getExternalTreatmentEmpowerMethod;
    if ((getExternalTreatmentEmpowerMethod = OpenapiGrpc.getExternalTreatmentEmpowerMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentEmpowerMethod = OpenapiGrpc.getExternalTreatmentEmpowerMethod) == null) {
          OpenapiGrpc.getExternalTreatmentEmpowerMethod = getExternalTreatmentEmpowerMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentEmpower"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentEmpower"))
              .build();
        }
      }
    }
    return getExternalTreatmentEmpowerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.GetAuthListRequest,
      thallo.ThalloExternalConsumable.GetAuthListResponse> getExternalTreatmentConsumableListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentConsumableList",
      requestType = thallo.ThalloExternalConsumable.GetAuthListRequest.class,
      responseType = thallo.ThalloExternalConsumable.GetAuthListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.GetAuthListRequest,
      thallo.ThalloExternalConsumable.GetAuthListResponse> getExternalTreatmentConsumableListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.GetAuthListRequest, thallo.ThalloExternalConsumable.GetAuthListResponse> getExternalTreatmentConsumableListMethod;
    if ((getExternalTreatmentConsumableListMethod = OpenapiGrpc.getExternalTreatmentConsumableListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentConsumableListMethod = OpenapiGrpc.getExternalTreatmentConsumableListMethod) == null) {
          OpenapiGrpc.getExternalTreatmentConsumableListMethod = getExternalTreatmentConsumableListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.GetAuthListRequest, thallo.ThalloExternalConsumable.GetAuthListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentConsumableList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.GetAuthListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.GetAuthListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentConsumableList"))
              .build();
        }
      }
    }
    return getExternalTreatmentConsumableListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest,
      com.google.protobuf.Empty> getExternalTreatmentExecPlanCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentExecPlanCancel",
      requestType = thallo.ThalloOrderService.InvalidRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest,
      com.google.protobuf.Empty> getExternalTreatmentExecPlanCancelMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest, com.google.protobuf.Empty> getExternalTreatmentExecPlanCancelMethod;
    if ((getExternalTreatmentExecPlanCancelMethod = OpenapiGrpc.getExternalTreatmentExecPlanCancelMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentExecPlanCancelMethod = OpenapiGrpc.getExternalTreatmentExecPlanCancelMethod) == null) {
          OpenapiGrpc.getExternalTreatmentExecPlanCancelMethod = getExternalTreatmentExecPlanCancelMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.InvalidRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentExecPlanCancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.InvalidRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentExecPlanCancel"))
              .build();
        }
      }
    }
    return getExternalTreatmentExecPlanCancelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest,
      thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> getExternalTreatmentPlanListByTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanListByType",
      requestType = thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest.class,
      responseType = thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest,
      thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> getExternalTreatmentPlanListByTypeMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest, thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> getExternalTreatmentPlanListByTypeMethod;
    if ((getExternalTreatmentPlanListByTypeMethod = OpenapiGrpc.getExternalTreatmentPlanListByTypeMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getExternalTreatmentPlanListByTypeMethod = OpenapiGrpc.getExternalTreatmentPlanListByTypeMethod) == null) {
          OpenapiGrpc.getExternalTreatmentPlanListByTypeMethod = getExternalTreatmentPlanListByTypeMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest, thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanListByType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ExternalTreatmentPlanListByType"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanListByTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      openapiV1.OpenapiV1Class.MedicalReportDetailResp> getMedicalReportDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MedicalReportDetail",
      requestType = data.medical.InfraredMedicalReportClass.GetDetailRequest.class,
      responseType = openapiV1.OpenapiV1Class.MedicalReportDetailResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      openapiV1.OpenapiV1Class.MedicalReportDetailResp> getMedicalReportDetailMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest, openapiV1.OpenapiV1Class.MedicalReportDetailResp> getMedicalReportDetailMethod;
    if ((getMedicalReportDetailMethod = OpenapiGrpc.getMedicalReportDetailMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getMedicalReportDetailMethod = OpenapiGrpc.getMedicalReportDetailMethod) == null) {
          OpenapiGrpc.getMedicalReportDetailMethod = getMedicalReportDetailMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetDetailRequest, openapiV1.OpenapiV1Class.MedicalReportDetailResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MedicalReportDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.MedicalReportDetailResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("MedicalReportDetail"))
              .build();
        }
      }
    }
    return getMedicalReportDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse> getInfraredMedicalReportPdfMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InfraredMedicalReportPdf",
      requestType = data.medical.InfraredMedicalReportClass.GetDetailRequest.class,
      responseType = openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse> getInfraredMedicalReportPdfMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest, openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse> getInfraredMedicalReportPdfMethod;
    if ((getInfraredMedicalReportPdfMethod = OpenapiGrpc.getInfraredMedicalReportPdfMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getInfraredMedicalReportPdfMethod = OpenapiGrpc.getInfraredMedicalReportPdfMethod) == null) {
          OpenapiGrpc.getInfraredMedicalReportPdfMethod = getInfraredMedicalReportPdfMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetDetailRequest, openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InfraredMedicalReportPdf"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("InfraredMedicalReportPdf"))
              .build();
        }
      }
    }
    return getInfraredMedicalReportPdfMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.report.ReportOuterClass.GetByReportIdReq,
      apollo.report.ReportOuterClass.GetByReportIdResp> getInfraredMedicalReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InfraredMedicalReport",
      requestType = apollo.report.ReportOuterClass.GetByReportIdReq.class,
      responseType = apollo.report.ReportOuterClass.GetByReportIdResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.report.ReportOuterClass.GetByReportIdReq,
      apollo.report.ReportOuterClass.GetByReportIdResp> getInfraredMedicalReportMethod() {
    io.grpc.MethodDescriptor<apollo.report.ReportOuterClass.GetByReportIdReq, apollo.report.ReportOuterClass.GetByReportIdResp> getInfraredMedicalReportMethod;
    if ((getInfraredMedicalReportMethod = OpenapiGrpc.getInfraredMedicalReportMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getInfraredMedicalReportMethod = OpenapiGrpc.getInfraredMedicalReportMethod) == null) {
          OpenapiGrpc.getInfraredMedicalReportMethod = getInfraredMedicalReportMethod =
              io.grpc.MethodDescriptor.<apollo.report.ReportOuterClass.GetByReportIdReq, apollo.report.ReportOuterClass.GetByReportIdResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InfraredMedicalReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.report.ReportOuterClass.GetByReportIdReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.report.ReportOuterClass.GetByReportIdResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("InfraredMedicalReport"))
              .build();
        }
      }
    }
    return getInfraredMedicalReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest,
      openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse> getAddDeviceAndBindMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddDeviceAndBindMechanism",
      requestType = openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest.class,
      responseType = openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest,
      openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse> getAddDeviceAndBindMechanismMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest, openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse> getAddDeviceAndBindMechanismMethod;
    if ((getAddDeviceAndBindMechanismMethod = OpenapiGrpc.getAddDeviceAndBindMechanismMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getAddDeviceAndBindMechanismMethod = OpenapiGrpc.getAddDeviceAndBindMechanismMethod) == null) {
          OpenapiGrpc.getAddDeviceAndBindMechanismMethod = getAddDeviceAndBindMechanismMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest, openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddDeviceAndBindMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("AddDeviceAndBindMechanism"))
              .build();
        }
      }
    }
    return getAddDeviceAndBindMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.UnBindRequest,
      device.Device.UnBindResponse> getUnbindDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UnbindDevice",
      requestType = device.Device.UnBindRequest.class,
      responseType = device.Device.UnBindResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.UnBindRequest,
      device.Device.UnBindResponse> getUnbindDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.UnBindRequest, device.Device.UnBindResponse> getUnbindDeviceMethod;
    if ((getUnbindDeviceMethod = OpenapiGrpc.getUnbindDeviceMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getUnbindDeviceMethod = OpenapiGrpc.getUnbindDeviceMethod) == null) {
          OpenapiGrpc.getUnbindDeviceMethod = getUnbindDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.UnBindRequest, device.Device.UnBindResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UnbindDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UnBindRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UnBindResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("UnbindDevice"))
              .build();
        }
      }
    }
    return getUnbindDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.UpdateDeviceRequest,
      device.Device.UpdateDeviceResponse> getUpdateDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateDevice",
      requestType = device.Device.UpdateDeviceRequest.class,
      responseType = device.Device.UpdateDeviceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.UpdateDeviceRequest,
      device.Device.UpdateDeviceResponse> getUpdateDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.UpdateDeviceRequest, device.Device.UpdateDeviceResponse> getUpdateDeviceMethod;
    if ((getUpdateDeviceMethod = OpenapiGrpc.getUpdateDeviceMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getUpdateDeviceMethod = OpenapiGrpc.getUpdateDeviceMethod) == null) {
          OpenapiGrpc.getUpdateDeviceMethod = getUpdateDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.UpdateDeviceRequest, device.Device.UpdateDeviceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UpdateDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UpdateDeviceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("UpdateDevice"))
              .build();
        }
      }
    }
    return getUpdateDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> getGetMechanismInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMechanismInfo",
      requestType = apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams.class,
      responseType = apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> getGetMechanismInfoMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> getGetMechanismInfoMethod;
    if ((getGetMechanismInfoMethod = OpenapiGrpc.getGetMechanismInfoMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetMechanismInfoMethod = OpenapiGrpc.getGetMechanismInfoMethod) == null) {
          OpenapiGrpc.getGetMechanismInfoMethod = getGetMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetMechanismInfo"))
              .build();
        }
      }
    }
    return getGetMechanismInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest,
      com.google.protobuf.Empty> getCreateOrUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateOrUpdate",
      requestType = gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest,
      com.google.protobuf.Empty> getCreateOrUpdateMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest, com.google.protobuf.Empty> getCreateOrUpdateMethod;
    if ((getCreateOrUpdateMethod = OpenapiGrpc.getCreateOrUpdateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCreateOrUpdateMethod = OpenapiGrpc.getCreateOrUpdateMethod) == null) {
          OpenapiGrpc.getCreateOrUpdateMethod = getCreateOrUpdateMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateOrUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CreateOrUpdate"))
              .build();
        }
      }
    }
    return getCreateOrUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.CreatePrescriptionRequest,
      com.google.protobuf.Empty> getCreatePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreatePrescription",
      requestType = openapiV1.OpenapiV1Class.CreatePrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.CreatePrescriptionRequest,
      com.google.protobuf.Empty> getCreatePrescriptionMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.CreatePrescriptionRequest, com.google.protobuf.Empty> getCreatePrescriptionMethod;
    if ((getCreatePrescriptionMethod = OpenapiGrpc.getCreatePrescriptionMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getCreatePrescriptionMethod = OpenapiGrpc.getCreatePrescriptionMethod) == null) {
          OpenapiGrpc.getCreatePrescriptionMethod = getCreatePrescriptionMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.CreatePrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreatePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.CreatePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("CreatePrescription"))
              .build();
        }
      }
    }
    return getCreatePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail,
      thallo.ThalloMedicalAdvice.CreateUpdateResponse> getMedicalAdviceUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MedicalAdviceUpdate",
      requestType = thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail.class,
      responseType = thallo.ThalloMedicalAdvice.CreateUpdateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail,
      thallo.ThalloMedicalAdvice.CreateUpdateResponse> getMedicalAdviceUpdateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail, thallo.ThalloMedicalAdvice.CreateUpdateResponse> getMedicalAdviceUpdateMethod;
    if ((getMedicalAdviceUpdateMethod = OpenapiGrpc.getMedicalAdviceUpdateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getMedicalAdviceUpdateMethod = OpenapiGrpc.getMedicalAdviceUpdateMethod) == null) {
          OpenapiGrpc.getMedicalAdviceUpdateMethod = getMedicalAdviceUpdateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail, thallo.ThalloMedicalAdvice.CreateUpdateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MedicalAdviceUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.CreateUpdateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("MedicalAdviceUpdate"))
              .build();
        }
      }
    }
    return getMedicalAdviceUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.SearchRequest,
      apollo.syndrome.SyndromeOuterClass.ListResponse> getSyndromeSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SyndromeSearch",
      requestType = apollo.syndrome.SyndromeOuterClass.SearchRequest.class,
      responseType = apollo.syndrome.SyndromeOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.SearchRequest,
      apollo.syndrome.SyndromeOuterClass.ListResponse> getSyndromeSearchMethod() {
    io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.SearchRequest, apollo.syndrome.SyndromeOuterClass.ListResponse> getSyndromeSearchMethod;
    if ((getSyndromeSearchMethod = OpenapiGrpc.getSyndromeSearchMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getSyndromeSearchMethod = OpenapiGrpc.getSyndromeSearchMethod) == null) {
          OpenapiGrpc.getSyndromeSearchMethod = getSyndromeSearchMethod =
              io.grpc.MethodDescriptor.<apollo.syndrome.SyndromeOuterClass.SearchRequest, apollo.syndrome.SyndromeOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SyndromeSearch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.SearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("SyndromeSearch"))
              .build();
        }
      }
    }
    return getSyndromeSearchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getMedicineDiagnosisSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MedicineDiagnosisSearch",
      requestType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest.class,
      responseType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getMedicineDiagnosisSearchMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getMedicineDiagnosisSearchMethod;
    if ((getMedicineDiagnosisSearchMethod = OpenapiGrpc.getMedicineDiagnosisSearchMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getMedicineDiagnosisSearchMethod = OpenapiGrpc.getMedicineDiagnosisSearchMethod) == null) {
          OpenapiGrpc.getMedicineDiagnosisSearchMethod = getMedicineDiagnosisSearchMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MedicineDiagnosisSearch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("MedicineDiagnosisSearch"))
              .build();
        }
      }
    }
    return getMedicineDiagnosisSearchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.TCharge,
      data.medical.Charge.ChargeResponse> getChargeCreateTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChargeCreateTCharge",
      requestType = data.medical.Charge.TCharge.class,
      responseType = data.medical.Charge.ChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.TCharge,
      data.medical.Charge.ChargeResponse> getChargeCreateTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.TCharge, data.medical.Charge.ChargeResponse> getChargeCreateTChargeMethod;
    if ((getChargeCreateTChargeMethod = OpenapiGrpc.getChargeCreateTChargeMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getChargeCreateTChargeMethod = OpenapiGrpc.getChargeCreateTChargeMethod) == null) {
          OpenapiGrpc.getChargeCreateTChargeMethod = getChargeCreateTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.TCharge, data.medical.Charge.ChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChargeCreateTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.TCharge.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("ChargeCreateTCharge"))
              .build();
        }
      }
    }
    return getChargeCreateTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam,
      com.google.protobuf.Empty> getSyncExternalTreatmentChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SyncExternalTreatmentCharge",
      requestType = openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam,
      com.google.protobuf.Empty> getSyncExternalTreatmentChargeMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam, com.google.protobuf.Empty> getSyncExternalTreatmentChargeMethod;
    if ((getSyncExternalTreatmentChargeMethod = OpenapiGrpc.getSyncExternalTreatmentChargeMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getSyncExternalTreatmentChargeMethod = OpenapiGrpc.getSyncExternalTreatmentChargeMethod) == null) {
          OpenapiGrpc.getSyncExternalTreatmentChargeMethod = getSyncExternalTreatmentChargeMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SyncExternalTreatmentCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("SyncExternalTreatmentCharge"))
              .build();
        }
      }
    }
    return getSyncExternalTreatmentChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.ThirdRequest,
      data.medical.Charge.ListChargeRequest> getGetTChargeByThirdIdsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTChargeByThirdIds",
      requestType = data.medical.Charge.ThirdRequest.class,
      responseType = data.medical.Charge.ListChargeRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.ThirdRequest,
      data.medical.Charge.ListChargeRequest> getGetTChargeByThirdIdsMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.ThirdRequest, data.medical.Charge.ListChargeRequest> getGetTChargeByThirdIdsMethod;
    if ((getGetTChargeByThirdIdsMethod = OpenapiGrpc.getGetTChargeByThirdIdsMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetTChargeByThirdIdsMethod = OpenapiGrpc.getGetTChargeByThirdIdsMethod) == null) {
          OpenapiGrpc.getGetTChargeByThirdIdsMethod = getGetTChargeByThirdIdsMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.ThirdRequest, data.medical.Charge.ListChargeRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTChargeByThirdIds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ThirdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ListChargeRequest.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetTChargeByThirdIds"))
              .build();
        }
      }
    }
    return getGetTChargeByThirdIdsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.RefundsRequest,
      data.medical.Charge.ChargeResponse> getRefundsTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefundsTCharge",
      requestType = data.medical.Charge.RefundsRequest.class,
      responseType = data.medical.Charge.ChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.RefundsRequest,
      data.medical.Charge.ChargeResponse> getRefundsTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.RefundsRequest, data.medical.Charge.ChargeResponse> getRefundsTChargeMethod;
    if ((getRefundsTChargeMethod = OpenapiGrpc.getRefundsTChargeMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getRefundsTChargeMethod = OpenapiGrpc.getRefundsTChargeMethod) == null) {
          OpenapiGrpc.getRefundsTChargeMethod = getRefundsTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.RefundsRequest, data.medical.Charge.ChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefundsTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.RefundsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("RefundsTCharge"))
              .build();
        }
      }
    }
    return getRefundsTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest,
      data.medical.Charge.ChargeResponse> getPaymentTChargeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PaymentTCharge",
      requestType = data.medical.Charge.ListChargeRequest.class,
      responseType = data.medical.Charge.ChargeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest,
      data.medical.Charge.ChargeResponse> getPaymentTChargeMethod() {
    io.grpc.MethodDescriptor<data.medical.Charge.ListChargeRequest, data.medical.Charge.ChargeResponse> getPaymentTChargeMethod;
    if ((getPaymentTChargeMethod = OpenapiGrpc.getPaymentTChargeMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPaymentTChargeMethod = OpenapiGrpc.getPaymentTChargeMethod) == null) {
          OpenapiGrpc.getPaymentTChargeMethod = getPaymentTChargeMethod =
              io.grpc.MethodDescriptor.<data.medical.Charge.ListChargeRequest, data.medical.Charge.ChargeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PaymentTCharge"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ListChargeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.Charge.ChargeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PaymentTCharge"))
              .build();
        }
      }
    }
    return getPaymentTChargeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAddRequest,
      com.google.protobuf.Empty> getDepartmentCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentCreate",
      requestType = apollo.department.DepartmentClass.DepartmentAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAddRequest,
      com.google.protobuf.Empty> getDepartmentCreateMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAddRequest, com.google.protobuf.Empty> getDepartmentCreateMethod;
    if ((getDepartmentCreateMethod = OpenapiGrpc.getDepartmentCreateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getDepartmentCreateMethod = OpenapiGrpc.getDepartmentCreateMethod) == null) {
          OpenapiGrpc.getDepartmentCreateMethod = getDepartmentCreateMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("DepartmentCreate"))
              .build();
        }
      }
    }
    return getDepartmentCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest,
      com.google.protobuf.Empty> getSaveWebhookConfigMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveWebhookConfig",
      requestType = apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest,
      com.google.protobuf.Empty> getSaveWebhookConfigMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest, com.google.protobuf.Empty> getSaveWebhookConfigMethod;
    if ((getSaveWebhookConfigMethod = OpenapiGrpc.getSaveWebhookConfigMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getSaveWebhookConfigMethod = OpenapiGrpc.getSaveWebhookConfigMethod) == null) {
          OpenapiGrpc.getSaveWebhookConfigMethod = getSaveWebhookConfigMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveWebhookConfig"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("SaveWebhookConfig"))
              .build();
        }
      }
    }
    return getSaveWebhookConfigMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams,
      com.google.protobuf.Empty> getSaveMechanismInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveMechanismInfo",
      requestType = apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams,
      com.google.protobuf.Empty> getSaveMechanismInfoMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams, com.google.protobuf.Empty> getSaveMechanismInfoMethod;
    if ((getSaveMechanismInfoMethod = OpenapiGrpc.getSaveMechanismInfoMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getSaveMechanismInfoMethod = OpenapiGrpc.getSaveMechanismInfoMethod) == null) {
          OpenapiGrpc.getSaveMechanismInfoMethod = getSaveMechanismInfoMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveMechanismInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("SaveMechanismInfo"))
              .build();
        }
      }
    }
    return getSaveMechanismInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.OpenConsultationRequest,
      apollo.open_consultation.OpenConsultationOuterClass.Conversation> getOpenConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OpenConsultation",
      requestType = openapiV1.OpenapiV1Class.OpenConsultationRequest.class,
      responseType = apollo.open_consultation.OpenConsultationOuterClass.Conversation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.OpenConsultationRequest,
      apollo.open_consultation.OpenConsultationOuterClass.Conversation> getOpenConsultationMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.OpenConsultationRequest, apollo.open_consultation.OpenConsultationOuterClass.Conversation> getOpenConsultationMethod;
    if ((getOpenConsultationMethod = OpenapiGrpc.getOpenConsultationMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getOpenConsultationMethod = OpenapiGrpc.getOpenConsultationMethod) == null) {
          OpenapiGrpc.getOpenConsultationMethod = getOpenConsultationMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.OpenConsultationRequest, apollo.open_consultation.OpenConsultationOuterClass.Conversation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OpenConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.OpenConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.Conversation.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("OpenConsultation"))
              .build();
        }
      }
    }
    return getOpenConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest,
      openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse> getGetSuWenAndHisReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSuWenAndHisReport",
      requestType = openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest.class,
      responseType = openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest,
      openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse> getGetSuWenAndHisReportMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest, openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse> getGetSuWenAndHisReportMethod;
    if ((getGetSuWenAndHisReportMethod = OpenapiGrpc.getGetSuWenAndHisReportMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetSuWenAndHisReportMethod = OpenapiGrpc.getGetSuWenAndHisReportMethod) == null) {
          OpenapiGrpc.getGetSuWenAndHisReportMethod = getGetSuWenAndHisReportMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest, openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSuWenAndHisReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetSuWenAndHisReport"))
              .build();
        }
      }
    }
    return getGetSuWenAndHisReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GetReportsByPhoneRequest,
      openapiV1.OpenapiV1Class.GetReportsByPhoneResponse> getGetReportByPhoneMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReportByPhone",
      requestType = openapiV1.OpenapiV1Class.GetReportsByPhoneRequest.class,
      responseType = openapiV1.OpenapiV1Class.GetReportsByPhoneResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GetReportsByPhoneRequest,
      openapiV1.OpenapiV1Class.GetReportsByPhoneResponse> getGetReportByPhoneMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.GetReportsByPhoneRequest, openapiV1.OpenapiV1Class.GetReportsByPhoneResponse> getGetReportByPhoneMethod;
    if ((getGetReportByPhoneMethod = OpenapiGrpc.getGetReportByPhoneMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getGetReportByPhoneMethod = OpenapiGrpc.getGetReportByPhoneMethod) == null) {
          OpenapiGrpc.getGetReportByPhoneMethod = getGetReportByPhoneMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.GetReportsByPhoneRequest, openapiV1.OpenapiV1Class.GetReportsByPhoneResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReportByPhone"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.GetReportsByPhoneRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.GetReportsByPhoneResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("GetReportByPhone"))
              .build();
        }
      }
    }
    return getGetReportByPhoneMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OpenapiStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenapiStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenapiStub>() {
        @java.lang.Override
        public OpenapiStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenapiStub(channel, callOptions);
        }
      };
    return OpenapiStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OpenapiBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenapiBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenapiBlockingStub>() {
        @java.lang.Override
        public OpenapiBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenapiBlockingStub(channel, callOptions);
        }
      };
    return OpenapiBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OpenapiFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenapiFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenapiFutureStub>() {
        @java.lang.Override
        public OpenapiFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenapiFutureStub(channel, callOptions);
        }
      };
    return OpenapiFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class OpenapiImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *认证
     * </pre>
     */
    public void auth(openapiV1.OpenapiV1Class.AuthRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AuthResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取认证code
     * </pre>
     */
    public void getAuthCode(openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAuthCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     *创建机构
     * </pre>
     */
    public void createOrganization(openapiV1.OpenapiV1Class.CreateOrganizationReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateOrganizationMethod(), responseObserver);
    }

    /**
     * <pre>
     *修改机构名称
     * </pre>
     */
    public void updateOrganizationName(openapiV1.OpenapiV1Class.UpdateOrganizationNameReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateOrganizationNameMethod(), responseObserver);
    }

    /**
     * <pre>
     *创建患者主索引
     * </pre>
     */
    public void patientCreate(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     *修改患者信息
     * </pre>
     */
    public void patientUpdate(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取患者详情
     * </pre>
     */
    public void patientGet(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientGetMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取患者列表
     * </pre>
     */
    public void patientList(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientListMethod(), responseObserver);
    }

    /**
     * <pre>
     *创建患者病历
     * </pre>
     */
    public void patientMedicalRecordCreate(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public void patientMedicalRecordUpdate(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public void patientMedicalRecordGet(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordGetMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public void patientMedicalRecordList(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordListMethod(), responseObserver);
    }

    /**
     * <pre>
     *病例归档
     * </pre>
     */
    public void medicalRecordFile(zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMedicalRecordFileMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新病历（素问）
     * </pre>
     */
    public void updateMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     *检查
     *根据机构号获取支持的检查类型
     * </pre>
     */
    public void checkTypeFromMechanism(apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckTypeFromMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据机构号获取某个类型检查配置的报告列表
     * </pre>
     */
    public void checkReportFromMechanism(apollo.report.ReportOuterClass.MechanismCheckReq request,
        io.grpc.stub.StreamObserver<apollo.report.ReportOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckReportFromMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     *开立检查
     * </pre>
     */
    public void createPatientCheck(data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePatientCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     *取消检查
     * </pre>
     */
    public void cancelPatientCheck(device.Check.CheckIdStatusRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelPatientCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据检查号检查详情
     * </pre>
     */
    public void checkInfo(device.Check.CheckIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据患者号和机构号获取患者做过的检查，支持检查类型、事件等条件筛选
     * </pre>
     */
    public void checkList(device.Check.ClinicCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public void queryEnableDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryEnableDeviceModelByTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据检查号获取检查生成的报告列表
     * </pre>
     */
    public void getList(data.medical.InfraredMedicalReportClass.GetListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetListMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据检查号红外检查原始图像数据
     * </pre>
     */
    public void infraredImage(data.medical.InfraredCheck.GetTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInfraredImageMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据检查号获取舌面脉原始图像数据
     * </pre>
     */
    public void tPatientImage(data.medical.PatientImage.GetTPatientImageRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.TPatientImage> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTPatientImageMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据检查号和算法标志获取算法结果
     * </pre>
     */
    public void getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据就诊流水号获取本次就诊的所有红外检测报告列表:返回检查和报告信息
     * </pre>
     */
    public void getInfraredDetectionReportByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.InfraredDetectionReportListResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInfraredDetectionReportByOutpatientNoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据检查号和算法标志获取算法结果（全部算法数据）
     * </pre>
     */
    public void getTAlgoRecordData(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTAlgoRecordDataMethod(), responseObserver);
    }

    /**
     * <pre>
     *外治
     *获取全部外治类型
     * </pre>
     */
    public void externalTreatmentPlanTypeGet(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanTypeGetMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public void externalTreatmentPlanMechanism(thallo.ThalloMedicalAdvice.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void externalTreatmentPlanList(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanListMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public void externalTreatmentPlanInfo(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public void externalTreatmentPlanCreate(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public void externalTreatmentPlanCancel(thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanCancelMethod(), responseObserver);
    }

    /**
     * <pre>
     *授权外治方案类型
     * </pre>
     */
    public void externalTreatmentEmpower(thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentEmpowerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public void externalTreatmentConsumableList(thallo.ThalloExternalConsumable.GetAuthListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.GetAuthListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentConsumableListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public void externalTreatmentExecPlanCancel(thallo.ThalloOrderService.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentExecPlanCancelMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public void externalTreatmentPlanListByType(thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanListByTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据 //todo 包装报告平台的接口，返回string
     * </pre>
     */
    public void medicalReportDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.MedicalReportDetailResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMedicalReportDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告pdf string
     * </pre>
     */
    public void infraredMedicalReportPdf(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInfraredMedicalReportPdfMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据
     * </pre>
     */
    public void infraredMedicalReport(apollo.report.ReportOuterClass.GetByReportIdReq request,
        io.grpc.stub.StreamObserver<apollo.report.ReportOuterClass.GetByReportIdResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInfraredMedicalReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * 添加设备并绑定机构
     * </pre>
     */
    public void addDeviceAndBindMechanism(openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddDeviceAndBindMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public void unbindDevice(device.Device.UnBindRequest request,
        io.grpc.stub.StreamObserver<device.Device.UnBindResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnbindDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public void updateDevice(device.Device.UpdateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.UpdateDeviceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构信息
     * </pre>
     */
    public void getMechanismInfo(apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMechanismInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 第三方药品入库
     * </pre>
     */
    public void createOrUpdate(gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateOrUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建饮片、颗粒等处方信息
     * </pre>
     */
    public void createPrescription(openapiV1.OpenapiV1Class.CreatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public void medicalAdviceUpdate(thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMedicalAdviceUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 证候字典搜索
     * </pre>
     */
    public void syndromeSearch(apollo.syndrome.SyndromeOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSyndromeSearchMethod(), responseObserver);
    }

    /**
     * <pre>
     * 诊断字典搜索
     * </pre>
     */
    public void medicineDiagnosisSearch(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMedicineDiagnosisSearchMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public void chargeCreateTCharge(data.medical.Charge.TCharge request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChargeCreateTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 同步外治缴费
     * </pre>
     */
    public void syncExternalTreatmentCharge(openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSyncExternalTreatmentChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public void getTChargeByThirdIds(data.medical.Charge.ThirdRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTChargeByThirdIdsMethod(), responseObserver);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public void refundsTCharge(data.medical.Charge.RefundsRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundsTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public void paymentTCharge(data.medical.Charge.ListChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPaymentTChargeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建科室
     * </pre>
     */
    public void departmentCreate(apollo.department.DepartmentClass.DepartmentAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public void saveWebhookConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveWebhookConfigMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新机构信息
     * </pre>
     */
    public void saveMechanismInfo(apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMechanismInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 开放式问诊
     * </pre>
     */
    public void openConsultation(openapiV1.OpenapiV1Class.OpenConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.Conversation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOpenConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取素问报告及his报告
     * </pre>
     */
    public void getSuWenAndHisReport(openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSuWenAndHisReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过手机号获取报告列表
     * </pre>
     */
    public void getReportByPhone(openapiV1.OpenapiV1Class.GetReportsByPhoneRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetReportsByPhoneResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportByPhoneMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAuthMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.AuthRequest,
                openapiV1.OpenapiV1Class.AuthResponse>(
                  this, METHODID_AUTH)))
          .addMethod(
            getGetAuthCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest,
                openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse>(
                  this, METHODID_GET_AUTH_CODE)))
          .addMethod(
            getCreateOrganizationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.CreateOrganizationReq,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_ORGANIZATION)))
          .addMethod(
            getUpdateOrganizationNameMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.UpdateOrganizationNameReq,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_ORGANIZATION_NAME)))
          .addMethod(
            getPatientCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>(
                  this, METHODID_PATIENT_CREATE)))
          .addMethod(
            getPatientUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>(
                  this, METHODID_PATIENT_UPDATE)))
          .addMethod(
            getPatientGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>(
                  this, METHODID_PATIENT_GET)))
          .addMethod(
            getPatientListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>(
                  this, METHODID_PATIENT_LIST)))
          .addMethod(
            getPatientMedicalRecordCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_CREATE)))
          .addMethod(
            getPatientMedicalRecordUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_UPDATE)))
          .addMethod(
            getPatientMedicalRecordGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_GET)))
          .addMethod(
            getPatientMedicalRecordListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_LIST)))
          .addMethod(
            getMedicalRecordFileMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_MEDICAL_RECORD_FILE)))
          .addMethod(
            getUpdateMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_MEDICAL_RECORD)))
          .addMethod(
            getCheckTypeFromMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest,
                apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse>(
                  this, METHODID_CHECK_TYPE_FROM_MECHANISM)))
          .addMethod(
            getCheckReportFromMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.report.ReportOuterClass.MechanismCheckReq,
                apollo.report.ReportOuterClass.ListResponse>(
                  this, METHODID_CHECK_REPORT_FROM_MECHANISM)))
          .addMethod(
            getCreatePatientCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest,
                data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse>(
                  this, METHODID_CREATE_PATIENT_CHECK)))
          .addMethod(
            getCancelPatientCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckIdStatusRequest,
                device.Check.CheckIdStatusResponse>(
                  this, METHODID_CANCEL_PATIENT_CHECK)))
          .addMethod(
            getCheckInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckIdRequest,
                device.Check.CheckRecordVo>(
                  this, METHODID_CHECK_INFO)))
          .addMethod(
            getCheckListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.ClinicCheckQueryDtoRequest,
                device.Check.CheckInfoListVoPageResponse>(
                  this, METHODID_CHECK_LIST)))
          .addMethod(
            getQueryEnableDeviceModelByTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.DeviceModel.QueryDeviceModelByTypeRequest,
                device.DeviceModel.QueryDeviceModelByTypeResponse>(
                  this, METHODID_QUERY_ENABLE_DEVICE_MODEL_BY_TYPE)))
          .addMethod(
            getGetListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetListRequest,
                data.medical.InfraredMedicalReportClass.GetListResponse>(
                  this, METHODID_GET_LIST)))
          .addMethod(
            getInfraredImageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredCheck.GetTInfraredCheckRequest,
                data.medical.InfraredCheck.ListInfraredCheckResponse>(
                  this, METHODID_INFRARED_IMAGE)))
          .addMethod(
            getTPatientImageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.PatientImage.GetTPatientImageRequest,
                data.medical.PatientImage.TPatientImage>(
                  this, METHODID_TPATIENT_IMAGE)))
          .addMethod(
            getGetTAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.GetTAlgoRecordRequest,
                data.medical.AlgoRecord.TAlgoRecord>(
                  this, METHODID_GET_TALGO_RECORD)))
          .addMethod(
            getGetInfraredDetectionReportByOutpatientNoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
                openapiV1.OpenapiV1Class.InfraredDetectionReportListResp>(
                  this, METHODID_GET_INFRARED_DETECTION_REPORT_BY_OUTPATIENT_NO)))
          .addMethod(
            getGetTAlgoRecordDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.GetTAlgoRecordRequest,
                openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp>(
                  this, METHODID_GET_TALGO_RECORD_DATA)))
          .addMethod(
            getExternalTreatmentPlanTypeGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_TYPE_GET)))
          .addMethod(
            getExternalTreatmentPlanMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.SearchPlanRequest,
                thallo.ThalloMedicalAdvice.SearchPlanResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_MECHANISM)))
          .addMethod(
            getExternalTreatmentPlanListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_LIST)))
          .addMethod(
            getExternalTreatmentPlanInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_INFO)))
          .addMethod(
            getExternalTreatmentPlanCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_CREATE)))
          .addMethod(
            getExternalTreatmentPlanCancelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq,
                com.google.protobuf.Empty>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_CANCEL)))
          .addMethod(
            getExternalTreatmentEmpowerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate,
                com.google.protobuf.Empty>(
                  this, METHODID_EXTERNAL_TREATMENT_EMPOWER)))
          .addMethod(
            getExternalTreatmentConsumableListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.GetAuthListRequest,
                thallo.ThalloExternalConsumable.GetAuthListResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_CONSUMABLE_LIST)))
          .addMethod(
            getExternalTreatmentExecPlanCancelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.InvalidRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CANCEL)))
          .addMethod(
            getExternalTreatmentPlanListByTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest,
                thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_LIST_BY_TYPE)))
          .addMethod(
            getMedicalReportDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetDetailRequest,
                openapiV1.OpenapiV1Class.MedicalReportDetailResp>(
                  this, METHODID_MEDICAL_REPORT_DETAIL)))
          .addMethod(
            getInfraredMedicalReportPdfMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetDetailRequest,
                openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse>(
                  this, METHODID_INFRARED_MEDICAL_REPORT_PDF)))
          .addMethod(
            getInfraredMedicalReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.report.ReportOuterClass.GetByReportIdReq,
                apollo.report.ReportOuterClass.GetByReportIdResp>(
                  this, METHODID_INFRARED_MEDICAL_REPORT)))
          .addMethod(
            getAddDeviceAndBindMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest,
                openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse>(
                  this, METHODID_ADD_DEVICE_AND_BIND_MECHANISM)))
          .addMethod(
            getUnbindDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.UnBindRequest,
                device.Device.UnBindResponse>(
                  this, METHODID_UNBIND_DEVICE)))
          .addMethod(
            getUpdateDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.UpdateDeviceRequest,
                device.Device.UpdateDeviceResponse>(
                  this, METHODID_UPDATE_DEVICE)))
          .addMethod(
            getGetMechanismInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams,
                apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem>(
                  this, METHODID_GET_MECHANISM_INFO)))
          .addMethod(
            getCreateOrUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_OR_UPDATE)))
          .addMethod(
            getCreatePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.CreatePrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_PRESCRIPTION)))
          .addMethod(
            getMedicalAdviceUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail,
                thallo.ThalloMedicalAdvice.CreateUpdateResponse>(
                  this, METHODID_MEDICAL_ADVICE_UPDATE)))
          .addMethod(
            getSyndromeSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.syndrome.SyndromeOuterClass.SearchRequest,
                apollo.syndrome.SyndromeOuterClass.ListResponse>(
                  this, METHODID_SYNDROME_SEARCH)))
          .addMethod(
            getMedicineDiagnosisSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest,
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>(
                  this, METHODID_MEDICINE_DIAGNOSIS_SEARCH)))
          .addMethod(
            getChargeCreateTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.TCharge,
                data.medical.Charge.ChargeResponse>(
                  this, METHODID_CHARGE_CREATE_TCHARGE)))
          .addMethod(
            getSyncExternalTreatmentChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam,
                com.google.protobuf.Empty>(
                  this, METHODID_SYNC_EXTERNAL_TREATMENT_CHARGE)))
          .addMethod(
            getGetTChargeByThirdIdsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.ThirdRequest,
                data.medical.Charge.ListChargeRequest>(
                  this, METHODID_GET_TCHARGE_BY_THIRD_IDS)))
          .addMethod(
            getRefundsTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.RefundsRequest,
                data.medical.Charge.ChargeResponse>(
                  this, METHODID_REFUNDS_TCHARGE)))
          .addMethod(
            getPaymentTChargeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.Charge.ListChargeRequest,
                data.medical.Charge.ChargeResponse>(
                  this, METHODID_PAYMENT_TCHARGE)))
          .addMethod(
            getDepartmentCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DEPARTMENT_CREATE)))
          .addMethod(
            getSaveWebhookConfigMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE_WEBHOOK_CONFIG)))
          .addMethod(
            getSaveMechanismInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE_MECHANISM_INFO)))
          .addMethod(
            getOpenConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.OpenConsultationRequest,
                apollo.open_consultation.OpenConsultationOuterClass.Conversation>(
                  this, METHODID_OPEN_CONSULTATION)))
          .addMethod(
            getGetSuWenAndHisReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest,
                openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse>(
                  this, METHODID_GET_SU_WEN_AND_HIS_REPORT)))
          .addMethod(
            getGetReportByPhoneMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.GetReportsByPhoneRequest,
                openapiV1.OpenapiV1Class.GetReportsByPhoneResponse>(
                  this, METHODID_GET_REPORT_BY_PHONE)))
          .build();
    }
  }

  /**
   */
  public static final class OpenapiStub extends io.grpc.stub.AbstractAsyncStub<OpenapiStub> {
    private OpenapiStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenapiStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenapiStub(channel, callOptions);
    }

    /**
     * <pre>
     *认证
     * </pre>
     */
    public void auth(openapiV1.OpenapiV1Class.AuthRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AuthResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取认证code
     * </pre>
     */
    public void getAuthCode(openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAuthCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *创建机构
     * </pre>
     */
    public void createOrganization(openapiV1.OpenapiV1Class.CreateOrganizationReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateOrganizationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *修改机构名称
     * </pre>
     */
    public void updateOrganizationName(openapiV1.OpenapiV1Class.UpdateOrganizationNameReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateOrganizationNameMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *创建患者主索引
     * </pre>
     */
    public void patientCreate(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *修改患者信息
     * </pre>
     */
    public void patientUpdate(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取患者详情
     * </pre>
     */
    public void patientGet(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取患者列表
     * </pre>
     */
    public void patientList(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *创建患者病历
     * </pre>
     */
    public void patientMedicalRecordCreate(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public void patientMedicalRecordUpdate(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public void patientMedicalRecordGet(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public void patientMedicalRecordList(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *病例归档
     * </pre>
     */
    public void medicalRecordFile(zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMedicalRecordFileMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新病历（素问）
     * </pre>
     */
    public void updateMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *检查
     *根据机构号获取支持的检查类型
     * </pre>
     */
    public void checkTypeFromMechanism(apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request,
        io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckTypeFromMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据机构号获取某个类型检查配置的报告列表
     * </pre>
     */
    public void checkReportFromMechanism(apollo.report.ReportOuterClass.MechanismCheckReq request,
        io.grpc.stub.StreamObserver<apollo.report.ReportOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckReportFromMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *开立检查
     * </pre>
     */
    public void createPatientCheck(data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePatientCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *取消检查
     * </pre>
     */
    public void cancelPatientCheck(device.Check.CheckIdStatusRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelPatientCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据检查号检查详情
     * </pre>
     */
    public void checkInfo(device.Check.CheckIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据患者号和机构号获取患者做过的检查，支持检查类型、事件等条件筛选
     * </pre>
     */
    public void checkList(device.Check.ClinicCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public void queryEnableDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request,
        io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryEnableDeviceModelByTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据检查号获取检查生成的报告列表
     * </pre>
     */
    public void getList(data.medical.InfraredMedicalReportClass.GetListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据检查号红外检查原始图像数据
     * </pre>
     */
    public void infraredImage(data.medical.InfraredCheck.GetTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInfraredImageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据检查号获取舌面脉原始图像数据
     * </pre>
     */
    public void tPatientImage(data.medical.PatientImage.GetTPatientImageRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.TPatientImage> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTPatientImageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据检查号和算法标志获取算法结果
     * </pre>
     */
    public void getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据就诊流水号获取本次就诊的所有红外检测报告列表:返回检查和报告信息
     * </pre>
     */
    public void getInfraredDetectionReportByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.InfraredDetectionReportListResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInfraredDetectionReportByOutpatientNoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据检查号和算法标志获取算法结果（全部算法数据）
     * </pre>
     */
    public void getTAlgoRecordData(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTAlgoRecordDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *外治
     *获取全部外治类型
     * </pre>
     */
    public void externalTreatmentPlanTypeGet(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanTypeGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public void externalTreatmentPlanMechanism(thallo.ThalloMedicalAdvice.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void externalTreatmentPlanList(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public void externalTreatmentPlanInfo(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public void externalTreatmentPlanCreate(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public void externalTreatmentPlanCancel(thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCancelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *授权外治方案类型
     * </pre>
     */
    public void externalTreatmentEmpower(thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentEmpowerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public void externalTreatmentConsumableList(thallo.ThalloExternalConsumable.GetAuthListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.GetAuthListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentConsumableListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public void externalTreatmentExecPlanCancel(thallo.ThalloOrderService.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentExecPlanCancelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public void externalTreatmentPlanListByType(thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListByTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据 //todo 包装报告平台的接口，返回string
     * </pre>
     */
    public void medicalReportDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.MedicalReportDetailResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMedicalReportDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告pdf string
     * </pre>
     */
    public void infraredMedicalReportPdf(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInfraredMedicalReportPdfMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据
     * </pre>
     */
    public void infraredMedicalReport(apollo.report.ReportOuterClass.GetByReportIdReq request,
        io.grpc.stub.StreamObserver<apollo.report.ReportOuterClass.GetByReportIdResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInfraredMedicalReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 添加设备并绑定机构
     * </pre>
     */
    public void addDeviceAndBindMechanism(openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddDeviceAndBindMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public void unbindDevice(device.Device.UnBindRequest request,
        io.grpc.stub.StreamObserver<device.Device.UnBindResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnbindDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public void updateDevice(device.Device.UpdateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.UpdateDeviceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构信息
     * </pre>
     */
    public void getMechanismInfo(apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMechanismInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 第三方药品入库
     * </pre>
     */
    public void createOrUpdate(gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateOrUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建饮片、颗粒等处方信息
     * </pre>
     */
    public void createPrescription(openapiV1.OpenapiV1Class.CreatePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public void medicalAdviceUpdate(thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMedicalAdviceUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 证候字典搜索
     * </pre>
     */
    public void syndromeSearch(apollo.syndrome.SyndromeOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSyndromeSearchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 诊断字典搜索
     * </pre>
     */
    public void medicineDiagnosisSearch(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMedicineDiagnosisSearchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public void chargeCreateTCharge(data.medical.Charge.TCharge request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChargeCreateTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 同步外治缴费
     * </pre>
     */
    public void syncExternalTreatmentCharge(openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSyncExternalTreatmentChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public void getTChargeByThirdIds(data.medical.Charge.ThirdRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTChargeByThirdIdsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public void refundsTCharge(data.medical.Charge.RefundsRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefundsTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public void paymentTCharge(data.medical.Charge.ListChargeRequest request,
        io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPaymentTChargeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建科室
     * </pre>
     */
    public void departmentCreate(apollo.department.DepartmentClass.DepartmentAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public void saveWebhookConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveWebhookConfigMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新机构信息
     * </pre>
     */
    public void saveMechanismInfo(apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMechanismInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 开放式问诊
     * </pre>
     */
    public void openConsultation(openapiV1.OpenapiV1Class.OpenConsultationRequest request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.Conversation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOpenConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取素问报告及his报告
     * </pre>
     */
    public void getSuWenAndHisReport(openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSuWenAndHisReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过手机号获取报告列表
     * </pre>
     */
    public void getReportByPhone(openapiV1.OpenapiV1Class.GetReportsByPhoneRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetReportsByPhoneResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportByPhoneMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class OpenapiBlockingStub extends io.grpc.stub.AbstractBlockingStub<OpenapiBlockingStub> {
    private OpenapiBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenapiBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenapiBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *认证
     * </pre>
     */
    public openapiV1.OpenapiV1Class.AuthResponse auth(openapiV1.OpenapiV1Class.AuthRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取认证code
     * </pre>
     */
    public openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse getAuthCode(openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAuthCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *创建机构
     * </pre>
     */
    public com.google.protobuf.Empty createOrganization(openapiV1.OpenapiV1Class.CreateOrganizationReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateOrganizationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *修改机构名称
     * </pre>
     */
    public com.google.protobuf.Empty updateOrganizationName(openapiV1.OpenapiV1Class.UpdateOrganizationNameReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateOrganizationNameMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *创建患者主索引
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse patientCreate(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *修改患者信息
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse patientUpdate(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取患者详情
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo patientGet(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取患者列表
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse patientList(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *创建患者病历
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse patientMedicalRecordCreate(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse patientMedicalRecordUpdate(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient patientMedicalRecordGet(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse patientMedicalRecordList(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *病例归档
     * </pre>
     */
    public com.google.protobuf.Empty medicalRecordFile(zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMedicalRecordFileMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新病历（素问）
     * </pre>
     */
    public com.google.protobuf.Empty updateMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *检查
     *根据机构号获取支持的检查类型
     * </pre>
     */
    public apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse checkTypeFromMechanism(apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckTypeFromMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据机构号获取某个类型检查配置的报告列表
     * </pre>
     */
    public apollo.report.ReportOuterClass.ListResponse checkReportFromMechanism(apollo.report.ReportOuterClass.MechanismCheckReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckReportFromMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *开立检查
     * </pre>
     */
    public data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse createPatientCheck(data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePatientCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *取消检查
     * </pre>
     */
    public device.Check.CheckIdStatusResponse cancelPatientCheck(device.Check.CheckIdStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelPatientCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据检查号检查详情
     * </pre>
     */
    public device.Check.CheckRecordVo checkInfo(device.Check.CheckIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据患者号和机构号获取患者做过的检查，支持检查类型、事件等条件筛选
     * </pre>
     */
    public device.Check.CheckInfoListVoPageResponse checkList(device.Check.ClinicCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public device.DeviceModel.QueryDeviceModelByTypeResponse queryEnableDeviceModelByType(device.DeviceModel.QueryDeviceModelByTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryEnableDeviceModelByTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据检查号获取检查生成的报告列表
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetListResponse getList(data.medical.InfraredMedicalReportClass.GetListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据检查号红外检查原始图像数据
     * </pre>
     */
    public data.medical.InfraredCheck.ListInfraredCheckResponse infraredImage(data.medical.InfraredCheck.GetTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInfraredImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据检查号获取舌面脉原始图像数据
     * </pre>
     */
    public data.medical.PatientImage.TPatientImage tPatientImage(data.medical.PatientImage.GetTPatientImageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTPatientImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据检查号和算法标志获取算法结果
     * </pre>
     */
    public data.medical.AlgoRecord.TAlgoRecord getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据就诊流水号获取本次就诊的所有红外检测报告列表:返回检查和报告信息
     * </pre>
     */
    public openapiV1.OpenapiV1Class.InfraredDetectionReportListResp getInfraredDetectionReportByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInfraredDetectionReportByOutpatientNoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据检查号和算法标志获取算法结果（全部算法数据）
     * </pre>
     */
    public openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp getTAlgoRecordData(data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTAlgoRecordDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *外治
     *获取全部外治类型
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp externalTreatmentPlanTypeGet(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanTypeGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.SearchPlanResponse externalTreatmentPlanMechanism(thallo.ThalloMedicalAdvice.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse externalTreatmentPlanList(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse externalTreatmentPlanInfo(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan externalTreatmentPlanCreate(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public com.google.protobuf.Empty externalTreatmentPlanCancel(thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanCancelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *授权外治方案类型
     * </pre>
     */
    public com.google.protobuf.Empty externalTreatmentEmpower(thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentEmpowerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public thallo.ThalloExternalConsumable.GetAuthListResponse externalTreatmentConsumableList(thallo.ThalloExternalConsumable.GetAuthListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentConsumableListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public com.google.protobuf.Empty externalTreatmentExecPlanCancel(thallo.ThalloOrderService.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentExecPlanCancelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse externalTreatmentPlanListByType(thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanListByTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据 //todo 包装报告平台的接口，返回string
     * </pre>
     */
    public openapiV1.OpenapiV1Class.MedicalReportDetailResp medicalReportDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMedicalReportDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告pdf string
     * </pre>
     */
    public openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse infraredMedicalReportPdf(data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInfraredMedicalReportPdfMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据
     * </pre>
     */
    public apollo.report.ReportOuterClass.GetByReportIdResp infraredMedicalReport(apollo.report.ReportOuterClass.GetByReportIdReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInfraredMedicalReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 添加设备并绑定机构
     * </pre>
     */
    public openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse addDeviceAndBindMechanism(openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddDeviceAndBindMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public device.Device.UnBindResponse unbindDevice(device.Device.UnBindRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUnbindDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public device.Device.UpdateDeviceResponse updateDevice(device.Device.UpdateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构信息
     * </pre>
     */
    public apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem getMechanismInfo(apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMechanismInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 第三方药品入库
     * </pre>
     */
    public com.google.protobuf.Empty createOrUpdate(gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateOrUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建饮片、颗粒等处方信息
     * </pre>
     */
    public com.google.protobuf.Empty createPrescription(openapiV1.OpenapiV1Class.CreatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.CreateUpdateResponse medicalAdviceUpdate(thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMedicalAdviceUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 证候字典搜索
     * </pre>
     */
    public apollo.syndrome.SyndromeOuterClass.ListResponse syndromeSearch(apollo.syndrome.SyndromeOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSyndromeSearchMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 诊断字典搜索
     * </pre>
     */
    public apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse medicineDiagnosisSearch(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMedicineDiagnosisSearchMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public data.medical.Charge.ChargeResponse chargeCreateTCharge(data.medical.Charge.TCharge request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChargeCreateTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 同步外治缴费
     * </pre>
     */
    public com.google.protobuf.Empty syncExternalTreatmentCharge(openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSyncExternalTreatmentChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public data.medical.Charge.ListChargeRequest getTChargeByThirdIds(data.medical.Charge.ThirdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTChargeByThirdIdsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public data.medical.Charge.ChargeResponse refundsTCharge(data.medical.Charge.RefundsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefundsTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public data.medical.Charge.ChargeResponse paymentTCharge(data.medical.Charge.ListChargeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPaymentTChargeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建科室
     * </pre>
     */
    public com.google.protobuf.Empty departmentCreate(apollo.department.DepartmentClass.DepartmentAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public com.google.protobuf.Empty saveWebhookConfig(apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveWebhookConfigMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新机构信息
     * </pre>
     */
    public com.google.protobuf.Empty saveMechanismInfo(apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMechanismInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 开放式问诊
     * </pre>
     */
    public apollo.open_consultation.OpenConsultationOuterClass.Conversation openConsultation(openapiV1.OpenapiV1Class.OpenConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOpenConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取素问报告及his报告
     * </pre>
     */
    public openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse getSuWenAndHisReport(openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSuWenAndHisReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过手机号获取报告列表
     * </pre>
     */
    public openapiV1.OpenapiV1Class.GetReportsByPhoneResponse getReportByPhone(openapiV1.OpenapiV1Class.GetReportsByPhoneRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportByPhoneMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class OpenapiFutureStub extends io.grpc.stub.AbstractFutureStub<OpenapiFutureStub> {
    private OpenapiFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenapiFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenapiFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *认证
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.AuthResponse> auth(
        openapiV1.OpenapiV1Class.AuthRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取认证code
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse> getAuthCode(
        openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAuthCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *创建机构
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createOrganization(
        openapiV1.OpenapiV1Class.CreateOrganizationReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateOrganizationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *修改机构名称
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateOrganizationName(
        openapiV1.OpenapiV1Class.UpdateOrganizationNameReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateOrganizationNameMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *创建患者主索引
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> patientCreate(
        data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *修改患者信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> patientUpdate(
        data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取患者详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> patientGet(
        data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取患者列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> patientList(
        data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *创建患者病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> patientMedicalRecordCreate(
        data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> patientMedicalRecordUpdate(
        data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> patientMedicalRecordGet(
        data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> patientMedicalRecordList(
        data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *病例归档
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> medicalRecordFile(
        zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMedicalRecordFileMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新病历（素问）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateMedicalRecord(
        apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *检查
     *根据机构号获取支持的检查类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse> checkTypeFromMechanism(
        apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckTypeFromMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据机构号获取某个类型检查配置的报告列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.report.ReportOuterClass.ListResponse> checkReportFromMechanism(
        apollo.report.ReportOuterClass.MechanismCheckReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckReportFromMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *开立检查
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> createPatientCheck(
        data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePatientCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *取消检查
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckIdStatusResponse> cancelPatientCheck(
        device.Check.CheckIdStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelPatientCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据检查号检查详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckRecordVo> checkInfo(
        device.Check.CheckIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据患者号和机构号获取患者做过的检查，支持检查类型、事件等条件筛选
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckInfoListVoPageResponse> checkList(
        device.Check.ClinicCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过设备类型查询设备型号信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.DeviceModel.QueryDeviceModelByTypeResponse> queryEnableDeviceModelByType(
        device.DeviceModel.QueryDeviceModelByTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryEnableDeviceModelByTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据检查号获取检查生成的报告列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetListResponse> getList(
        data.medical.InfraredMedicalReportClass.GetListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据检查号红外检查原始图像数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredCheck.ListInfraredCheckResponse> infraredImage(
        data.medical.InfraredCheck.GetTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInfraredImageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据检查号获取舌面脉原始图像数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.PatientImage.TPatientImage> tPatientImage(
        data.medical.PatientImage.GetTPatientImageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTPatientImageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据检查号和算法标志获取算法结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.TAlgoRecord> getTAlgoRecord(
        data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据就诊流水号获取本次就诊的所有红外检测报告列表:返回检查和报告信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.InfraredDetectionReportListResp> getInfraredDetectionReportByOutpatientNo(
        apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInfraredDetectionReportByOutpatientNoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据检查号和算法标志获取算法结果（全部算法数据）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp> getTAlgoRecordData(
        data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTAlgoRecordDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *外治
     *获取全部外治类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> externalTreatmentPlanTypeGet(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanTypeGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.SearchPlanResponse> externalTreatmentPlanMechanism(
        thallo.ThalloMedicalAdvice.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> externalTreatmentPlanList(
        thallo.ThalloExternalTreatmentPlan.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> externalTreatmentPlanInfo(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> externalTreatmentPlanCreate(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> externalTreatmentPlanCancel(
        thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCancelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *授权外治方案类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> externalTreatmentEmpower(
        thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentEmpowerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalConsumable.GetAuthListResponse> externalTreatmentConsumableList(
        thallo.ThalloExternalConsumable.GetAuthListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentConsumableListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> externalTreatmentExecPlanCancel(
        thallo.ThalloOrderService.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentExecPlanCancelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> externalTreatmentPlanListByType(
        thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListByTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据 //todo 包装报告平台的接口，返回string
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.MedicalReportDetailResp> medicalReportDetail(
        data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMedicalReportDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告pdf string
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse> infraredMedicalReportPdf(
        data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInfraredMedicalReportPdfMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告结构化数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.report.ReportOuterClass.GetByReportIdResp> infraredMedicalReport(
        apollo.report.ReportOuterClass.GetByReportIdReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInfraredMedicalReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 添加设备并绑定机构
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse> addDeviceAndBindMechanism(
        openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddDeviceAndBindMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.UnBindResponse> unbindDevice(
        device.Device.UnBindRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUnbindDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.UpdateDeviceResponse> updateDevice(
        device.Device.UpdateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem> getMechanismInfo(
        apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMechanismInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 第三方药品入库
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createOrUpdate(
        gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateOrUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建饮片、颗粒等处方信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createPrescription(
        openapiV1.OpenapiV1Class.CreatePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.CreateUpdateResponse> medicalAdviceUpdate(
        thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMedicalAdviceUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 证候字典搜索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.syndrome.SyndromeOuterClass.ListResponse> syndromeSearch(
        apollo.syndrome.SyndromeOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSyndromeSearchMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 诊断字典搜索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> medicineDiagnosisSearch(
        apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMedicineDiagnosisSearchMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建收费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ChargeResponse> chargeCreateTCharge(
        data.medical.Charge.TCharge request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChargeCreateTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 同步外治缴费
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> syncExternalTreatmentCharge(
        openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSyncExternalTreatmentChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *通过三方id批量查询缴费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ListChargeRequest> getTChargeByThirdIds(
        data.medical.Charge.ThirdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTChargeByThirdIdsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *取消/退费
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ChargeResponse> refundsTCharge(
        data.medical.Charge.RefundsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefundsTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量缴费
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.Charge.ChargeResponse> paymentTCharge(
        data.medical.Charge.ListChargeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPaymentTChargeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建科室
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> departmentCreate(
        apollo.department.DepartmentClass.DepartmentAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 机构只保存webhook配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> saveWebhookConfig(
        apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveWebhookConfigMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新机构信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> saveMechanismInfo(
        apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMechanismInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 开放式问诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.open_consultation.OpenConsultationOuterClass.Conversation> openConsultation(
        openapiV1.OpenapiV1Class.OpenConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOpenConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取素问报告及his报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse> getSuWenAndHisReport(
        openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSuWenAndHisReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过手机号获取报告列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.GetReportsByPhoneResponse> getReportByPhone(
        openapiV1.OpenapiV1Class.GetReportsByPhoneRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportByPhoneMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_AUTH = 0;
  private static final int METHODID_GET_AUTH_CODE = 1;
  private static final int METHODID_CREATE_ORGANIZATION = 2;
  private static final int METHODID_UPDATE_ORGANIZATION_NAME = 3;
  private static final int METHODID_PATIENT_CREATE = 4;
  private static final int METHODID_PATIENT_UPDATE = 5;
  private static final int METHODID_PATIENT_GET = 6;
  private static final int METHODID_PATIENT_LIST = 7;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_CREATE = 8;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_UPDATE = 9;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_GET = 10;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_LIST = 11;
  private static final int METHODID_MEDICAL_RECORD_FILE = 12;
  private static final int METHODID_UPDATE_MEDICAL_RECORD = 13;
  private static final int METHODID_CHECK_TYPE_FROM_MECHANISM = 14;
  private static final int METHODID_CHECK_REPORT_FROM_MECHANISM = 15;
  private static final int METHODID_CREATE_PATIENT_CHECK = 16;
  private static final int METHODID_CANCEL_PATIENT_CHECK = 17;
  private static final int METHODID_CHECK_INFO = 18;
  private static final int METHODID_CHECK_LIST = 19;
  private static final int METHODID_QUERY_ENABLE_DEVICE_MODEL_BY_TYPE = 20;
  private static final int METHODID_GET_LIST = 21;
  private static final int METHODID_INFRARED_IMAGE = 22;
  private static final int METHODID_TPATIENT_IMAGE = 23;
  private static final int METHODID_GET_TALGO_RECORD = 24;
  private static final int METHODID_GET_INFRARED_DETECTION_REPORT_BY_OUTPATIENT_NO = 25;
  private static final int METHODID_GET_TALGO_RECORD_DATA = 26;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_TYPE_GET = 27;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_MECHANISM = 28;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_LIST = 29;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_INFO = 30;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_CREATE = 31;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_CANCEL = 32;
  private static final int METHODID_EXTERNAL_TREATMENT_EMPOWER = 33;
  private static final int METHODID_EXTERNAL_TREATMENT_CONSUMABLE_LIST = 34;
  private static final int METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CANCEL = 35;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_LIST_BY_TYPE = 36;
  private static final int METHODID_MEDICAL_REPORT_DETAIL = 37;
  private static final int METHODID_INFRARED_MEDICAL_REPORT_PDF = 38;
  private static final int METHODID_INFRARED_MEDICAL_REPORT = 39;
  private static final int METHODID_ADD_DEVICE_AND_BIND_MECHANISM = 40;
  private static final int METHODID_UNBIND_DEVICE = 41;
  private static final int METHODID_UPDATE_DEVICE = 42;
  private static final int METHODID_GET_MECHANISM_INFO = 43;
  private static final int METHODID_CREATE_OR_UPDATE = 44;
  private static final int METHODID_CREATE_PRESCRIPTION = 45;
  private static final int METHODID_MEDICAL_ADVICE_UPDATE = 46;
  private static final int METHODID_SYNDROME_SEARCH = 47;
  private static final int METHODID_MEDICINE_DIAGNOSIS_SEARCH = 48;
  private static final int METHODID_CHARGE_CREATE_TCHARGE = 49;
  private static final int METHODID_SYNC_EXTERNAL_TREATMENT_CHARGE = 50;
  private static final int METHODID_GET_TCHARGE_BY_THIRD_IDS = 51;
  private static final int METHODID_REFUNDS_TCHARGE = 52;
  private static final int METHODID_PAYMENT_TCHARGE = 53;
  private static final int METHODID_DEPARTMENT_CREATE = 54;
  private static final int METHODID_SAVE_WEBHOOK_CONFIG = 55;
  private static final int METHODID_SAVE_MECHANISM_INFO = 56;
  private static final int METHODID_OPEN_CONSULTATION = 57;
  private static final int METHODID_GET_SU_WEN_AND_HIS_REPORT = 58;
  private static final int METHODID_GET_REPORT_BY_PHONE = 59;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OpenapiImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OpenapiImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_AUTH:
          serviceImpl.auth((openapiV1.OpenapiV1Class.AuthRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AuthResponse>) responseObserver);
          break;
        case METHODID_GET_AUTH_CODE:
          serviceImpl.getAuthCode((openapiV1.OpenapiV1Class.GenAuthorizationCodeRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GenAuthorizationCodeResponse>) responseObserver);
          break;
        case METHODID_CREATE_ORGANIZATION:
          serviceImpl.createOrganization((openapiV1.OpenapiV1Class.CreateOrganizationReq) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_ORGANIZATION_NAME:
          serviceImpl.updateOrganizationName((openapiV1.OpenapiV1Class.UpdateOrganizationNameReq) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_PATIENT_CREATE:
          serviceImpl.patientCreate((data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_PATIENT_UPDATE:
          serviceImpl.patientUpdate((data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_PATIENT_GET:
          serviceImpl.patientGet((data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>) responseObserver);
          break;
        case METHODID_PATIENT_LIST:
          serviceImpl.patientList((data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_CREATE:
          serviceImpl.patientMedicalRecordCreate((data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_UPDATE:
          serviceImpl.patientMedicalRecordUpdate((data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_GET:
          serviceImpl.patientMedicalRecordGet((data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_LIST:
          serviceImpl.patientMedicalRecordList((data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_MEDICAL_RECORD_FILE:
          serviceImpl.medicalRecordFile((zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_MEDICAL_RECORD:
          serviceImpl.updateMedicalRecord((apollo.medical_record.MedicalRecordOuterClass.MedicalRecord) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CHECK_TYPE_FROM_MECHANISM:
          serviceImpl.checkTypeFromMechanism((apollo.mechanism_config.MechanismConfigClass.MechanismConfigListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_config.MechanismConfigClass.MechanismConfigListResponse>) responseObserver);
          break;
        case METHODID_CHECK_REPORT_FROM_MECHANISM:
          serviceImpl.checkReportFromMechanism((apollo.report.ReportOuterClass.MechanismCheckReq) request,
              (io.grpc.stub.StreamObserver<apollo.report.ReportOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE_PATIENT_CHECK:
          serviceImpl.createPatientCheck((data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse>) responseObserver);
          break;
        case METHODID_CANCEL_PATIENT_CHECK:
          serviceImpl.cancelPatientCheck((device.Check.CheckIdStatusRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse>) responseObserver);
          break;
        case METHODID_CHECK_INFO:
          serviceImpl.checkInfo((device.Check.CheckIdRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckRecordVo>) responseObserver);
          break;
        case METHODID_CHECK_LIST:
          serviceImpl.checkList((device.Check.ClinicCheckQueryDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_QUERY_ENABLE_DEVICE_MODEL_BY_TYPE:
          serviceImpl.queryEnableDeviceModelByType((device.DeviceModel.QueryDeviceModelByTypeRequest) request,
              (io.grpc.stub.StreamObserver<device.DeviceModel.QueryDeviceModelByTypeResponse>) responseObserver);
          break;
        case METHODID_GET_LIST:
          serviceImpl.getList((data.medical.InfraredMedicalReportClass.GetListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse>) responseObserver);
          break;
        case METHODID_INFRARED_IMAGE:
          serviceImpl.infraredImage((data.medical.InfraredCheck.GetTInfraredCheckRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckResponse>) responseObserver);
          break;
        case METHODID_TPATIENT_IMAGE:
          serviceImpl.tPatientImage((data.medical.PatientImage.GetTPatientImageRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.PatientImage.TPatientImage>) responseObserver);
          break;
        case METHODID_GET_TALGO_RECORD:
          serviceImpl.getTAlgoRecord((data.medical.AlgoRecord.GetTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord>) responseObserver);
          break;
        case METHODID_GET_INFRARED_DETECTION_REPORT_BY_OUTPATIENT_NO:
          serviceImpl.getInfraredDetectionReportByOutpatientNo((apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.InfraredDetectionReportListResp>) responseObserver);
          break;
        case METHODID_GET_TALGO_RECORD_DATA:
          serviceImpl.getTAlgoRecordData((data.medical.AlgoRecord.GetTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetTAlgoRecordDataResp>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_TYPE_GET:
          serviceImpl.externalTreatmentPlanTypeGet((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_MECHANISM:
          serviceImpl.externalTreatmentPlanMechanism((thallo.ThalloMedicalAdvice.SearchPlanRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_LIST:
          serviceImpl.externalTreatmentPlanList((thallo.ThalloExternalTreatmentPlan.ListPlanRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_INFO:
          serviceImpl.externalTreatmentPlanInfo((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_CREATE:
          serviceImpl.externalTreatmentPlanCreate((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_CANCEL:
          serviceImpl.externalTreatmentPlanCancel((thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_EMPOWER:
          serviceImpl.externalTreatmentEmpower((thallo.ThalloMechanismExternalAuthorize.AuthorizeCreate) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_CONSUMABLE_LIST:
          serviceImpl.externalTreatmentConsumableList((thallo.ThalloExternalConsumable.GetAuthListRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.GetAuthListResponse>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CANCEL:
          serviceImpl.externalTreatmentExecPlanCancel((thallo.ThalloOrderService.InvalidRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_LIST_BY_TYPE:
          serviceImpl.externalTreatmentPlanListByType((thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse>) responseObserver);
          break;
        case METHODID_MEDICAL_REPORT_DETAIL:
          serviceImpl.medicalReportDetail((data.medical.InfraredMedicalReportClass.GetDetailRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.MedicalReportDetailResp>) responseObserver);
          break;
        case METHODID_INFRARED_MEDICAL_REPORT_PDF:
          serviceImpl.infraredMedicalReportPdf((data.medical.InfraredMedicalReportClass.GetDetailRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.InfraredMedicalReportPdfResponse>) responseObserver);
          break;
        case METHODID_INFRARED_MEDICAL_REPORT:
          serviceImpl.infraredMedicalReport((apollo.report.ReportOuterClass.GetByReportIdReq) request,
              (io.grpc.stub.StreamObserver<apollo.report.ReportOuterClass.GetByReportIdResp>) responseObserver);
          break;
        case METHODID_ADD_DEVICE_AND_BIND_MECHANISM:
          serviceImpl.addDeviceAndBindMechanism((openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AddDeviceAndBindMechanismResponse>) responseObserver);
          break;
        case METHODID_UNBIND_DEVICE:
          serviceImpl.unbindDevice((device.Device.UnBindRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.UnBindResponse>) responseObserver);
          break;
        case METHODID_UPDATE_DEVICE:
          serviceImpl.updateDevice((device.Device.UpdateDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.UpdateDeviceResponse>) responseObserver);
          break;
        case METHODID_GET_MECHANISM_INFO:
          serviceImpl.getMechanismInfo((apollo.mechanism_info.MechanismInfoClass.QueryMechanismInfoParams) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.MechanismInfoItem>) responseObserver);
          break;
        case METHODID_CREATE_OR_UPDATE:
          serviceImpl.createOrUpdate((gaea.GaeaThirdService.MedicamentStoreFromOutsideRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_PRESCRIPTION:
          serviceImpl.createPrescription((openapiV1.OpenapiV1Class.CreatePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MEDICAL_ADVICE_UPDATE:
          serviceImpl.medicalAdviceUpdate((thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CreateUpdateResponse>) responseObserver);
          break;
        case METHODID_SYNDROME_SEARCH:
          serviceImpl.syndromeSearch((apollo.syndrome.SyndromeOuterClass.SearchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_MEDICINE_DIAGNOSIS_SEARCH:
          serviceImpl.medicineDiagnosisSearch((apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CHARGE_CREATE_TCHARGE:
          serviceImpl.chargeCreateTCharge((data.medical.Charge.TCharge) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse>) responseObserver);
          break;
        case METHODID_SYNC_EXTERNAL_TREATMENT_CHARGE:
          serviceImpl.syncExternalTreatmentCharge((openapiV1.OpenapiV1Class.ExternalTreatmentChargeParam) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_TCHARGE_BY_THIRD_IDS:
          serviceImpl.getTChargeByThirdIds((data.medical.Charge.ThirdRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ListChargeRequest>) responseObserver);
          break;
        case METHODID_REFUNDS_TCHARGE:
          serviceImpl.refundsTCharge((data.medical.Charge.RefundsRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse>) responseObserver);
          break;
        case METHODID_PAYMENT_TCHARGE:
          serviceImpl.paymentTCharge((data.medical.Charge.ListChargeRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.Charge.ChargeResponse>) responseObserver);
          break;
        case METHODID_DEPARTMENT_CREATE:
          serviceImpl.departmentCreate((apollo.department.DepartmentClass.DepartmentAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SAVE_WEBHOOK_CONFIG:
          serviceImpl.saveWebhookConfig((apollo.mechanism_model_config.MechanismModelConfigClass.SaveWebhookConfigRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SAVE_MECHANISM_INFO:
          serviceImpl.saveMechanismInfo((apollo.mechanism_info.MechanismInfoClass.SaveMechanismInfoParams) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_OPEN_CONSULTATION:
          serviceImpl.openConsultation((openapiV1.OpenapiV1Class.OpenConsultationRequest) request,
              (io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.Conversation>) responseObserver);
          break;
        case METHODID_GET_SU_WEN_AND_HIS_REPORT:
          serviceImpl.getSuWenAndHisReport((openapiV1.OpenapiV1Class.GetSuWenAndHisReportRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetSuWenAndHisReportResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT_BY_PHONE:
          serviceImpl.getReportByPhone((openapiV1.OpenapiV1Class.GetReportsByPhoneRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.GetReportsByPhoneResponse>) responseObserver);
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

  private static abstract class OpenapiBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OpenapiBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return openapiV1.OpenapiV1Class.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Openapi");
    }
  }

  private static final class OpenapiFileDescriptorSupplier
      extends OpenapiBaseDescriptorSupplier {
    OpenapiFileDescriptorSupplier() {}
  }

  private static final class OpenapiMethodDescriptorSupplier
      extends OpenapiBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OpenapiMethodDescriptorSupplier(String methodName) {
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
      synchronized (OpenapiGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OpenapiFileDescriptorSupplier())
              .addMethod(getAuthMethod())
              .addMethod(getGetAuthCodeMethod())
              .addMethod(getCreateOrganizationMethod())
              .addMethod(getUpdateOrganizationNameMethod())
              .addMethod(getPatientCreateMethod())
              .addMethod(getPatientUpdateMethod())
              .addMethod(getPatientGetMethod())
              .addMethod(getPatientListMethod())
              .addMethod(getPatientMedicalRecordCreateMethod())
              .addMethod(getPatientMedicalRecordUpdateMethod())
              .addMethod(getPatientMedicalRecordGetMethod())
              .addMethod(getPatientMedicalRecordListMethod())
              .addMethod(getMedicalRecordFileMethod())
              .addMethod(getUpdateMedicalRecordMethod())
              .addMethod(getCheckTypeFromMechanismMethod())
              .addMethod(getCheckReportFromMechanismMethod())
              .addMethod(getCreatePatientCheckMethod())
              .addMethod(getCancelPatientCheckMethod())
              .addMethod(getCheckInfoMethod())
              .addMethod(getCheckListMethod())
              .addMethod(getQueryEnableDeviceModelByTypeMethod())
              .addMethod(getGetListMethod())
              .addMethod(getInfraredImageMethod())
              .addMethod(getTPatientImageMethod())
              .addMethod(getGetTAlgoRecordMethod())
              .addMethod(getGetInfraredDetectionReportByOutpatientNoMethod())
              .addMethod(getGetTAlgoRecordDataMethod())
              .addMethod(getExternalTreatmentPlanTypeGetMethod())
              .addMethod(getExternalTreatmentPlanMechanismMethod())
              .addMethod(getExternalTreatmentPlanListMethod())
              .addMethod(getExternalTreatmentPlanInfoMethod())
              .addMethod(getExternalTreatmentPlanCreateMethod())
              .addMethod(getExternalTreatmentPlanCancelMethod())
              .addMethod(getExternalTreatmentEmpowerMethod())
              .addMethod(getExternalTreatmentConsumableListMethod())
              .addMethod(getExternalTreatmentExecPlanCancelMethod())
              .addMethod(getExternalTreatmentPlanListByTypeMethod())
              .addMethod(getMedicalReportDetailMethod())
              .addMethod(getInfraredMedicalReportPdfMethod())
              .addMethod(getInfraredMedicalReportMethod())
              .addMethod(getAddDeviceAndBindMechanismMethod())
              .addMethod(getUnbindDeviceMethod())
              .addMethod(getUpdateDeviceMethod())
              .addMethod(getGetMechanismInfoMethod())
              .addMethod(getCreateOrUpdateMethod())
              .addMethod(getCreatePrescriptionMethod())
              .addMethod(getMedicalAdviceUpdateMethod())
              .addMethod(getSyndromeSearchMethod())
              .addMethod(getMedicineDiagnosisSearchMethod())
              .addMethod(getChargeCreateTChargeMethod())
              .addMethod(getSyncExternalTreatmentChargeMethod())
              .addMethod(getGetTChargeByThirdIdsMethod())
              .addMethod(getRefundsTChargeMethod())
              .addMethod(getPaymentTChargeMethod())
              .addMethod(getDepartmentCreateMethod())
              .addMethod(getSaveWebhookConfigMethod())
              .addMethod(getSaveMechanismInfoMethod())
              .addMethod(getOpenConsultationMethod())
              .addMethod(getGetSuWenAndHisReportMethod())
              .addMethod(getGetReportByPhoneMethod())
              .build();
        }
      }
    }
    return result;
  }
}
