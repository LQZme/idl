package zeus.multiple_diagnostic_merging;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 多诊合参服务
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/multiple_diagnostic_merging/multiple_diagnostic_merging.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MultipleDiagnosticMergingServiceGrpc {

  private MultipleDiagnosticMergingServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest,
      zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse> getGetLastChecksMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLastChecks",
      requestType = zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest.class,
      responseType = zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest,
      zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse> getGetLastChecksMethod() {
    io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest, zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse> getGetLastChecksMethod;
    if ((getGetLastChecksMethod = MultipleDiagnosticMergingServiceGrpc.getGetLastChecksMethod) == null) {
      synchronized (MultipleDiagnosticMergingServiceGrpc.class) {
        if ((getGetLastChecksMethod = MultipleDiagnosticMergingServiceGrpc.getGetLastChecksMethod) == null) {
          MultipleDiagnosticMergingServiceGrpc.getGetLastChecksMethod = getGetLastChecksMethod =
              io.grpc.MethodDescriptor.<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest, zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLastChecks"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MultipleDiagnosticMergingServiceMethodDescriptorSupplier("GetLastChecks"))
              .build();
        }
      }
    }
    return getGetLastChecksMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest,
      com.google.protobuf.Empty> getCreateReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateReport",
      requestType = zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest,
      com.google.protobuf.Empty> getCreateReportMethod() {
    io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest, com.google.protobuf.Empty> getCreateReportMethod;
    if ((getCreateReportMethod = MultipleDiagnosticMergingServiceGrpc.getCreateReportMethod) == null) {
      synchronized (MultipleDiagnosticMergingServiceGrpc.class) {
        if ((getCreateReportMethod = MultipleDiagnosticMergingServiceGrpc.getCreateReportMethod) == null) {
          MultipleDiagnosticMergingServiceGrpc.getCreateReportMethod = getCreateReportMethod =
              io.grpc.MethodDescriptor.<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MultipleDiagnosticMergingServiceMethodDescriptorSupplier("CreateReport"))
              .build();
        }
      }
    }
    return getCreateReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest,
      zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse> getGetIsComplyConditionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetIsComplyCondition",
      requestType = zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest.class,
      responseType = zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest,
      zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse> getGetIsComplyConditionMethod() {
    io.grpc.MethodDescriptor<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest, zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse> getGetIsComplyConditionMethod;
    if ((getGetIsComplyConditionMethod = MultipleDiagnosticMergingServiceGrpc.getGetIsComplyConditionMethod) == null) {
      synchronized (MultipleDiagnosticMergingServiceGrpc.class) {
        if ((getGetIsComplyConditionMethod = MultipleDiagnosticMergingServiceGrpc.getGetIsComplyConditionMethod) == null) {
          MultipleDiagnosticMergingServiceGrpc.getGetIsComplyConditionMethod = getGetIsComplyConditionMethod =
              io.grpc.MethodDescriptor.<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest, zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetIsComplyCondition"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MultipleDiagnosticMergingServiceMethodDescriptorSupplier("GetIsComplyCondition"))
              .build();
        }
      }
    }
    return getGetIsComplyConditionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MultipleDiagnosticMergingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MultipleDiagnosticMergingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MultipleDiagnosticMergingServiceStub>() {
        @java.lang.Override
        public MultipleDiagnosticMergingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MultipleDiagnosticMergingServiceStub(channel, callOptions);
        }
      };
    return MultipleDiagnosticMergingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MultipleDiagnosticMergingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MultipleDiagnosticMergingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MultipleDiagnosticMergingServiceBlockingStub>() {
        @java.lang.Override
        public MultipleDiagnosticMergingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MultipleDiagnosticMergingServiceBlockingStub(channel, callOptions);
        }
      };
    return MultipleDiagnosticMergingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MultipleDiagnosticMergingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MultipleDiagnosticMergingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MultipleDiagnosticMergingServiceFutureStub>() {
        @java.lang.Override
        public MultipleDiagnosticMergingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MultipleDiagnosticMergingServiceFutureStub(channel, callOptions);
        }
      };
    return MultipleDiagnosticMergingServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 多诊合参服务
   * </pre>
   */
  public static abstract class MultipleDiagnosticMergingServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public void getLastChecks(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest request,
        io.grpc.stub.StreamObserver<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLastChecksMethod(), responseObserver);
    }

    /**
     * <pre>
     * 生成多诊合参报告
     * </pre>
     */
    public void createReport(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取生成按钮状态
     * </pre>
     */
    public void getIsComplyCondition(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest request,
        io.grpc.stub.StreamObserver<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetIsComplyConditionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetLastChecksMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest,
                zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse>(
                  this, METHODID_GET_LAST_CHECKS)))
          .addMethod(
            getCreateReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_REPORT)))
          .addMethod(
            getGetIsComplyConditionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest,
                zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse>(
                  this, METHODID_GET_IS_COMPLY_CONDITION)))
          .build();
    }
  }

  /**
   * <pre>
   * 多诊合参服务
   * </pre>
   */
  public static final class MultipleDiagnosticMergingServiceStub extends io.grpc.stub.AbstractAsyncStub<MultipleDiagnosticMergingServiceStub> {
    private MultipleDiagnosticMergingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MultipleDiagnosticMergingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MultipleDiagnosticMergingServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public void getLastChecks(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest request,
        io.grpc.stub.StreamObserver<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLastChecksMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 生成多诊合参报告
     * </pre>
     */
    public void createReport(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取生成按钮状态
     * </pre>
     */
    public void getIsComplyCondition(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest request,
        io.grpc.stub.StreamObserver<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetIsComplyConditionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 多诊合参服务
   * </pre>
   */
  public static final class MultipleDiagnosticMergingServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MultipleDiagnosticMergingServiceBlockingStub> {
    private MultipleDiagnosticMergingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MultipleDiagnosticMergingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MultipleDiagnosticMergingServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse getLastChecks(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLastChecksMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 生成多诊合参报告
     * </pre>
     */
    public com.google.protobuf.Empty createReport(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取生成按钮状态
     * </pre>
     */
    public zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse getIsComplyCondition(zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetIsComplyConditionMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 多诊合参服务
   * </pre>
   */
  public static final class MultipleDiagnosticMergingServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MultipleDiagnosticMergingServiceFutureStub> {
    private MultipleDiagnosticMergingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MultipleDiagnosticMergingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MultipleDiagnosticMergingServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取最近一次各检查结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse> getLastChecks(
        zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLastChecksMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 生成多诊合参报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createReport(
        zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取生成按钮状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse> getIsComplyCondition(
        zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetIsComplyConditionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_LAST_CHECKS = 0;
  private static final int METHODID_CREATE_REPORT = 1;
  private static final int METHODID_GET_IS_COMPLY_CONDITION = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MultipleDiagnosticMergingServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MultipleDiagnosticMergingServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_LAST_CHECKS:
          serviceImpl.getLastChecks((zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusRequest) request,
              (io.grpc.stub.StreamObserver<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetLastChecksStatusResponse>) responseObserver);
          break;
        case METHODID_CREATE_REPORT:
          serviceImpl.createReport((zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.CreateReportRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_IS_COMPLY_CONDITION:
          serviceImpl.getIsComplyCondition((zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionRequest) request,
              (io.grpc.stub.StreamObserver<zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.GetIsComplyConditionResponse>) responseObserver);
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

  private static abstract class MultipleDiagnosticMergingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MultipleDiagnosticMergingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.multiple_diagnostic_merging.MultipleDiagnosticMergingClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MultipleDiagnosticMergingService");
    }
  }

  private static final class MultipleDiagnosticMergingServiceFileDescriptorSupplier
      extends MultipleDiagnosticMergingServiceBaseDescriptorSupplier {
    MultipleDiagnosticMergingServiceFileDescriptorSupplier() {}
  }

  private static final class MultipleDiagnosticMergingServiceMethodDescriptorSupplier
      extends MultipleDiagnosticMergingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MultipleDiagnosticMergingServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MultipleDiagnosticMergingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MultipleDiagnosticMergingServiceFileDescriptorSupplier())
              .addMethod(getGetLastChecksMethod())
              .addMethod(getCreateReportMethod())
              .addMethod(getGetIsComplyConditionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
