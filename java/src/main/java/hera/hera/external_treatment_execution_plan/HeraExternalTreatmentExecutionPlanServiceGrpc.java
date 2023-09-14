package hera.external_treatment_execution_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/external_treatment_execution_plan/external_treatment_execution_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class HeraExternalTreatmentExecutionPlanServiceGrpc {

  private HeraExternalTreatmentExecutionPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.external_treatment_execution_plan.HeraExternalTreatmentExecutionPlanService";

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
    if ((getGetMethod = HeraExternalTreatmentExecutionPlanServiceGrpc.getGetMethod) == null) {
      synchronized (HeraExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getGetMethod = HeraExternalTreatmentExecutionPlanServiceGrpc.getGetMethod) == null) {
          HeraExternalTreatmentExecutionPlanServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail.getDefaultInstance()))
              .setSchemaDescriptor(new HeraExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("Get"))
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
    if ((getListMethod = HeraExternalTreatmentExecutionPlanServiceGrpc.getListMethod) == null) {
      synchronized (HeraExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getListMethod = HeraExternalTreatmentExecutionPlanServiceGrpc.getListMethod) == null) {
          HeraExternalTreatmentExecutionPlanServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new HeraExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static HeraExternalTreatmentExecutionPlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HeraExternalTreatmentExecutionPlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HeraExternalTreatmentExecutionPlanServiceStub>() {
        @java.lang.Override
        public HeraExternalTreatmentExecutionPlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HeraExternalTreatmentExecutionPlanServiceStub(channel, callOptions);
        }
      };
    return HeraExternalTreatmentExecutionPlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static HeraExternalTreatmentExecutionPlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HeraExternalTreatmentExecutionPlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HeraExternalTreatmentExecutionPlanServiceBlockingStub>() {
        @java.lang.Override
        public HeraExternalTreatmentExecutionPlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HeraExternalTreatmentExecutionPlanServiceBlockingStub(channel, callOptions);
        }
      };
    return HeraExternalTreatmentExecutionPlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static HeraExternalTreatmentExecutionPlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<HeraExternalTreatmentExecutionPlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<HeraExternalTreatmentExecutionPlanServiceFutureStub>() {
        @java.lang.Override
        public HeraExternalTreatmentExecutionPlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new HeraExternalTreatmentExecutionPlanServiceFutureStub(channel, callOptions);
        }
      };
    return HeraExternalTreatmentExecutionPlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class HeraExternalTreatmentExecutionPlanServiceImplBase implements io.grpc.BindableService {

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
  public static final class HeraExternalTreatmentExecutionPlanServiceStub extends io.grpc.stub.AbstractAsyncStub<HeraExternalTreatmentExecutionPlanServiceStub> {
    private HeraExternalTreatmentExecutionPlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HeraExternalTreatmentExecutionPlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HeraExternalTreatmentExecutionPlanServiceStub(channel, callOptions);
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
  public static final class HeraExternalTreatmentExecutionPlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<HeraExternalTreatmentExecutionPlanServiceBlockingStub> {
    private HeraExternalTreatmentExecutionPlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HeraExternalTreatmentExecutionPlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HeraExternalTreatmentExecutionPlanServiceBlockingStub(channel, callOptions);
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
  public static final class HeraExternalTreatmentExecutionPlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<HeraExternalTreatmentExecutionPlanServiceFutureStub> {
    private HeraExternalTreatmentExecutionPlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected HeraExternalTreatmentExecutionPlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new HeraExternalTreatmentExecutionPlanServiceFutureStub(channel, callOptions);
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
    private final HeraExternalTreatmentExecutionPlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(HeraExternalTreatmentExecutionPlanServiceImplBase serviceImpl, int methodId) {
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

  private static abstract class HeraExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    HeraExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("HeraExternalTreatmentExecutionPlanService");
    }
  }

  private static final class HeraExternalTreatmentExecutionPlanServiceFileDescriptorSupplier
      extends HeraExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier {
    HeraExternalTreatmentExecutionPlanServiceFileDescriptorSupplier() {}
  }

  private static final class HeraExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier
      extends HeraExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    HeraExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (HeraExternalTreatmentExecutionPlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new HeraExternalTreatmentExecutionPlanServiceFileDescriptorSupplier())
              .addMethod(getGetMethod())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
