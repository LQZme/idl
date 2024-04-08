package apollo.external_treatment_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_treatment_plan/external_treatment_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentExecPlanServiceGrpc {

  private ExternalTreatmentExecPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_treatment_plan.ExternalTreatmentExecPlanService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan,
      com.google.protobuf.Empty> getAddExecPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AddExecPlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan,
      com.google.protobuf.Empty> getAddExecPlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan, com.google.protobuf.Empty> getAddExecPlanMethod;
    if ((getAddExecPlanMethod = ExternalTreatmentExecPlanServiceGrpc.getAddExecPlanMethod) == null) {
      synchronized (ExternalTreatmentExecPlanServiceGrpc.class) {
        if ((getAddExecPlanMethod = ExternalTreatmentExecPlanServiceGrpc.getAddExecPlanMethod) == null) {
          ExternalTreatmentExecPlanServiceGrpc.getAddExecPlanMethod = getAddExecPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AddExecPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecPlanServiceMethodDescriptorSupplier("AddExecPlan"))
              .build();
        }
      }
    }
    return getAddExecPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest,
      com.google.protobuf.Empty> getRemoveExecPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemoveExecPlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest,
      com.google.protobuf.Empty> getRemoveExecPlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest, com.google.protobuf.Empty> getRemoveExecPlanMethod;
    if ((getRemoveExecPlanMethod = ExternalTreatmentExecPlanServiceGrpc.getRemoveExecPlanMethod) == null) {
      synchronized (ExternalTreatmentExecPlanServiceGrpc.class) {
        if ((getRemoveExecPlanMethod = ExternalTreatmentExecPlanServiceGrpc.getRemoveExecPlanMethod) == null) {
          ExternalTreatmentExecPlanServiceGrpc.getRemoveExecPlanMethod = getRemoveExecPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveExecPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecPlanServiceMethodDescriptorSupplier("RemoveExecPlan"))
              .build();
        }
      }
    }
    return getRemoveExecPlanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentExecPlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecPlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecPlanServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentExecPlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentExecPlanServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentExecPlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentExecPlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecPlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecPlanServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentExecPlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentExecPlanServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentExecPlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentExecPlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecPlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecPlanServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentExecPlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentExecPlanServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentExecPlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentExecPlanServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *增加执行计划
     * </pre>
     */
    public void addExecPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAddExecPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     *删除执行计划
     * </pre>
     */
    public void removeExecPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveExecPlanMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAddExecPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan,
                com.google.protobuf.Empty>(
                  this, METHODID_ADD_EXEC_PLAN)))
          .addMethod(
            getRemoveExecPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_REMOVE_EXEC_PLAN)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentExecPlanServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentExecPlanServiceStub> {
    private ExternalTreatmentExecPlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentExecPlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentExecPlanServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *增加执行计划
     * </pre>
     */
    public void addExecPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAddExecPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *删除执行计划
     * </pre>
     */
    public void removeExecPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemoveExecPlanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentExecPlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentExecPlanServiceBlockingStub> {
    private ExternalTreatmentExecPlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentExecPlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentExecPlanServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *增加执行计划
     * </pre>
     */
    public com.google.protobuf.Empty addExecPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAddExecPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *删除执行计划
     * </pre>
     */
    public com.google.protobuf.Empty removeExecPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemoveExecPlanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentExecPlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentExecPlanServiceFutureStub> {
    private ExternalTreatmentExecPlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentExecPlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentExecPlanServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *增加执行计划
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> addExecPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAddExecPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *删除执行计划
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> removeExecPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemoveExecPlanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ADD_EXEC_PLAN = 0;
  private static final int METHODID_REMOVE_EXEC_PLAN = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentExecPlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentExecPlanServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ADD_EXEC_PLAN:
          serviceImpl.addExecPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatExecPlan) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_REMOVE_EXEC_PLAN:
          serviceImpl.removeExecPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest) request,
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

  private static abstract class ExternalTreatmentExecPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentExecPlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentExecPlanService");
    }
  }

  private static final class ExternalTreatmentExecPlanServiceFileDescriptorSupplier
      extends ExternalTreatmentExecPlanServiceBaseDescriptorSupplier {
    ExternalTreatmentExecPlanServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentExecPlanServiceMethodDescriptorSupplier
      extends ExternalTreatmentExecPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentExecPlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentExecPlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentExecPlanServiceFileDescriptorSupplier())
              .addMethod(getAddExecPlanMethod())
              .addMethod(getRemoveExecPlanMethod())
              .build();
        }
      }
    }
    return result;
  }
}
