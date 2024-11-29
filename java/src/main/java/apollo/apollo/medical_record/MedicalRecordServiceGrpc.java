package apollo.medical_record;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/medical_record/medical_record.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordServiceGrpc {

  private MedicalRecordServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.medical_record.MedicalRecordService";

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

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getUpdateMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMedicalRecord",
      requestType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      responseType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getUpdateMedicalRecordMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getUpdateMedicalRecordMethod;
    if ((getUpdateMedicalRecordMethod = MedicalRecordServiceGrpc.getUpdateMedicalRecordMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getUpdateMedicalRecordMethod = MedicalRecordServiceGrpc.getUpdateMedicalRecordMethod) == null) {
          MedicalRecordServiceGrpc.getUpdateMedicalRecordMethod = getUpdateMedicalRecordMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("UpdateMedicalRecord"))
              .build();
        }
      }
    }
    return getUpdateMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
      com.google.protobuf.Empty> getDailyUpdateStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DailyUpdateStatus",
      requestType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
      com.google.protobuf.Empty> getDailyUpdateStatusMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord, com.google.protobuf.Empty> getDailyUpdateStatusMethod;
    if ((getDailyUpdateStatusMethod = MedicalRecordServiceGrpc.getDailyUpdateStatusMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getDailyUpdateStatusMethod = MedicalRecordServiceGrpc.getDailyUpdateStatusMethod) == null) {
          MedicalRecordServiceGrpc.getDailyUpdateStatusMethod = getDailyUpdateStatusMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DailyUpdateStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("DailyUpdateStatus"))
              .build();
        }
      }
    }
    return getDailyUpdateStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest,
      com.google.protobuf.Empty> getDeleteMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteMedicalRecord",
      requestType = apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest,
      com.google.protobuf.Empty> getDeleteMedicalRecordMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest, com.google.protobuf.Empty> getDeleteMedicalRecordMethod;
    if ((getDeleteMedicalRecordMethod = MedicalRecordServiceGrpc.getDeleteMedicalRecordMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getDeleteMedicalRecordMethod = MedicalRecordServiceGrpc.getDeleteMedicalRecordMethod) == null) {
          MedicalRecordServiceGrpc.getDeleteMedicalRecordMethod = getDeleteMedicalRecordMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("DeleteMedicalRecord"))
              .build();
        }
      }
    }
    return getDeleteMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMedicalRecord",
      requestType = apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest.class,
      responseType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetMedicalRecordMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetMedicalRecordMethod;
    if ((getGetMedicalRecordMethod = MedicalRecordServiceGrpc.getGetMedicalRecordMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getGetMedicalRecordMethod = MedicalRecordServiceGrpc.getGetMedicalRecordMethod) == null) {
          MedicalRecordServiceGrpc.getGetMedicalRecordMethod = getGetMedicalRecordMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("GetMedicalRecord"))
              .build();
        }
      }
    }
    return getGetMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetByOutpatientNoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByOutpatientNo",
      requestType = apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest.class,
      responseType = apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
      apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetByOutpatientNoMethod() {
    io.grpc.MethodDescriptor<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getGetByOutpatientNoMethod;
    if ((getGetByOutpatientNoMethod = MedicalRecordServiceGrpc.getGetByOutpatientNoMethod) == null) {
      synchronized (MedicalRecordServiceGrpc.class) {
        if ((getGetByOutpatientNoMethod = MedicalRecordServiceGrpc.getGetByOutpatientNoMethod) == null) {
          MedicalRecordServiceGrpc.getGetByOutpatientNoMethod = getGetByOutpatientNoMethod =
              io.grpc.MethodDescriptor.<apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest, apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByOutpatientNo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medical_record.MedicalRecordOuterClass.MedicalRecord.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordServiceMethodDescriptorSupplier("GetByOutpatientNo"))
              .build();
        }
      }
    }
    return getGetByOutpatientNoMethod;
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
     * 病历列表
     * </pre>
     */
    public void getMedicalRecordList(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicalRecordListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public void updateMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 每天更新病例状态
     * </pre>
     */
    public void dailyUpdateStatus(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDailyUpdateStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public void deleteMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public void getMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据门诊流水号获取详情
     * </pre>
     */
    public void getByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetByOutpatientNoMethod(), responseObserver);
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
            getGetMedicalRecordListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest,
                apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse>(
                  this, METHODID_GET_MEDICAL_RECORD_LIST)))
          .addMethod(
            getUpdateMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>(
                  this, METHODID_UPDATE_MEDICAL_RECORD)))
          .addMethod(
            getDailyUpdateStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord,
                com.google.protobuf.Empty>(
                  this, METHODID_DAILY_UPDATE_STATUS)))
          .addMethod(
            getDeleteMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_MEDICAL_RECORD)))
          .addMethod(
            getGetMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest,
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>(
                  this, METHODID_GET_MEDICAL_RECORD)))
          .addMethod(
            getGetByOutpatientNoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest,
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>(
                  this, METHODID_GET_BY_OUTPATIENT_NO)))
          .addMethod(
            getGetByPatientIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest,
                apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>(
                  this, METHODID_GET_BY_PATIENT_ID)))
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
     * 更新病历
     * </pre>
     */
    public void updateMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 每天更新病例状态
     * </pre>
     */
    public void dailyUpdateStatus(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDailyUpdateStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public void deleteMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public void getMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据门诊流水号获取详情
     * </pre>
     */
    public void getByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request,
        io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetByOutpatientNoMethod(), getCallOptions()), request, responseObserver);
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
     * 病历列表
     * </pre>
     */
    public apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse getMedicalRecordList(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicalRecordListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新病历
     * </pre>
     */
    public apollo.medical_record.MedicalRecordOuterClass.MedicalRecord updateMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 每天更新病例状态
     * </pre>
     */
    public com.google.protobuf.Empty dailyUpdateStatus(apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDailyUpdateStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public com.google.protobuf.Empty deleteMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public apollo.medical_record.MedicalRecordOuterClass.MedicalRecord getMedicalRecord(apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据门诊流水号获取详情
     * </pre>
     */
    public apollo.medical_record.MedicalRecordOuterClass.MedicalRecord getByOutpatientNo(apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetByOutpatientNoMethod(), getCallOptions(), request);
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
     * 更新病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> updateMedicalRecord(
        apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 每天更新病例状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> dailyUpdateStatus(
        apollo.medical_record.MedicalRecordOuterClass.MedicalRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDailyUpdateStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteMedicalRecord(
        apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取病历详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getMedicalRecord(
        apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据门诊流水号获取详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord> getByOutpatientNo(
        apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetByOutpatientNoMethod(), getCallOptions()), request);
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
  }

  private static final int METHODID_CREATE_MEDICAL_RECORD = 0;
  private static final int METHODID_GET_MEDICAL_RECORD_LIST = 1;
  private static final int METHODID_UPDATE_MEDICAL_RECORD = 2;
  private static final int METHODID_DAILY_UPDATE_STATUS = 3;
  private static final int METHODID_DELETE_MEDICAL_RECORD = 4;
  private static final int METHODID_GET_MEDICAL_RECORD = 5;
  private static final int METHODID_GET_BY_OUTPATIENT_NO = 6;
  private static final int METHODID_GET_BY_PATIENT_ID = 7;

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
        case METHODID_GET_MEDICAL_RECORD_LIST:
          serviceImpl.getMedicalRecordList((apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordListResponse>) responseObserver);
          break;
        case METHODID_UPDATE_MEDICAL_RECORD:
          serviceImpl.updateMedicalRecord((apollo.medical_record.MedicalRecordOuterClass.MedicalRecord) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>) responseObserver);
          break;
        case METHODID_DAILY_UPDATE_STATUS:
          serviceImpl.dailyUpdateStatus((apollo.medical_record.MedicalRecordOuterClass.MedicalRecord) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_MEDICAL_RECORD:
          serviceImpl.deleteMedicalRecord((apollo.medical_record.MedicalRecordOuterClass.DeleteMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_MEDICAL_RECORD:
          serviceImpl.getMedicalRecord((apollo.medical_record.MedicalRecordOuterClass.GetMedicalRecordRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>) responseObserver);
          break;
        case METHODID_GET_BY_OUTPATIENT_NO:
          serviceImpl.getByOutpatientNo((apollo.medical_record.MedicalRecordOuterClass.GetByOutpatientNoRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>) responseObserver);
          break;
        case METHODID_GET_BY_PATIENT_ID:
          serviceImpl.getByPatientId((apollo.medical_record.MedicalRecordOuterClass.GetByPatientIdRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medical_record.MedicalRecordOuterClass.MedicalRecord>) responseObserver);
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
      return apollo.medical_record.MedicalRecordOuterClass.getDescriptor();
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
              .addMethod(getGetMedicalRecordListMethod())
              .addMethod(getUpdateMedicalRecordMethod())
              .addMethod(getDailyUpdateStatusMethod())
              .addMethod(getDeleteMedicalRecordMethod())
              .addMethod(getGetMedicalRecordMethod())
              .addMethod(getGetByOutpatientNoMethod())
              .addMethod(getGetByPatientIdMethod())
              .build();
        }
      }
    }
    return result;
  }
}
