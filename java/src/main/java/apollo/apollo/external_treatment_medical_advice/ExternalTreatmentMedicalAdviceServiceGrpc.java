package apollo.external_treatment_medical_advice;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_treatment_medical_advice/external_treatment_medical_advice.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentMedicalAdviceServiceGrpc {

  private ExternalTreatmentMedicalAdviceServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.class,
      responseType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (ExternalTreatmentMedicalAdviceServiceGrpc.class) {
        if ((getCreateUpdateMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
          ExternalTreatmentMedicalAdviceServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentMedicalAdviceServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getDeleteMethod) == null) {
      synchronized (ExternalTreatmentMedicalAdviceServiceGrpc.class) {
        if ((getDeleteMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getDeleteMethod) == null) {
          ExternalTreatmentMedicalAdviceServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentMedicalAdviceServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest.class,
      responseType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> getGetMethod;
    if ((getGetMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getGetMethod) == null) {
      synchronized (ExternalTreatmentMedicalAdviceServiceGrpc.class) {
        if ((getGetMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getGetMethod) == null) {
          ExternalTreatmentMedicalAdviceServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentMedicalAdviceServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse> getGetPlansMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlans",
      requestType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest.class,
      responseType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse> getGetPlansMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse> getGetPlansMethod;
    if ((getGetPlansMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getGetPlansMethod) == null) {
      synchronized (ExternalTreatmentMedicalAdviceServiceGrpc.class) {
        if ((getGetPlansMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getGetPlansMethod) == null) {
          ExternalTreatmentMedicalAdviceServiceGrpc.getGetPlansMethod = getGetPlansMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlans"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentMedicalAdviceServiceMethodDescriptorSupplier("GetPlans"))
              .build();
        }
      }
    }
    return getGetPlansMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse> getSearchPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SearchPlan",
      requestType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest.class,
      responseType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse> getSearchPlanMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse> getSearchPlanMethod;
    if ((getSearchPlanMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getSearchPlanMethod) == null) {
      synchronized (ExternalTreatmentMedicalAdviceServiceGrpc.class) {
        if ((getSearchPlanMethod = ExternalTreatmentMedicalAdviceServiceGrpc.getSearchPlanMethod) == null) {
          ExternalTreatmentMedicalAdviceServiceGrpc.getSearchPlanMethod = getSearchPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SearchPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentMedicalAdviceServiceMethodDescriptorSupplier("SearchPlan"))
              .build();
        }
      }
    }
    return getSearchPlanMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentMedicalAdviceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentMedicalAdviceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentMedicalAdviceServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentMedicalAdviceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentMedicalAdviceServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentMedicalAdviceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentMedicalAdviceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentMedicalAdviceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentMedicalAdviceServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentMedicalAdviceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentMedicalAdviceServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentMedicalAdviceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentMedicalAdviceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentMedicalAdviceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentMedicalAdviceServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentMedicalAdviceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentMedicalAdviceServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentMedicalAdviceServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentMedicalAdviceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void delete(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public void get(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public void getPlans(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlansMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void searchPlan(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchPlanMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail,
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest,
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail>(
                  this, METHODID_GET)))
          .addMethod(
            getGetPlansMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest,
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse>(
                  this, METHODID_GET_PLANS)))
          .addMethod(
            getSearchPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest,
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse>(
                  this, METHODID_SEARCH_PLAN)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentMedicalAdviceServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentMedicalAdviceServiceStub> {
    private ExternalTreatmentMedicalAdviceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentMedicalAdviceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentMedicalAdviceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void delete(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public void get(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public void getPlans(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlansMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void searchPlan(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchPlanMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentMedicalAdviceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentMedicalAdviceServiceBlockingStub> {
    private ExternalTreatmentMedicalAdviceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentMedicalAdviceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentMedicalAdviceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse createUpdate(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail get(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse getPlans(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlansMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse searchPlan(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchPlanMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentMedicalAdviceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentMedicalAdviceServiceFutureStub> {
    private ExternalTreatmentMedicalAdviceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentMedicalAdviceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentMedicalAdviceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse> createUpdate(
        apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> get(
        apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse> getPlans(
        apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlansMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse> searchPlan(
        apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchPlanMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;
  private static final int METHODID_DELETE = 1;
  private static final int METHODID_GET = 2;
  private static final int METHODID_GET_PLANS = 3;
  private static final int METHODID_SEARCH_PLAN = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentMedicalAdviceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentMedicalAdviceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.CreateUpdateResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail>) responseObserver);
          break;
        case METHODID_GET_PLANS:
          serviceImpl.getPlans((apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.GetPlansResponse>) responseObserver);
          break;
        case METHODID_SEARCH_PLAN:
          serviceImpl.searchPlan((apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.SearchPlanResponse>) responseObserver);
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

  private static abstract class ExternalTreatmentMedicalAdviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentMedicalAdviceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentMedicalAdviceService");
    }
  }

  private static final class ExternalTreatmentMedicalAdviceServiceFileDescriptorSupplier
      extends ExternalTreatmentMedicalAdviceServiceBaseDescriptorSupplier {
    ExternalTreatmentMedicalAdviceServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentMedicalAdviceServiceMethodDescriptorSupplier
      extends ExternalTreatmentMedicalAdviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentMedicalAdviceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentMedicalAdviceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentMedicalAdviceServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getGetMethod())
              .addMethod(getGetPlansMethod())
              .addMethod(getSearchPlanMethod())
              .build();
        }
      }
    }
    return result;
  }
}
