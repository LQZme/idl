package apollo.single_consultation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/single_consultation/single_consultation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SingleConsultationServiceGrpc {

  private SingleConsultationServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.single_consultation.SingleConsultationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getGetDiseaseTreeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseTree",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getGetDiseaseTreeMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getGetDiseaseTreeMethod;
    if ((getGetDiseaseTreeMethod = SingleConsultationServiceGrpc.getGetDiseaseTreeMethod) == null) {
      synchronized (SingleConsultationServiceGrpc.class) {
        if ((getGetDiseaseTreeMethod = SingleConsultationServiceGrpc.getGetDiseaseTreeMethod) == null) {
          SingleConsultationServiceGrpc.getGetDiseaseTreeMethod = getGetDiseaseTreeMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseTree"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp.getDefaultInstance()))
              .setSchemaDescriptor(new SingleConsultationServiceMethodDescriptorSupplier("GetDiseaseTree"))
              .build();
        }
      }
    }
    return getGetDiseaseTreeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam,
      apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp> getGetTreatmentAdviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTreatmentAdvice",
      requestType = apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam.class,
      responseType = apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam,
      apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp> getGetTreatmentAdviceMethod() {
    io.grpc.MethodDescriptor<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam, apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp> getGetTreatmentAdviceMethod;
    if ((getGetTreatmentAdviceMethod = SingleConsultationServiceGrpc.getGetTreatmentAdviceMethod) == null) {
      synchronized (SingleConsultationServiceGrpc.class) {
        if ((getGetTreatmentAdviceMethod = SingleConsultationServiceGrpc.getGetTreatmentAdviceMethod) == null) {
          SingleConsultationServiceGrpc.getGetTreatmentAdviceMethod = getGetTreatmentAdviceMethod =
              io.grpc.MethodDescriptor.<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam, apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTreatmentAdvice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp.getDefaultInstance()))
              .setSchemaDescriptor(new SingleConsultationServiceMethodDescriptorSupplier("GetTreatmentAdvice"))
              .build();
        }
      }
    }
    return getGetTreatmentAdviceMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SingleConsultationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SingleConsultationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SingleConsultationServiceStub>() {
        @java.lang.Override
        public SingleConsultationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SingleConsultationServiceStub(channel, callOptions);
        }
      };
    return SingleConsultationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SingleConsultationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SingleConsultationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SingleConsultationServiceBlockingStub>() {
        @java.lang.Override
        public SingleConsultationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SingleConsultationServiceBlockingStub(channel, callOptions);
        }
      };
    return SingleConsultationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SingleConsultationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SingleConsultationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SingleConsultationServiceFutureStub>() {
        @java.lang.Override
        public SingleConsultationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SingleConsultationServiceFutureStub(channel, callOptions);
        }
      };
    return SingleConsultationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SingleConsultationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *获取所有病症的树行结构
     * </pre>
     */
    public void getDiseaseTree(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseTreeMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取单纯问诊的内治外服
     * </pre>
     */
    public void getTreatmentAdvice(apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam request,
        io.grpc.stub.StreamObserver<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTreatmentAdviceMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetDiseaseTreeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp>(
                  this, METHODID_GET_DISEASE_TREE)))
          .addMethod(
            getGetTreatmentAdviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam,
                apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp>(
                  this, METHODID_GET_TREATMENT_ADVICE)))
          .build();
    }
  }

  /**
   */
  public static final class SingleConsultationServiceStub extends io.grpc.stub.AbstractAsyncStub<SingleConsultationServiceStub> {
    private SingleConsultationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SingleConsultationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SingleConsultationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取所有病症的树行结构
     * </pre>
     */
    public void getDiseaseTree(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseTreeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取单纯问诊的内治外服
     * </pre>
     */
    public void getTreatmentAdvice(apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam request,
        io.grpc.stub.StreamObserver<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTreatmentAdviceMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SingleConsultationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SingleConsultationServiceBlockingStub> {
    private SingleConsultationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SingleConsultationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SingleConsultationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取所有病症的树行结构
     * </pre>
     */
    public apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp getDiseaseTree(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseTreeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取单纯问诊的内治外服
     * </pre>
     */
    public apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp getTreatmentAdvice(apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTreatmentAdviceMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SingleConsultationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SingleConsultationServiceFutureStub> {
    private SingleConsultationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SingleConsultationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SingleConsultationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取所有病症的树行结构
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getDiseaseTree(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseTreeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取单纯问诊的内治外服
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp> getTreatmentAdvice(
        apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTreatmentAdviceMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_DISEASE_TREE = 0;
  private static final int METHODID_GET_TREATMENT_ADVICE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SingleConsultationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SingleConsultationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_DISEASE_TREE:
          serviceImpl.getDiseaseTree((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp>) responseObserver);
          break;
        case METHODID_GET_TREATMENT_ADVICE:
          serviceImpl.getTreatmentAdvice((apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceParam) request,
              (io.grpc.stub.StreamObserver<apollo.single_consultation.SingleConsultationOuterClass.TreatmentAdviceResp>) responseObserver);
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

  private static abstract class SingleConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SingleConsultationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.single_consultation.SingleConsultationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SingleConsultationService");
    }
  }

  private static final class SingleConsultationServiceFileDescriptorSupplier
      extends SingleConsultationServiceBaseDescriptorSupplier {
    SingleConsultationServiceFileDescriptorSupplier() {}
  }

  private static final class SingleConsultationServiceMethodDescriptorSupplier
      extends SingleConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SingleConsultationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SingleConsultationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SingleConsultationServiceFileDescriptorSupplier())
              .addMethod(getGetDiseaseTreeMethod())
              .addMethod(getGetTreatmentAdviceMethod())
              .build();
        }
      }
    }
    return result;
  }
}
