package apollo.open_consultation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 开放式问诊
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/open_consultation/open_consultation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OpenConsultationServiceGrpc {

  private OpenConsultationServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.open_consultation.OpenConsultationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
      apollo.open_consultation.OpenConsultationOuterClass.ProcessResp> getProcessMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Process",
      requestType = apollo.open_consultation.OpenConsultationOuterClass.ProcessReq.class,
      responseType = apollo.open_consultation.OpenConsultationOuterClass.ProcessResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
      apollo.open_consultation.OpenConsultationOuterClass.ProcessResp> getProcessMethod() {
    io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq, apollo.open_consultation.OpenConsultationOuterClass.ProcessResp> getProcessMethod;
    if ((getProcessMethod = OpenConsultationServiceGrpc.getProcessMethod) == null) {
      synchronized (OpenConsultationServiceGrpc.class) {
        if ((getProcessMethod = OpenConsultationServiceGrpc.getProcessMethod) == null) {
          OpenConsultationServiceGrpc.getProcessMethod = getProcessMethod =
              io.grpc.MethodDescriptor.<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq, apollo.open_consultation.OpenConsultationOuterClass.ProcessResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Process"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.ProcessReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.ProcessResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenConsultationServiceMethodDescriptorSupplier("Process"))
              .build();
        }
      }
    }
    return getProcessMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
      apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp> getGenerateMedicalRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GenerateMedicalRecord",
      requestType = apollo.open_consultation.OpenConsultationOuterClass.ProcessReq.class,
      responseType = apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
      apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp> getGenerateMedicalRecordMethod() {
    io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq, apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp> getGenerateMedicalRecordMethod;
    if ((getGenerateMedicalRecordMethod = OpenConsultationServiceGrpc.getGenerateMedicalRecordMethod) == null) {
      synchronized (OpenConsultationServiceGrpc.class) {
        if ((getGenerateMedicalRecordMethod = OpenConsultationServiceGrpc.getGenerateMedicalRecordMethod) == null) {
          OpenConsultationServiceGrpc.getGenerateMedicalRecordMethod = getGenerateMedicalRecordMethod =
              io.grpc.MethodDescriptor.<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq, apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateMedicalRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.ProcessReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenConsultationServiceMethodDescriptorSupplier("GenerateMedicalRecord"))
              .build();
        }
      }
    }
    return getGenerateMedicalRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
      apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp> getDiagnosisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Diagnosis",
      requestType = apollo.open_consultation.OpenConsultationOuterClass.ProcessReq.class,
      responseType = apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
      apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp> getDiagnosisMethod() {
    io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq, apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp> getDiagnosisMethod;
    if ((getDiagnosisMethod = OpenConsultationServiceGrpc.getDiagnosisMethod) == null) {
      synchronized (OpenConsultationServiceGrpc.class) {
        if ((getDiagnosisMethod = OpenConsultationServiceGrpc.getDiagnosisMethod) == null) {
          OpenConsultationServiceGrpc.getDiagnosisMethod = getDiagnosisMethod =
              io.grpc.MethodDescriptor.<apollo.open_consultation.OpenConsultationOuterClass.ProcessReq, apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Diagnosis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.ProcessReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenConsultationServiceMethodDescriptorSupplier("Diagnosis"))
              .build();
        }
      }
    }
    return getDiagnosisMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OpenConsultationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceStub>() {
        @java.lang.Override
        public OpenConsultationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenConsultationServiceStub(channel, callOptions);
        }
      };
    return OpenConsultationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OpenConsultationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceBlockingStub>() {
        @java.lang.Override
        public OpenConsultationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenConsultationServiceBlockingStub(channel, callOptions);
        }
      };
    return OpenConsultationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OpenConsultationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceFutureStub>() {
        @java.lang.Override
        public OpenConsultationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenConsultationServiceFutureStub(channel, callOptions);
        }
      };
    return OpenConsultationServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static abstract class OpenConsultationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 过程
     * </pre>
     */
    public void process(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.ProcessResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getProcessMethod(), responseObserver);
    }

    /**
     * <pre>
     * 生成电子病历
     * </pre>
     */
    public void generateMedicalRecord(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateMedicalRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public void diagnosis(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDiagnosisMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getProcessMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
                apollo.open_consultation.OpenConsultationOuterClass.ProcessResp>(
                  this, METHODID_PROCESS)))
          .addMethod(
            getGenerateMedicalRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
                apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp>(
                  this, METHODID_GENERATE_MEDICAL_RECORD)))
          .addMethod(
            getDiagnosisMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.open_consultation.OpenConsultationOuterClass.ProcessReq,
                apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp>(
                  this, METHODID_DIAGNOSIS)))
          .build();
    }
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static final class OpenConsultationServiceStub extends io.grpc.stub.AbstractAsyncStub<OpenConsultationServiceStub> {
    private OpenConsultationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenConsultationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenConsultationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 过程
     * </pre>
     */
    public void process(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.ProcessResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getProcessMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 生成电子病历
     * </pre>
     */
    public void generateMedicalRecord(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGenerateMedicalRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public void diagnosis(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDiagnosisMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static final class OpenConsultationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<OpenConsultationServiceBlockingStub> {
    private OpenConsultationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenConsultationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenConsultationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 过程
     * </pre>
     */
    public apollo.open_consultation.OpenConsultationOuterClass.ProcessResp process(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getProcessMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 生成电子病历
     * </pre>
     */
    public apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp generateMedicalRecord(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGenerateMedicalRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp diagnosis(apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDiagnosisMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static final class OpenConsultationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<OpenConsultationServiceFutureStub> {
    private OpenConsultationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenConsultationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenConsultationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 过程
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.open_consultation.OpenConsultationOuterClass.ProcessResp> process(
        apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getProcessMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 生成电子病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp> generateMedicalRecord(
        apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGenerateMedicalRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 诊断
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp> diagnosis(
        apollo.open_consultation.OpenConsultationOuterClass.ProcessReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDiagnosisMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PROCESS = 0;
  private static final int METHODID_GENERATE_MEDICAL_RECORD = 1;
  private static final int METHODID_DIAGNOSIS = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OpenConsultationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OpenConsultationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PROCESS:
          serviceImpl.process((apollo.open_consultation.OpenConsultationOuterClass.ProcessReq) request,
              (io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.ProcessResp>) responseObserver);
          break;
        case METHODID_GENERATE_MEDICAL_RECORD:
          serviceImpl.generateMedicalRecord((apollo.open_consultation.OpenConsultationOuterClass.ProcessReq) request,
              (io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.GenerateMedicalRecordResp>) responseObserver);
          break;
        case METHODID_DIAGNOSIS:
          serviceImpl.diagnosis((apollo.open_consultation.OpenConsultationOuterClass.ProcessReq) request,
              (io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.DiagnosisResp>) responseObserver);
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

  private static abstract class OpenConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OpenConsultationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.open_consultation.OpenConsultationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OpenConsultationService");
    }
  }

  private static final class OpenConsultationServiceFileDescriptorSupplier
      extends OpenConsultationServiceBaseDescriptorSupplier {
    OpenConsultationServiceFileDescriptorSupplier() {}
  }

  private static final class OpenConsultationServiceMethodDescriptorSupplier
      extends OpenConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OpenConsultationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OpenConsultationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OpenConsultationServiceFileDescriptorSupplier())
              .addMethod(getProcessMethod())
              .addMethod(getGenerateMedicalRecordMethod())
              .addMethod(getDiagnosisMethod())
              .build();
        }
      }
    }
    return result;
  }
}
