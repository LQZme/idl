package zeus.assisted_consultation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/assisted_consultation/assisted_consultation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AssistedConsultationServiceGrpc {

  private AssistedConsultationServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.assisted_consultation.AssistedConsultationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getMultipleDiagnosticMergingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MultipleDiagnosticMerging",
      requestType = zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getMultipleDiagnosticMergingMethod() {
    io.grpc.MethodDescriptor<zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getMultipleDiagnosticMergingMethod;
    if ((getMultipleDiagnosticMergingMethod = AssistedConsultationServiceGrpc.getMultipleDiagnosticMergingMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getMultipleDiagnosticMergingMethod = AssistedConsultationServiceGrpc.getMultipleDiagnosticMergingMethod) == null) {
          AssistedConsultationServiceGrpc.getMultipleDiagnosticMergingMethod = getMultipleDiagnosticMergingMethod =
              io.grpc.MethodDescriptor.<zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MultipleDiagnosticMerging"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("MultipleDiagnosticMerging"))
              .build();
        }
      }
    }
    return getMultipleDiagnosticMergingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetDiseaseInfoAndTreatmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseInfoAndTreatmentPlan",
      requestType = zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest.class,
      responseType = apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest,
      apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetDiseaseInfoAndTreatmentPlanMethod() {
    io.grpc.MethodDescriptor<zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getGetDiseaseInfoAndTreatmentPlanMethod;
    if ((getGetDiseaseInfoAndTreatmentPlanMethod = AssistedConsultationServiceGrpc.getGetDiseaseInfoAndTreatmentPlanMethod) == null) {
      synchronized (AssistedConsultationServiceGrpc.class) {
        if ((getGetDiseaseInfoAndTreatmentPlanMethod = AssistedConsultationServiceGrpc.getGetDiseaseInfoAndTreatmentPlanMethod) == null) {
          AssistedConsultationServiceGrpc.getGetDiseaseInfoAndTreatmentPlanMethod = getGetDiseaseInfoAndTreatmentPlanMethod =
              io.grpc.MethodDescriptor.<zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest, apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseInfoAndTreatmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AssistedConsultationServiceMethodDescriptorSupplier("GetDiseaseInfoAndTreatmentPlan"))
              .build();
        }
      }
    }
    return getGetDiseaseInfoAndTreatmentPlanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AssistedConsultationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceStub>() {
        @java.lang.Override
        public AssistedConsultationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AssistedConsultationServiceStub(channel, callOptions);
        }
      };
    return AssistedConsultationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AssistedConsultationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceBlockingStub>() {
        @java.lang.Override
        public AssistedConsultationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AssistedConsultationServiceBlockingStub(channel, callOptions);
        }
      };
    return AssistedConsultationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AssistedConsultationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AssistedConsultationServiceFutureStub>() {
        @java.lang.Override
        public AssistedConsultationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AssistedConsultationServiceFutureStub(channel, callOptions);
        }
      };
    return AssistedConsultationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AssistedConsultationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public void multipleDiagnosticMerging(zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMultipleDiagnosticMergingMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public void getDiseaseInfoAndTreatmentPlan(zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseInfoAndTreatmentPlanMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getMultipleDiagnosticMergingMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam,
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>(
                  this, METHODID_MULTIPLE_DIAGNOSTIC_MERGING)))
          .addMethod(
            getGetDiseaseInfoAndTreatmentPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest,
                apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>(
                  this, METHODID_GET_DISEASE_INFO_AND_TREATMENT_PLAN)))
          .build();
    }
  }

  /**
   */
  public static final class AssistedConsultationServiceStub extends io.grpc.stub.AbstractAsyncStub<AssistedConsultationServiceStub> {
    private AssistedConsultationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AssistedConsultationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AssistedConsultationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public void multipleDiagnosticMerging(zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMultipleDiagnosticMergingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public void getDiseaseInfoAndTreatmentPlan(zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseInfoAndTreatmentPlanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AssistedConsultationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AssistedConsultationServiceBlockingStub> {
    private AssistedConsultationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AssistedConsultationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AssistedConsultationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse multipleDiagnosticMerging(zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMultipleDiagnosticMergingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse getDiseaseInfoAndTreatmentPlan(zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseInfoAndTreatmentPlanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AssistedConsultationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AssistedConsultationServiceFutureStub> {
    private AssistedConsultationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AssistedConsultationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AssistedConsultationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 多诊合参接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> multipleDiagnosticMerging(
        zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMultipleDiagnosticMergingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取证型结果及治疗方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse> getDiseaseInfoAndTreatmentPlan(
        zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseInfoAndTreatmentPlanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MULTIPLE_DIAGNOSTIC_MERGING = 0;
  private static final int METHODID_GET_DISEASE_INFO_AND_TREATMENT_PLAN = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AssistedConsultationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AssistedConsultationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_MULTIPLE_DIAGNOSTIC_MERGING:
          serviceImpl.multipleDiagnosticMerging((zeus.assisted_consultation.AssistedConsultationOuterClass.MultipleDiagnosticMergingParam) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>) responseObserver);
          break;
        case METHODID_GET_DISEASE_INFO_AND_TREATMENT_PLAN:
          serviceImpl.getDiseaseInfoAndTreatmentPlan((zeus.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<apollo.assisted_consultation.AssistedConsultationOuterClass.GetDiseaseInfoAndTreatmentPlanResponse>) responseObserver);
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

  private static abstract class AssistedConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AssistedConsultationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.assisted_consultation.AssistedConsultationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AssistedConsultationService");
    }
  }

  private static final class AssistedConsultationServiceFileDescriptorSupplier
      extends AssistedConsultationServiceBaseDescriptorSupplier {
    AssistedConsultationServiceFileDescriptorSupplier() {}
  }

  private static final class AssistedConsultationServiceMethodDescriptorSupplier
      extends AssistedConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AssistedConsultationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AssistedConsultationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AssistedConsultationServiceFileDescriptorSupplier())
              .addMethod(getMultipleDiagnosticMergingMethod())
              .addMethod(getGetDiseaseInfoAndTreatmentPlanMethod())
              .build();
        }
      }
    }
    return result;
  }
}
