package zeus.external_treatment_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/external_treatment_plan/external_treatment_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentPlanServiceGrpc {

  private ExternalTreatmentPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.external_treatment_plan.ExternalTreatmentPlanService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> getCreateUpdateMassagePlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdateMassagePlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> getCreateUpdateMassagePlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> getCreateUpdateMassagePlanMethod;
    if ((getCreateUpdateMassagePlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMassagePlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod = getCreateUpdateMassagePlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateMassagePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdateMassagePlan"))
              .build();
        }
      }
    }
    return getCreateUpdateMassagePlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> getCreateUpdatePotPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePotPlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> getCreateUpdatePotPlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> getCreateUpdatePotPlanMethod;
    if ((getCreateUpdatePotPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdatePotPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod = getCreateUpdatePotPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePotPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdatePotPlan"))
              .build();
        }
      }
    }
    return getCreateUpdatePotPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> getCreateUpdateMoxibustionPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdateMoxibustionPlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> getCreateUpdateMoxibustionPlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> getCreateUpdateMoxibustionPlanMethod;
    if ((getCreateUpdateMoxibustionPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMoxibustionPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod = getCreateUpdateMoxibustionPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateMoxibustionPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdateMoxibustionPlan"))
              .build();
        }
      }
    }
    return getCreateUpdateMoxibustionPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdateMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat> getCreateUpdatePhysicalPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePhysicalPlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat> getCreateUpdatePhysicalPlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat> getCreateUpdatePhysicalPlanMethod;
    if ((getCreateUpdatePhysicalPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdatePhysicalPlanMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdatePhysicalPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdatePhysicalPlanMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getCreateUpdatePhysicalPlanMethod = getCreateUpdatePhysicalPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePhysicalPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdatePhysicalPlan"))
              .build();
        }
      }
    }
    return getCreateUpdatePhysicalPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat> getCreateUpdatePatPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePatPlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat> getCreateUpdatePatPlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat> getCreateUpdatePatPlanMethod;
    if ((getCreateUpdatePatPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdatePatPlanMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdatePatPlanMethod = ExternalTreatmentPlanServiceGrpc.getCreateUpdatePatPlanMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getCreateUpdatePatPlanMethod = getCreateUpdatePatPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePatPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdatePatPlan"))
              .build();
        }
      }
    }
    return getCreateUpdatePatPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> getListMethod;
    if ((getListMethod = ExternalTreatmentPlanServiceGrpc.getListMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getListMethod = ExternalTreatmentPlanServiceGrpc.getListMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentPlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentPlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentPlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentPlanServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建/更新古法经络按摩外治方案
     * </pre>
     */
    public void createUpdateMassagePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMassagePlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新纳米国瓷能量罐外治方案
     * </pre>
     */
    public void createUpdatePotPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePotPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新智能红外光灸外治方案
     * </pre>
     */
    public void createUpdateMoxibustionPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMoxibustionPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新自定义/30病30症方案
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新九象特色体质调理外治方案
     * </pre>
     */
    public void createUpdatePhysicalPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePhysicalPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新自然拍打法外治方案
     * </pre>
     */
    public void createUpdatePatPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePatPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMassagePlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat>(
                  this, METHODID_CREATE_UPDATE_MASSAGE_PLAN)))
          .addMethod(
            getCreateUpdatePotPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat>(
                  this, METHODID_CREATE_UPDATE_POT_PLAN)))
          .addMethod(
            getCreateUpdateMoxibustionPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat>(
                  this, METHODID_CREATE_UPDATE_MOXIBUSTION_PLAN)))
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getCreateUpdatePhysicalPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat>(
                  this, METHODID_CREATE_UPDATE_PHYSICAL_PLAN)))
          .addMethod(
            getCreateUpdatePatPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat>(
                  this, METHODID_CREATE_UPDATE_PAT_PLAN)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>(
                  this, METHODID_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentPlanServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentPlanServiceStub> {
    private ExternalTreatmentPlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新古法经络按摩外治方案
     * </pre>
     */
    public void createUpdateMassagePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMassagePlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新纳米国瓷能量罐外治方案
     * </pre>
     */
    public void createUpdatePotPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePotPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新智能红外光灸外治方案
     * </pre>
     */
    public void createUpdateMoxibustionPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMoxibustionPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新自定义/30病30症方案
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新九象特色体质调理外治方案
     * </pre>
     */
    public void createUpdatePhysicalPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePhysicalPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新自然拍打法外治方案
     * </pre>
     */
    public void createUpdatePatPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePatPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentPlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentPlanServiceBlockingStub> {
    private ExternalTreatmentPlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新古法经络按摩外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat createUpdateMassagePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMassagePlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新纳米国瓷能量罐外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat createUpdatePotPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePotPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新智能红外光灸外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat createUpdateMoxibustionPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMoxibustionPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新自定义/30病30症方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat createUpdate(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新九象特色体质调理外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat createUpdatePhysicalPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePhysicalPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新自然拍打法外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat createUpdatePatPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePatPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse list(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentPlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentPlanServiceFutureStub> {
    private ExternalTreatmentPlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新古法经络按摩外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> createUpdateMassagePlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMassagePlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新纳米国瓷能量罐外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> createUpdatePotPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePotPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新智能红外光灸外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> createUpdateMoxibustionPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMoxibustionPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新自定义/30病30症方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat> createUpdate(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新九象特色体质调理外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat> createUpdatePhysicalPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePhysicalPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新自然拍打法外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat> createUpdatePatPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePatPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> list(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE_MASSAGE_PLAN = 0;
  private static final int METHODID_CREATE_UPDATE_POT_PLAN = 1;
  private static final int METHODID_CREATE_UPDATE_MOXIBUSTION_PLAN = 2;
  private static final int METHODID_CREATE_UPDATE = 3;
  private static final int METHODID_CREATE_UPDATE_PHYSICAL_PLAN = 4;
  private static final int METHODID_CREATE_UPDATE_PAT_PLAN = 5;
  private static final int METHODID_LIST = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentPlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentPlanServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE_MASSAGE_PLAN:
          serviceImpl.createUpdateMassagePlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_POT_PLAN:
          serviceImpl.createUpdatePotPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_MOXIBUSTION_PLAN:
          serviceImpl.createUpdateMoxibustionPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_PHYSICAL_PLAN:
          serviceImpl.createUpdatePhysicalPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_PAT_PLAN:
          serviceImpl.createUpdatePatPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>) responseObserver);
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

  private static abstract class ExternalTreatmentPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentPlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.external_treatment_plan.ExternalTreatmentPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentPlanService");
    }
  }

  private static final class ExternalTreatmentPlanServiceFileDescriptorSupplier
      extends ExternalTreatmentPlanServiceBaseDescriptorSupplier {
    ExternalTreatmentPlanServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentPlanServiceMethodDescriptorSupplier
      extends ExternalTreatmentPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentPlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMassagePlanMethod())
              .addMethod(getCreateUpdatePotPlanMethod())
              .addMethod(getCreateUpdateMoxibustionPlanMethod())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getCreateUpdatePhysicalPlanMethod())
              .addMethod(getCreateUpdatePatPlanMethod())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
