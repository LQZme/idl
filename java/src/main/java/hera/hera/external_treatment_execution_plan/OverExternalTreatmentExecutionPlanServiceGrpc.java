package hera.external_treatment_execution_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/external_treatment_execution_plan/external_treatment_execution_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OverExternalTreatmentExecutionPlanServiceGrpc {

  private OverExternalTreatmentExecutionPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.external_treatment_execution_plan.OverExternalTreatmentExecutionPlanService";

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
    if ((getGetMethod = OverExternalTreatmentExecutionPlanServiceGrpc.getGetMethod) == null) {
      synchronized (OverExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getGetMethod = OverExternalTreatmentExecutionPlanServiceGrpc.getGetMethod) == null) {
          OverExternalTreatmentExecutionPlanServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail.getDefaultInstance()))
              .setSchemaDescriptor(new OverExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("Get"))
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
    if ((getListMethod = OverExternalTreatmentExecutionPlanServiceGrpc.getListMethod) == null) {
      synchronized (OverExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getListMethod = OverExternalTreatmentExecutionPlanServiceGrpc.getListMethod) == null) {
          OverExternalTreatmentExecutionPlanServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OverExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OverExternalTreatmentExecutionPlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OverExternalTreatmentExecutionPlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OverExternalTreatmentExecutionPlanServiceStub>() {
        @java.lang.Override
        public OverExternalTreatmentExecutionPlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OverExternalTreatmentExecutionPlanServiceStub(channel, callOptions);
        }
      };
    return OverExternalTreatmentExecutionPlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OverExternalTreatmentExecutionPlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OverExternalTreatmentExecutionPlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OverExternalTreatmentExecutionPlanServiceBlockingStub>() {
        @java.lang.Override
        public OverExternalTreatmentExecutionPlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OverExternalTreatmentExecutionPlanServiceBlockingStub(channel, callOptions);
        }
      };
    return OverExternalTreatmentExecutionPlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OverExternalTreatmentExecutionPlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OverExternalTreatmentExecutionPlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OverExternalTreatmentExecutionPlanServiceFutureStub>() {
        @java.lang.Override
        public OverExternalTreatmentExecutionPlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OverExternalTreatmentExecutionPlanServiceFutureStub(channel, callOptions);
        }
      };
    return OverExternalTreatmentExecutionPlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class OverExternalTreatmentExecutionPlanServiceImplBase implements io.grpc.BindableService {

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
  public static final class OverExternalTreatmentExecutionPlanServiceStub extends io.grpc.stub.AbstractAsyncStub<OverExternalTreatmentExecutionPlanServiceStub> {
    private OverExternalTreatmentExecutionPlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OverExternalTreatmentExecutionPlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OverExternalTreatmentExecutionPlanServiceStub(channel, callOptions);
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
  public static final class OverExternalTreatmentExecutionPlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<OverExternalTreatmentExecutionPlanServiceBlockingStub> {
    private OverExternalTreatmentExecutionPlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OverExternalTreatmentExecutionPlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OverExternalTreatmentExecutionPlanServiceBlockingStub(channel, callOptions);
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
  public static final class OverExternalTreatmentExecutionPlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<OverExternalTreatmentExecutionPlanServiceFutureStub> {
    private OverExternalTreatmentExecutionPlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OverExternalTreatmentExecutionPlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OverExternalTreatmentExecutionPlanServiceFutureStub(channel, callOptions);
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
    private final OverExternalTreatmentExecutionPlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OverExternalTreatmentExecutionPlanServiceImplBase serviceImpl, int methodId) {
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

  private static abstract class OverExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OverExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OverExternalTreatmentExecutionPlanService");
    }
  }

  private static final class OverExternalTreatmentExecutionPlanServiceFileDescriptorSupplier
      extends OverExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier {
    OverExternalTreatmentExecutionPlanServiceFileDescriptorSupplier() {}
  }

  private static final class OverExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier
      extends OverExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OverExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OverExternalTreatmentExecutionPlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OverExternalTreatmentExecutionPlanServiceFileDescriptorSupplier())
              .addMethod(getGetMethod())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
