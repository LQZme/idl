package zeus.infrared_check_report;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/infrared_check_report/infrared_check_report.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InfraredCheckReportServiceGrpc {

  private InfraredCheckReportServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.infrared_check_report.InfraredCheckReportService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlatformReportAddress",
      requestType = com.google.protobuf.Empty.class,
      responseType = zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;
    if ((getGetPlatformReportAddressMethod = InfraredCheckReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
      synchronized (InfraredCheckReportServiceGrpc.class) {
        if ((getGetPlatformReportAddressMethod = InfraredCheckReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
          InfraredCheckReportServiceGrpc.getGetPlatformReportAddressMethod = getGetPlatformReportAddressMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlatformReportAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckReportServiceMethodDescriptorSupplier("GetPlatformReportAddress"))
              .build();
        }
      }
    }
    return getGetPlatformReportAddressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReportList",
      requestType = zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetSimpleListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod() {
    io.grpc.MethodDescriptor<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod;
    if ((getGetReportListMethod = InfraredCheckReportServiceGrpc.getGetReportListMethod) == null) {
      synchronized (InfraredCheckReportServiceGrpc.class) {
        if ((getGetReportListMethod = InfraredCheckReportServiceGrpc.getGetReportListMethod) == null) {
          InfraredCheckReportServiceGrpc.getGetReportListMethod = getGetReportListMethod =
              io.grpc.MethodDescriptor.<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReportList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetSimpleListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckReportServiceMethodDescriptorSupplier("GetReportList"))
              .build();
        }
      }
    }
    return getGetReportListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest,
      com.google.protobuf.Empty> getGeneReleaseReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GeneReleaseReport",
      requestType = zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest,
      com.google.protobuf.Empty> getGeneReleaseReportMethod() {
    io.grpc.MethodDescriptor<zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest, com.google.protobuf.Empty> getGeneReleaseReportMethod;
    if ((getGeneReleaseReportMethod = InfraredCheckReportServiceGrpc.getGeneReleaseReportMethod) == null) {
      synchronized (InfraredCheckReportServiceGrpc.class) {
        if ((getGeneReleaseReportMethod = InfraredCheckReportServiceGrpc.getGeneReleaseReportMethod) == null) {
          InfraredCheckReportServiceGrpc.getGeneReleaseReportMethod = getGeneReleaseReportMethod =
              io.grpc.MethodDescriptor.<zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GeneReleaseReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckReportServiceMethodDescriptorSupplier("GeneReleaseReport"))
              .build();
        }
      }
    }
    return getGeneReleaseReportMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InfraredCheckReportServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckReportServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckReportServiceStub>() {
        @java.lang.Override
        public InfraredCheckReportServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckReportServiceStub(channel, callOptions);
        }
      };
    return InfraredCheckReportServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InfraredCheckReportServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckReportServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckReportServiceBlockingStub>() {
        @java.lang.Override
        public InfraredCheckReportServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckReportServiceBlockingStub(channel, callOptions);
        }
      };
    return InfraredCheckReportServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InfraredCheckReportServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckReportServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckReportServiceFutureStub>() {
        @java.lang.Override
        public InfraredCheckReportServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckReportServiceFutureStub(channel, callOptions);
        }
      };
    return InfraredCheckReportServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InfraredCheckReportServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public void getPlatformReportAddress(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlatformReportAddressMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public void getReportList(zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public void geneReleaseReport(zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGeneReleaseReportMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetPlatformReportAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp>(
                  this, METHODID_GET_PLATFORM_REPORT_ADDRESS)))
          .addMethod(
            getGetReportListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest,
                data.medical.InfraredMedicalReportClass.GetSimpleListResponse>(
                  this, METHODID_GET_REPORT_LIST)))
          .addMethod(
            getGeneReleaseReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_GENE_RELEASE_REPORT)))
          .build();
    }
  }

  /**
   */
  public static final class InfraredCheckReportServiceStub extends io.grpc.stub.AbstractAsyncStub<InfraredCheckReportServiceStub> {
    private InfraredCheckReportServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckReportServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckReportServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public void getPlatformReportAddress(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlatformReportAddressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public void getReportList(zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public void geneReleaseReport(zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGeneReleaseReportMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InfraredCheckReportServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InfraredCheckReportServiceBlockingStub> {
    private InfraredCheckReportServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckReportServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckReportServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp getPlatformReportAddress(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlatformReportAddressMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetSimpleListResponse getReportList(zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public com.google.protobuf.Empty geneReleaseReport(zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGeneReleaseReportMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InfraredCheckReportServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InfraredCheckReportServiceFutureStub> {
    private InfraredCheckReportServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckReportServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckReportServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp> getPlatformReportAddress(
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
        zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> geneReleaseReport(
        zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGeneReleaseReportMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PLATFORM_REPORT_ADDRESS = 0;
  private static final int METHODID_GET_REPORT_LIST = 1;
  private static final int METHODID_GENE_RELEASE_REPORT = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InfraredCheckReportServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InfraredCheckReportServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PLATFORM_REPORT_ADDRESS:
          serviceImpl.getPlatformReportAddress((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<zeus.infrared_check_report.InfraredCheckReportOuterClass.GetPlatformReportAddressResp>) responseObserver);
          break;
        case METHODID_GET_REPORT_LIST:
          serviceImpl.getReportList((zeus.infrared_check_report.InfraredCheckReportOuterClass.GetReportListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse>) responseObserver);
          break;
        case METHODID_GENE_RELEASE_REPORT:
          serviceImpl.geneReleaseReport((zeus.infrared_check_report.InfraredCheckReportOuterClass.GeneReleaseReportRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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

  private static abstract class InfraredCheckReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InfraredCheckReportServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.infrared_check_report.InfraredCheckReportOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InfraredCheckReportService");
    }
  }

  private static final class InfraredCheckReportServiceFileDescriptorSupplier
      extends InfraredCheckReportServiceBaseDescriptorSupplier {
    InfraredCheckReportServiceFileDescriptorSupplier() {}
  }

  private static final class InfraredCheckReportServiceMethodDescriptorSupplier
      extends InfraredCheckReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InfraredCheckReportServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InfraredCheckReportServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InfraredCheckReportServiceFileDescriptorSupplier())
              .addMethod(getGetPlatformReportAddressMethod())
              .addMethod(getGetReportListMethod())
              .addMethod(getGeneReleaseReportMethod())
              .build();
        }
      }
    }
    return result;
  }
}
