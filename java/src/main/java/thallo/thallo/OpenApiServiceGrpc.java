package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/openapi/openApi.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OpenApiServiceGrpc {

  private OpenApiServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.OpenApiService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getExternalTreatmentPlanTypeGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanTypeGet",
      requestType = com.google.protobuf.Empty.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getExternalTreatmentPlanTypeGetMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getExternalTreatmentPlanTypeGetMethod;
    if ((getExternalTreatmentPlanTypeGetMethod = OpenApiServiceGrpc.getExternalTreatmentPlanTypeGetMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentPlanTypeGetMethod = OpenApiServiceGrpc.getExternalTreatmentPlanTypeGetMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentPlanTypeGetMethod = getExternalTreatmentPlanTypeGetMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanTypeGet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentPlanTypeGet"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanTypeGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest,
      thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> getExternalTreatmentPlanListByTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanListByType",
      requestType = thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest.class,
      responseType = thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest,
      thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> getExternalTreatmentPlanListByTypeMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest, thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> getExternalTreatmentPlanListByTypeMethod;
    if ((getExternalTreatmentPlanListByTypeMethod = OpenApiServiceGrpc.getExternalTreatmentPlanListByTypeMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentPlanListByTypeMethod = OpenApiServiceGrpc.getExternalTreatmentPlanListByTypeMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentPlanListByTypeMethod = getExternalTreatmentPlanListByTypeMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest, thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanListByType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentPlanListByType"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanListByTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest,
      com.google.protobuf.Empty> getAuthExternalTreatmentPlanTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AuthExternalTreatmentPlanType",
      requestType = thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest,
      com.google.protobuf.Empty> getAuthExternalTreatmentPlanTypeMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest, com.google.protobuf.Empty> getAuthExternalTreatmentPlanTypeMethod;
    if ((getAuthExternalTreatmentPlanTypeMethod = OpenApiServiceGrpc.getAuthExternalTreatmentPlanTypeMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getAuthExternalTreatmentPlanTypeMethod = OpenApiServiceGrpc.getAuthExternalTreatmentPlanTypeMethod) == null) {
          OpenApiServiceGrpc.getAuthExternalTreatmentPlanTypeMethod = getAuthExternalTreatmentPlanTypeMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AuthExternalTreatmentPlanType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("AuthExternalTreatmentPlanType"))
              .build();
        }
      }
    }
    return getAuthExternalTreatmentPlanTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest,
      thallo.ThalloMedicalAdvice.SearchPlanResponse> getExternalTreatmentPlanMechanismMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanMechanism",
      requestType = thallo.ThalloMedicalAdvice.SearchPlanRequest.class,
      responseType = thallo.ThalloMedicalAdvice.SearchPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest,
      thallo.ThalloMedicalAdvice.SearchPlanResponse> getExternalTreatmentPlanMechanismMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloMedicalAdvice.SearchPlanRequest, thallo.ThalloMedicalAdvice.SearchPlanResponse> getExternalTreatmentPlanMechanismMethod;
    if ((getExternalTreatmentPlanMechanismMethod = OpenApiServiceGrpc.getExternalTreatmentPlanMechanismMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentPlanMechanismMethod = OpenApiServiceGrpc.getExternalTreatmentPlanMechanismMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentPlanMechanismMethod = getExternalTreatmentPlanMechanismMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloMedicalAdvice.SearchPlanRequest, thallo.ThalloMedicalAdvice.SearchPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanMechanism"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.SearchPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloMedicalAdvice.SearchPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentPlanMechanism"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanMechanismMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanList",
      requestType = thallo.ThalloExternalTreatmentPlan.ListPlanRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanListMethod;
    if ((getExternalTreatmentPlanListMethod = OpenApiServiceGrpc.getExternalTreatmentPlanListMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentPlanListMethod = OpenApiServiceGrpc.getExternalTreatmentPlanListMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentPlanListMethod = getExternalTreatmentPlanListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ListPlanRequest, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentPlanList"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanInfo",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanInfoMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getExternalTreatmentPlanInfoMethod;
    if ((getExternalTreatmentPlanInfoMethod = OpenApiServiceGrpc.getExternalTreatmentPlanInfoMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentPlanInfoMethod = OpenApiServiceGrpc.getExternalTreatmentPlanInfoMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentPlanInfoMethod = getExternalTreatmentPlanInfoMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentPlanInfo"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getExternalTreatmentPlanCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanCreate",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getExternalTreatmentPlanCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getExternalTreatmentPlanCreateMethod;
    if ((getExternalTreatmentPlanCreateMethod = OpenApiServiceGrpc.getExternalTreatmentPlanCreateMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentPlanCreateMethod = OpenApiServiceGrpc.getExternalTreatmentPlanCreateMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentPlanCreateMethod = getExternalTreatmentPlanCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentPlanCreate"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq,
      com.google.protobuf.Empty> getExternalTreatmentPlanCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentPlanCancel",
      requestType = thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq,
      com.google.protobuf.Empty> getExternalTreatmentPlanCancelMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq, com.google.protobuf.Empty> getExternalTreatmentPlanCancelMethod;
    if ((getExternalTreatmentPlanCancelMethod = OpenApiServiceGrpc.getExternalTreatmentPlanCancelMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentPlanCancelMethod = OpenApiServiceGrpc.getExternalTreatmentPlanCancelMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentPlanCancelMethod = getExternalTreatmentPlanCancelMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentPlanCancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentPlanCancel"))
              .build();
        }
      }
    }
    return getExternalTreatmentPlanCancelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderCreateRequest,
      thallo.ThalloOrderService.ExternalTreatmentOrder> getExternalTreatmentExecPlanCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentExecPlanCreate",
      requestType = thallo.ThalloOrderService.OrderCreateRequest.class,
      responseType = thallo.ThalloOrderService.ExternalTreatmentOrder.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderCreateRequest,
      thallo.ThalloOrderService.ExternalTreatmentOrder> getExternalTreatmentExecPlanCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderCreateRequest, thallo.ThalloOrderService.ExternalTreatmentOrder> getExternalTreatmentExecPlanCreateMethod;
    if ((getExternalTreatmentExecPlanCreateMethod = OpenApiServiceGrpc.getExternalTreatmentExecPlanCreateMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentExecPlanCreateMethod = OpenApiServiceGrpc.getExternalTreatmentExecPlanCreateMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentExecPlanCreateMethod = getExternalTreatmentExecPlanCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderCreateRequest, thallo.ThalloOrderService.ExternalTreatmentOrder>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentExecPlanCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderCreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.ExternalTreatmentOrder.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentExecPlanCreate"))
              .build();
        }
      }
    }
    return getExternalTreatmentExecPlanCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest,
      com.google.protobuf.Empty> getExternalTreatmentExecPlanCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExternalTreatmentExecPlanCancel",
      requestType = thallo.ThalloOrderService.InvalidRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest,
      com.google.protobuf.Empty> getExternalTreatmentExecPlanCancelMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest, com.google.protobuf.Empty> getExternalTreatmentExecPlanCancelMethod;
    if ((getExternalTreatmentExecPlanCancelMethod = OpenApiServiceGrpc.getExternalTreatmentExecPlanCancelMethod) == null) {
      synchronized (OpenApiServiceGrpc.class) {
        if ((getExternalTreatmentExecPlanCancelMethod = OpenApiServiceGrpc.getExternalTreatmentExecPlanCancelMethod) == null) {
          OpenApiServiceGrpc.getExternalTreatmentExecPlanCancelMethod = getExternalTreatmentExecPlanCancelMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.InvalidRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExternalTreatmentExecPlanCancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.InvalidRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OpenApiServiceMethodDescriptorSupplier("ExternalTreatmentExecPlanCancel"))
              .build();
        }
      }
    }
    return getExternalTreatmentExecPlanCancelMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OpenApiServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenApiServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenApiServiceStub>() {
        @java.lang.Override
        public OpenApiServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenApiServiceStub(channel, callOptions);
        }
      };
    return OpenApiServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OpenApiServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenApiServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenApiServiceBlockingStub>() {
        @java.lang.Override
        public OpenApiServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenApiServiceBlockingStub(channel, callOptions);
        }
      };
    return OpenApiServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OpenApiServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenApiServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenApiServiceFutureStub>() {
        @java.lang.Override
        public OpenApiServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenApiServiceFutureStub(channel, callOptions);
        }
      };
    return OpenApiServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class OpenApiServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *获取全部外治类型
     * </pre>
     */
    public void externalTreatmentPlanTypeGet(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanTypeGetMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public void externalTreatmentPlanListByType(thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanListByTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     *机构授权外治类型
     * </pre>
     */
    public void authExternalTreatmentPlanType(thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthExternalTreatmentPlanTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public void externalTreatmentPlanMechanism(thallo.ThalloMedicalAdvice.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanMechanismMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void externalTreatmentPlanList(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanListMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public void externalTreatmentPlanInfo(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public void externalTreatmentPlanCreate(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public void externalTreatmentPlanCancel(thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentPlanCancelMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public void externalTreatmentExecPlanCreate(thallo.ThalloOrderService.OrderCreateRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ExternalTreatmentOrder> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentExecPlanCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public void externalTreatmentExecPlanCancel(thallo.ThalloOrderService.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExternalTreatmentExecPlanCancelMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getExternalTreatmentPlanTypeGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_TYPE_GET)))
          .addMethod(
            getExternalTreatmentPlanListByTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest,
                thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_LIST_BY_TYPE)))
          .addMethod(
            getAuthExternalTreatmentPlanTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_AUTH_EXTERNAL_TREATMENT_PLAN_TYPE)))
          .addMethod(
            getExternalTreatmentPlanMechanismMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloMedicalAdvice.SearchPlanRequest,
                thallo.ThalloMedicalAdvice.SearchPlanResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_MECHANISM)))
          .addMethod(
            getExternalTreatmentPlanListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_LIST)))
          .addMethod(
            getExternalTreatmentPlanInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_INFO)))
          .addMethod(
            getExternalTreatmentPlanCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_CREATE)))
          .addMethod(
            getExternalTreatmentPlanCancelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq,
                com.google.protobuf.Empty>(
                  this, METHODID_EXTERNAL_TREATMENT_PLAN_CANCEL)))
          .addMethod(
            getExternalTreatmentExecPlanCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderCreateRequest,
                thallo.ThalloOrderService.ExternalTreatmentOrder>(
                  this, METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CREATE)))
          .addMethod(
            getExternalTreatmentExecPlanCancelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.InvalidRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CANCEL)))
          .build();
    }
  }

  /**
   */
  public static final class OpenApiServiceStub extends io.grpc.stub.AbstractAsyncStub<OpenApiServiceStub> {
    private OpenApiServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenApiServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenApiServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取全部外治类型
     * </pre>
     */
    public void externalTreatmentPlanTypeGet(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanTypeGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public void externalTreatmentPlanListByType(thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListByTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *机构授权外治类型
     * </pre>
     */
    public void authExternalTreatmentPlanType(thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthExternalTreatmentPlanTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public void externalTreatmentPlanMechanism(thallo.ThalloMedicalAdvice.SearchPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanMechanismMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public void externalTreatmentPlanList(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public void externalTreatmentPlanInfo(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public void externalTreatmentPlanCreate(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public void externalTreatmentPlanCancel(thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCancelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public void externalTreatmentExecPlanCreate(thallo.ThalloOrderService.OrderCreateRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ExternalTreatmentOrder> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentExecPlanCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public void externalTreatmentExecPlanCancel(thallo.ThalloOrderService.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExternalTreatmentExecPlanCancelMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class OpenApiServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<OpenApiServiceBlockingStub> {
    private OpenApiServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenApiServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenApiServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取全部外治类型
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp externalTreatmentPlanTypeGet(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanTypeGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse externalTreatmentPlanListByType(thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanListByTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *机构授权外治类型
     * </pre>
     */
    public com.google.protobuf.Empty authExternalTreatmentPlanType(thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthExternalTreatmentPlanTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public thallo.ThalloMedicalAdvice.SearchPlanResponse externalTreatmentPlanMechanism(thallo.ThalloMedicalAdvice.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanMechanismMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse externalTreatmentPlanList(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse externalTreatmentPlanInfo(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan externalTreatmentPlanCreate(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public com.google.protobuf.Empty externalTreatmentPlanCancel(thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentPlanCancelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public thallo.ThalloOrderService.ExternalTreatmentOrder externalTreatmentExecPlanCreate(thallo.ThalloOrderService.OrderCreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentExecPlanCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public com.google.protobuf.Empty externalTreatmentExecPlanCancel(thallo.ThalloOrderService.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExternalTreatmentExecPlanCancelMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class OpenApiServiceFutureStub extends io.grpc.stub.AbstractFutureStub<OpenApiServiceFutureStub> {
    private OpenApiServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenApiServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenApiServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取全部外治类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> externalTreatmentPlanTypeGet(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanTypeGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据外治类型检索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse> externalTreatmentPlanListByType(
        thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListByTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *机构授权外治类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> authExternalTreatmentPlanType(
        thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthExternalTreatmentPlanTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取机构支持的外治方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloMedicalAdvice.SearchPlanResponse> externalTreatmentPlanMechanism(
        thallo.ThalloMedicalAdvice.SearchPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanMechanismMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> externalTreatmentPlanList(
        thallo.ThalloExternalTreatmentPlan.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取机构支持的外治详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> externalTreatmentPlanInfo(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *创建外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> externalTreatmentPlanCreate(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *停用外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> externalTreatmentPlanCancel(
        thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentPlanCancelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.ExternalTreatmentOrder> externalTreatmentExecPlanCreate(
        thallo.ThalloOrderService.OrderCreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentExecPlanCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 作废外治外治执行记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> externalTreatmentExecPlanCancel(
        thallo.ThalloOrderService.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExternalTreatmentExecPlanCancelMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_TYPE_GET = 0;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_LIST_BY_TYPE = 1;
  private static final int METHODID_AUTH_EXTERNAL_TREATMENT_PLAN_TYPE = 2;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_MECHANISM = 3;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_LIST = 4;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_INFO = 5;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_CREATE = 6;
  private static final int METHODID_EXTERNAL_TREATMENT_PLAN_CANCEL = 7;
  private static final int METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CREATE = 8;
  private static final int METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CANCEL = 9;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OpenApiServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OpenApiServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_EXTERNAL_TREATMENT_PLAN_TYPE_GET:
          serviceImpl.externalTreatmentPlanTypeGet((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_LIST_BY_TYPE:
          serviceImpl.externalTreatmentPlanListByType((thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOpenApi.ExternalTreatmentPlanListByTypeResponse>) responseObserver);
          break;
        case METHODID_AUTH_EXTERNAL_TREATMENT_PLAN_TYPE:
          serviceImpl.authExternalTreatmentPlanType((thallo.ThalloOpenApi.AuthExternalTreatmentPlanTypeRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_MECHANISM:
          serviceImpl.externalTreatmentPlanMechanism((thallo.ThalloMedicalAdvice.SearchPlanRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloMedicalAdvice.SearchPlanResponse>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_LIST:
          serviceImpl.externalTreatmentPlanList((thallo.ThalloExternalTreatmentPlan.ListPlanRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_INFO:
          serviceImpl.externalTreatmentPlanInfo((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_CREATE:
          serviceImpl.externalTreatmentPlanCreate((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_PLAN_CANCEL:
          serviceImpl.externalTreatmentPlanCancel((thallo.ThalloOpenApi.ExternalTreatmentPlanCancelReq) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CREATE:
          serviceImpl.externalTreatmentExecPlanCreate((thallo.ThalloOrderService.OrderCreateRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ExternalTreatmentOrder>) responseObserver);
          break;
        case METHODID_EXTERNAL_TREATMENT_EXEC_PLAN_CANCEL:
          serviceImpl.externalTreatmentExecPlanCancel((thallo.ThalloOrderService.InvalidRequest) request,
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

  private static abstract class OpenApiServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OpenApiServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloOpenApi.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OpenApiService");
    }
  }

  private static final class OpenApiServiceFileDescriptorSupplier
      extends OpenApiServiceBaseDescriptorSupplier {
    OpenApiServiceFileDescriptorSupplier() {}
  }

  private static final class OpenApiServiceMethodDescriptorSupplier
      extends OpenApiServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OpenApiServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OpenApiServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OpenApiServiceFileDescriptorSupplier())
              .addMethod(getExternalTreatmentPlanTypeGetMethod())
              .addMethod(getExternalTreatmentPlanListByTypeMethod())
              .addMethod(getAuthExternalTreatmentPlanTypeMethod())
              .addMethod(getExternalTreatmentPlanMechanismMethod())
              .addMethod(getExternalTreatmentPlanListMethod())
              .addMethod(getExternalTreatmentPlanInfoMethod())
              .addMethod(getExternalTreatmentPlanCreateMethod())
              .addMethod(getExternalTreatmentPlanCancelMethod())
              .addMethod(getExternalTreatmentExecPlanCreateMethod())
              .addMethod(getExternalTreatmentExecPlanCancelMethod())
              .build();
        }
      }
    }
    return result;
  }
}
