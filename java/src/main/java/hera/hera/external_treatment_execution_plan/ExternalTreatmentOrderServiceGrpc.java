package hera.external_treatment_execution_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/external_treatment_execution_plan/external_treatment_execution_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentOrderServiceGrpc {

  private ExternalTreatmentOrderServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.external_treatment_execution_plan.ExternalTreatmentOrderService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> getGetMethod;
    if ((getGetMethod = ExternalTreatmentOrderServiceGrpc.getGetMethod) == null) {
      synchronized (ExternalTreatmentOrderServiceGrpc.class) {
        if ((getGetMethod = ExternalTreatmentOrderServiceGrpc.getGetMethod) == null) {
          ExternalTreatmentOrderServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentOrderServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> getListMethod;
    if ((getListMethod = ExternalTreatmentOrderServiceGrpc.getListMethod) == null) {
      synchronized (ExternalTreatmentOrderServiceGrpc.class) {
        if ((getListMethod = ExternalTreatmentOrderServiceGrpc.getListMethod) == null) {
          ExternalTreatmentOrderServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentOrderServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentOrderServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentOrderServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentOrderServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentOrderServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentOrderServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentOrderServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentOrderServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentOrderServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentOrderServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentOrderServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentOrderServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentOrderServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentOrderServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentOrderServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentOrderServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentOrderServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentOrderServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentOrderServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentOrderServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>(
                  this, METHODID_GET)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentOrderServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentOrderServiceStub> {
    private ExternalTreatmentOrderServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentOrderServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentOrderServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentOrderServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentOrderServiceBlockingStub> {
    private ExternalTreatmentOrderServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentOrderServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentOrderServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail get(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse list(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentOrderServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentOrderServiceFutureStub> {
    private ExternalTreatmentOrderServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentOrderServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentOrderServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> get(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> list(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET = 0;
  private static final int METHODID_LIST = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentOrderServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentOrderServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET:
          serviceImpl.get((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>) responseObserver);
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

  private static abstract class ExternalTreatmentOrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentOrderServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentOrderService");
    }
  }

  private static final class ExternalTreatmentOrderServiceFileDescriptorSupplier
      extends ExternalTreatmentOrderServiceBaseDescriptorSupplier {
    ExternalTreatmentOrderServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentOrderServiceMethodDescriptorSupplier
      extends ExternalTreatmentOrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentOrderServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentOrderServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentOrderServiceFileDescriptorSupplier())
              .addMethod(getGetMethod())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
