package zeus.examination_medical_report;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/examination_medical_report/examination_medical_report.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExaminationMedicalReportServiceGrpc {

  private ExaminationMedicalReportServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.examination_medical_report.ExaminationMedicalReportService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlatformReportAddress",
      requestType = com.google.protobuf.Empty.class,
      responseType = zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;
    if ((getGetPlatformReportAddressMethod = ExaminationMedicalReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
      synchronized (ExaminationMedicalReportServiceGrpc.class) {
        if ((getGetPlatformReportAddressMethod = ExaminationMedicalReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
          ExaminationMedicalReportServiceGrpc.getGetPlatformReportAddressMethod = getGetPlatformReportAddressMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlatformReportAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp.getDefaultInstance()))
              .setSchemaDescriptor(new ExaminationMedicalReportServiceMethodDescriptorSupplier("GetPlatformReportAddress"))
              .build();
        }
      }
    }
    return getGetPlatformReportAddressMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExaminationMedicalReportServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalReportServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalReportServiceStub>() {
        @java.lang.Override
        public ExaminationMedicalReportServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExaminationMedicalReportServiceStub(channel, callOptions);
        }
      };
    return ExaminationMedicalReportServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExaminationMedicalReportServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalReportServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalReportServiceBlockingStub>() {
        @java.lang.Override
        public ExaminationMedicalReportServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExaminationMedicalReportServiceBlockingStub(channel, callOptions);
        }
      };
    return ExaminationMedicalReportServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExaminationMedicalReportServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalReportServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalReportServiceFutureStub>() {
        @java.lang.Override
        public ExaminationMedicalReportServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExaminationMedicalReportServiceFutureStub(channel, callOptions);
        }
      };
    return ExaminationMedicalReportServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExaminationMedicalReportServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public void getPlatformReportAddress(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlatformReportAddressMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetPlatformReportAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp>(
                  this, METHODID_GET_PLATFORM_REPORT_ADDRESS)))
          .build();
    }
  }

  /**
   */
  public static final class ExaminationMedicalReportServiceStub extends io.grpc.stub.AbstractAsyncStub<ExaminationMedicalReportServiceStub> {
    private ExaminationMedicalReportServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExaminationMedicalReportServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExaminationMedicalReportServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public void getPlatformReportAddress(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlatformReportAddressMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExaminationMedicalReportServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExaminationMedicalReportServiceBlockingStub> {
    private ExaminationMedicalReportServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExaminationMedicalReportServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExaminationMedicalReportServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp getPlatformReportAddress(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlatformReportAddressMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExaminationMedicalReportServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExaminationMedicalReportServiceFutureStub> {
    private ExaminationMedicalReportServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExaminationMedicalReportServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExaminationMedicalReportServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getPlatformReportAddress(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlatformReportAddressMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PLATFORM_REPORT_ADDRESS = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExaminationMedicalReportServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExaminationMedicalReportServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PLATFORM_REPORT_ADDRESS:
          serviceImpl.getPlatformReportAddress((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<zeus.examination_medical_report.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp>) responseObserver);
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

  private static abstract class ExaminationMedicalReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExaminationMedicalReportServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.examination_medical_report.ExaminationMedicalReportOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExaminationMedicalReportService");
    }
  }

  private static final class ExaminationMedicalReportServiceFileDescriptorSupplier
      extends ExaminationMedicalReportServiceBaseDescriptorSupplier {
    ExaminationMedicalReportServiceFileDescriptorSupplier() {}
  }

  private static final class ExaminationMedicalReportServiceMethodDescriptorSupplier
      extends ExaminationMedicalReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExaminationMedicalReportServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExaminationMedicalReportServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExaminationMedicalReportServiceFileDescriptorSupplier())
              .addMethod(getGetPlatformReportAddressMethod())
              .build();
        }
      }
    }
    return result;
  }
}
