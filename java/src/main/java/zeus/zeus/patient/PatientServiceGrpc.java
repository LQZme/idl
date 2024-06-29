package zeus.patient;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/patient/patient.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PatientServiceGrpc {

  private PatientServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.patient.PatientService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.PatientListRequest,
      zeus.patient.PatientOuterClass.PatientListResponse> getPatientListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientList",
      requestType = zeus.patient.PatientOuterClass.PatientListRequest.class,
      responseType = zeus.patient.PatientOuterClass.PatientListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.PatientListRequest,
      zeus.patient.PatientOuterClass.PatientListResponse> getPatientListMethod() {
    io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.PatientListRequest, zeus.patient.PatientOuterClass.PatientListResponse> getPatientListMethod;
    if ((getPatientListMethod = PatientServiceGrpc.getPatientListMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getPatientListMethod = PatientServiceGrpc.getPatientListMethod) == null) {
          PatientServiceGrpc.getPatientListMethod = getPatientListMethod =
              io.grpc.MethodDescriptor.<zeus.patient.PatientOuterClass.PatientListRequest, zeus.patient.PatientOuterClass.PatientListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.PatientListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.PatientListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("PatientList"))
              .build();
        }
      }
    }
    return getPatientListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest,
      zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse> getOutpatientMedicalRecordListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OutpatientMedicalRecordList",
      requestType = zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest.class,
      responseType = zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest,
      zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse> getOutpatientMedicalRecordListMethod() {
    io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest, zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse> getOutpatientMedicalRecordListMethod;
    if ((getOutpatientMedicalRecordListMethod = PatientServiceGrpc.getOutpatientMedicalRecordListMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getOutpatientMedicalRecordListMethod = PatientServiceGrpc.getOutpatientMedicalRecordListMethod) == null) {
          PatientServiceGrpc.getOutpatientMedicalRecordListMethod = getOutpatientMedicalRecordListMethod =
              io.grpc.MethodDescriptor.<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest, zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OutpatientMedicalRecordList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("OutpatientMedicalRecordList"))
              .build();
        }
      }
    }
    return getOutpatientMedicalRecordListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest,
      zeus.patient.PatientOuterClass.OutpatientMedicalRecord> getOutpatientMedicalRecordInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OutpatientMedicalRecordInfo",
      requestType = zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest.class,
      responseType = zeus.patient.PatientOuterClass.OutpatientMedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest,
      zeus.patient.PatientOuterClass.OutpatientMedicalRecord> getOutpatientMedicalRecordInfoMethod() {
    io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest, zeus.patient.PatientOuterClass.OutpatientMedicalRecord> getOutpatientMedicalRecordInfoMethod;
    if ((getOutpatientMedicalRecordInfoMethod = PatientServiceGrpc.getOutpatientMedicalRecordInfoMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getOutpatientMedicalRecordInfoMethod = PatientServiceGrpc.getOutpatientMedicalRecordInfoMethod) == null) {
          PatientServiceGrpc.getOutpatientMedicalRecordInfoMethod = getOutpatientMedicalRecordInfoMethod =
              io.grpc.MethodDescriptor.<zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest, zeus.patient.PatientOuterClass.OutpatientMedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OutpatientMedicalRecordInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.OutpatientMedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("OutpatientMedicalRecordInfo"))
              .build();
        }
      }
    }
    return getOutpatientMedicalRecordInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest,
      zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> getCreateUpdatePatientArchivesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePatientArchives",
      requestType = zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest.class,
      responseType = zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest,
      zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> getCreateUpdatePatientArchivesMethod() {
    io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest, zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> getCreateUpdatePatientArchivesMethod;
    if ((getCreateUpdatePatientArchivesMethod = PatientServiceGrpc.getCreateUpdatePatientArchivesMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getCreateUpdatePatientArchivesMethod = PatientServiceGrpc.getCreateUpdatePatientArchivesMethod) == null) {
          PatientServiceGrpc.getCreateUpdatePatientArchivesMethod = getCreateUpdatePatientArchivesMethod =
              io.grpc.MethodDescriptor.<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest, zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePatientArchives"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("CreateUpdatePatientArchives"))
              .build();
        }
      }
    }
    return getCreateUpdatePatientArchivesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      zeus.patient.PatientOuterClass.PatientArchives> getGetPatientArchivesInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPatientArchivesInfo",
      requestType = data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.class,
      responseType = zeus.patient.PatientOuterClass.PatientArchives.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      zeus.patient.PatientOuterClass.PatientArchives> getGetPatientArchivesInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, zeus.patient.PatientOuterClass.PatientArchives> getGetPatientArchivesInfoMethod;
    if ((getGetPatientArchivesInfoMethod = PatientServiceGrpc.getGetPatientArchivesInfoMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getGetPatientArchivesInfoMethod = PatientServiceGrpc.getGetPatientArchivesInfoMethod) == null) {
          PatientServiceGrpc.getGetPatientArchivesInfoMethod = getGetPatientArchivesInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, zeus.patient.PatientOuterClass.PatientArchives>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPatientArchivesInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.PatientArchives.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("GetPatientArchivesInfo"))
              .build();
        }
      }
    }
    return getGetPatientArchivesInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.ListPatientArchivesRequest,
      zeus.patient.PatientOuterClass.LisPatientArchivesResponse> getListPatientArchivesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPatientArchives",
      requestType = zeus.patient.PatientOuterClass.ListPatientArchivesRequest.class,
      responseType = zeus.patient.PatientOuterClass.LisPatientArchivesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.ListPatientArchivesRequest,
      zeus.patient.PatientOuterClass.LisPatientArchivesResponse> getListPatientArchivesMethod() {
    io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.ListPatientArchivesRequest, zeus.patient.PatientOuterClass.LisPatientArchivesResponse> getListPatientArchivesMethod;
    if ((getListPatientArchivesMethod = PatientServiceGrpc.getListPatientArchivesMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getListPatientArchivesMethod = PatientServiceGrpc.getListPatientArchivesMethod) == null) {
          PatientServiceGrpc.getListPatientArchivesMethod = getListPatientArchivesMethod =
              io.grpc.MethodDescriptor.<zeus.patient.PatientOuterClass.ListPatientArchivesRequest, zeus.patient.PatientOuterClass.LisPatientArchivesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPatientArchives"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.ListPatientArchivesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.LisPatientArchivesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("ListPatientArchives"))
              .build();
        }
      }
    }
    return getListPatientArchivesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PatientServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientServiceStub>() {
        @java.lang.Override
        public PatientServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientServiceStub(channel, callOptions);
        }
      };
    return PatientServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PatientServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientServiceBlockingStub>() {
        @java.lang.Override
        public PatientServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientServiceBlockingStub(channel, callOptions);
        }
      };
    return PatientServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PatientServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientServiceFutureStub>() {
        @java.lang.Override
        public PatientServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientServiceFutureStub(channel, callOptions);
        }
      };
    return PatientServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PatientServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取患者列表
     * </pre>
     */
    public void patientList(zeus.patient.PatientOuterClass.PatientListRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.PatientListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public void outpatientMedicalRecordList(zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOutpatientMedicalRecordListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取患者门诊病历详情
     * </pre>
     */
    public void outpatientMedicalRecordInfo(zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.OutpatientMedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOutpatientMedicalRecordInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *新建患者档案
     * </pre>
     */
    public void createUpdatePatientArchives(zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePatientArchivesMethod(), responseObserver);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public void getPatientArchivesInfo(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.PatientArchives> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPatientArchivesInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取患者档案列表
     * </pre>
     */
    public void listPatientArchives(zeus.patient.PatientOuterClass.ListPatientArchivesRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.LisPatientArchivesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPatientArchivesMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPatientListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.patient.PatientOuterClass.PatientListRequest,
                zeus.patient.PatientOuterClass.PatientListResponse>(
                  this, METHODID_PATIENT_LIST)))
          .addMethod(
            getOutpatientMedicalRecordListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest,
                zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse>(
                  this, METHODID_OUTPATIENT_MEDICAL_RECORD_LIST)))
          .addMethod(
            getOutpatientMedicalRecordInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest,
                zeus.patient.PatientOuterClass.OutpatientMedicalRecord>(
                  this, METHODID_OUTPATIENT_MEDICAL_RECORD_INFO)))
          .addMethod(
            getCreateUpdatePatientArchivesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest,
                zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse>(
                  this, METHODID_CREATE_UPDATE_PATIENT_ARCHIVES)))
          .addMethod(
            getGetPatientArchivesInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
                zeus.patient.PatientOuterClass.PatientArchives>(
                  this, METHODID_GET_PATIENT_ARCHIVES_INFO)))
          .addMethod(
            getListPatientArchivesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.patient.PatientOuterClass.ListPatientArchivesRequest,
                zeus.patient.PatientOuterClass.LisPatientArchivesResponse>(
                  this, METHODID_LIST_PATIENT_ARCHIVES)))
          .build();
    }
  }

  /**
   */
  public static final class PatientServiceStub extends io.grpc.stub.AbstractAsyncStub<PatientServiceStub> {
    private PatientServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取患者列表
     * </pre>
     */
    public void patientList(zeus.patient.PatientOuterClass.PatientListRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.PatientListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public void outpatientMedicalRecordList(zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOutpatientMedicalRecordListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取患者门诊病历详情
     * </pre>
     */
    public void outpatientMedicalRecordInfo(zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.OutpatientMedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOutpatientMedicalRecordInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *新建患者档案
     * </pre>
     */
    public void createUpdatePatientArchives(zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePatientArchivesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public void getPatientArchivesInfo(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.PatientArchives> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPatientArchivesInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取患者档案列表
     * </pre>
     */
    public void listPatientArchives(zeus.patient.PatientOuterClass.ListPatientArchivesRequest request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.LisPatientArchivesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPatientArchivesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PatientServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PatientServiceBlockingStub> {
    private PatientServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取患者列表
     * </pre>
     */
    public zeus.patient.PatientOuterClass.PatientListResponse patientList(zeus.patient.PatientOuterClass.PatientListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse outpatientMedicalRecordList(zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOutpatientMedicalRecordListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取患者门诊病历详情
     * </pre>
     */
    public zeus.patient.PatientOuterClass.OutpatientMedicalRecord outpatientMedicalRecordInfo(zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOutpatientMedicalRecordInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *新建患者档案
     * </pre>
     */
    public zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse createUpdatePatientArchives(zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePatientArchivesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public zeus.patient.PatientOuterClass.PatientArchives getPatientArchivesInfo(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPatientArchivesInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取患者档案列表
     * </pre>
     */
    public zeus.patient.PatientOuterClass.LisPatientArchivesResponse listPatientArchives(zeus.patient.PatientOuterClass.ListPatientArchivesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPatientArchivesMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PatientServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PatientServiceFutureStub> {
    private PatientServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取患者列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.patient.PatientOuterClass.PatientListResponse> patientList(
        zeus.patient.PatientOuterClass.PatientListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse> outpatientMedicalRecordList(
        zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOutpatientMedicalRecordListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取患者门诊病历详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.patient.PatientOuterClass.OutpatientMedicalRecord> outpatientMedicalRecordInfo(
        zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOutpatientMedicalRecordInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *新建患者档案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> createUpdatePatientArchives(
        zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePatientArchivesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.patient.PatientOuterClass.PatientArchives> getPatientArchivesInfo(
        data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPatientArchivesInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取患者档案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.patient.PatientOuterClass.LisPatientArchivesResponse> listPatientArchives(
        zeus.patient.PatientOuterClass.ListPatientArchivesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPatientArchivesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PATIENT_LIST = 0;
  private static final int METHODID_OUTPATIENT_MEDICAL_RECORD_LIST = 1;
  private static final int METHODID_OUTPATIENT_MEDICAL_RECORD_INFO = 2;
  private static final int METHODID_CREATE_UPDATE_PATIENT_ARCHIVES = 3;
  private static final int METHODID_GET_PATIENT_ARCHIVES_INFO = 4;
  private static final int METHODID_LIST_PATIENT_ARCHIVES = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PatientServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PatientServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PATIENT_LIST:
          serviceImpl.patientList((zeus.patient.PatientOuterClass.PatientListRequest) request,
              (io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.PatientListResponse>) responseObserver);
          break;
        case METHODID_OUTPATIENT_MEDICAL_RECORD_LIST:
          serviceImpl.outpatientMedicalRecordList((zeus.patient.PatientOuterClass.OutpatientMedicalRecordListRequest) request,
              (io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.OutpatientMedicalRecordListResponse>) responseObserver);
          break;
        case METHODID_OUTPATIENT_MEDICAL_RECORD_INFO:
          serviceImpl.outpatientMedicalRecordInfo((zeus.patient.PatientOuterClass.OutpatientMedicalRecordInfoRequest) request,
              (io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.OutpatientMedicalRecord>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_PATIENT_ARCHIVES:
          serviceImpl.createUpdatePatientArchives((zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest) request,
              (io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse>) responseObserver);
          break;
        case METHODID_GET_PATIENT_ARCHIVES_INFO:
          serviceImpl.getPatientArchivesInfo((data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.PatientArchives>) responseObserver);
          break;
        case METHODID_LIST_PATIENT_ARCHIVES:
          serviceImpl.listPatientArchives((zeus.patient.PatientOuterClass.ListPatientArchivesRequest) request,
              (io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.LisPatientArchivesResponse>) responseObserver);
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

  private static abstract class PatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PatientServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.patient.PatientOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PatientService");
    }
  }

  private static final class PatientServiceFileDescriptorSupplier
      extends PatientServiceBaseDescriptorSupplier {
    PatientServiceFileDescriptorSupplier() {}
  }

  private static final class PatientServiceMethodDescriptorSupplier
      extends PatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PatientServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PatientServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PatientServiceFileDescriptorSupplier())
              .addMethod(getPatientListMethod())
              .addMethod(getOutpatientMedicalRecordListMethod())
              .addMethod(getOutpatientMedicalRecordInfoMethod())
              .addMethod(getCreateUpdatePatientArchivesMethod())
              .addMethod(getGetPatientArchivesInfoMethod())
              .addMethod(getListPatientArchivesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
