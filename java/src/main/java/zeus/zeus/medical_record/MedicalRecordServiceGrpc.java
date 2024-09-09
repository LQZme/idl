package zeus.medical_record;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/medical_record/medical_record.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordServiceGrpc {

  private MedicalRecordServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.medical_record.MedicalRecordService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getCreateMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateMedicalRecord",
      requestType = apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest.class,
      responseType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getCreateMedicalRecordMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getCreateMedicalRecordMethod;
    if ((getCreateMedicalRecordMethod = MedicalRecordServiceGrpc.getCreateMedicalRecordMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getCreateMedicalRecordMethod = MedicalRecordServiceGrpc.getCreateMedicalRecordMethod) == null) {
          MedicalRecordServiceGrpc.getCreateMedicalRecordMethod = getCreateMedicalRecordMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("CreateMedicalRecord"))
              .build();
        }
      }
    }
    return getCreateMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest,
      zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse> getUpdateMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMedicalRecord",
      requestType = zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest.class,
      responseType = zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest,
      zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse> getUpdateMedicalRecordMethod() {
    io.grpc.MethodDescriptor<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest, zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse> getUpdateMedicalRecordMethod;
    if ((getUpdateMedicalRecordMethod = MedicalRecordServiceGrpc.getUpdateMedicalRecordMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getUpdateMedicalRecordMethod = MedicalRecordServiceGrpc.getUpdateMedicalRecordMethod) == null) {
          MedicalRecordServiceGrpc.getUpdateMedicalRecordMethod = getUpdateMedicalRecordMethod =
              io.grpc.MethodDescriptor.<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest, zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("UpdateMedicalRecord"))
              .build();
        }
      }
    }
    return getUpdateMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest,
      zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getGetMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMedicalRecord",
      requestType = apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest.class,
      responseType = zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest,
      zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getGetMedicalRecordMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest, zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getGetMedicalRecordMethod;
    if ((getGetMedicalRecordMethod = MedicalRecordServiceGrpc.getGetMedicalRecordMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getGetMedicalRecordMethod = MedicalRecordServiceGrpc.getGetMedicalRecordMethod) == null) {
          MedicalRecordServiceGrpc.getGetMedicalRecordMethod = getGetMedicalRecordMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest, zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("GetMedicalRecord"))
              .build();
        }
      }
    }
    return getGetMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
      zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getGetByOutpatientNoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByOutpatientNo",
      requestType = apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest.class,
      responseType = zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
      zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getGetByOutpatientNoMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest, zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getGetByOutpatientNoMethod;
    if ((getGetByOutpatientNoMethod = MedicalRecordServiceGrpc.getGetByOutpatientNoMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getGetByOutpatientNoMethod = MedicalRecordServiceGrpc.getGetByOutpatientNoMethod) == null) {
          MedicalRecordServiceGrpc.getGetByOutpatientNoMethod = getGetByOutpatientNoMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest, zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByOutpatientNo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("GetByOutpatientNo"))
              .build();
        }
      }
    }
    return getGetByOutpatientNoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest,
      apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse> getGetMedicalRecordListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMedicalRecordList",
      requestType = apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest.class,
      responseType = apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest,
      apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse> getGetMedicalRecordListMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest, apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse> getGetMedicalRecordListMethod;
    if ((getGetMedicalRecordListMethod = MedicalRecordServiceGrpc.getGetMedicalRecordListMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getGetMedicalRecordListMethod = MedicalRecordServiceGrpc.getGetMedicalRecordListMethod) == null) {
          MedicalRecordServiceGrpc.getGetMedicalRecordListMethod = getGetMedicalRecordListMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest, apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMedicalRecordList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("GetMedicalRecordList"))
              .build();
        }
      }
    }
    return getGetMedicalRecordListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetByPatientIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByPatientId",
      requestType = apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest.class,
      responseType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetByPatientIdMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetByPatientIdMethod;
    if ((getGetByPatientIdMethod = MedicalRecordServiceGrpc.getGetByPatientIdMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getGetByPatientIdMethod = MedicalRecordServiceGrpc.getGetByPatientIdMethod) == null) {
          MedicalRecordServiceGrpc.getGetByPatientIdMethod = getGetByPatientIdMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByPatientId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("GetByPatientId"))
              .build();
        }
      }
    }
    return getGetByPatientIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.DtoParamRequest,
      device.Check.CheckInfoListVoPageResponse> getGetCheckListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCheckList",
      requestType = device.Check.DtoParamRequest.class,
      responseType = device.Check.CheckInfoListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.DtoParamRequest,
      device.Check.CheckInfoListVoPageResponse> getGetCheckListMethod() {
    io.grpc.MethodDescriptor<device.Check.DtoParamRequest, device.Check.CheckInfoListVoPageResponse> getGetCheckListMethod;
    if ((getGetCheckListMethod = MedicalRecordServiceGrpc.getGetCheckListMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getGetCheckListMethod = MedicalRecordServiceGrpc.getGetCheckListMethod) == null) {
          MedicalRecordServiceGrpc.getGetCheckListMethod = getGetCheckListMethod =
              io.grpc.MethodDescriptor.<device.Check.DtoParamRequest, device.Check.CheckInfoListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCheckList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.DtoParamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckInfoListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("GetCheckList"))
              .build();
        }
      }
    }
    return getGetCheckListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceStub>() {
        @java.lang.Override
        public MedicalRecordServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalRecordServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建病历
     * </pre>
     */
    public void createMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public void updateMedicalRecord(zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public void getMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据获取病历详情
     * </pre>
     */
    public void getByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetByOutpatientNoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public void getMedicalRecordList(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicalRecordListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据患者id获取详情
     * </pre>
     */
    public void getByPatientId(apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetByPatientIdMethod(), responseObserver);
    }

    /**
     */
    public void getCheckList(device.Check.DtoParamRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCheckListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest,
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>(
                  this, METHODID_CREATE_MEDICAL_RECORD)))
          .addMethod(
            getUpdateMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest,
                zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse>(
                  this, METHODID_UPDATE_MEDICAL_RECORD)))
          .addMethod(
            getGetMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest,
                zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>(
                  this, METHODID_GET_MEDICAL_RECORD)))
          .addMethod(
            getGetByOutpatientNoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
                zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>(
                  this, METHODID_GET_BY_OUTPATIENT_NO)))
          .addMethod(
            getGetMedicalRecordListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest,
                apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse>(
                  this, METHODID_GET_MEDICAL_RECORD_LIST)))
          .addMethod(
            getGetByPatientIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest,
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>(
                  this, METHODID_GET_BY_PATIENT_ID)))
          .addMethod(
            getGetCheckListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.DtoParamRequest,
                device.Check.CheckInfoListVoPageResponse>(
                  this, METHODID_GET_CHECK_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalRecordServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordServiceStub> {
    private MedicalRecordServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建病历
     * </pre>
     */
    public void createMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public void updateMedicalRecord(zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public void getMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据获取病历详情
     * </pre>
     */
    public void getByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetByOutpatientNoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public void getMedicalRecordList(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMedicalRecordListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据患者id获取详情
     * </pre>
     */
    public void getByPatientId(apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetByPatientIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCheckList(device.Check.DtoParamRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCheckListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalRecordServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordServiceBlockingStub> {
    private MedicalRecordServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建病历
     * </pre>
     */
    public apollo.medical_record.MedicalRecordOuterClass.MedicalRecord createMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse updateMedicalRecord(zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse getMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据获取病历详情
     * </pre>
     */
    public zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse getByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetByOutpatientNoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse getMedicalRecordList(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicalRecordListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据患者id获取详情
     * </pre>
     */
    public apollo.medical_record.MedicalRecordOuterClass.MedicalRecord getByPatientId(apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetByPatientIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public device.Check.CheckInfoListVoPageResponse getCheckList(device.Check.DtoParamRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCheckListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalRecordServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordServiceFutureStub> {
    private MedicalRecordServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> createMedicalRecord(
        apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse> updateMedicalRecord(
        zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getMedicalRecord(
        apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据获取病历详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getByOutpatientNo(
        apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetByOutpatientNoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 病历列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse> getMedicalRecordList(
        apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMedicalRecordListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据患者id获取详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getByPatientId(
        apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetByPatientIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckInfoListVoPageResponse> getCheckList(
        device.Check.DtoParamRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCheckListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_MEDICAL_RECORD = 0;
  private static final int METHODID_UPDATE_MEDICAL_RECORD = 1;
  private static final int METHODID_GET_MEDICAL_RECORD = 2;
  private static final int METHODID_GET_BY_OUTPATIENT_NO = 3;
  private static final int METHODID_GET_MEDICAL_RECORD_LIST = 4;
  private static final int METHODID_GET_BY_PATIENT_ID = 5;
  private static final int METHODID_GET_CHECK_LIST = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_MEDICAL_RECORD:
          serviceImpl.createMedicalRecord((apollo.medical_record.MedicalRecordOuterClass.CreateMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>) responseObserver);
          break;
        case METHODID_UPDATE_MEDICAL_RECORD:
          serviceImpl.updateMedicalRecord((zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.UpdateMedicalRecordResponse>) responseObserver);
          break;
        case METHODID_GET_MEDICAL_RECORD:
          serviceImpl.getMedicalRecord((apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>) responseObserver);
          break;
        case METHODID_GET_BY_OUTPATIENT_NO:
          serviceImpl.getByOutpatientNo((apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest) request,
              (io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>) responseObserver);
          break;
        case METHODID_GET_MEDICAL_RECORD_LIST:
          serviceImpl.getMedicalRecordList((apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse>) responseObserver);
          break;
        case METHODID_GET_BY_PATIENT_ID:
          serviceImpl.getByPatientId((apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>) responseObserver);
          break;
        case METHODID_GET_CHECK_LIST:
          serviceImpl.getCheckList((device.Check.DtoParamRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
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

  private static abstract class MedicalRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.medical_record.MedicalRecordOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordService");
    }
  }

  private static final class MedicalRecordServiceFileDescriptorSupplier
      extends MedicalRecordServiceBaseDescriptorSupplier {
    MedicalRecordServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordServiceMethodDescriptorSupplier
      extends MedicalRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordServiceFileDescriptorSupplier())
              .addMethod(getCreateMedicalRecordMethod())
              .addMethod(getUpdateMedicalRecordMethod())
              .addMethod(getGetMedicalRecordMethod())
              .addMethod(getGetByOutpatientNoMethod())
              .addMethod(getGetMedicalRecordListMethod())
              .addMethod(getGetByPatientIdMethod())
              .addMethod(getGetCheckListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
