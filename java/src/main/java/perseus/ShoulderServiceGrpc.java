package perseus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: perseus/Shoulder.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ShoulderServiceGrpc {

  private ShoulderServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.ShoulderService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.painLabelListQueryResponse> getPainLabelListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "painLabelList",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.painLabelListQueryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.painLabelListQueryResponse> getPainLabelListMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.painLabelListQueryResponse> getPainLabelListMethod;
    if ((getPainLabelListMethod = ShoulderServiceGrpc.getPainLabelListMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getPainLabelListMethod = ShoulderServiceGrpc.getPainLabelListMethod) == null) {
          ShoulderServiceGrpc.getPainLabelListMethod = getPainLabelListMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.painLabelListQueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "painLabelList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("painLabelList"))
              .build();
        }
      }
    }
    return getPainLabelListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getInspectRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InspectRecords",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.ShoulderInspectVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getInspectRecordsMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getInspectRecordsMethod;
    if ((getInspectRecordsMethod = ShoulderServiceGrpc.getInspectRecordsMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getInspectRecordsMethod = ShoulderServiceGrpc.getInspectRecordsMethod) == null) {
          ShoulderServiceGrpc.getInspectRecordsMethod = getInspectRecordsMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderInspectVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InspectRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderInspectVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("InspectRecords"))
              .build();
        }
      }
    }
    return getInspectRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest,
      perseus.ShoulderServiceClass.ShoulderFlagResponse> getSaveInspectListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveInspectList",
      requestType = perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest.class,
      responseType = perseus.ShoulderServiceClass.ShoulderFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest,
      perseus.ShoulderServiceClass.ShoulderFlagResponse> getSaveInspectListMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest, perseus.ShoulderServiceClass.ShoulderFlagResponse> getSaveInspectListMethod;
    if ((getSaveInspectListMethod = ShoulderServiceGrpc.getSaveInspectListMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getSaveInspectListMethod = ShoulderServiceGrpc.getSaveInspectListMethod) == null) {
          ShoulderServiceGrpc.getSaveInspectListMethod = getSaveInspectListMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest, perseus.ShoulderServiceClass.ShoulderFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveInspectList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("SaveInspectList"))
              .build();
        }
      }
    }
    return getSaveInspectListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getSuggestInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SuggestInspect",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.ShoulderInspectVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getSuggestInspectMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getSuggestInspectMethod;
    if ((getSuggestInspectMethod = ShoulderServiceGrpc.getSuggestInspectMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getSuggestInspectMethod = ShoulderServiceGrpc.getSuggestInspectMethod) == null) {
          ShoulderServiceGrpc.getSuggestInspectMethod = getSuggestInspectMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderInspectVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SuggestInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderInspectVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("SuggestInspect"))
              .build();
        }
      }
    }
    return getSuggestInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> getDiagnosisRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DiagnosisRecords",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> getDiagnosisRecordsMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> getDiagnosisRecordsMethod;
    if ((getDiagnosisRecordsMethod = ShoulderServiceGrpc.getDiagnosisRecordsMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getDiagnosisRecordsMethod = ShoulderServiceGrpc.getDiagnosisRecordsMethod) == null) {
          ShoulderServiceGrpc.getDiagnosisRecordsMethod = getDiagnosisRecordsMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DiagnosisRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("DiagnosisRecords"))
              .build();
        }
      }
    }
    return getDiagnosisRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO,
      perseus.ShoulderServiceClass.ShoulderFlagResponse> getSaveDiagnosisListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveDiagnosisList",
      requestType = perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO.class,
      responseType = perseus.ShoulderServiceClass.ShoulderFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO,
      perseus.ShoulderServiceClass.ShoulderFlagResponse> getSaveDiagnosisListMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO, perseus.ShoulderServiceClass.ShoulderFlagResponse> getSaveDiagnosisListMethod;
    if ((getSaveDiagnosisListMethod = ShoulderServiceGrpc.getSaveDiagnosisListMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getSaveDiagnosisListMethod = ShoulderServiceGrpc.getSaveDiagnosisListMethod) == null) {
          ShoulderServiceGrpc.getSaveDiagnosisListMethod = getSaveDiagnosisListMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO, perseus.ShoulderServiceClass.ShoulderFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveDiagnosisList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("SaveDiagnosisList"))
              .build();
        }
      }
    }
    return getSaveDiagnosisListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> getSuggestDiagnosisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SuggestDiagnosis",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> getSuggestDiagnosisMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> getSuggestDiagnosisMethod;
    if ((getSuggestDiagnosisMethod = ShoulderServiceGrpc.getSuggestDiagnosisMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getSuggestDiagnosisMethod = ShoulderServiceGrpc.getSuggestDiagnosisMethod) == null) {
          ShoulderServiceGrpc.getSuggestDiagnosisMethod = getSuggestDiagnosisMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SuggestDiagnosis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("SuggestDiagnosis"))
              .build();
        }
      }
    }
    return getSuggestDiagnosisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderTreatVOResponse> getTreatRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "TreatRecords",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.ShoulderTreatVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderTreatVOResponse> getTreatRecordsMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderTreatVOResponse> getTreatRecordsMethod;
    if ((getTreatRecordsMethod = ShoulderServiceGrpc.getTreatRecordsMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getTreatRecordsMethod = ShoulderServiceGrpc.getTreatRecordsMethod) == null) {
          ShoulderServiceGrpc.getTreatRecordsMethod = getTreatRecordsMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderTreatVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "TreatRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderTreatVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("TreatRecords"))
              .build();
        }
      }
    }
    return getTreatRecordsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderFlagResponse> getDeleteByMedicalRecordIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteByMedicalRecordId",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.ShoulderFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderFlagResponse> getDeleteByMedicalRecordIdMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderFlagResponse> getDeleteByMedicalRecordIdMethod;
    if ((getDeleteByMedicalRecordIdMethod = ShoulderServiceGrpc.getDeleteByMedicalRecordIdMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getDeleteByMedicalRecordIdMethod = ShoulderServiceGrpc.getDeleteByMedicalRecordIdMethod) == null) {
          ShoulderServiceGrpc.getDeleteByMedicalRecordIdMethod = getDeleteByMedicalRecordIdMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteByMedicalRecordId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("DeleteByMedicalRecordId"))
              .build();
        }
      }
    }
    return getDeleteByMedicalRecordIdMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ShoulderServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceStub>() {
        @java.lang.Override
        public ShoulderServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ShoulderServiceStub(channel, callOptions);
        }
      };
    return ShoulderServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ShoulderServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceBlockingStub>() {
        @java.lang.Override
        public ShoulderServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ShoulderServiceBlockingStub(channel, callOptions);
        }
      };
    return ShoulderServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ShoulderServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceFutureStub>() {
        @java.lang.Override
        public ShoulderServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ShoulderServiceFutureStub(channel, callOptions);
        }
      };
    return ShoulderServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ShoulderServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public void painLabelList(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.painLabelListQueryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPainLabelListMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public void inspectRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInspectRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     *批量新增肩膀区域检标签记录
     * </pre>
     */
    public void saveInspectList(perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveInspectListMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public void suggestInspect(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSuggestInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public void diagnosisRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDiagnosisRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     *批量新增肩膀区域诊标签记录
     * </pre>
     */
    public void saveDiagnosisList(perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveDiagnosisListMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据单号查询诊的算法推荐
     * </pre>
     */
    public void suggestDiagnosis(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSuggestDiagnosisMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据问诊单号获取疗的相关信息
     * </pre>
     */
    public void treatRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderTreatVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTreatRecordsMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据问诊单号清空所有保存数据
     * </pre>
     */
    public void deleteByMedicalRecordId(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteByMedicalRecordIdMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPainLabelListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.painLabelListQueryResponse>(
                  this, METHODID_PAIN_LABEL_LIST)))
          .addMethod(
            getInspectRecordsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.ShoulderInspectVOResponse>(
                  this, METHODID_INSPECT_RECORDS)))
          .addMethod(
            getSaveInspectListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest,
                perseus.ShoulderServiceClass.ShoulderFlagResponse>(
                  this, METHODID_SAVE_INSPECT_LIST)))
          .addMethod(
            getSuggestInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.ShoulderInspectVOResponse>(
                  this, METHODID_SUGGEST_INSPECT)))
          .addMethod(
            getDiagnosisRecordsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse>(
                  this, METHODID_DIAGNOSIS_RECORDS)))
          .addMethod(
            getSaveDiagnosisListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO,
                perseus.ShoulderServiceClass.ShoulderFlagResponse>(
                  this, METHODID_SAVE_DIAGNOSIS_LIST)))
          .addMethod(
            getSuggestDiagnosisMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse>(
                  this, METHODID_SUGGEST_DIAGNOSIS)))
          .addMethod(
            getTreatRecordsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.ShoulderTreatVOResponse>(
                  this, METHODID_TREAT_RECORDS)))
          .addMethod(
            getDeleteByMedicalRecordIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.ShoulderFlagResponse>(
                  this, METHODID_DELETE_BY_MEDICAL_RECORD_ID)))
          .build();
    }
  }

  /**
   */
  public static final class ShoulderServiceStub extends io.grpc.stub.AbstractAsyncStub<ShoulderServiceStub> {
    private ShoulderServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShoulderServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ShoulderServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public void painLabelList(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.painLabelListQueryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPainLabelListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public void inspectRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInspectRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *批量新增肩膀区域检标签记录
     * </pre>
     */
    public void saveInspectList(perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveInspectListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public void suggestInspect(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSuggestInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public void diagnosisRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDiagnosisRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *批量新增肩膀区域诊标签记录
     * </pre>
     */
    public void saveDiagnosisList(perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveDiagnosisListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据单号查询诊的算法推荐
     * </pre>
     */
    public void suggestDiagnosis(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSuggestDiagnosisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据问诊单号获取疗的相关信息
     * </pre>
     */
    public void treatRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderTreatVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTreatRecordsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据问诊单号清空所有保存数据
     * </pre>
     */
    public void deleteByMedicalRecordId(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteByMedicalRecordIdMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ShoulderServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ShoulderServiceBlockingStub> {
    private ShoulderServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShoulderServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ShoulderServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public perseus.ShoulderServiceClass.painLabelListQueryResponse painLabelList(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPainLabelListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderInspectVOResponse inspectRecords(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInspectRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *批量新增肩膀区域检标签记录
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderFlagResponse saveInspectList(perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveInspectListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderInspectVOResponse suggestInspect(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSuggestInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse diagnosisRecords(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDiagnosisRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *批量新增肩膀区域诊标签记录
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderFlagResponse saveDiagnosisList(perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveDiagnosisListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据单号查询诊的算法推荐
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse suggestDiagnosis(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSuggestDiagnosisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据问诊单号获取疗的相关信息
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderTreatVOResponse treatRecords(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTreatRecordsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据问诊单号清空所有保存数据
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderFlagResponse deleteByMedicalRecordId(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteByMedicalRecordIdMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ShoulderServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ShoulderServiceFutureStub> {
    private ShoulderServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShoulderServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ShoulderServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.painLabelListQueryResponse> painLabelList(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPainLabelListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> inspectRecords(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInspectRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *批量新增肩膀区域检标签记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderFlagResponse> saveInspectList(
        perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveInspectListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> suggestInspect(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSuggestInspectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据单号查询检的算法推荐
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> diagnosisRecords(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDiagnosisRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *批量新增肩膀区域诊标签记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderFlagResponse> saveDiagnosisList(
        perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveDiagnosisListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据单号查询诊的算法推荐
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse> suggestDiagnosis(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSuggestDiagnosisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据问诊单号获取疗的相关信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderTreatVOResponse> treatRecords(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTreatRecordsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据问诊单号清空所有保存数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderFlagResponse> deleteByMedicalRecordId(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteByMedicalRecordIdMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PAIN_LABEL_LIST = 0;
  private static final int METHODID_INSPECT_RECORDS = 1;
  private static final int METHODID_SAVE_INSPECT_LIST = 2;
  private static final int METHODID_SUGGEST_INSPECT = 3;
  private static final int METHODID_DIAGNOSIS_RECORDS = 4;
  private static final int METHODID_SAVE_DIAGNOSIS_LIST = 5;
  private static final int METHODID_SUGGEST_DIAGNOSIS = 6;
  private static final int METHODID_TREAT_RECORDS = 7;
  private static final int METHODID_DELETE_BY_MEDICAL_RECORD_ID = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ShoulderServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ShoulderServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PAIN_LABEL_LIST:
          serviceImpl.painLabelList((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.painLabelListQueryResponse>) responseObserver);
          break;
        case METHODID_INSPECT_RECORDS:
          serviceImpl.inspectRecords((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse>) responseObserver);
          break;
        case METHODID_SAVE_INSPECT_LIST:
          serviceImpl.saveInspectList((perseus.ShoulderServiceClass.ShoulderInspectAddReqDTORequest) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse>) responseObserver);
          break;
        case METHODID_SUGGEST_INSPECT:
          serviceImpl.suggestInspect((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse>) responseObserver);
          break;
        case METHODID_DIAGNOSIS_RECORDS:
          serviceImpl.diagnosisRecords((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse>) responseObserver);
          break;
        case METHODID_SAVE_DIAGNOSIS_LIST:
          serviceImpl.saveDiagnosisList((perseus.ShoulderServiceClass.ShoulderDiagnosisAddReqDTO) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse>) responseObserver);
          break;
        case METHODID_SUGGEST_DIAGNOSIS:
          serviceImpl.suggestDiagnosis((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderDiagnosisVOResponse>) responseObserver);
          break;
        case METHODID_TREAT_RECORDS:
          serviceImpl.treatRecords((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderTreatVOResponse>) responseObserver);
          break;
        case METHODID_DELETE_BY_MEDICAL_RECORD_ID:
          serviceImpl.deleteByMedicalRecordId((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderFlagResponse>) responseObserver);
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

  private static abstract class ShoulderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ShoulderServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return perseus.ShoulderServiceClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ShoulderService");
    }
  }

  private static final class ShoulderServiceFileDescriptorSupplier
      extends ShoulderServiceBaseDescriptorSupplier {
    ShoulderServiceFileDescriptorSupplier() {}
  }

  private static final class ShoulderServiceMethodDescriptorSupplier
      extends ShoulderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ShoulderServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ShoulderServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ShoulderServiceFileDescriptorSupplier())
              .addMethod(getPainLabelListMethod())
              .addMethod(getInspectRecordsMethod())
              .addMethod(getSaveInspectListMethod())
              .addMethod(getSuggestInspectMethod())
              .addMethod(getDiagnosisRecordsMethod())
              .addMethod(getSaveDiagnosisListMethod())
              .addMethod(getSuggestDiagnosisMethod())
              .addMethod(getTreatRecordsMethod())
              .addMethod(getDeleteByMedicalRecordIdMethod())
              .build();
        }
      }
    }
    return result;
  }
}
