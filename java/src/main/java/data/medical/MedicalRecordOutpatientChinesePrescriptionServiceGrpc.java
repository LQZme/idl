package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-门(急)诊处方-中处方数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordOutpatientChinesePrescription.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordOutpatientChinesePrescriptionServiceGrpc {

  private MedicalRecordOutpatientChinesePrescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalRecordOutpatientChinesePrescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription> getGetTMedicalRecordOutpatientChinesePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordOutpatientChinesePrescription",
      requestType = data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest.class,
      responseType = data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription> getGetTMedicalRecordOutpatientChinesePrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest, data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription> getGetTMedicalRecordOutpatientChinesePrescriptionMethod;
    if ((getGetTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getGetTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientChinesePrescriptionServiceGrpc.class) {
        if ((getGetTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getGetTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
          MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getGetTMedicalRecordOutpatientChinesePrescriptionMethod = getGetTMedicalRecordOutpatientChinesePrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest, data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordOutpatientChinesePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientChinesePrescriptionServiceMethodDescriptorSupplier("GetTMedicalRecordOutpatientChinesePrescription"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordOutpatientChinesePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse> getCreateTMedicalRecordOutpatientChinesePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordOutpatientChinesePrescription",
      requestType = data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest.class,
      responseType = data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse> getCreateTMedicalRecordOutpatientChinesePrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest, data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse> getCreateTMedicalRecordOutpatientChinesePrescriptionMethod;
    if ((getCreateTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getCreateTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientChinesePrescriptionServiceGrpc.class) {
        if ((getCreateTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getCreateTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
          MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getCreateTMedicalRecordOutpatientChinesePrescriptionMethod = getCreateTMedicalRecordOutpatientChinesePrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest, data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordOutpatientChinesePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientChinesePrescriptionServiceMethodDescriptorSupplier("CreateTMedicalRecordOutpatientChinesePrescription"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordOutpatientChinesePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse> getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordOutpatientChinesePrescription",
      requestType = data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest.class,
      responseType = data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse> getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest, data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse> getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod;
    if ((getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientChinesePrescriptionServiceGrpc.class) {
        if ((getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
          MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod = getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest, data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordOutpatientChinesePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientChinesePrescriptionServiceMethodDescriptorSupplier("UpdateTMedicalRecordOutpatientChinesePrescription"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse> getQueryTMedicalRecordOutpatientChinesePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordOutpatientChinesePrescription",
      requestType = data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest.class,
      responseType = data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest,
      data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse> getQueryTMedicalRecordOutpatientChinesePrescriptionMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest, data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse> getQueryTMedicalRecordOutpatientChinesePrescriptionMethod;
    if ((getQueryTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getQueryTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
      synchronized (MedicalRecordOutpatientChinesePrescriptionServiceGrpc.class) {
        if ((getQueryTMedicalRecordOutpatientChinesePrescriptionMethod = MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getQueryTMedicalRecordOutpatientChinesePrescriptionMethod) == null) {
          MedicalRecordOutpatientChinesePrescriptionServiceGrpc.getQueryTMedicalRecordOutpatientChinesePrescriptionMethod = getQueryTMedicalRecordOutpatientChinesePrescriptionMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest, data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordOutpatientChinesePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientChinesePrescriptionServiceMethodDescriptorSupplier("QueryTMedicalRecordOutpatientChinesePrescription"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordOutpatientChinesePrescriptionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordOutpatientChinesePrescriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientChinesePrescriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientChinesePrescriptionServiceStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientChinesePrescriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientChinesePrescriptionServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientChinesePrescriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordOutpatientChinesePrescriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientChinesePrescriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientChinesePrescriptionServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientChinesePrescriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientChinesePrescriptionServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientChinesePrescriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-中处方数据
   * </pre>
   */
  public static abstract class MedicalRecordOutpatientChinesePrescriptionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取中处方数据
     * </pre>
     */
    public void getTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordOutpatientChinesePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加中处方数据
     * </pre>
     */
    public void createTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordOutpatientChinesePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新中处方数据
     * </pre>
     */
    public void updateTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询中处方数据
     * </pre>
     */
    public void queryTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordOutpatientChinesePrescriptionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordOutpatientChinesePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest,
                data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription>(
                  this, METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION)))
          .addMethod(
            getCreateTMedicalRecordOutpatientChinesePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest,
                data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION)))
          .addMethod(
            getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest,
                data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION)))
          .addMethod(
            getQueryTMedicalRecordOutpatientChinesePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest,
                data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-中处方数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientChinesePrescriptionServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordOutpatientChinesePrescriptionServiceStub> {
    private MedicalRecordOutpatientChinesePrescriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientChinesePrescriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientChinesePrescriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取中处方数据
     * </pre>
     */
    public void getTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加中处方数据
     * </pre>
     */
    public void createTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新中处方数据
     * </pre>
     */
    public void updateTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询中处方数据
     * </pre>
     */
    public void queryTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-中处方数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub> {
    private MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientChinesePrescriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取中处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription getTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加中处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse createTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新中处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse updateTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询中处方数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse queryTMedicalRecordOutpatientChinesePrescription(data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊处方-中处方数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientChinesePrescriptionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordOutpatientChinesePrescriptionServiceFutureStub> {
    private MedicalRecordOutpatientChinesePrescriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientChinesePrescriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientChinesePrescriptionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取中处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription> getTMedicalRecordOutpatientChinesePrescription(
        data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加中处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse> createTMedicalRecordOutpatientChinesePrescription(
        data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新中处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse> updateTMedicalRecordOutpatientChinesePrescription(
        data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询中处方数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse> queryTMedicalRecordOutpatientChinesePrescription(
        data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientChinesePrescriptionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordOutpatientChinesePrescriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordOutpatientChinesePrescriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION:
          serviceImpl.getTMedicalRecordOutpatientChinesePrescription((data.medical.MedicalRecordOutpatientChinesePrescription.GetTMedicalRecordOutpatientChinesePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.TMedicalRecordOutpatientChinesePrescription>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION:
          serviceImpl.createTMedicalRecordOutpatientChinesePrescription((data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.CreateTMedicalRecordOutpatientChinesePrescriptionResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION:
          serviceImpl.updateTMedicalRecordOutpatientChinesePrescription((data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.UpdateTMedicalRecordOutpatientChinesePrescriptionResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_CHINESE_PRESCRIPTION:
          serviceImpl.queryTMedicalRecordOutpatientChinesePrescription((data.medical.MedicalRecordOutpatientChinesePrescription.QueryTMedicalRecordOutpatientChinesePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatientChinesePrescription.ListMedicalRecordOutpatientChinesePrescriptionResponse>) responseObserver);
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

  private static abstract class MedicalRecordOutpatientChinesePrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordOutpatientChinesePrescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalRecordOutpatientChinesePrescription.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordOutpatientChinesePrescriptionService");
    }
  }

  private static final class MedicalRecordOutpatientChinesePrescriptionServiceFileDescriptorSupplier
      extends MedicalRecordOutpatientChinesePrescriptionServiceBaseDescriptorSupplier {
    MedicalRecordOutpatientChinesePrescriptionServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordOutpatientChinesePrescriptionServiceMethodDescriptorSupplier
      extends MedicalRecordOutpatientChinesePrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordOutpatientChinesePrescriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordOutpatientChinesePrescriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordOutpatientChinesePrescriptionServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordOutpatientChinesePrescriptionMethod())
              .addMethod(getCreateTMedicalRecordOutpatientChinesePrescriptionMethod())
              .addMethod(getUpdateTMedicalRecordOutpatientChinesePrescriptionMethod())
              .addMethod(getQueryTMedicalRecordOutpatientChinesePrescriptionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
