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
  private static volatile io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.ListParam,
      zeus.patient.PatientOuterClass.ListResp> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = zeus.patient.PatientOuterClass.ListParam.class,
      responseType = zeus.patient.PatientOuterClass.ListResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.ListParam,
      zeus.patient.PatientOuterClass.ListResp> getListMethod() {
    io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.ListParam, zeus.patient.PatientOuterClass.ListResp> getListMethod;
    if ((getListMethod = PatientServiceGrpc.getListMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getListMethod = PatientServiceGrpc.getListMethod) == null) {
          PatientServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<zeus.patient.PatientOuterClass.ListParam, zeus.patient.PatientOuterClass.ListResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.ListParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.ListResp.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientParam,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getOutpatientListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OutpatientList",
      requestType = zeus.patient.PatientOuterClass.OutpatientParam.class,
      responseType = data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientParam,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getOutpatientListMethod() {
    io.grpc.MethodDescriptor<zeus.patient.PatientOuterClass.OutpatientParam, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getOutpatientListMethod;
    if ((getOutpatientListMethod = PatientServiceGrpc.getOutpatientListMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getOutpatientListMethod = PatientServiceGrpc.getOutpatientListMethod) == null) {
          PatientServiceGrpc.getOutpatientListMethod = getOutpatientListMethod =
              io.grpc.MethodDescriptor.<zeus.patient.PatientOuterClass.OutpatientParam, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OutpatientList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.patient.PatientOuterClass.OutpatientParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("OutpatientList"))
              .build();
        }
      }
    }
    return getOutpatientListMethod;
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
    public void list(zeus.patient.PatientOuterClass.ListParam request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.ListResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public void outpatientList(zeus.patient.PatientOuterClass.OutpatientParam request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOutpatientListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.patient.PatientOuterClass.ListParam,
                zeus.patient.PatientOuterClass.ListResp>(
                  this, METHODID_LIST)))
          .addMethod(
            getOutpatientListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.patient.PatientOuterClass.OutpatientParam,
                data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>(
                  this, METHODID_OUTPATIENT_LIST)))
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
    public void list(zeus.patient.PatientOuterClass.ListParam request,
        io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.ListResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public void outpatientList(zeus.patient.PatientOuterClass.OutpatientParam request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOutpatientListMethod(), getCallOptions()), request, responseObserver);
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
    public zeus.patient.PatientOuterClass.ListResp list(zeus.patient.PatientOuterClass.ListParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse outpatientList(zeus.patient.PatientOuterClass.OutpatientParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOutpatientListMethod(), getCallOptions(), request);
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
    public com.google.common.util.concurrent.ListenableFuture<zeus.patient.PatientOuterClass.ListResp> list(
        zeus.patient.PatientOuterClass.ListParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取患者门诊病历列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> outpatientList(
        zeus.patient.PatientOuterClass.OutpatientParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOutpatientListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_OUTPATIENT_LIST = 1;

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
        case METHODID_LIST:
          serviceImpl.list((zeus.patient.PatientOuterClass.ListParam) request,
              (io.grpc.stub.StreamObserver<zeus.patient.PatientOuterClass.ListResp>) responseObserver);
          break;
        case METHODID_OUTPATIENT_LIST:
          serviceImpl.outpatientList((zeus.patient.PatientOuterClass.OutpatientParam) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>) responseObserver);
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
              .addMethod(getListMethod())
              .addMethod(getOutpatientListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
