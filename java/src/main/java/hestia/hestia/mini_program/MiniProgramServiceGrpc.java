package hestia.mini_program;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hestia/mini_program/mini_program.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MiniProgramServiceGrpc {

  private MiniProgramServiceGrpc() {}

  public static final String SERVICE_NAME = "hestia.mini_program.MiniProgramService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.LoginParams,
      hestia.mini_program.MiniProgram.LoginResponse> getLoginMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Login",
      requestType = hestia.mini_program.MiniProgram.LoginParams.class,
      responseType = hestia.mini_program.MiniProgram.LoginResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.LoginParams,
      hestia.mini_program.MiniProgram.LoginResponse> getLoginMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.LoginParams, hestia.mini_program.MiniProgram.LoginResponse> getLoginMethod;
    if ((getLoginMethod = MiniProgramServiceGrpc.getLoginMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getLoginMethod = MiniProgramServiceGrpc.getLoginMethod) == null) {
          MiniProgramServiceGrpc.getLoginMethod = getLoginMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.LoginParams, hestia.mini_program.MiniProgram.LoginResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Login"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.LoginParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.LoginResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("Login"))
              .build();
        }
      }
    }
    return getLoginMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      com.google.protobuf.Empty> getLoginOutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "LoginOut",
      requestType = com.google.protobuf.Empty.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      com.google.protobuf.Empty> getLoginOutMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, com.google.protobuf.Empty> getLoginOutMethod;
    if ((getLoginOutMethod = MiniProgramServiceGrpc.getLoginOutMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getLoginOutMethod = MiniProgramServiceGrpc.getLoginOutMethod) == null) {
          MiniProgramServiceGrpc.getLoginOutMethod = getLoginOutMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "LoginOut"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("LoginOut"))
              .build();
        }
      }
    }
    return getLoginOutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.UserInfoParams,
      apollo.user.UserOuterClass.User> getUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UserInfo",
      requestType = hestia.mini_program.MiniProgram.UserInfoParams.class,
      responseType = apollo.user.UserOuterClass.User.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.UserInfoParams,
      apollo.user.UserOuterClass.User> getUserInfoMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.UserInfoParams, apollo.user.UserOuterClass.User> getUserInfoMethod;
    if ((getUserInfoMethod = MiniProgramServiceGrpc.getUserInfoMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getUserInfoMethod = MiniProgramServiceGrpc.getUserInfoMethod) == null) {
          MiniProgramServiceGrpc.getUserInfoMethod = getUserInfoMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.UserInfoParams, apollo.user.UserOuterClass.User>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.UserInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.user.UserOuterClass.User.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("UserInfo"))
              .build();
        }
      }
    }
    return getUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryCheckListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryCheckList",
      requestType = device.Check.ClinicCheckQueryDtoRequest.class,
      responseType = device.Check.CheckInfoListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryCheckListMethod() {
    io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse> getQueryCheckListMethod;
    if ((getQueryCheckListMethod = MiniProgramServiceGrpc.getQueryCheckListMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getQueryCheckListMethod = MiniProgramServiceGrpc.getQueryCheckListMethod) == null) {
          MiniProgramServiceGrpc.getQueryCheckListMethod = getQueryCheckListMethod =
              io.grpc.MethodDescriptor.<device.Check.ClinicCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryCheckList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.ClinicCheckQueryDtoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckInfoListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("QueryCheckList"))
              .build();
        }
      }
    }
    return getQueryCheckListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest,
      data.medical.InfraredMedicalReportClass.GetListResponse> getGetReportInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReportInfo",
      requestType = data.medical.InfraredMedicalReportClass.GetListRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest,
      data.medical.InfraredMedicalReportClass.GetListResponse> getGetReportInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest, data.medical.InfraredMedicalReportClass.GetListResponse> getGetReportInfoMethod;
    if ((getGetReportInfoMethod = MiniProgramServiceGrpc.getGetReportInfoMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getGetReportInfoMethod = MiniProgramServiceGrpc.getGetReportInfoMethod) == null) {
          MiniProgramServiceGrpc.getGetReportInfoMethod = getGetReportInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetListRequest, data.medical.InfraredMedicalReportClass.GetListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReportInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("GetReportInfo"))
              .build();
        }
      }
    }
    return getGetReportInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      data.medical.InfraredMedicalReportClass.GetDetailResponse> getGetReportDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReportDetail",
      requestType = data.medical.InfraredMedicalReportClass.GetDetailRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetDetailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      data.medical.InfraredMedicalReportClass.GetDetailResponse> getGetReportDetailMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest, data.medical.InfraredMedicalReportClass.GetDetailResponse> getGetReportDetailMethod;
    if ((getGetReportDetailMethod = MiniProgramServiceGrpc.getGetReportDetailMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getGetReportDetailMethod = MiniProgramServiceGrpc.getGetReportDetailMethod) == null) {
          MiniProgramServiceGrpc.getGetReportDetailMethod = getGetReportDetailMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetDetailRequest, data.medical.InfraredMedicalReportClass.GetDetailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReportDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetDetailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("GetReportDetail"))
              .build();
        }
      }
    }
    return getGetReportDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetTicketParams,
      hestia.mini_program.MiniProgram.GetTicketResponse> getGetTicketMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTicket",
      requestType = hestia.mini_program.MiniProgram.GetTicketParams.class,
      responseType = hestia.mini_program.MiniProgram.GetTicketResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetTicketParams,
      hestia.mini_program.MiniProgram.GetTicketResponse> getGetTicketMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetTicketParams, hestia.mini_program.MiniProgram.GetTicketResponse> getGetTicketMethod;
    if ((getGetTicketMethod = MiniProgramServiceGrpc.getGetTicketMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getGetTicketMethod = MiniProgramServiceGrpc.getGetTicketMethod) == null) {
          MiniProgramServiceGrpc.getGetTicketMethod = getGetTicketMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.GetTicketParams, hestia.mini_program.MiniProgram.GetTicketResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTicket"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.GetTicketParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.GetTicketResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("GetTicket"))
              .build();
        }
      }
    }
    return getGetTicketMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetDateRangeTicketParams,
      hestia.mini_program.MiniProgram.GetDateRangeTicketResponse> getGetDateRangeTicketMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDateRangeTicket",
      requestType = hestia.mini_program.MiniProgram.GetDateRangeTicketParams.class,
      responseType = hestia.mini_program.MiniProgram.GetDateRangeTicketResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetDateRangeTicketParams,
      hestia.mini_program.MiniProgram.GetDateRangeTicketResponse> getGetDateRangeTicketMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetDateRangeTicketParams, hestia.mini_program.MiniProgram.GetDateRangeTicketResponse> getGetDateRangeTicketMethod;
    if ((getGetDateRangeTicketMethod = MiniProgramServiceGrpc.getGetDateRangeTicketMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getGetDateRangeTicketMethod = MiniProgramServiceGrpc.getGetDateRangeTicketMethod) == null) {
          MiniProgramServiceGrpc.getGetDateRangeTicketMethod = getGetDateRangeTicketMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.GetDateRangeTicketParams, hestia.mini_program.MiniProgram.GetDateRangeTicketResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDateRangeTicket"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.GetDateRangeTicketParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.GetDateRangeTicketResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("GetDateRangeTicket"))
              .build();
        }
      }
    }
    return getGetDateRangeTicketMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getGetMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMechanism",
      requestType = apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams.class,
      responseType = apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams,
      apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getGetMechanismMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getGetMechanismMethod;
    if ((getGetMechanismMethod = MiniProgramServiceGrpc.getGetMechanismMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getGetMechanismMethod = MiniProgramServiceGrpc.getGetMechanismMethod) == null) {
          MiniProgramServiceGrpc.getGetMechanismMethod = getGetMechanismMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams, apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("GetMechanism"))
              .build();
        }
      }
    }
    return getGetMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest,
      com.google.protobuf.Empty> getGetReportPhoneCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReportPhoneCode",
      requestType = hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest,
      com.google.protobuf.Empty> getGetReportPhoneCodeMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest, com.google.protobuf.Empty> getGetReportPhoneCodeMethod;
    if ((getGetReportPhoneCodeMethod = MiniProgramServiceGrpc.getGetReportPhoneCodeMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getGetReportPhoneCodeMethod = MiniProgramServiceGrpc.getGetReportPhoneCodeMethod) == null) {
          MiniProgramServiceGrpc.getGetReportPhoneCodeMethod = getGetReportPhoneCodeMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReportPhoneCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("GetReportPhoneCode"))
              .build();
        }
      }
    }
    return getGetReportPhoneCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest,
      hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse> getVerifyPhoneCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VerifyPhoneCode",
      requestType = hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest.class,
      responseType = hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest,
      hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse> getVerifyPhoneCodeMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest, hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse> getVerifyPhoneCodeMethod;
    if ((getVerifyPhoneCodeMethod = MiniProgramServiceGrpc.getVerifyPhoneCodeMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getVerifyPhoneCodeMethod = MiniProgramServiceGrpc.getVerifyPhoneCodeMethod) == null) {
          MiniProgramServiceGrpc.getVerifyPhoneCodeMethod = getVerifyPhoneCodeMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest, hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VerifyPhoneCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("VerifyPhoneCode"))
              .build();
        }
      }
    }
    return getVerifyPhoneCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest,
      data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> getArchivesRelationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ArchivesRelation",
      requestType = data.medical.MedicalRecordUserInfo.ArchivesRelationRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.ArchivesRelationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest,
      data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> getArchivesRelationMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest, data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> getArchivesRelationMethod;
    if ((getArchivesRelationMethod = MiniProgramServiceGrpc.getArchivesRelationMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getArchivesRelationMethod = MiniProgramServiceGrpc.getArchivesRelationMethod) == null) {
          MiniProgramServiceGrpc.getArchivesRelationMethod = getArchivesRelationMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest, data.medical.MedicalRecordUserInfo.ArchivesRelationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ArchivesRelation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ArchivesRelationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ArchivesRelationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("ArchivesRelation"))
              .build();
        }
      }
    }
    return getArchivesRelationMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MiniProgramServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MiniProgramServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MiniProgramServiceStub>() {
        @java.lang.Override
        public MiniProgramServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MiniProgramServiceStub(channel, callOptions);
        }
      };
    return MiniProgramServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MiniProgramServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MiniProgramServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MiniProgramServiceBlockingStub>() {
        @java.lang.Override
        public MiniProgramServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MiniProgramServiceBlockingStub(channel, callOptions);
        }
      };
    return MiniProgramServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MiniProgramServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MiniProgramServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MiniProgramServiceFutureStub>() {
        @java.lang.Override
        public MiniProgramServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MiniProgramServiceFutureStub(channel, callOptions);
        }
      };
    return MiniProgramServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MiniProgramServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *小程序登录
     * </pre>
     */
    public void login(hestia.mini_program.MiniProgram.LoginParams request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.LoginResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLoginMethod(), responseObserver);
    }

    /**
     * <pre>
     *小程序登出
     * </pre>
     */
    public void loginOut(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLoginOutMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取用户信息
     * </pre>
     */
    public void userInfo(hestia.mini_program.MiniProgram.UserInfoParams request,
        io.grpc.stub.StreamObserver<apollo.user.UserOuterClass.User> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取检查列表
     * </pre>
     */
    public void queryCheckList(device.Check.ClinicCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryCheckListMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取报告内容
     * </pre>
     */
    public void getReportInfo(data.medical.InfraredMedicalReportClass.GetListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据报告id获取报告摘要
     * </pre>
     */
    public void getReportDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetDetailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取票号余额
     * </pre>
     */
    public void getTicket(hestia.mini_program.MiniProgram.GetTicketParams request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.GetTicketResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTicketMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取时间段的余票
     * </pre>
     */
    public void getDateRangeTicket(hestia.mini_program.MiniProgram.GetDateRangeTicketParams request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.GetDateRangeTicketResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDateRangeTicketMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取可预约的机构
     * </pre>
     */
    public void getMechanism(apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取报告手机号验证码
     * </pre>
     */
    public void getReportPhoneCode(hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportPhoneCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     *校验报告手机号验证码
     * </pre>
     */
    public void verifyPhoneCode(hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVerifyPhoneCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public void archivesRelation(data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getArchivesRelationMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getLoginMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.LoginParams,
                hestia.mini_program.MiniProgram.LoginResponse>(
                  this, METHODID_LOGIN)))
          .addMethod(
            getLoginOutMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                com.google.protobuf.Empty>(
                  this, METHODID_LOGIN_OUT)))
          .addMethod(
            getUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.UserInfoParams,
                apollo.user.UserOuterClass.User>(
                  this, METHODID_USER_INFO)))
          .addMethod(
            getQueryCheckListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.ClinicCheckQueryDtoRequest,
                device.Check.CheckInfoListVoPageResponse>(
                  this, METHODID_QUERY_CHECK_LIST)))
          .addMethod(
            getGetReportInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetListRequest,
                data.medical.InfraredMedicalReportClass.GetListResponse>(
                  this, METHODID_GET_REPORT_INFO)))
          .addMethod(
            getGetReportDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetDetailRequest,
                data.medical.InfraredMedicalReportClass.GetDetailResponse>(
                  this, METHODID_GET_REPORT_DETAIL)))
          .addMethod(
            getGetTicketMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.GetTicketParams,
                hestia.mini_program.MiniProgram.GetTicketResponse>(
                  this, METHODID_GET_TICKET)))
          .addMethod(
            getGetDateRangeTicketMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.GetDateRangeTicketParams,
                hestia.mini_program.MiniProgram.GetDateRangeTicketResponse>(
                  this, METHODID_GET_DATE_RANGE_TICKET)))
          .addMethod(
            getGetMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams,
                apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse>(
                  this, METHODID_GET_MECHANISM)))
          .addMethod(
            getGetReportPhoneCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_GET_REPORT_PHONE_CODE)))
          .addMethod(
            getVerifyPhoneCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest,
                hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse>(
                  this, METHODID_VERIFY_PHONE_CODE)))
          .addMethod(
            getArchivesRelationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.ArchivesRelationRequest,
                data.medical.MedicalRecordUserInfo.ArchivesRelationResponse>(
                  this, METHODID_ARCHIVES_RELATION)))
          .build();
    }
  }

  /**
   */
  public static final class MiniProgramServiceStub extends io.grpc.stub.AbstractAsyncStub<MiniProgramServiceStub> {
    private MiniProgramServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MiniProgramServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MiniProgramServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *小程序登录
     * </pre>
     */
    public void login(hestia.mini_program.MiniProgram.LoginParams request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.LoginResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLoginMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *小程序登出
     * </pre>
     */
    public void loginOut(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLoginOutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取用户信息
     * </pre>
     */
    public void userInfo(hestia.mini_program.MiniProgram.UserInfoParams request,
        io.grpc.stub.StreamObserver<apollo.user.UserOuterClass.User> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取检查列表
     * </pre>
     */
    public void queryCheckList(device.Check.ClinicCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryCheckListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取报告内容
     * </pre>
     */
    public void getReportInfo(data.medical.InfraredMedicalReportClass.GetListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据报告id获取报告摘要
     * </pre>
     */
    public void getReportDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetDetailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取票号余额
     * </pre>
     */
    public void getTicket(hestia.mini_program.MiniProgram.GetTicketParams request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.GetTicketResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTicketMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取时间段的余票
     * </pre>
     */
    public void getDateRangeTicket(hestia.mini_program.MiniProgram.GetDateRangeTicketParams request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.GetDateRangeTicketResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDateRangeTicketMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取可预约的机构
     * </pre>
     */
    public void getMechanism(apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request,
        io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取报告手机号验证码
     * </pre>
     */
    public void getReportPhoneCode(hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportPhoneCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *校验报告手机号验证码
     * </pre>
     */
    public void verifyPhoneCode(hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVerifyPhoneCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public void archivesRelation(data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getArchivesRelationMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MiniProgramServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MiniProgramServiceBlockingStub> {
    private MiniProgramServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MiniProgramServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MiniProgramServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *小程序登录
     * </pre>
     */
    public hestia.mini_program.MiniProgram.LoginResponse login(hestia.mini_program.MiniProgram.LoginParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLoginMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *小程序登出
     * </pre>
     */
    public com.google.protobuf.Empty loginOut(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLoginOutMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取用户信息
     * </pre>
     */
    public apollo.user.UserOuterClass.User userInfo(hestia.mini_program.MiniProgram.UserInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取检查列表
     * </pre>
     */
    public device.Check.CheckInfoListVoPageResponse queryCheckList(device.Check.ClinicCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryCheckListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取报告内容
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetListResponse getReportInfo(data.medical.InfraredMedicalReportClass.GetListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据报告id获取报告摘要
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetDetailResponse getReportDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取票号余额
     * </pre>
     */
    public hestia.mini_program.MiniProgram.GetTicketResponse getTicket(hestia.mini_program.MiniProgram.GetTicketParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTicketMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取时间段的余票
     * </pre>
     */
    public hestia.mini_program.MiniProgram.GetDateRangeTicketResponse getDateRangeTicket(hestia.mini_program.MiniProgram.GetDateRangeTicketParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDateRangeTicketMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取可预约的机构
     * </pre>
     */
    public apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse getMechanism(apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取报告手机号验证码
     * </pre>
     */
    public com.google.protobuf.Empty getReportPhoneCode(hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportPhoneCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *校验报告手机号验证码
     * </pre>
     */
    public hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse verifyPhoneCode(hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVerifyPhoneCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.ArchivesRelationResponse archivesRelation(data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getArchivesRelationMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MiniProgramServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MiniProgramServiceFutureStub> {
    private MiniProgramServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MiniProgramServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MiniProgramServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *小程序登录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.mini_program.MiniProgram.LoginResponse> login(
        hestia.mini_program.MiniProgram.LoginParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLoginMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *小程序登出
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> loginOut(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLoginOutMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取用户信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.user.UserOuterClass.User> userInfo(
        hestia.mini_program.MiniProgram.UserInfoParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取检查列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckInfoListVoPageResponse> queryCheckList(
        device.Check.ClinicCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryCheckListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取报告内容
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetListResponse> getReportInfo(
        data.medical.InfraredMedicalReportClass.GetListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据报告id获取报告摘要
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetDetailResponse> getReportDetail(
        data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取票号余额
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.mini_program.MiniProgram.GetTicketResponse> getTicket(
        hestia.mini_program.MiniProgram.GetTicketParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTicketMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取时间段的余票
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.mini_program.MiniProgram.GetDateRangeTicketResponse> getDateRangeTicket(
        hestia.mini_program.MiniProgram.GetDateRangeTicketParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDateRangeTicketMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取可预约的机构
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse> getMechanism(
        apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取报告手机号验证码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> getReportPhoneCode(
        hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportPhoneCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *校验报告手机号验证码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse> verifyPhoneCode(
        hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVerifyPhoneCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> archivesRelation(
        data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getArchivesRelationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LOGIN = 0;
  private static final int METHODID_LOGIN_OUT = 1;
  private static final int METHODID_USER_INFO = 2;
  private static final int METHODID_QUERY_CHECK_LIST = 3;
  private static final int METHODID_GET_REPORT_INFO = 4;
  private static final int METHODID_GET_REPORT_DETAIL = 5;
  private static final int METHODID_GET_TICKET = 6;
  private static final int METHODID_GET_DATE_RANGE_TICKET = 7;
  private static final int METHODID_GET_MECHANISM = 8;
  private static final int METHODID_GET_REPORT_PHONE_CODE = 9;
  private static final int METHODID_VERIFY_PHONE_CODE = 10;
  private static final int METHODID_ARCHIVES_RELATION = 11;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MiniProgramServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MiniProgramServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LOGIN:
          serviceImpl.login((hestia.mini_program.MiniProgram.LoginParams) request,
              (io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.LoginResponse>) responseObserver);
          break;
        case METHODID_LOGIN_OUT:
          serviceImpl.loginOut((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_USER_INFO:
          serviceImpl.userInfo((hestia.mini_program.MiniProgram.UserInfoParams) request,
              (io.grpc.stub.StreamObserver<apollo.user.UserOuterClass.User>) responseObserver);
          break;
        case METHODID_QUERY_CHECK_LIST:
          serviceImpl.queryCheckList((device.Check.ClinicCheckQueryDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT_INFO:
          serviceImpl.getReportInfo((data.medical.InfraredMedicalReportClass.GetListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT_DETAIL:
          serviceImpl.getReportDetail((data.medical.InfraredMedicalReportClass.GetDetailRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetDetailResponse>) responseObserver);
          break;
        case METHODID_GET_TICKET:
          serviceImpl.getTicket((hestia.mini_program.MiniProgram.GetTicketParams) request,
              (io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.GetTicketResponse>) responseObserver);
          break;
        case METHODID_GET_DATE_RANGE_TICKET:
          serviceImpl.getDateRangeTicket((hestia.mini_program.MiniProgram.GetDateRangeTicketParams) request,
              (io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.GetDateRangeTicketResponse>) responseObserver);
          break;
        case METHODID_GET_MECHANISM:
          serviceImpl.getMechanism((apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoParams) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_info.MechanismInfoClass.GetMechanismInfoResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT_PHONE_CODE:
          serviceImpl.getReportPhoneCode((hestia.mini_program.MiniProgram.GetReportPhoneCodeRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_VERIFY_PHONE_CODE:
          serviceImpl.verifyPhoneCode((hestia.mini_program.MiniProgram.VerifyPhoneCodeRequest) request,
              (io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.VerifyPhoneCodeResponse>) responseObserver);
          break;
        case METHODID_ARCHIVES_RELATION:
          serviceImpl.archivesRelation((data.medical.MedicalRecordUserInfo.ArchivesRelationRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse>) responseObserver);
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

  private static abstract class MiniProgramServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MiniProgramServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hestia.mini_program.MiniProgram.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MiniProgramService");
    }
  }

  private static final class MiniProgramServiceFileDescriptorSupplier
      extends MiniProgramServiceBaseDescriptorSupplier {
    MiniProgramServiceFileDescriptorSupplier() {}
  }

  private static final class MiniProgramServiceMethodDescriptorSupplier
      extends MiniProgramServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MiniProgramServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MiniProgramServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MiniProgramServiceFileDescriptorSupplier())
              .addMethod(getLoginMethod())
              .addMethod(getLoginOutMethod())
              .addMethod(getUserInfoMethod())
              .addMethod(getQueryCheckListMethod())
              .addMethod(getGetReportInfoMethod())
              .addMethod(getGetReportDetailMethod())
              .addMethod(getGetTicketMethod())
              .addMethod(getGetDateRangeTicketMethod())
              .addMethod(getGetMechanismMethod())
              .addMethod(getGetReportPhoneCodeMethod())
              .addMethod(getVerifyPhoneCodeMethod())
              .addMethod(getArchivesRelationMethod())
              .build();
        }
      }
    }
    return result;
  }
}
