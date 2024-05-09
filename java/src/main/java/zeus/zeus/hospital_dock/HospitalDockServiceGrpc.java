package zeus.hospital_dock;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/hospital_dock/hospital_dock.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class HospitalDockServiceGrpc {

  private HospitalDockServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.hospital_dock.HospitalDockService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest,
      zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse> getGetPrescriptionAndPdfMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPrescriptionAndPdf",
      requestType = zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest.class,
      responseType = zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest,
      zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse> getGetPrescriptionAndPdfMethod() {
    io.grpc.MethodDescriptor<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest, zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse> getGetPrescriptionAndPdfMethod;
    if ((getGetPrescriptionAndPdfMethod = HospitalDockServiceGrpc.getGetPrescriptionAndPdfMethod) == null) {
      synchronized (HospitalDockServiceGrpc.class) {
        if ((getGetPrescriptionAndPdfMethod = HospitalDockServiceGrpc.getGetPrescriptionAndPdfMethod) == null) {
          HospitalDockServiceGrpc.getGetPrescriptionAndPdfMethod = getGetPrescriptionAndPdfMethod =
              io.grpc.MethodDescriptor.<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest, zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPrescriptionAndPdf"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse.getDefaultInstance()))
              .setSchemaDescriptor(new HospitalDockServiceMethodDescriptorSupplier("GetPrescriptionAndPdf"))
              .build();
        }
      }
    }
    return getGetPrescriptionAndPdfMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest,
      zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse> getGetRapidQrCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRapidQrCode",
      requestType = zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest.class,
      responseType = zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest,
      zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse> getGetRapidQrCodeMethod() {
    io.grpc.MethodDescriptor<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest, zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse> getGetRapidQrCodeMethod;
    if ((getGetRapidQrCodeMethod = HospitalDockServiceGrpc.getGetRapidQrCodeMethod) == null) {
      synchronized (HospitalDockServiceGrpc.class) {
        if ((getGetRapidQrCodeMethod = HospitalDockServiceGrpc.getGetRapidQrCodeMethod) == null) {
          HospitalDockServiceGrpc.getGetRapidQrCodeMethod = getGetRapidQrCodeMethod =
              io.grpc.MethodDescriptor.<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest, zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRapidQrCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new HospitalDockServiceMethodDescriptorSupplier("GetRapidQrCode"))
              .build();
        }
      }
    }
    return getGetRapidQrCodeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HospitalDockServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HospitalDockServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HospitalDockServiceStub>() {
        @java.lang.Override
        public HospitalDockServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HospitalDockServiceStub(channel, callOptions);
        }
      };
    return HospitalDockServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HospitalDockServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HospitalDockServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HospitalDockServiceBlockingStub>() {
        @java.lang.Override
        public HospitalDockServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HospitalDockServiceBlockingStub(channel, callOptions);
        }
      };
    return HospitalDockServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HospitalDockServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HospitalDockServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HospitalDockServiceFutureStub>() {
        @java.lang.Override
        public HospitalDockServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HospitalDockServiceFutureStub(channel, callOptions);
        }
      };
    return HospitalDockServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class HospitalDockServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 根据就诊流水号获取医生开的处方和pdf签方（链接）
     * </pre>
     */
    public void getPrescriptionAndPdf(zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest request,
        io.grpc.stub.StreamObserver<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPrescriptionAndPdfMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取互联网医院二维码
     * </pre>
     */
    public void getRapidQrCode(zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest request,
        io.grpc.stub.StreamObserver<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRapidQrCodeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetPrescriptionAndPdfMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest,
                zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse>(
                  this, METHODID_GET_PRESCRIPTION_AND_PDF)))
          .addMethod(
            getGetRapidQrCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest,
                zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse>(
                  this, METHODID_GET_RAPID_QR_CODE)))
          .build();
    }
  }

  /**
   */
  public static final class HospitalDockServiceStub extends io.grpc.stub.AbstractAsyncStub<HospitalDockServiceStub> {
    private HospitalDockServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HospitalDockServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HospitalDockServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据就诊流水号获取医生开的处方和pdf签方（链接）
     * </pre>
     */
    public void getPrescriptionAndPdf(zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest request,
        io.grpc.stub.StreamObserver<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPrescriptionAndPdfMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取互联网医院二维码
     * </pre>
     */
    public void getRapidQrCode(zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest request,
        io.grpc.stub.StreamObserver<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRapidQrCodeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class HospitalDockServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<HospitalDockServiceBlockingStub> {
    private HospitalDockServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HospitalDockServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HospitalDockServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据就诊流水号获取医生开的处方和pdf签方（链接）
     * </pre>
     */
    public zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse getPrescriptionAndPdf(zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPrescriptionAndPdfMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取互联网医院二维码
     * </pre>
     */
    public zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse getRapidQrCode(zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRapidQrCodeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class HospitalDockServiceFutureStub extends io.grpc.stub.AbstractFutureStub<HospitalDockServiceFutureStub> {
    private HospitalDockServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HospitalDockServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HospitalDockServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据就诊流水号获取医生开的处方和pdf签方（链接）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse> getPrescriptionAndPdf(
        zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPrescriptionAndPdfMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取互联网医院二维码
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse> getRapidQrCode(
        zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRapidQrCodeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PRESCRIPTION_AND_PDF = 0;
  private static final int METHODID_GET_RAPID_QR_CODE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final HospitalDockServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HospitalDockServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PRESCRIPTION_AND_PDF:
          serviceImpl.getPrescriptionAndPdf((zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfRequest) request,
              (io.grpc.stub.StreamObserver<zeus.hospital_dock.HospitalDockOuterClass.GetPrescriptionAndPdfResponse>) responseObserver);
          break;
        case METHODID_GET_RAPID_QR_CODE:
          serviceImpl.getRapidQrCode((zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeRequest) request,
              (io.grpc.stub.StreamObserver<zeus.hospital_dock.HospitalDockOuterClass.GetRapidQrCodeResponse>) responseObserver);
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

  private static abstract class HospitalDockServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HospitalDockServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.hospital_dock.HospitalDockOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HospitalDockService");
    }
  }

  private static final class HospitalDockServiceFileDescriptorSupplier
      extends HospitalDockServiceBaseDescriptorSupplier {
    HospitalDockServiceFileDescriptorSupplier() {}
  }

  private static final class HospitalDockServiceMethodDescriptorSupplier
      extends HospitalDockServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HospitalDockServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (HospitalDockServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HospitalDockServiceFileDescriptorSupplier())
              .addMethod(getGetPrescriptionAndPdfMethod())
              .addMethod(getGetRapidQrCodeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
