package apollo.fast_medical_record;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/fast_medical_record/fast_medical_record.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FastMedicalRecordServiceGrpc {

  private FastMedicalRecordServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.fast_medical_record.FastMedicalRecordService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest,
      zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getFastCreateCheckMedicalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FastCreateCheckMedical",
      requestType = apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest.class,
      responseType = zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest,
      zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getFastCreateCheckMedicalMethod() {
    io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest, zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> getFastCreateCheckMedicalMethod;
    if ((getFastCreateCheckMedicalMethod = FastMedicalRecordServiceGrpc.getFastCreateCheckMedicalMethod) == null) {
      synchronized (FastMedicalRecordServiceGrpc.class) {
        if ((getFastCreateCheckMedicalMethod = FastMedicalRecordServiceGrpc.getFastCreateCheckMedicalMethod) == null) {
          FastMedicalRecordServiceGrpc.getFastCreateCheckMedicalMethod = getFastCreateCheckMedicalMethod =
              io.grpc.MethodDescriptor.<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest, zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FastCreateCheckMedical"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FastMedicalRecordServiceMethodDescriptorSupplier("FastCreateCheckMedical"))
              .build();
        }
      }
    }
    return getFastCreateCheckMedicalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest,
      com.google.protobuf.Empty> getFastCreateExternalTreatmentMedicalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FastCreateExternalTreatmentMedical",
      requestType = apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest,
      com.google.protobuf.Empty> getFastCreateExternalTreatmentMedicalMethod() {
    io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest, com.google.protobuf.Empty> getFastCreateExternalTreatmentMedicalMethod;
    if ((getFastCreateExternalTreatmentMedicalMethod = FastMedicalRecordServiceGrpc.getFastCreateExternalTreatmentMedicalMethod) == null) {
      synchronized (FastMedicalRecordServiceGrpc.class) {
        if ((getFastCreateExternalTreatmentMedicalMethod = FastMedicalRecordServiceGrpc.getFastCreateExternalTreatmentMedicalMethod) == null) {
          FastMedicalRecordServiceGrpc.getFastCreateExternalTreatmentMedicalMethod = getFastCreateExternalTreatmentMedicalMethod =
              io.grpc.MethodDescriptor.<apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FastCreateExternalTreatmentMedical"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new FastMedicalRecordServiceMethodDescriptorSupplier("FastCreateExternalTreatmentMedical"))
              .build();
        }
      }
    }
    return getFastCreateExternalTreatmentMedicalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest,
      apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse> getCheckPatientDataExistMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckPatientDataExist",
      requestType = apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest.class,
      responseType = apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest,
      apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse> getCheckPatientDataExistMethod() {
    io.grpc.MethodDescriptor<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest, apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse> getCheckPatientDataExistMethod;
    if ((getCheckPatientDataExistMethod = FastMedicalRecordServiceGrpc.getCheckPatientDataExistMethod) == null) {
      synchronized (FastMedicalRecordServiceGrpc.class) {
        if ((getCheckPatientDataExistMethod = FastMedicalRecordServiceGrpc.getCheckPatientDataExistMethod) == null) {
          FastMedicalRecordServiceGrpc.getCheckPatientDataExistMethod = getCheckPatientDataExistMethod =
              io.grpc.MethodDescriptor.<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest, apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckPatientDataExist"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FastMedicalRecordServiceMethodDescriptorSupplier("CheckPatientDataExist"))
              .build();
        }
      }
    }
    return getCheckPatientDataExistMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FastMedicalRecordServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FastMedicalRecordServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FastMedicalRecordServiceStub>() {
        @java.lang.Override
        public FastMedicalRecordServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FastMedicalRecordServiceStub(channel, callOptions);
        }
      };
    return FastMedicalRecordServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FastMedicalRecordServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FastMedicalRecordServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FastMedicalRecordServiceBlockingStub>() {
        @java.lang.Override
        public FastMedicalRecordServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FastMedicalRecordServiceBlockingStub(channel, callOptions);
        }
      };
    return FastMedicalRecordServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FastMedicalRecordServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FastMedicalRecordServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FastMedicalRecordServiceFutureStub>() {
        @java.lang.Override
        public FastMedicalRecordServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FastMedicalRecordServiceFutureStub(channel, callOptions);
        }
      };
    return FastMedicalRecordServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class FastMedicalRecordServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 快速新开检查病历
     * </pre>
     */
    public void fastCreateCheckMedical(apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFastCreateCheckMedicalMethod(), responseObserver);
    }

    /**
     * <pre>
     * 快速新开外治病历
     * </pre>
     */
    public void fastCreateExternalTreatmentMedical(apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFastCreateExternalTreatmentMedicalMethod(), responseObserver);
    }

    /**
     */
    public void checkPatientDataExist(apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest request,
        io.grpc.stub.StreamObserver<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckPatientDataExistMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getFastCreateCheckMedicalMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest,
                zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>(
                  this, METHODID_FAST_CREATE_CHECK_MEDICAL)))
          .addMethod(
            getFastCreateExternalTreatmentMedicalMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_FAST_CREATE_EXTERNAL_TREATMENT_MEDICAL)))
          .addMethod(
            getCheckPatientDataExistMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest,
                apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse>(
                  this, METHODID_CHECK_PATIENT_DATA_EXIST)))
          .build();
    }
  }

  /**
   */
  public static final class FastMedicalRecordServiceStub extends io.grpc.stub.AbstractAsyncStub<FastMedicalRecordServiceStub> {
    private FastMedicalRecordServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FastMedicalRecordServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FastMedicalRecordServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 快速新开检查病历
     * </pre>
     */
    public void fastCreateCheckMedical(apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest request,
        io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFastCreateCheckMedicalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 快速新开外治病历
     * </pre>
     */
    public void fastCreateExternalTreatmentMedical(apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFastCreateExternalTreatmentMedicalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void checkPatientDataExist(apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest request,
        io.grpc.stub.StreamObserver<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckPatientDataExistMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class FastMedicalRecordServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<FastMedicalRecordServiceBlockingStub> {
    private FastMedicalRecordServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FastMedicalRecordServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FastMedicalRecordServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 快速新开检查病历
     * </pre>
     */
    public zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse fastCreateCheckMedical(apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFastCreateCheckMedicalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 快速新开外治病历
     * </pre>
     */
    public com.google.protobuf.Empty fastCreateExternalTreatmentMedical(apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFastCreateExternalTreatmentMedicalMethod(), getCallOptions(), request);
    }

    /**
     */
    public apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse checkPatientDataExist(apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckPatientDataExistMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class FastMedicalRecordServiceFutureStub extends io.grpc.stub.AbstractFutureStub<FastMedicalRecordServiceFutureStub> {
    private FastMedicalRecordServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FastMedicalRecordServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FastMedicalRecordServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 快速新开检查病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse> fastCreateCheckMedical(
        apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFastCreateCheckMedicalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 快速新开外治病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> fastCreateExternalTreatmentMedical(
        apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFastCreateExternalTreatmentMedicalMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse> checkPatientDataExist(
        apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckPatientDataExistMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_FAST_CREATE_CHECK_MEDICAL = 0;
  private static final int METHODID_FAST_CREATE_EXTERNAL_TREATMENT_MEDICAL = 1;
  private static final int METHODID_CHECK_PATIENT_DATA_EXIST = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final FastMedicalRecordServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(FastMedicalRecordServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_FAST_CREATE_CHECK_MEDICAL:
          serviceImpl.fastCreateCheckMedical((apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateCheckMedicalRequest) request,
              (io.grpc.stub.StreamObserver<zeus.medical_record.MedicalRecordOuterClass.GetMedicalRecordResponse>) responseObserver);
          break;
        case METHODID_FAST_CREATE_EXTERNAL_TREATMENT_MEDICAL:
          serviceImpl.fastCreateExternalTreatmentMedical((apollo.fast_medical_record.FastMedicalRecordOuterClass.FastCreateExternalTreatmentMedicalRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CHECK_PATIENT_DATA_EXIST:
          serviceImpl.checkPatientDataExist((apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistRequest) request,
              (io.grpc.stub.StreamObserver<apollo.fast_medical_record.FastMedicalRecordOuterClass.CheckPatientDataExistResponse>) responseObserver);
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

  private static abstract class FastMedicalRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FastMedicalRecordServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.fast_medical_record.FastMedicalRecordOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FastMedicalRecordService");
    }
  }

  private static final class FastMedicalRecordServiceFileDescriptorSupplier
      extends FastMedicalRecordServiceBaseDescriptorSupplier {
    FastMedicalRecordServiceFileDescriptorSupplier() {}
  }

  private static final class FastMedicalRecordServiceMethodDescriptorSupplier
      extends FastMedicalRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    FastMedicalRecordServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (FastMedicalRecordServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FastMedicalRecordServiceFileDescriptorSupplier())
              .addMethod(getFastCreateCheckMedicalMethod())
              .addMethod(getFastCreateExternalTreatmentMedicalMethod())
              .addMethod(getCheckPatientDataExistMethod())
              .build();
        }
      }
    }
    return result;
  }
}
