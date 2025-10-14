package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/medicaladvice/MedicalAdviceService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalAdviceServiceGrpc {

  private MedicalAdviceServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.MedicalAdviceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail,
      thallo.ThalloMedicalAdvice.CreateUpdateResponse> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail.class,
      responseType = thallo.ThalloMedicalAdvice.CreateUpdateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail,
      thallo.ThalloMedicalAdvice.CreateUpdateResponse> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail, thallo.ThalloMedicalAdvice.CreateUpdateResponse> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = MedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (MedicalAdviceServiceGrpc.class) {
        if ((getCreateUpdateMethod = MedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
          MedicalAdviceServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail, thallo.ThalloMedicalAdvice.CreateUpdateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.CreateUpdateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalAdviceServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = thallo.ThalloMedicalAdvice.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = MedicalAdviceServiceGrpc.getDeleteMethod) == null) {
      synchronized (MedicalAdviceServiceGrpc.class) {
        if ((getDeleteMethod = MedicalAdviceServiceGrpc.getDeleteMethod) == null) {
          MedicalAdviceServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalAdviceServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.GetRequest,
      thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = thallo.ThalloMedicalAdvice.GetRequest.class,
      responseType = thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.GetRequest,
      thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail> getGetMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.GetRequest, thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail> getGetMethod;
    if ((getGetMethod = MedicalAdviceServiceGrpc.getGetMethod) == null) {
      synchronized (MedicalAdviceServiceGrpc.class) {
        if ((getGetMethod = MedicalAdviceServiceGrpc.getGetMethod) == null) {
          MedicalAdviceServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.GetRequest, thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalAdviceServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.GetPlansRequest,
      thallo.ThalloMedicalAdvice.GetPlansResponse> getGetPlansMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlans",
      requestType = thallo.ThalloMedicalAdvice.GetPlansRequest.class,
      responseType = thallo.ThalloMedicalAdvice.GetPlansResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.GetPlansRequest,
      thallo.ThalloMedicalAdvice.GetPlansResponse> getGetPlansMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.GetPlansRequest, thallo.ThalloMedicalAdvice.GetPlansResponse> getGetPlansMethod;
    if ((getGetPlansMethod = MedicalAdviceServiceGrpc.getGetPlansMethod) == null) {
      synchronized (MedicalAdviceServiceGrpc.class) {
        if ((getGetPlansMethod = MedicalAdviceServiceGrpc.getGetPlansMethod) == null) {
          MedicalAdviceServiceGrpc.getGetPlansMethod = getGetPlansMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.GetPlansRequest, thallo.ThalloMedicalAdvice.GetPlansResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlans"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.GetPlansRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.GetPlansResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalAdviceServiceMethodDescriptorSupplier("GetPlans"))
              .build();
        }
      }
    }
    return getGetPlansMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest,
      thallo.ThalloMedicalAdvice.SearchPlanResponse> getSearchPlanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SearchPlan",
      requestType = thallo.ThalloMedicalAdvice.SearchPlanRequest.class,
      responseType = thallo.ThalloMedicalAdvice.SearchPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest,
      thallo.ThalloMedicalAdvice.SearchPlanResponse> getSearchPlanMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest, thallo.ThalloMedicalAdvice.SearchPlanResponse> getSearchPlanMethod;
    if ((getSearchPlanMethod = MedicalAdviceServiceGrpc.getSearchPlanMethod) == null) {
      synchronized (MedicalAdviceServiceGrpc.class) {
        if ((getSearchPlanMethod = MedicalAdviceServiceGrpc.getSearchPlanMethod) == null) {
          MedicalAdviceServiceGrpc.getSearchPlanMethod = getSearchPlanMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.SearchPlanRequest, thallo.ThalloMedicalAdvice.SearchPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SearchPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.SearchPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.SearchPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalAdviceServiceMethodDescriptorSupplier("SearchPlan"))
              .build();
        }
      }
    }
    return getSearchPlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest,
      thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse> getGetExternalTreatExecPlanListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetExternalTreatExecPlanList",
      requestType = thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest.class,
      responseType = thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest,
      thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse> getGetExternalTreatExecPlanListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest, thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse> getGetExternalTreatExecPlanListMethod;
    if ((getGetExternalTreatExecPlanListMethod = MedicalAdviceServiceGrpc.getGetExternalTreatExecPlanListMethod) == null) {
      synchronized (MedicalAdviceServiceGrpc.class) {
        if ((getGetExternalTreatExecPlanListMethod = MedicalAdviceServiceGrpc.getGetExternalTreatExecPlanListMethod) == null) {
          MedicalAdviceServiceGrpc.getGetExternalTreatExecPlanListMethod = getGetExternalTreatExecPlanListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest, thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetExternalTreatExecPlanList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalAdviceServiceMethodDescriptorSupplier("GetExternalTreatExecPlanList"))
              .build();
        }
      }
    }
    return getGetExternalTreatExecPlanListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.CalculatePriceRequest,
      thallo.ThalloMedicalAdvice.CalculatePriceResponse> getCalculatePriceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CalculatePrice",
      requestType = thallo.ThalloMedicalAdvice.CalculatePriceRequest.class,
      responseType = thallo.ThalloMedicalAdvice.CalculatePriceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.CalculatePriceRequest,
      thallo.ThalloMedicalAdvice.CalculatePriceResponse> getCalculatePriceMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.CalculatePriceRequest, thallo.ThalloMedicalAdvice.CalculatePriceResponse> getCalculatePriceMethod;
    if ((getCalculatePriceMethod = MedicalAdviceServiceGrpc.getCalculatePriceMethod) == null) {
      synchronized (MedicalAdviceServiceGrpc.class) {
        if ((getCalculatePriceMethod = MedicalAdviceServiceGrpc.getCalculatePriceMethod) == null) {
          MedicalAdviceServiceGrpc.getCalculatePriceMethod = getCalculatePriceMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.CalculatePriceRequest, thallo.ThalloMedicalAdvice.CalculatePriceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CalculatePrice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.CalculatePriceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.CalculatePriceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalAdviceServiceMethodDescriptorSupplier("CalculatePrice"))
              .build();
        }
      }
    }
    return getCalculatePriceMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalAdviceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalAdviceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalAdviceServiceStub>() {
        @java.lang.Override
        public MedicalAdviceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalAdviceServiceStub(channel, callOptions);
        }
      };
    return MedicalAdviceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalAdviceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalAdviceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalAdviceServiceBlockingStub>() {
        @java.lang.Override
        public MedicalAdviceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalAdviceServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalAdviceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalAdviceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalAdviceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalAdviceServiceFutureStub>() {
        @java.lang.Override
        public MedicalAdviceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalAdviceServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalAdviceServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalAdviceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public void createUpdate(thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void delete(thallo.ThalloMedicalAdvice.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public void get(thallo.ThalloMedicalAdvice.GetRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public void getPlans(thallo.ThalloMedicalAdvice.GetPlansRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.GetPlansResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlansMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void searchPlan(thallo.ThalloMedicalAdvice.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchPlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取執行方案列表
     * </pre>
     */
    public void getExternalTreatExecPlanList(thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetExternalTreatExecPlanListMethod(), responseObserver);
    }

    /**
     * <pre>
     *计算价格
     * </pre>
     */
    public void calculatePrice(thallo.ThalloMedicalAdvice.CalculatePriceRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CalculatePriceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCalculatePriceMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail,
                thallo.ThalloMedicalAdvice.CreateUpdateResponse>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.GetRequest,
                thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail>(
                  this, METHODID_GET)))
          .addMethod(
            getGetPlansMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.GetPlansRequest,
                thallo.ThalloMedicalAdvice.GetPlansResponse>(
                  this, METHODID_GET_PLANS)))
          .addMethod(
            getSearchPlanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.SearchPlanRequest,
                thallo.ThalloMedicalAdvice.SearchPlanResponse>(
                  this, METHODID_SEARCH_PLAN)))
          .addMethod(
            getGetExternalTreatExecPlanListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest,
                thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse>(
                  this, METHODID_GET_EXTERNAL_TREAT_EXEC_PLAN_LIST)))
          .addMethod(
            getCalculatePriceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.CalculatePriceRequest,
                thallo.ThalloMedicalAdvice.CalculatePriceResponse>(
                  this, METHODID_CALCULATE_PRICE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalAdviceServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalAdviceServiceStub> {
    private MedicalAdviceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalAdviceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalAdviceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public void createUpdate(thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CreateUpdateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void delete(thallo.ThalloMedicalAdvice.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public void get(thallo.ThalloMedicalAdvice.GetRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public void getPlans(thallo.ThalloMedicalAdvice.GetPlansRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.GetPlansResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlansMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void searchPlan(thallo.ThalloMedicalAdvice.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchPlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取執行方案列表
     * </pre>
     */
    public void getExternalTreatExecPlanList(thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetExternalTreatExecPlanListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *计算价格
     * </pre>
     */
    public void calculatePrice(thallo.ThalloMedicalAdvice.CalculatePriceRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CalculatePriceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCalculatePriceMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalAdviceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalAdviceServiceBlockingStub> {
    private MedicalAdviceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalAdviceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalAdviceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.CreateUpdateResponse createUpdate(thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.protobuf.Empty delete(thallo.ThalloMedicalAdvice.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail get(thallo.ThalloMedicalAdvice.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.GetPlansResponse getPlans(thallo.ThalloMedicalAdvice.GetPlansRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlansMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.SearchPlanResponse searchPlan(thallo.ThalloMedicalAdvice.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchPlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取執行方案列表
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse getExternalTreatExecPlanList(thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetExternalTreatExecPlanListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *计算价格
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.CalculatePriceResponse calculatePrice(thallo.ThalloMedicalAdvice.CalculatePriceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCalculatePriceMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalAdviceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalAdviceServiceFutureStub> {
    private MedicalAdviceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalAdviceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalAdviceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 保存外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.CreateUpdateResponse> createUpdate(
        thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        thallo.ThalloMedicalAdvice.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail> get(
        thallo.ThalloMedicalAdvice.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取可执行的方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.GetPlansResponse> getPlans(
        thallo.ThalloMedicalAdvice.GetPlansRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlansMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.SearchPlanResponse> searchPlan(
        thallo.ThalloMedicalAdvice.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchPlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取執行方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse> getExternalTreatExecPlanList(
        thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetExternalTreatExecPlanListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *计算价格
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.CalculatePriceResponse> calculatePrice(
        thallo.ThalloMedicalAdvice.CalculatePriceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCalculatePriceMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;
  private static final int METHODID_DELETE = 1;
  private static final int METHODID_GET = 2;
  private static final int METHODID_GET_PLANS = 3;
  private static final int METHODID_SEARCH_PLAN = 4;
  private static final int METHODID_GET_EXTERNAL_TREAT_EXEC_PLAN_LIST = 5;
  private static final int METHODID_CALCULATE_PRICE = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalAdviceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalAdviceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CreateUpdateResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((thallo.ThalloMedicalAdvice.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((thallo.ThalloMedicalAdvice.GetRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.ExternalTreatmentMedicalAdviceDetail>) responseObserver);
          break;
        case METHODID_GET_PLANS:
          serviceImpl.getPlans((thallo.ThalloMedicalAdvice.GetPlansRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.GetPlansResponse>) responseObserver);
          break;
        case METHODID_SEARCH_PLAN:
          serviceImpl.searchPlan((thallo.ThalloMedicalAdvice.SearchPlanRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse>) responseObserver);
          break;
        case METHODID_GET_EXTERNAL_TREAT_EXEC_PLAN_LIST:
          serviceImpl.getExternalTreatExecPlanList((thallo.ThalloMedicalAdvice.ExternalTreatExecPlanRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.GetExternalTreatExecPlanResponse>) responseObserver);
          break;
        case METHODID_CALCULATE_PRICE:
          serviceImpl.calculatePrice((thallo.ThalloMedicalAdvice.CalculatePriceRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.CalculatePriceResponse>) responseObserver);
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

  private static abstract class MedicalAdviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalAdviceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloMedicalAdvice.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalAdviceService");
    }
  }

  private static final class MedicalAdviceServiceFileDescriptorSupplier
      extends MedicalAdviceServiceBaseDescriptorSupplier {
    MedicalAdviceServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalAdviceServiceMethodDescriptorSupplier
      extends MedicalAdviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalAdviceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalAdviceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalAdviceServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getGetMethod())
              .addMethod(getGetPlansMethod())
              .addMethod(getSearchPlanMethod())
              .addMethod(getGetExternalTreatExecPlanListMethod())
              .addMethod(getCalculatePriceMethod())
              .build();
        }
      }
    }
    return result;
  }
}
