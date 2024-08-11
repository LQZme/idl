package zeus.report;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/report/report.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ReportServiceGrpc {

  private ReportServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.report.ReportService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.report.ReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlatformReportAddress",
      requestType = com.google.protobuf.Empty.class,
      responseType = zeus.report.ReportOuterClass.GetPlatformReportAddressResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      zeus.report.ReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, zeus.report.ReportOuterClass.GetPlatformReportAddressResp> getGetPlatformReportAddressMethod;
    if ((getGetPlatformReportAddressMethod = ReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
      synchronized (ReportServiceGrpc.class) {
        if ((getGetPlatformReportAddressMethod = ReportServiceGrpc.getGetPlatformReportAddressMethod) == null) {
          ReportServiceGrpc.getGetPlatformReportAddressMethod = getGetPlatformReportAddressMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, zeus.report.ReportOuterClass.GetPlatformReportAddressResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlatformReportAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.report.ReportOuterClass.GetPlatformReportAddressResp.getDefaultInstance()))
              .setSchemaDescriptor(new ReportServiceMethodDescriptorSupplier("GetPlatformReportAddress"))
              .build();
        }
      }
    }
    return getGetPlatformReportAddressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GetReportListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetReportList",
      requestType = zeus.report.ReportOuterClass.GetReportListRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetSimpleListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GetReportListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod() {
    io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GetReportListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetReportListMethod;
    if ((getGetReportListMethod = ReportServiceGrpc.getGetReportListMethod) == null) {
      synchronized (ReportServiceGrpc.class) {
        if ((getGetReportListMethod = ReportServiceGrpc.getGetReportListMethod) == null) {
          ReportServiceGrpc.getGetReportListMethod = getGetReportListMethod =
              io.grpc.MethodDescriptor.<zeus.report.ReportOuterClass.GetReportListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetReportList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.report.ReportOuterClass.GetReportListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetSimpleListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReportServiceMethodDescriptorSupplier("GetReportList"))
              .build();
        }
      }
    }
    return getGetReportListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GeneReleaseReportRequest,
      com.google.protobuf.Empty> getGeneReleaseReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GeneReleaseReport",
      requestType = zeus.report.ReportOuterClass.GeneReleaseReportRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GeneReleaseReportRequest,
      com.google.protobuf.Empty> getGeneReleaseReportMethod() {
    io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GeneReleaseReportRequest, com.google.protobuf.Empty> getGeneReleaseReportMethod;
    if ((getGeneReleaseReportMethod = ReportServiceGrpc.getGeneReleaseReportMethod) == null) {
      synchronized (ReportServiceGrpc.class) {
        if ((getGeneReleaseReportMethod = ReportServiceGrpc.getGeneReleaseReportMethod) == null) {
          ReportServiceGrpc.getGeneReleaseReportMethod = getGeneReleaseReportMethod =
              io.grpc.MethodDescriptor.<zeus.report.ReportOuterClass.GeneReleaseReportRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GeneReleaseReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.report.ReportOuterClass.GeneReleaseReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ReportServiceMethodDescriptorSupplier("GeneReleaseReport"))
              .build();
        }
      }
    }
    return getGeneReleaseReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest,
      com.google.protobuf.Empty> getGeneBatchReleaseReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GeneBatchReleaseReport",
      requestType = zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest,
      com.google.protobuf.Empty> getGeneBatchReleaseReportMethod() {
    io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest, com.google.protobuf.Empty> getGeneBatchReleaseReportMethod;
    if ((getGeneBatchReleaseReportMethod = ReportServiceGrpc.getGeneBatchReleaseReportMethod) == null) {
      synchronized (ReportServiceGrpc.class) {
        if ((getGeneBatchReleaseReportMethod = ReportServiceGrpc.getGeneBatchReleaseReportMethod) == null) {
          ReportServiceGrpc.getGeneBatchReleaseReportMethod = getGeneBatchReleaseReportMethod =
              io.grpc.MethodDescriptor.<zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GeneBatchReleaseReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ReportServiceMethodDescriptorSupplier("GeneBatchReleaseReport"))
              .build();
        }
      }
    }
    return getGeneBatchReleaseReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.ResetAssessReportRequest,
      com.google.protobuf.Empty> getResetAssessReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetAssessReport",
      requestType = zeus.report.ReportOuterClass.ResetAssessReportRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.ResetAssessReportRequest,
      com.google.protobuf.Empty> getResetAssessReportMethod() {
    io.grpc.MethodDescriptor<zeus.report.ReportOuterClass.ResetAssessReportRequest, com.google.protobuf.Empty> getResetAssessReportMethod;
    if ((getResetAssessReportMethod = ReportServiceGrpc.getResetAssessReportMethod) == null) {
      synchronized (ReportServiceGrpc.class) {
        if ((getResetAssessReportMethod = ReportServiceGrpc.getResetAssessReportMethod) == null) {
          ReportServiceGrpc.getResetAssessReportMethod = getResetAssessReportMethod =
              io.grpc.MethodDescriptor.<zeus.report.ReportOuterClass.ResetAssessReportRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetAssessReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.report.ReportOuterClass.ResetAssessReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ReportServiceMethodDescriptorSupplier("ResetAssessReport"))
              .build();
        }
      }
    }
    return getResetAssessReportMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ReportServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReportServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReportServiceStub>() {
        @java.lang.Override
        public ReportServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReportServiceStub(channel, callOptions);
        }
      };
    return ReportServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ReportServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReportServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReportServiceBlockingStub>() {
        @java.lang.Override
        public ReportServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReportServiceBlockingStub(channel, callOptions);
        }
      };
    return ReportServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ReportServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReportServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReportServiceFutureStub>() {
        @java.lang.Override
        public ReportServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReportServiceFutureStub(channel, callOptions);
        }
      };
    return ReportServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ReportServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public void getPlatformReportAddress(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.report.ReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlatformReportAddressMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public void getReportList(zeus.report.ReportOuterClass.GetReportListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetReportListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public void geneReleaseReport(zeus.report.ReportOuterClass.GeneReleaseReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGeneReleaseReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量编辑报告数据后更新pdf
     * </pre>
     */
    public void geneBatchReleaseReport(zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGeneBatchReleaseReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * 重新评估报告 (脑卒中，乳腺)
     * </pre>
     */
    public void resetAssessReport(zeus.report.ReportOuterClass.ResetAssessReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetAssessReportMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetPlatformReportAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                zeus.report.ReportOuterClass.GetPlatformReportAddressResp>(
                  this, METHODID_GET_PLATFORM_REPORT_ADDRESS)))
          .addMethod(
            getGetReportListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.report.ReportOuterClass.GetReportListRequest,
                data.medical.InfraredMedicalReportClass.GetSimpleListResponse>(
                  this, METHODID_GET_REPORT_LIST)))
          .addMethod(
            getGeneReleaseReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.report.ReportOuterClass.GeneReleaseReportRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_GENE_RELEASE_REPORT)))
          .addMethod(
            getGeneBatchReleaseReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_GENE_BATCH_RELEASE_REPORT)))
          .addMethod(
            getResetAssessReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.report.ReportOuterClass.ResetAssessReportRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_RESET_ASSESS_REPORT)))
          .build();
    }
  }

  /**
   */
  public static final class ReportServiceStub extends io.grpc.stub.AbstractAsyncStub<ReportServiceStub> {
    private ReportServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReportServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReportServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public void getPlatformReportAddress(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<zeus.report.ReportOuterClass.GetPlatformReportAddressResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlatformReportAddressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public void getReportList(zeus.report.ReportOuterClass.GetReportListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetReportListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public void geneReleaseReport(zeus.report.ReportOuterClass.GeneReleaseReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGeneReleaseReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量编辑报告数据后更新pdf
     * </pre>
     */
    public void geneBatchReleaseReport(zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGeneBatchReleaseReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 重新评估报告 (脑卒中，乳腺)
     * </pre>
     */
    public void resetAssessReport(zeus.report.ReportOuterClass.ResetAssessReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetAssessReportMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ReportServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ReportServiceBlockingStub> {
    private ReportServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReportServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReportServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public zeus.report.ReportOuterClass.GetPlatformReportAddressResp getPlatformReportAddress(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlatformReportAddressMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取报告平台报告列表
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetSimpleListResponse getReportList(zeus.report.ReportOuterClass.GetReportListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetReportListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public com.google.protobuf.Empty geneReleaseReport(zeus.report.ReportOuterClass.GeneReleaseReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGeneReleaseReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量编辑报告数据后更新pdf
     * </pre>
     */
    public com.google.protobuf.Empty geneBatchReleaseReport(zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGeneBatchReleaseReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 重新评估报告 (脑卒中，乳腺)
     * </pre>
     */
    public com.google.protobuf.Empty resetAssessReport(zeus.report.ReportOuterClass.ResetAssessReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetAssessReportMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ReportServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ReportServiceFutureStub> {
    private ReportServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReportServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReportServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取带签名的报告平台报告编辑地址
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.report.ReportOuterClass.GetPlatformReportAddressResp> getPlatformReportAddress(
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
        zeus.report.ReportOuterClass.GetReportListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetReportListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 编辑报告数据后更新pdf
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> geneReleaseReport(
        zeus.report.ReportOuterClass.GeneReleaseReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGeneReleaseReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量编辑报告数据后更新pdf
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> geneBatchReleaseReport(
        zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGeneBatchReleaseReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 重新评估报告 (脑卒中，乳腺)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> resetAssessReport(
        zeus.report.ReportOuterClass.ResetAssessReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetAssessReportMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PLATFORM_REPORT_ADDRESS = 0;
  private static final int METHODID_GET_REPORT_LIST = 1;
  private static final int METHODID_GENE_RELEASE_REPORT = 2;
  private static final int METHODID_GENE_BATCH_RELEASE_REPORT = 3;
  private static final int METHODID_RESET_ASSESS_REPORT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ReportServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ReportServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PLATFORM_REPORT_ADDRESS:
          serviceImpl.getPlatformReportAddress((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<zeus.report.ReportOuterClass.GetPlatformReportAddressResp>) responseObserver);
          break;
        case METHODID_GET_REPORT_LIST:
          serviceImpl.getReportList((zeus.report.ReportOuterClass.GetReportListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse>) responseObserver);
          break;
        case METHODID_GENE_RELEASE_REPORT:
          serviceImpl.geneReleaseReport((zeus.report.ReportOuterClass.GeneReleaseReportRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GENE_BATCH_RELEASE_REPORT:
          serviceImpl.geneBatchReleaseReport((zeus.report.ReportOuterClass.GeneBatchReleaseReportRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_RESET_ASSESS_REPORT:
          serviceImpl.resetAssessReport((zeus.report.ReportOuterClass.ResetAssessReportRequest) request,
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

  private static abstract class ReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ReportServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.report.ReportOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ReportService");
    }
  }

  private static final class ReportServiceFileDescriptorSupplier
      extends ReportServiceBaseDescriptorSupplier {
    ReportServiceFileDescriptorSupplier() {}
  }

  private static final class ReportServiceMethodDescriptorSupplier
      extends ReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ReportServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ReportServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ReportServiceFileDescriptorSupplier())
              .addMethod(getGetPlatformReportAddressMethod())
              .addMethod(getGetReportListMethod())
              .addMethod(getGeneReleaseReportMethod())
              .addMethod(getGeneBatchReleaseReportMethod())
              .addMethod(getResetAssessReportMethod())
              .build();
        }
      }
    }
    return result;
  }
}
