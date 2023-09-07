package backend.external_treat;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: backend/external_treat/external_treat.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatServiceGrpc {

  private ExternalTreatServiceGrpc() {}

  public static final String SERVICE_NAME = "backend.external_treat.ExternalTreatService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest,
      backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest> getCreateMassagePlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateMassagePlan",
      requestType = backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest.class,
      responseType = backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest,
      backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest> getCreateMassagePlanMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest, backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest> getCreateMassagePlanMethod;
    if ((getCreateMassagePlanMethod = ExternalTreatServiceGrpc.getCreateMassagePlanMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getCreateMassagePlanMethod = ExternalTreatServiceGrpc.getCreateMassagePlanMethod) == null) {
          ExternalTreatServiceGrpc.getCreateMassagePlanMethod = getCreateMassagePlanMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest, backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateMassagePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("CreateMassagePlan"))
              .build();
        }
      }
    }
    return getCreateMassagePlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest,
      com.google.protobuf.Empty> getUpdateMassagePlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMassagePlan",
      requestType = backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest,
      com.google.protobuf.Empty> getUpdateMassagePlanMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest, com.google.protobuf.Empty> getUpdateMassagePlanMethod;
    if ((getUpdateMassagePlanMethod = ExternalTreatServiceGrpc.getUpdateMassagePlanMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getUpdateMassagePlanMethod = ExternalTreatServiceGrpc.getUpdateMassagePlanMethod) == null) {
          ExternalTreatServiceGrpc.getUpdateMassagePlanMethod = getUpdateMassagePlanMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMassagePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("UpdateMassagePlan"))
              .build();
        }
      }
    }
    return getUpdateMassagePlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest,
      backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest> getCreatePotPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreatePotPlan",
      requestType = backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest.class,
      responseType = backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest,
      backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest> getCreatePotPlanMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest, backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest> getCreatePotPlanMethod;
    if ((getCreatePotPlanMethod = ExternalTreatServiceGrpc.getCreatePotPlanMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getCreatePotPlanMethod = ExternalTreatServiceGrpc.getCreatePotPlanMethod) == null) {
          ExternalTreatServiceGrpc.getCreatePotPlanMethod = getCreatePotPlanMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest, backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreatePotPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("CreatePotPlan"))
              .build();
        }
      }
    }
    return getCreatePotPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest,
      com.google.protobuf.Empty> getUpdatePotPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePotPlan",
      requestType = backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest,
      com.google.protobuf.Empty> getUpdatePotPlanMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest, com.google.protobuf.Empty> getUpdatePotPlanMethod;
    if ((getUpdatePotPlanMethod = ExternalTreatServiceGrpc.getUpdatePotPlanMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getUpdatePotPlanMethod = ExternalTreatServiceGrpc.getUpdatePotPlanMethod) == null) {
          ExternalTreatServiceGrpc.getUpdatePotPlanMethod = getUpdatePotPlanMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePotPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("UpdatePotPlan"))
              .build();
        }
      }
    }
    return getUpdatePotPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest,
      backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest> getCreateMoxibustionPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateMoxibustionPlan",
      requestType = backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest.class,
      responseType = backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest,
      backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest> getCreateMoxibustionPlanMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest, backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest> getCreateMoxibustionPlanMethod;
    if ((getCreateMoxibustionPlanMethod = ExternalTreatServiceGrpc.getCreateMoxibustionPlanMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getCreateMoxibustionPlanMethod = ExternalTreatServiceGrpc.getCreateMoxibustionPlanMethod) == null) {
          ExternalTreatServiceGrpc.getCreateMoxibustionPlanMethod = getCreateMoxibustionPlanMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest, backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateMoxibustionPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("CreateMoxibustionPlan"))
              .build();
        }
      }
    }
    return getCreateMoxibustionPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest,
      com.google.protobuf.Empty> getUpdateMoxibustionPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateMoxibustionPlan",
      requestType = backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest,
      com.google.protobuf.Empty> getUpdateMoxibustionPlanMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest, com.google.protobuf.Empty> getUpdateMoxibustionPlanMethod;
    if ((getUpdateMoxibustionPlanMethod = ExternalTreatServiceGrpc.getUpdateMoxibustionPlanMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getUpdateMoxibustionPlanMethod = ExternalTreatServiceGrpc.getUpdateMoxibustionPlanMethod) == null) {
          ExternalTreatServiceGrpc.getUpdateMoxibustionPlanMethod = getUpdateMoxibustionPlanMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateMoxibustionPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("UpdateMoxibustionPlan"))
              .build();
        }
      }
    }
    return getUpdateMoxibustionPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.GetRequest,
      backend.external_treat.ExternalTreatOuterClass.GetResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = backend.external_treat.ExternalTreatOuterClass.GetRequest.class,
      responseType = backend.external_treat.ExternalTreatOuterClass.GetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.GetRequest,
      backend.external_treat.ExternalTreatOuterClass.GetResponse> getGetMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.GetRequest, backend.external_treat.ExternalTreatOuterClass.GetResponse> getGetMethod;
    if ((getGetMethod = ExternalTreatServiceGrpc.getGetMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getGetMethod = ExternalTreatServiceGrpc.getGetMethod) == null) {
          ExternalTreatServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.GetRequest, backend.external_treat.ExternalTreatOuterClass.GetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.GetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.ListRequest,
      backend.external_treat.ExternalTreatOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = backend.external_treat.ExternalTreatOuterClass.ListRequest.class,
      responseType = backend.external_treat.ExternalTreatOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.ListRequest,
      backend.external_treat.ExternalTreatOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.ListRequest, backend.external_treat.ExternalTreatOuterClass.ListResponse> getListMethod;
    if ((getListMethod = ExternalTreatServiceGrpc.getListMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getListMethod = ExternalTreatServiceGrpc.getListMethod) == null) {
          ExternalTreatServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.ListRequest, backend.external_treat.ExternalTreatOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest,
      com.google.protobuf.Empty> getDeletePlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePlan",
      requestType = backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest,
      com.google.protobuf.Empty> getDeletePlanMethod() {
    io.grpc.MethodDescriptor<backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest, com.google.protobuf.Empty> getDeletePlanMethod;
    if ((getDeletePlanMethod = ExternalTreatServiceGrpc.getDeletePlanMethod) == null) {
      synchronized (ExternalTreatServiceGrpc.class) {
        if ((getDeletePlanMethod = ExternalTreatServiceGrpc.getDeletePlanMethod) == null) {
          ExternalTreatServiceGrpc.getDeletePlanMethod = getDeletePlanMethod =
              io.grpc.MethodDescriptor.<backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatServiceMethodDescriptorSupplier("DeletePlan"))
              .build();
        }
      }
    }
    return getDeletePlanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatServiceStub>() {
        @java.lang.Override
        public ExternalTreatServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建推拿外治方案
     * </pre>
     */
    public void createMassagePlan(backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMassagePlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新推拿外治方案
     * </pre>
     */
    public void updateMassagePlan(backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMassagePlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建罐外治方案
     * </pre>
     */
    public void createPotPlan(backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePotPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新罐外治方案
     * </pre>
     */
    public void updatePotPlan(backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePotPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建灸外治方案
     * </pre>
     */
    public void createMoxibustionPlan(backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMoxibustionPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新灸外治方案
     * </pre>
     */
    public void updateMoxibustionPlan(backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMoxibustionPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public void get(backend.external_treat.ExternalTreatOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.GetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(backend.external_treat.ExternalTreatOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void deletePlan(backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePlanMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMassagePlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest,
                backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest>(
                  this, METHODID_CREATE_MASSAGE_PLAN)))
          .addMethod(
            getUpdateMassagePlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_MASSAGE_PLAN)))
          .addMethod(
            getCreatePotPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest,
                backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest>(
                  this, METHODID_CREATE_POT_PLAN)))
          .addMethod(
            getUpdatePotPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_POT_PLAN)))
          .addMethod(
            getCreateMoxibustionPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest,
                backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest>(
                  this, METHODID_CREATE_MOXIBUSTION_PLAN)))
          .addMethod(
            getUpdateMoxibustionPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_MOXIBUSTION_PLAN)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.GetRequest,
                backend.external_treat.ExternalTreatOuterClass.GetResponse>(
                  this, METHODID_GET)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.ListRequest,
                backend.external_treat.ExternalTreatOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getDeletePlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PLAN)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatServiceStub> {
    private ExternalTreatServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建推拿外治方案
     * </pre>
     */
    public void createMassagePlan(backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMassagePlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新推拿外治方案
     * </pre>
     */
    public void updateMassagePlan(backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMassagePlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建罐外治方案
     * </pre>
     */
    public void createPotPlan(backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePotPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新罐外治方案
     * </pre>
     */
    public void updatePotPlan(backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePotPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建灸外治方案
     * </pre>
     */
    public void createMoxibustionPlan(backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMoxibustionPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新灸外治方案
     * </pre>
     */
    public void updateMoxibustionPlan(backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMoxibustionPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public void get(backend.external_treat.ExternalTreatOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.GetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(backend.external_treat.ExternalTreatOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void deletePlan(backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePlanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatServiceBlockingStub> {
    private ExternalTreatServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建推拿外治方案
     * </pre>
     */
    public backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest createMassagePlan(backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMassagePlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新推拿外治方案
     * </pre>
     */
    public com.google.protobuf.Empty updateMassagePlan(backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMassagePlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建罐外治方案
     * </pre>
     */
    public backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest createPotPlan(backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePotPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新罐外治方案
     * </pre>
     */
    public com.google.protobuf.Empty updatePotPlan(backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePotPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建灸外治方案
     * </pre>
     */
    public backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest createMoxibustionPlan(backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMoxibustionPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新灸外治方案
     * </pre>
     */
    public com.google.protobuf.Empty updateMoxibustionPlan(backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMoxibustionPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public backend.external_treat.ExternalTreatOuterClass.GetResponse get(backend.external_treat.ExternalTreatOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public backend.external_treat.ExternalTreatOuterClass.ListResponse list(backend.external_treat.ExternalTreatOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.protobuf.Empty deletePlan(backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePlanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatServiceFutureStub> {
    private ExternalTreatServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建推拿外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest> createMassagePlan(
        backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMassagePlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新推拿外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateMassagePlan(
        backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMassagePlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建罐外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest> createPotPlan(
        backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePotPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新罐外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updatePotPlan(
        backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePotPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建灸外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest> createMoxibustionPlan(
        backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMoxibustionPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新灸外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateMoxibustionPlan(
        backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMoxibustionPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取方案详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<backend.external_treat.ExternalTreatOuterClass.GetResponse> get(
        backend.external_treat.ExternalTreatOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<backend.external_treat.ExternalTreatOuterClass.ListResponse> list(
        backend.external_treat.ExternalTreatOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePlan(
        backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePlanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_MASSAGE_PLAN = 0;
  private static final int METHODID_UPDATE_MASSAGE_PLAN = 1;
  private static final int METHODID_CREATE_POT_PLAN = 2;
  private static final int METHODID_UPDATE_POT_PLAN = 3;
  private static final int METHODID_CREATE_MOXIBUSTION_PLAN = 4;
  private static final int METHODID_UPDATE_MOXIBUSTION_PLAN = 5;
  private static final int METHODID_GET = 6;
  private static final int METHODID_LIST = 7;
  private static final int METHODID_DELETE_PLAN = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_MASSAGE_PLAN:
          serviceImpl.createMassagePlan((backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest) request,
              (io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreateMassagePlanRequest>) responseObserver);
          break;
        case METHODID_UPDATE_MASSAGE_PLAN:
          serviceImpl.updateMassagePlan((backend.external_treat.ExternalTreatOuterClass.UpdateMassagePlanRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_POT_PLAN:
          serviceImpl.createPotPlan((backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest) request,
              (io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreatePotPlanRequest>) responseObserver);
          break;
        case METHODID_UPDATE_POT_PLAN:
          serviceImpl.updatePotPlan((backend.external_treat.ExternalTreatOuterClass.UpdatePotPlanRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_MOXIBUSTION_PLAN:
          serviceImpl.createMoxibustionPlan((backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest) request,
              (io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.CreateMoxibustionPlanRequest>) responseObserver);
          break;
        case METHODID_UPDATE_MOXIBUSTION_PLAN:
          serviceImpl.updateMoxibustionPlan((backend.external_treat.ExternalTreatOuterClass.UpdateMoxibustionPlanRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((backend.external_treat.ExternalTreatOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.GetResponse>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((backend.external_treat.ExternalTreatOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<backend.external_treat.ExternalTreatOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_DELETE_PLAN:
          serviceImpl.deletePlan((backend.external_treat.ExternalTreatOuterClass.DeletePlanRequest) request,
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

  private static abstract class ExternalTreatServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return backend.external_treat.ExternalTreatOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatService");
    }
  }

  private static final class ExternalTreatServiceFileDescriptorSupplier
      extends ExternalTreatServiceBaseDescriptorSupplier {
    ExternalTreatServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatServiceMethodDescriptorSupplier
      extends ExternalTreatServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatServiceFileDescriptorSupplier())
              .addMethod(getCreateMassagePlanMethod())
              .addMethod(getUpdateMassagePlanMethod())
              .addMethod(getCreatePotPlanMethod())
              .addMethod(getUpdatePotPlanMethod())
              .addMethod(getCreateMoxibustionPlanMethod())
              .addMethod(getUpdateMoxibustionPlanMethod())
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
