package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-门(急)诊处方-西药处方数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordOutpatientWesternPrescription.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordOutpatientWesternPrescriptionServiceGrpc {

  private MedicalRecordOutpatientWesternPrescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalRecordOutpatientWesternPrescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription> getGetTMedicalRecordOutpatientWesternPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordOutpatientWesternPrescription",
      requestType = data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest.class,
      responseType = data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription> getGetTMedicalRecordOutpatientWesternPrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription> getGetTMedicalRecordOutpatientWesternPrescriptionMethod;
    if ((getGetTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getGetTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientWesternPrescriptionServiceGrpc.class) {
        if ((getGetTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getGetTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
          MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getGetTMedicalRecordOutpatientWesternPrescriptionMethod = getGetTMedicalRecordOutpatientWesternPrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordOutpatientWesternPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientWesternPrescriptionServiceMethodDescriptorSupplier("GetTMedicalRecordOutpatientWesternPrescription"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordOutpatientWesternPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse> getCreateTMedicalRecordOutpatientWesternPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordOutpatientWesternPrescription",
      requestType = data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest.class,
      responseType = data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse> getCreateTMedicalRecordOutpatientWesternPrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse> getCreateTMedicalRecordOutpatientWesternPrescriptionMethod;
    if ((getCreateTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getCreateTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientWesternPrescriptionServiceGrpc.class) {
        if ((getCreateTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getCreateTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
          MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getCreateTMedicalRecordOutpatientWesternPrescriptionMethod = getCreateTMedicalRecordOutpatientWesternPrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordOutpatientWesternPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientWesternPrescriptionServiceMethodDescriptorSupplier("CreateTMedicalRecordOutpatientWesternPrescription"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordOutpatientWesternPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse> getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordOutpatientWesternPrescription",
      requestType = data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest.class,
      responseType = data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse> getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse> getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod;
    if ((getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientWesternPrescriptionServiceGrpc.class) {
        if ((getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
          MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod = getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordOutpatientWesternPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientWesternPrescriptionServiceMethodDescriptorSupplier("UpdateTMedicalRecordOutpatientWesternPrescription"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse> getQueryTMedicalRecordOutpatientWesternPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordOutpatientWesternPrescription",
      requestType = data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest.class,
      responseType = data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest,
      data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse> getQueryTMedicalRecordOutpatientWesternPrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse> getQueryTMedicalRecordOutpatientWesternPrescriptionMethod;
    if ((getQueryTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getQueryTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientWesternPrescriptionServiceGrpc.class) {
        if ((getQueryTMedicalRecordOutpatientWesternPrescriptionMethod = MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getQueryTMedicalRecordOutpatientWesternPrescriptionMethod) == null) {
          MedicalRecordOutpatientWesternPrescriptionServiceGrpc.getQueryTMedicalRecordOutpatientWesternPrescriptionMethod = getQueryTMedicalRecordOutpatientWesternPrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest, data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordOutpatientWesternPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientWesternPrescriptionServiceMethodDescriptorSupplier("QueryTMedicalRecordOutpatientWesternPrescription"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordOutpatientWesternPrescriptionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordOutpatientWesternPrescriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientWesternPrescriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientWesternPrescriptionServiceStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientWesternPrescriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientWesternPrescriptionServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientWesternPrescriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordOutpatientWesternPrescriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientWesternPrescriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientWesternPrescriptionServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientWesternPrescriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientWesternPrescriptionServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientWesternPrescriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-西药处方数据
   * </pre>
   */
  public static abstract class MedicalRecordOutpatientWesternPrescriptionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取西药处方数据
     * </pre>
     */
    public void getTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordOutpatientWesternPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加西药处方数据
     * </pre>
     */
    public void createTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordOutpatientWesternPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新西药处方数据
     * </pre>
     */
    public void updateTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询西药处方数据
     * </pre>
     */
    public void queryTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordOutpatientWesternPrescriptionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordOutpatientWesternPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest,
                data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription>(
                  this, METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION)))
          .addMethod(
            getCreateTMedicalRecordOutpatientWesternPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest,
                data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION)))
          .addMethod(
            getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest,
                data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION)))
          .addMethod(
            getQueryTMedicalRecordOutpatientWesternPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest,
                data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-西药处方数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientWesternPrescriptionServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordOutpatientWesternPrescriptionServiceStub> {
    private MedicalRecordOutpatientWesternPrescriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientWesternPrescriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientWesternPrescriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取西药处方数据
     * </pre>
     */
    public void getTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加西药处方数据
     * </pre>
     */
    public void createTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新西药处方数据
     * </pre>
     */
    public void updateTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询西药处方数据
     * </pre>
     */
    public void queryTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-西药处方数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub> {
    private MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientWesternPrescriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取西药处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription getTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加西药处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse createTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新西药处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse updateTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询西药处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse queryTMedicalRecordOutpatientWesternPrescription(data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-西药处方数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientWesternPrescriptionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordOutpatientWesternPrescriptionServiceFutureStub> {
    private MedicalRecordOutpatientWesternPrescriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientWesternPrescriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientWesternPrescriptionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取西药处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription> getTMedicalRecordOutpatientWesternPrescription(
        data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加西药处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse> createTMedicalRecordOutpatientWesternPrescription(
        data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新西药处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse> updateTMedicalRecordOutpatientWesternPrescription(
        data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询西药处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse> queryTMedicalRecordOutpatientWesternPrescription(
        data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientWesternPrescriptionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordOutpatientWesternPrescriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordOutpatientWesternPrescriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION:
          serviceImpl.getTMedicalRecordOutpatientWesternPrescription((data.medical.MedicalRecordOutpatientWesternPrescription.GetTMedicalRecordOutpatientWesternPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.TMedicalRecordOutpatientWesternPrescription>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION:
          serviceImpl.createTMedicalRecordOutpatientWesternPrescription((data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.CreateTMedicalRecordOutpatientWesternPrescriptionResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION:
          serviceImpl.updateTMedicalRecordOutpatientWesternPrescription((data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.UpdateTMedicalRecordOutpatientWesternPrescriptionResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_WESTERN_PRESCRIPTION:
          serviceImpl.queryTMedicalRecordOutpatientWesternPrescription((data.medical.MedicalRecordOutpatientWesternPrescription.QueryTMedicalRecordOutpatientWesternPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientWesternPrescription.ListMedicalRecordOutpatientWesternPrescriptionResponse>) responseObserver);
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

  private static abstract class MedicalRecordOutpatientWesternPrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordOutpatientWesternPrescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalRecordOutpatientWesternPrescription.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordOutpatientWesternPrescriptionService");
    }
  }

  private static final class MedicalRecordOutpatientWesternPrescriptionServiceFileDescriptorSupplier
      extends MedicalRecordOutpatientWesternPrescriptionServiceBaseDescriptorSupplier {
    MedicalRecordOutpatientWesternPrescriptionServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordOutpatientWesternPrescriptionServiceMethodDescriptorSupplier
      extends MedicalRecordOutpatientWesternPrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordOutpatientWesternPrescriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordOutpatientWesternPrescriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordOutpatientWesternPrescriptionServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordOutpatientWesternPrescriptionMethod())
              .addMethod(getCreateTMedicalRecordOutpatientWesternPrescriptionMethod())
              .addMethod(getUpdateTMedicalRecordOutpatientWesternPrescriptionMethod())
              .addMethod(getQueryTMedicalRecordOutpatientWesternPrescriptionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
