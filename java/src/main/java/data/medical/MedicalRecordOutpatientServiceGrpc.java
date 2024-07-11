package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-门(急)诊-病历数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordOutpatient.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordOutpatientServiceGrpc {

  private MedicalRecordOutpatientServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalRecordOutpatientService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getGetTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordOutpatient",
      requestType = data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getGetTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getGetTMedicalRecordOutpatientMethod;
    if ((getGetTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getGetTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getGetTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getGetTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getGetTMedicalRecordOutpatientMethod = getGetTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("GetTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordOutpatient",
      requestType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateTMedicalRecordOutpatientMethod;
    if ((getCreateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getCreateTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getCreateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getCreateTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getCreateTMedicalRecordOutpatientMethod = getCreateTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("CreateTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateHisTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateHisTMedicalRecordOutpatient",
      requestType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateHisTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateHisTMedicalRecordOutpatientMethod;
    if ((getCreateHisTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getCreateHisTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getCreateHisTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getCreateHisTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getCreateHisTMedicalRecordOutpatientMethod = getCreateHisTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateHisTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("CreateHisTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getCreateHisTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getUpdateTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordOutpatient",
      requestType = data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getUpdateTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getUpdateTMedicalRecordOutpatientMethod;
    if ((getUpdateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getUpdateTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getUpdateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getUpdateTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getUpdateTMedicalRecordOutpatientMethod = getUpdateTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("UpdateTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getQueryTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordOutpatient",
      requestType = data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getQueryTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getQueryTMedicalRecordOutpatientMethod;
    if ((getQueryTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getQueryTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getQueryTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getQueryTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getQueryTMedicalRecordOutpatientMethod = getQueryTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("QueryTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.OutPatientSubRequest,
      data.medical.MedicalRecordOutpatient.OutPatientSubResponse> getSubOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "subOutpatient",
      requestType = data.medical.MedicalRecordOutpatient.OutPatientSubRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.OutPatientSubResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.OutPatientSubRequest,
      data.medical.MedicalRecordOutpatient.OutPatientSubResponse> getSubOutpatientMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.OutPatientSubRequest, data.medical.MedicalRecordOutpatient.OutPatientSubResponse> getSubOutpatientMethod;
    if ((getSubOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getSubOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getSubOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getSubOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getSubOutpatientMethod = getSubOutpatientMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.OutPatientSubRequest, data.medical.MedicalRecordOutpatient.OutPatientSubResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "subOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.OutPatientSubRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.OutPatientSubResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("subOutpatient"))
              .build();
        }
      }
    }
    return getSubOutpatientMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordOutpatientServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordOutpatientServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordOutpatientServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-门(急)诊-病历数据
   * </pre>
   */
  public static abstract class MedicalRecordOutpatientServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取病历数据
     * </pre>
     */
    public void getTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public void createTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public void createHisTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateHisTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新病历数据
     * </pre>
     */
    public void updateTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询病历数据
     * </pre>
     */
    public void queryTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     * <pre>
     *病历订阅接口
     * </pre>
     */
    public void subOutpatient(data.medical.MedicalRecordOutpatient.OutPatientSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.OutPatientSubResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubOutpatientMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>(
                  this, METHODID_GET_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getCreateTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getCreateHisTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>(
                  this, METHODID_CREATE_HIS_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getUpdateTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getQueryTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getSubOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.OutPatientSubRequest,
                data.medical.MedicalRecordOutpatient.OutPatientSubResponse>(
                  this, METHODID_SUB_OUTPATIENT)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊-病历数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordOutpatientServiceStub> {
    private MedicalRecordOutpatientServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取病历数据
     * </pre>
     */
    public void getTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public void createTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public void createHisTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateHisTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新病历数据
     * </pre>
     */
    public void updateTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询病历数据
     * </pre>
     */
    public void queryTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *病历订阅接口
     * </pre>
     */
    public void subOutpatient(data.medical.MedicalRecordOutpatient.OutPatientSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.OutPatientSubResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubOutpatientMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊-病历数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordOutpatientServiceBlockingStub> {
    private MedicalRecordOutpatientServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取病历数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient getTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse createTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse createHisTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateHisTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新病历数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse updateTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询病历数据
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse queryTMedicalRecordOutpatient(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *病历订阅接口
     * </pre>
     */
    public java.util.Iterator<data.medical.MedicalRecordOutpatient.OutPatientSubResponse> subOutpatient(
        data.medical.MedicalRecordOutpatient.OutPatientSubRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubOutpatientMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-门(急)诊-病历数据
   * </pre>
   */
  public static final class MedicalRecordOutpatientServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordOutpatientServiceFutureStub> {
    private MedicalRecordOutpatientServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取病历数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getTMedicalRecordOutpatient(
        data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> createTMedicalRecordOutpatient(
        data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加病历数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> createHisTMedicalRecordOutpatient(
        data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateHisTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新病历数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> updateTMedicalRecordOutpatient(
        data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询病历数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> queryTMedicalRecordOutpatient(
        data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_OUTPATIENT = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT = 1;
  private static final int METHODID_CREATE_HIS_TMEDICAL_RECORD_OUTPATIENT = 2;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT = 3;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT = 4;
  private static final int METHODID_SUB_OUTPATIENT = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordOutpatientServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordOutpatientServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.getTMedicalRecordOutpatient((data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.createTMedicalRecordOutpatient((data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_CREATE_HIS_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.createHisTMedicalRecordOutpatient((data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.updateTMedicalRecordOutpatient((data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.queryTMedicalRecordOutpatient((data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_SUB_OUTPATIENT:
          serviceImpl.subOutpatient((data.medical.MedicalRecordOutpatient.OutPatientSubRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.OutPatientSubResponse>) responseObserver);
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

  private static abstract class MedicalRecordOutpatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordOutpatientServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalRecordOutpatient.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordOutpatientService");
    }
  }

  private static final class MedicalRecordOutpatientServiceFileDescriptorSupplier
      extends MedicalRecordOutpatientServiceBaseDescriptorSupplier {
    MedicalRecordOutpatientServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordOutpatientServiceMethodDescriptorSupplier
      extends MedicalRecordOutpatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordOutpatientServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordOutpatientMethod())
              .addMethod(getCreateTMedicalRecordOutpatientMethod())
              .addMethod(getCreateHisTMedicalRecordOutpatientMethod())
              .addMethod(getUpdateTMedicalRecordOutpatientMethod())
              .addMethod(getQueryTMedicalRecordOutpatientMethod())
              .addMethod(getSubOutpatientMethod())
              .build();
        }
      }
    }
    return result;
  }
}
