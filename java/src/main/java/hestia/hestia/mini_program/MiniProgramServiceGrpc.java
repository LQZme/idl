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
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UserInfo",
      requestType = hestia.mini_program.MiniProgram.UserInfoParams.class,
      responseType = data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.UserInfoParams,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getUserInfoMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.UserInfoParams, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getUserInfoMethod;
    if ((getUserInfoMethod = MiniProgramServiceGrpc.getUserInfoMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getUserInfoMethod = MiniProgramServiceGrpc.getUserInfoMethod) == null) {
          MiniProgramServiceGrpc.getUserInfoMethod = getUserInfoMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.UserInfoParams, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.UserInfoParams.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.getDefaultInstance()))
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

  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.User,
      com.google.protobuf.Empty> getCreateUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUser",
      requestType = hestia.mini_program.MiniProgram.User.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.User,
      com.google.protobuf.Empty> getCreateUserMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.User, com.google.protobuf.Empty> getCreateUserMethod;
    if ((getCreateUserMethod = MiniProgramServiceGrpc.getCreateUserMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getCreateUserMethod = MiniProgramServiceGrpc.getCreateUserMethod) == null) {
          MiniProgramServiceGrpc.getCreateUserMethod = getCreateUserMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.User, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.User.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("CreateUser"))
              .build();
        }
      }
    }
    return getCreateUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetUserParam,
      hestia.mini_program.MiniProgram.User> getGetUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUser",
      requestType = hestia.mini_program.MiniProgram.GetUserParam.class,
      responseType = hestia.mini_program.MiniProgram.User.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetUserParam,
      hestia.mini_program.MiniProgram.User> getGetUserMethod() {
    io.grpc.MethodDescriptor<hestia.mini_program.MiniProgram.GetUserParam, hestia.mini_program.MiniProgram.User> getGetUserMethod;
    if ((getGetUserMethod = MiniProgramServiceGrpc.getGetUserMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getGetUserMethod = MiniProgramServiceGrpc.getGetUserMethod) == null) {
          MiniProgramServiceGrpc.getGetUserMethod = getGetUserMethod =
              io.grpc.MethodDescriptor.<hestia.mini_program.MiniProgram.GetUserParam, hestia.mini_program.MiniProgram.User>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.GetUserParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.mini_program.MiniProgram.User.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("GetUser"))
              .build();
        }
      }
    }
    return getGetUserMethod;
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
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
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
     *创建用户
     * </pre>
     */
    public void createUser(hestia.mini_program.MiniProgram.User request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUserMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取用户
     * </pre>
     */
    public void getUser(hestia.mini_program.MiniProgram.GetUserParam request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.User> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserMethod(), responseObserver);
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
                data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>(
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
            getCreateUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.User,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_USER)))
          .addMethod(
            getGetUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.GetUserParam,
                hestia.mini_program.MiniProgram.User>(
                  this, METHODID_GET_USER)))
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
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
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
     *创建用户
     * </pre>
     */
    public void createUser(hestia.mini_program.MiniProgram.User request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取用户
     * </pre>
     */
    public void getUser(hestia.mini_program.MiniProgram.GetUserParam request,
        io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.User> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserMethod(), getCallOptions()), request, responseObserver);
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
    public data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo userInfo(hestia.mini_program.MiniProgram.UserInfoParams request) {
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
     *创建用户
     * </pre>
     */
    public com.google.protobuf.Empty createUser(hestia.mini_program.MiniProgram.User request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取用户
     * </pre>
     */
    public hestia.mini_program.MiniProgram.User getUser(hestia.mini_program.MiniProgram.GetUserParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserMethod(), getCallOptions(), request);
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
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> userInfo(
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
     *创建用户
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createUser(
        hestia.mini_program.MiniProgram.User request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取用户
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.mini_program.MiniProgram.User> getUser(
        hestia.mini_program.MiniProgram.GetUserParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LOGIN = 0;
  private static final int METHODID_LOGIN_OUT = 1;
  private static final int METHODID_USER_INFO = 2;
  private static final int METHODID_QUERY_CHECK_LIST = 3;
  private static final int METHODID_GET_REPORT_INFO = 4;
  private static final int METHODID_GET_TICKET = 5;
  private static final int METHODID_GET_DATE_RANGE_TICKET = 6;
  private static final int METHODID_GET_MECHANISM = 7;
  private static final int METHODID_CREATE_USER = 8;
  private static final int METHODID_GET_USER = 9;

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
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>) responseObserver);
          break;
        case METHODID_QUERY_CHECK_LIST:
          serviceImpl.queryCheckList((device.Check.ClinicCheckQueryDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT_INFO:
          serviceImpl.getReportInfo((data.medical.InfraredMedicalReportClass.GetListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse>) responseObserver);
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
        case METHODID_CREATE_USER:
          serviceImpl.createUser((hestia.mini_program.MiniProgram.User) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_USER:
          serviceImpl.getUser((hestia.mini_program.MiniProgram.GetUserParam) request,
              (io.grpc.stub.StreamObserver<hestia.mini_program.MiniProgram.User>) responseObserver);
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
              .addMethod(getGetTicketMethod())
              .addMethod(getGetDateRangeTicketMethod())
              .addMethod(getGetMechanismMethod())
              .addMethod(getCreateUserMethod())
              .addMethod(getGetUserMethod())
              .build();
        }
      }
    }
    return result;
  }
}
