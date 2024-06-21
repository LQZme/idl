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

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getAddVisitorMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddVisitor",
      requestType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getAddVisitorMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getAddVisitorMethod;
    if ((getAddVisitorMethod = MiniProgramServiceGrpc.getAddVisitorMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getAddVisitorMethod = MiniProgramServiceGrpc.getAddVisitorMethod) == null) {
          MiniProgramServiceGrpc.getAddVisitorMethod = getAddVisitorMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddVisitor"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("AddVisitor"))
              .build();
        }
      }
    }
    return getAddVisitorMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryMyVisitorMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryMyVisitor",
      requestType = data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryMyVisitorMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryMyVisitorMethod;
    if ((getQueryMyVisitorMethod = MiniProgramServiceGrpc.getQueryMyVisitorMethod) == null) {
      synchronized (MiniProgramServiceGrpc.class) {
        if ((getQueryMyVisitorMethod = MiniProgramServiceGrpc.getQueryMyVisitorMethod) == null) {
          MiniProgramServiceGrpc.getQueryMyVisitorMethod = getQueryMyVisitorMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryMyVisitor"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MiniProgramServiceMethodDescriptorSupplier("QueryMyVisitor"))
              .build();
        }
      }
    }
    return getQueryMyVisitorMethod;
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
     *获取用户信息
     * </pre>
     */
    public void userInfo(hestia.mini_program.MiniProgram.UserInfoParams request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *增加就诊人
     * </pre>
     */
    public void addVisitor(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddVisitorMethod(), responseObserver);
    }

    /**
     * <pre>
     *查询我的就诊人
     * </pre>
     */
    public void queryMyVisitor(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryMyVisitorMethod(), responseObserver);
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
            getUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.mini_program.MiniProgram.UserInfoParams,
                data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>(
                  this, METHODID_USER_INFO)))
          .addMethod(
            getAddVisitorMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>(
                  this, METHODID_ADD_VISITOR)))
          .addMethod(
            getQueryMyVisitorMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>(
                  this, METHODID_QUERY_MY_VISITOR)))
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
     *增加就诊人
     * </pre>
     */
    public void addVisitor(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddVisitorMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *查询我的就诊人
     * </pre>
     */
    public void queryMyVisitor(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryMyVisitorMethod(), getCallOptions()), request, responseObserver);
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
     *获取用户信息
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo userInfo(hestia.mini_program.MiniProgram.UserInfoParams request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *增加就诊人
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse addVisitor(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddVisitorMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *查询我的就诊人
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse queryMyVisitor(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryMyVisitorMethod(), getCallOptions(), request);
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
     *增加就诊人
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> addVisitor(
        data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddVisitorMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *查询我的就诊人
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> queryMyVisitor(
        data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryMyVisitorMethod(), getCallOptions()), request);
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
  }

  private static final int METHODID_LOGIN = 0;
  private static final int METHODID_USER_INFO = 1;
  private static final int METHODID_ADD_VISITOR = 2;
  private static final int METHODID_QUERY_MY_VISITOR = 3;
  private static final int METHODID_QUERY_CHECK_LIST = 4;
  private static final int METHODID_GET_REPORT_INFO = 5;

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
        case METHODID_USER_INFO:
          serviceImpl.userInfo((hestia.mini_program.MiniProgram.UserInfoParams) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>) responseObserver);
          break;
        case METHODID_ADD_VISITOR:
          serviceImpl.addVisitor((data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_MY_VISITOR:
          serviceImpl.queryMyVisitor((data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_CHECK_LIST:
          serviceImpl.queryCheckList((device.Check.ClinicCheckQueryDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_GET_REPORT_INFO:
          serviceImpl.getReportInfo((data.medical.InfraredMedicalReportClass.GetListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse>) responseObserver);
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
              .addMethod(getUserInfoMethod())
              .addMethod(getAddVisitorMethod())
              .addMethod(getQueryMyVisitorMethod())
              .addMethod(getQueryCheckListMethod())
              .addMethod(getGetReportInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
