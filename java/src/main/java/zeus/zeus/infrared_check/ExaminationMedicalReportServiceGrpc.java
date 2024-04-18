package zeus.infrared_check;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/infrared_check/infrared_check.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExaminationMedicalReportServiceGrpc {

  private ExaminationMedicalReportServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.infrared_check.ExaminationMedicalReportService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlatformReportAddress",
      requestType = com.google.protobuf.Empty.class,
      responseType = zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;
    if ((getGetPlatformReportAddressMethod = ExaminationMedicalReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
      synchronized (ExaminationMedicalReportServiceGrpc.class) {
        if ((getGetPlatformReportAddressMethod = ExaminationMedicalReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
          ExaminationMedicalReportServiceGrpc.getGetPlatformReportAddressMethod = getGetPlatformReportAddressMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlatformReportAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp.getDefaultInstance()))
              .setSchemaDescriptor(new ExaminationMedicalReportServiceMethodDescriptorSupplier("GetPlatformReportAddress"))
              .build();
        }
      }
    }
    return getGetPlatformReportAddressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReportList",
      requestType = zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetSimpleListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod() {
    io.grpc.MethodDescriptor<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod;
    if ((getGetReportListMethod = ExaminationMedicalReportServiceGrpc.getGetReportListMethod) == null) {
      synchronized (ExaminationMedicalReportServiceGrpc.class) {
        if ((getGetReportListMethod = ExaminationMedicalReportServiceGrpc.getGetReportListMethod) == null) {
          ExaminationMedicalReportServiceGrpc.getGetReportListMethod = getGetReportListMethod =
              io.grpc.MethodDescriptor.<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReportList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetSimpleListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExaminationMedicalReportServiceMethodDescriptorSupplier("GetReportList"))
              .build();
        }
      }
    }
    return getGetReportListMethod;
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
        io.grpc.stub.StreamObserver<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlatformReportAddressMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public void getReportList(zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetPlatformReportAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp>(
                  this, METHODID_GET_PLATFORM_REPORT_ADDRESS)))
          .addMethod(
            getGetReportListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest,
                data.medical.InfraredMedicalReportClass.GetSimpleListResponse>(
                  this, METHODID_GET_REPORT_LIST)))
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
        io.grpc.stub.StreamObserver<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlatformReportAddressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public void getReportList(zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportListMethod(), getCallOptions()), request, responseObserver);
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
    public zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp getPlatformReportAddress(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlatformReportAddressMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetSimpleListResponse getReportList(zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportListMethod(), getCallOptions(), request);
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
    public com.google.common.util.concurrent.ListenableFuture<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp> getPlatformReportAddress(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlatformReportAddressMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getReportList(
        zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PLATFORM_REPORT_ADDRESS = 0;
  private static final int METHODID_GET_REPORT_LIST = 1;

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
              (io.grpc.stub.StreamObserver<zeus.infrared_check.ExaminationMedicalReportOuterClass.GetPlatformReportAddressResp>) responseObserver);
          break;
        case METHODID_GET_REPORT_LIST:
          serviceImpl.getReportList((zeus.infrared_check.ExaminationMedicalReportOuterClass.GetReportListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse>) responseObserver);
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
      return zeus.infrared_check.ExaminationMedicalReportOuterClass.getDescriptor();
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
              .addMethod(getGetReportListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
