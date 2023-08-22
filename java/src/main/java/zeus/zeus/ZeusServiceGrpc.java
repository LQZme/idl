package zeus.zeus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/zeus.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ZeusServiceGrpc {

  private ZeusServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.ZeusService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.zeus.ZeusOuterClass.DiseaseListResponse> getGetDiseaseListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseList",
      requestType = com.google.protobuf.Empty.class,
      responseType = zeus.zeus.ZeusOuterClass.DiseaseListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.zeus.ZeusOuterClass.DiseaseListResponse> getGetDiseaseListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, zeus.zeus.ZeusOuterClass.DiseaseListResponse> getGetDiseaseListMethod;
    if ((getGetDiseaseListMethod = ZeusServiceGrpc.getGetDiseaseListMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetDiseaseListMethod = ZeusServiceGrpc.getGetDiseaseListMethod) == null) {
          ZeusServiceGrpc.getGetDiseaseListMethod = getGetDiseaseListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, zeus.zeus.ZeusOuterClass.DiseaseListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.DiseaseListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetDiseaseList"))
              .build();
        }
      }
    }
    return getGetDiseaseListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Disease,
      zeus.zeus.ZeusOuterClass.ConsultationListResponse> getGetConsultationListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationList",
      requestType = zeus.zeus.ZeusOuterClass.Disease.class,
      responseType = zeus.zeus.ZeusOuterClass.ConsultationListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Disease,
      zeus.zeus.ZeusOuterClass.ConsultationListResponse> getGetConsultationListMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.Disease, zeus.zeus.ZeusOuterClass.ConsultationListResponse> getGetConsultationListMethod;
    if ((getGetConsultationListMethod = ZeusServiceGrpc.getGetConsultationListMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetConsultationListMethod = ZeusServiceGrpc.getGetConsultationListMethod) == null) {
          ZeusServiceGrpc.getGetConsultationListMethod = getGetConsultationListMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.Disease, zeus.zeus.ZeusOuterClass.ConsultationListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.Disease.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.ConsultationListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetConsultationList"))
              .build();
        }
      }
    }
    return getGetConsultationListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest,
      zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse> getGetDiseaseInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseInfo",
      requestType = zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest,
      zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse> getGetDiseaseInfoMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest, zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse> getGetDiseaseInfoMethod;
    if ((getGetDiseaseInfoMethod = ZeusServiceGrpc.getGetDiseaseInfoMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetDiseaseInfoMethod = ZeusServiceGrpc.getGetDiseaseInfoMethod) == null) {
          ZeusServiceGrpc.getGetDiseaseInfoMethod = getGetDiseaseInfoMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest, zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetDiseaseInfo"))
              .build();
        }
      }
    }
    return getGetDiseaseInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest,
      zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse> getGetTreatmentPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTreatmentPlan",
      requestType = zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest.class,
      responseType = zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest,
      zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse> getGetTreatmentPlanMethod() {
    io.grpc.MethodDescriptor<zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest, zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse> getGetTreatmentPlanMethod;
    if ((getGetTreatmentPlanMethod = ZeusServiceGrpc.getGetTreatmentPlanMethod) == null) {
      synchronized (ZeusServiceGrpc.class) {
        if ((getGetTreatmentPlanMethod = ZeusServiceGrpc.getGetTreatmentPlanMethod) == null) {
          ZeusServiceGrpc.getGetTreatmentPlanMethod = getGetTreatmentPlanMethod =
              io.grpc.MethodDescriptor.<zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest, zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTreatmentPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusServiceMethodDescriptorSupplier("GetTreatmentPlan"))
              .build();
        }
      }
    }
    return getGetTreatmentPlanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ZeusServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusServiceStub>() {
        @java.lang.Override
        public ZeusServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusServiceStub(channel, callOptions);
        }
      };
    return ZeusServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ZeusServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusServiceBlockingStub>() {
        @java.lang.Override
        public ZeusServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusServiceBlockingStub(channel, callOptions);
        }
      };
    return ZeusServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ZeusServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusServiceFutureStub>() {
        @java.lang.Override
        public ZeusServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusServiceFutureStub(channel, callOptions);
        }
      };
    return ZeusServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ZeusServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public void getDiseaseList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.DiseaseListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public void getConsultationList(zeus.zeus.ZeusOuterClass.Disease request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.ConsultationListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public void getDiseaseInfo(zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public void getTreatmentPlan(zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTreatmentPlanMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetDiseaseListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                zeus.zeus.ZeusOuterClass.DiseaseListResponse>(
                  this, METHODID_GET_DISEASE_LIST)))
          .addMethod(
            getGetConsultationListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.Disease,
                zeus.zeus.ZeusOuterClass.ConsultationListResponse>(
                  this, METHODID_GET_CONSULTATION_LIST)))
          .addMethod(
            getGetDiseaseInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest,
                zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse>(
                  this, METHODID_GET_DISEASE_INFO)))
          .addMethod(
            getGetTreatmentPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest,
                zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse>(
                  this, METHODID_GET_TREATMENT_PLAN)))
          .build();
    }
  }

  /**
   */
  public static final class ZeusServiceStub extends io.grpc.stub.AbstractAsyncStub<ZeusServiceStub> {
    private ZeusServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public void getDiseaseList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.DiseaseListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public void getConsultationList(zeus.zeus.ZeusOuterClass.Disease request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.ConsultationListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public void getDiseaseInfo(zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public void getTreatmentPlan(zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest request,
        io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTreatmentPlanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ZeusServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ZeusServiceBlockingStub> {
    private ZeusServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.DiseaseListResponse getDiseaseList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.ConsultationListResponse getConsultationList(zeus.zeus.ZeusOuterClass.Disease request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse getDiseaseInfo(zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse getTreatmentPlan(zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTreatmentPlanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ZeusServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ZeusServiceFutureStub> {
    private ZeusServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取疾病列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.DiseaseListResponse> getDiseaseList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取问诊列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.ConsultationListResponse> getConsultationList(
        zeus.zeus.ZeusOuterClass.Disease request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取证型结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse> getDiseaseInfo(
        zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取治疗方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse> getTreatmentPlan(
        zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTreatmentPlanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_DISEASE_LIST = 0;
  private static final int METHODID_GET_CONSULTATION_LIST = 1;
  private static final int METHODID_GET_DISEASE_INFO = 2;
  private static final int METHODID_GET_TREATMENT_PLAN = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ZeusServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ZeusServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_DISEASE_LIST:
          serviceImpl.getDiseaseList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.DiseaseListResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_LIST:
          serviceImpl.getConsultationList((zeus.zeus.ZeusOuterClass.Disease) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.ConsultationListResponse>) responseObserver);
          break;
        case METHODID_GET_DISEASE_INFO:
          serviceImpl.getDiseaseInfo((zeus.zeus.ZeusOuterClass.GetDiseaseInfoRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetDiseaseInfoResponse>) responseObserver);
          break;
        case METHODID_GET_TREATMENT_PLAN:
          serviceImpl.getTreatmentPlan((zeus.zeus.ZeusOuterClass.GetTreatmentPlanRequest) request,
              (io.grpc.stub.StreamObserver<zeus.zeus.ZeusOuterClass.GetTreatmentPlanResponse>) responseObserver);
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

  private static abstract class ZeusServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ZeusServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.zeus.ZeusOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ZeusService");
    }
  }

  private static final class ZeusServiceFileDescriptorSupplier
      extends ZeusServiceBaseDescriptorSupplier {
    ZeusServiceFileDescriptorSupplier() {}
  }

  private static final class ZeusServiceMethodDescriptorSupplier
      extends ZeusServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ZeusServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ZeusServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ZeusServiceFileDescriptorSupplier())
              .addMethod(getGetDiseaseListMethod())
              .addMethod(getGetConsultationListMethod())
              .addMethod(getGetDiseaseInfoMethod())
              .addMethod(getGetTreatmentPlanMethod())
              .build();
        }
      }
    }
    return result;
  }
}
