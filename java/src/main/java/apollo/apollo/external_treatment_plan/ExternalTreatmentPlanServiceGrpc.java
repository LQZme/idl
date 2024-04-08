package apollo.external_treatment_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_treatment_plan/external_treatment_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentPlanServiceGrpc {

  private ExternalTreatmentPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_treatment_plan.ExternalTreatmentPlanService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp> getGetTypeListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTypeList",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp> getGetTypeListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp> getGetTypeListMethod;
    if ((getGetTypeListMethod = ExternalTreatmentPlanServiceGrpc.getGetTypeListMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getGetTypeListMethod = ExternalTreatmentPlanServiceGrpc.getGetTypeListMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getGetTypeListMethod = getGetTypeListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTypeList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("GetTypeList"))
              .build();
        }
      }
    }
    return getGetTypeListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> getGetDetailsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDetails",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> getGetDetailsMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> getGetDetailsMethod;
    if ((getGetDetailsMethod = ExternalTreatmentPlanServiceGrpc.getGetDetailsMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getGetDetailsMethod = ExternalTreatmentPlanServiceGrpc.getGetDetailsMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getGetDetailsMethod = getGetDetailsMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDetails"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("GetDetails"))
              .build();
        }
      }
    }
    return getGetDetailsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getGetByCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByCode",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getGetByCodeMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getGetByCodeMethod;
    if ((getGetByCodeMethod = ExternalTreatmentPlanServiceGrpc.getGetByCodeMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getGetByCodeMethod = ExternalTreatmentPlanServiceGrpc.getGetByCodeMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getGetByCodeMethod = getGetByCodeMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("GetByCode"))
              .build();
        }
      }
    }
    return getGetByCodeMethod;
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

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = ExternalTreatmentPlanServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getChangeStatusMethod = ExternalTreatmentPlanServiceGrpc.getChangeStatusMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest,
      com.google.protobuf.Empty> getBatchChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchChangeStatus",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest,
      com.google.protobuf.Empty> getBatchChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest, com.google.protobuf.Empty> getBatchChangeStatusMethod;
    if ((getBatchChangeStatusMethod = ExternalTreatmentPlanServiceGrpc.getBatchChangeStatusMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getBatchChangeStatusMethod = ExternalTreatmentPlanServiceGrpc.getBatchChangeStatusMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getBatchChangeStatusMethod = getBatchChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("BatchChangeStatus"))
              .build();
        }
      }
    }
    return getBatchChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getCreateMethod;
    if ((getCreateMethod = ExternalTreatmentPlanServiceGrpc.getCreateMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateMethod = ExternalTreatmentPlanServiceGrpc.getCreateMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getUpdateMethod;
    if ((getUpdateMethod = ExternalTreatmentPlanServiceGrpc.getUpdateMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getUpdateMethod = ExternalTreatmentPlanServiceGrpc.getUpdateMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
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
     * 获取全部外治类型
     * </pre>
     */
    public void getTypeList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTypeListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public void getDetails(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDetailsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public void getByCode(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetByCodeMethod(), responseObserver);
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
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public void batchChangeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTypeListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp>(
                  this, METHODID_GET_TYPE_LIST)))
          .addMethod(
            getGetDetailsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>(
                  this, METHODID_GET_DETAILS)))
          .addMethod(
            getGetByCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>(
                  this, METHODID_GET_BY_CODE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getBatchChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_BATCH_CHANGE_STATUS)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>(
                  this, METHODID_UPDATE)))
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
     * 获取全部外治类型
     * </pre>
     */
    public void getTypeList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTypeListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public void getDetails(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDetailsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public void getByCode(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetByCodeMethod(), getCallOptions()), request, responseObserver);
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
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public void batchChangeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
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
     * 获取全部外治类型
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp getTypeList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTypeListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse getDetails(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDetailsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan getByCode(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetByCodeMethod(), getCallOptions(), request);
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
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty batchChangeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan create(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan update(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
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
     * 获取全部外治类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp> getTypeList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTypeListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse> getDetails(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDetailsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> getByCode(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetByCodeMethod(), getCallOptions()), request);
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
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> batchChangeStatus(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> create(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan> update(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TYPE_LIST = 0;
  private static final int METHODID_GET_DETAILS = 1;
  private static final int METHODID_GET_BY_CODE = 2;
  private static final int METHODID_LIST = 3;
  private static final int METHODID_CHANGE_STATUS = 4;
  private static final int METHODID_BATCH_CHANGE_STATUS = 5;
  private static final int METHODID_CREATE = 6;
  private static final int METHODID_UPDATE = 7;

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
        case METHODID_GET_TYPE_LIST:
          serviceImpl.getTypeList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanTypeResp>) responseObserver);
          break;
        case METHODID_GET_DETAILS:
          serviceImpl.getDetails((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlanInfoReq) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>) responseObserver);
          break;
        case METHODID_GET_BY_CODE:
          serviceImpl.getByCode((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangePlanStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_BATCH_CHANGE_STATUS:
          serviceImpl.batchChangeStatus((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.BatchChangePlanStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreatmentPlan>) responseObserver);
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
      return apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.getDescriptor();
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
              .addMethod(getGetTypeListMethod())
              .addMethod(getGetDetailsMethod())
              .addMethod(getGetByCodeMethod())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getBatchChangeStatusMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
