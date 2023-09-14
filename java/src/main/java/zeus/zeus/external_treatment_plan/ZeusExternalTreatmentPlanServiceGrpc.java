package zeus.external_treatment_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/external_treatment_plan/external_treatment_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ZeusExternalTreatmentPlanServiceGrpc {

  private ZeusExternalTreatmentPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.external_treatment_plan.ZeusExternalTreatmentPlanService";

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
    if ((getCreateUpdateMassagePlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod) == null) {
      synchronized (ZeusExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMassagePlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod) == null) {
          ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod = getCreateUpdateMassagePlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateMassagePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdateMassagePlan"))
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
    if ((getCreateUpdatePotPlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod) == null) {
      synchronized (ZeusExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdatePotPlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod) == null) {
          ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod = getCreateUpdatePotPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePotPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdatePotPlan"))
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
    if ((getCreateUpdateMoxibustionPlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod) == null) {
      synchronized (ZeusExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMoxibustionPlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod) == null) {
          ZeusExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod = getCreateUpdateMoxibustionPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateMoxibustionPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdateMoxibustionPlan"))
              .build();
        }
      }
    }
    return getCreateUpdateMoxibustionPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> getGetMethod;
    if ((getGetMethod = ZeusExternalTreatmentPlanServiceGrpc.getGetMethod) == null) {
      synchronized (ZeusExternalTreatmentPlanServiceGrpc.class) {
        if ((getGetMethod = ZeusExternalTreatmentPlanServiceGrpc.getGetMethod) == null) {
          ZeusExternalTreatmentPlanServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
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
    if ((getListMethod = ZeusExternalTreatmentPlanServiceGrpc.getListMethod) == null) {
      synchronized (ZeusExternalTreatmentPlanServiceGrpc.class) {
        if ((getListMethod = ZeusExternalTreatmentPlanServiceGrpc.getListMethod) == null) {
          ZeusExternalTreatmentPlanServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest,
      com.google.protobuf.Empty> getDeletePlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePlan",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest,
      com.google.protobuf.Empty> getDeletePlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest, com.google.protobuf.Empty> getDeletePlanMethod;
    if ((getDeletePlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getDeletePlanMethod) == null) {
      synchronized (ZeusExternalTreatmentPlanServiceGrpc.class) {
        if ((getDeletePlanMethod = ZeusExternalTreatmentPlanServiceGrpc.getDeletePlanMethod) == null) {
          ZeusExternalTreatmentPlanServiceGrpc.getDeletePlanMethod = getDeletePlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier("DeletePlan"))
              .build();
        }
      }
    }
    return getDeletePlanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ZeusExternalTreatmentPlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusExternalTreatmentPlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusExternalTreatmentPlanServiceStub>() {
        @java.lang.Override
        public ZeusExternalTreatmentPlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusExternalTreatmentPlanServiceStub(channel, callOptions);
        }
      };
    return ZeusExternalTreatmentPlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ZeusExternalTreatmentPlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusExternalTreatmentPlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusExternalTreatmentPlanServiceBlockingStub>() {
        @java.lang.Override
        public ZeusExternalTreatmentPlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusExternalTreatmentPlanServiceBlockingStub(channel, callOptions);
        }
      };
    return ZeusExternalTreatmentPlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ZeusExternalTreatmentPlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ZeusExternalTreatmentPlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ZeusExternalTreatmentPlanServiceFutureStub>() {
        @java.lang.Override
        public ZeusExternalTreatmentPlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ZeusExternalTreatmentPlanServiceFutureStub(channel, callOptions);
        }
      };
    return ZeusExternalTreatmentPlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ZeusExternalTreatmentPlanServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建/更新推拿外治方案
     * </pre>
     */
    public void createUpdateMassagePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMassagePlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新罐外治方案
     * </pre>
     */
    public void createUpdatePotPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePotPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新灸外治方案
     * </pre>
     */
    public void createUpdateMoxibustionPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMoxibustionPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public void get(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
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

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void deletePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePlanMethod(), responseObserver);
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
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>(
                  this, METHODID_GET)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getDeletePlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PLAN)))
          .build();
    }
  }

  /**
   */
  public static final class ZeusExternalTreatmentPlanServiceStub extends io.grpc.stub.AbstractAsyncStub<ZeusExternalTreatmentPlanServiceStub> {
    private ZeusExternalTreatmentPlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusExternalTreatmentPlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusExternalTreatmentPlanServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新推拿外治方案
     * </pre>
     */
    public void createUpdateMassagePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMassagePlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新罐外治方案
     * </pre>
     */
    public void createUpdatePotPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePotPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新灸外治方案
     * </pre>
     */
    public void createUpdateMoxibustionPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMoxibustionPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public void get(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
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

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void deletePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePlanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ZeusExternalTreatmentPlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ZeusExternalTreatmentPlanServiceBlockingStub> {
    private ZeusExternalTreatmentPlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusExternalTreatmentPlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusExternalTreatmentPlanServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新推拿外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat createUpdateMassagePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMassagePlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新罐外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat createUpdatePotPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePotPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新灸外治方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat createUpdateMoxibustionPlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMoxibustionPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse get(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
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

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.protobuf.Empty deletePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePlanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ZeusExternalTreatmentPlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ZeusExternalTreatmentPlanServiceFutureStub> {
    private ZeusExternalTreatmentPlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ZeusExternalTreatmentPlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ZeusExternalTreatmentPlanServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新推拿外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat> createUpdateMassagePlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMassagePlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新罐外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat> createUpdatePotPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePotPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新灸外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat> createUpdateMoxibustionPlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMoxibustionPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> get(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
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

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePlanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE_MASSAGE_PLAN = 0;
  private static final int METHODID_CREATE_UPDATE_POT_PLAN = 1;
  private static final int METHODID_CREATE_UPDATE_MOXIBUSTION_PLAN = 2;
  private static final int METHODID_GET = 3;
  private static final int METHODID_LIST = 4;
  private static final int METHODID_DELETE_PLAN = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ZeusExternalTreatmentPlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ZeusExternalTreatmentPlanServiceImplBase serviceImpl, int methodId) {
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
        case METHODID_GET:
          serviceImpl.get((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>) responseObserver);
          break;
        case METHODID_DELETE_PLAN:
          serviceImpl.deletePlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest) request,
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

  private static abstract class ZeusExternalTreatmentPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ZeusExternalTreatmentPlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.external_treatment_plan.ExternalTreatmentPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ZeusExternalTreatmentPlanService");
    }
  }

  private static final class ZeusExternalTreatmentPlanServiceFileDescriptorSupplier
      extends ZeusExternalTreatmentPlanServiceBaseDescriptorSupplier {
    ZeusExternalTreatmentPlanServiceFileDescriptorSupplier() {}
  }

  private static final class ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier
      extends ZeusExternalTreatmentPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ZeusExternalTreatmentPlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ZeusExternalTreatmentPlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ZeusExternalTreatmentPlanServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMassagePlanMethod())
              .addMethod(getCreateUpdatePotPlanMethod())
              .addMethod(getCreateUpdateMoxibustionPlanMethod())
              .addMethod(getGetMethod())
              .addMethod(getListMethod())
              .addMethod(getDeletePlanMethod())
              .build();
        }
      }
    }
    return result;
  }
}
