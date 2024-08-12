package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/plan/plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PlanServiceGrpc {

  private PlanServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.PlanService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = thallo.ThalloExternalTreatmentPlan.ListPlanRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ListPlanRequest, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getListMethod;
    if ((getListMethod = PlanServiceGrpc.getListMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getListMethod = PlanServiceGrpc.getListMethod) == null) {
          PlanServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ListPlanRequest, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest,
      thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getGetByCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByCode",
      requestType = thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest,
      thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getGetByCodeMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest, thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getGetByCodeMethod;
    if ((getGetByCodeMethod = PlanServiceGrpc.getGetByCodeMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getGetByCodeMethod = PlanServiceGrpc.getGetByCodeMethod) == null) {
          PlanServiceGrpc.getGetByCodeMethod = getGetByCodeMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest, thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("GetByCode"))
              .build();
        }
      }
    }
    return getGetByCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = PlanServiceGrpc.getCreateMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getCreateMethod = PlanServiceGrpc.getCreateMethod) == null) {
          PlanServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = PlanServiceGrpc.getUpdateMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getUpdateMethod = PlanServiceGrpc.getUpdateMethod) == null) {
          PlanServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getGetDetailsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDetails",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getGetDetailsMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getGetDetailsMethod;
    if ((getGetDetailsMethod = PlanServiceGrpc.getGetDetailsMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getGetDetailsMethod = PlanServiceGrpc.getGetDetailsMethod) == null) {
          PlanServiceGrpc.getGetDetailsMethod = getGetDetailsMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDetails"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("GetDetails"))
              .build();
        }
      }
    }
    return getGetDetailsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = PlanServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getChangeStatusMethod = PlanServiceGrpc.getChangeStatusMethod) == null) {
          PlanServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest,
      com.google.protobuf.Empty> getBatchChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchChangeStatus",
      requestType = thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest,
      com.google.protobuf.Empty> getBatchChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest, com.google.protobuf.Empty> getBatchChangeStatusMethod;
    if ((getBatchChangeStatusMethod = PlanServiceGrpc.getBatchChangeStatusMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getBatchChangeStatusMethod = PlanServiceGrpc.getBatchChangeStatusMethod) == null) {
          PlanServiceGrpc.getBatchChangeStatusMethod = getBatchChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("BatchChangeStatus"))
              .build();
        }
      }
    }
    return getBatchChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getGetAuthorizedPlanListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAuthorizedPlanList",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getGetAuthorizedPlanListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getGetAuthorizedPlanListMethod;
    if ((getGetAuthorizedPlanListMethod = PlanServiceGrpc.getGetAuthorizedPlanListMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getGetAuthorizedPlanListMethod = PlanServiceGrpc.getGetAuthorizedPlanListMethod) == null) {
          PlanServiceGrpc.getGetAuthorizedPlanListMethod = getGetAuthorizedPlanListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAuthorizedPlanList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("GetAuthorizedPlanList"))
              .build();
        }
      }
    }
    return getGetAuthorizedPlanListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getAndroidPlanListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AndroidPlanList",
      requestType = thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq.class,
      responseType = thallo.ThalloExternalTreatmentPlan.ListPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq,
      thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getAndroidPlanListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getAndroidPlanListMethod;
    if ((getAndroidPlanListMethod = PlanServiceGrpc.getAndroidPlanListMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getAndroidPlanListMethod = PlanServiceGrpc.getAndroidPlanListMethod) == null) {
          PlanServiceGrpc.getAndroidPlanListMethod = getAndroidPlanListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq, thallo.ThalloExternalTreatmentPlan.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AndroidPlanList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("AndroidPlanList"))
              .build();
        }
      }
    }
    return getAndroidPlanListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest,
      thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse> getAndroidGetAcupointListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AndroidGetAcupointList",
      requestType = thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest,
      thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse> getAndroidGetAcupointListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest, thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse> getAndroidGetAcupointListMethod;
    if ((getAndroidGetAcupointListMethod = PlanServiceGrpc.getAndroidGetAcupointListMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getAndroidGetAcupointListMethod = PlanServiceGrpc.getAndroidGetAcupointListMethod) == null) {
          PlanServiceGrpc.getAndroidGetAcupointListMethod = getAndroidGetAcupointListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest, thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AndroidGetAcupointList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("AndroidGetAcupointList"))
              .build();
        }
      }
    }
    return getAndroidGetAcupointListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest,
      thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getGetEnablePlanListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetEnablePlanList",
      requestType = thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest,
      thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getGetEnablePlanListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest, thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getGetEnablePlanListMethod;
    if ((getGetEnablePlanListMethod = PlanServiceGrpc.getGetEnablePlanListMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getGetEnablePlanListMethod = PlanServiceGrpc.getGetEnablePlanListMethod) == null) {
          PlanServiceGrpc.getGetEnablePlanListMethod = getGetEnablePlanListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest, thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetEnablePlanList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("GetEnablePlanList"))
              .build();
        }
      }
    }
    return getGetEnablePlanListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest,
      thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getGetEnablePlanListWithGrpcInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetEnablePlanListWithGrpcInfo",
      requestType = thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest,
      thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getGetEnablePlanListWithGrpcInfoMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest, thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getGetEnablePlanListWithGrpcInfoMethod;
    if ((getGetEnablePlanListWithGrpcInfoMethod = PlanServiceGrpc.getGetEnablePlanListWithGrpcInfoMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getGetEnablePlanListWithGrpcInfoMethod = PlanServiceGrpc.getGetEnablePlanListWithGrpcInfoMethod) == null) {
          PlanServiceGrpc.getGetEnablePlanListWithGrpcInfoMethod = getGetEnablePlanListWithGrpcInfoMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest, thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetEnablePlanListWithGrpcInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("GetEnablePlanListWithGrpcInfo"))
              .build();
        }
      }
    }
    return getGetEnablePlanListWithGrpcInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest,
      thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getGetPlansToAssistedConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlansToAssistedConsultation",
      requestType = thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest,
      thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getGetPlansToAssistedConsultationMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest, thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getGetPlansToAssistedConsultationMethod;
    if ((getGetPlansToAssistedConsultationMethod = PlanServiceGrpc.getGetPlansToAssistedConsultationMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getGetPlansToAssistedConsultationMethod = PlanServiceGrpc.getGetPlansToAssistedConsultationMethod) == null) {
          PlanServiceGrpc.getGetPlansToAssistedConsultationMethod = getGetPlansToAssistedConsultationMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest, thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlansToAssistedConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("GetPlansToAssistedConsultation"))
              .build();
        }
      }
    }
    return getGetPlansToAssistedConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest,
      thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getGetPlansToQiBoConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPlansToQiBoConsultation",
      requestType = thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest,
      thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getGetPlansToQiBoConsultationMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest, thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getGetPlansToQiBoConsultationMethod;
    if ((getGetPlansToQiBoConsultationMethod = PlanServiceGrpc.getGetPlansToQiBoConsultationMethod) == null) {
      synchronized (PlanServiceGrpc.class) {
        if ((getGetPlansToQiBoConsultationMethod = PlanServiceGrpc.getGetPlansToQiBoConsultationMethod) == null) {
          PlanServiceGrpc.getGetPlansToQiBoConsultationMethod = getGetPlansToQiBoConsultationMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest, thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPlansToQiBoConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanServiceMethodDescriptorSupplier("GetPlansToQiBoConsultation"))
              .build();
        }
      }
    }
    return getGetPlansToQiBoConsultationMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlanServiceStub>() {
        @java.lang.Override
        public PlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlanServiceStub(channel, callOptions);
        }
      };
    return PlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlanServiceBlockingStub>() {
        @java.lang.Override
        public PlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlanServiceBlockingStub(channel, callOptions);
        }
      };
    return PlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlanServiceFutureStub>() {
        @java.lang.Override
        public PlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlanServiceFutureStub(channel, callOptions);
        }
      };
    return PlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PlanServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public void getByCode(thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetByCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public void getDetails(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDetailsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public void batchChangeStatus(thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 分页查询机构下已启用的方案
     * </pre>
     */
    public void getAuthorizedPlanList(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAuthorizedPlanListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 外治屏上启用方案查询
     * </pre>
     */
    public void androidPlanList(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAndroidPlanListMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据方案code获取穴位集合
     * </pre>
     */
    public void androidGetAcupointList(thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAndroidGetAcupointListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取启用的方案详情
     * </pre>
     */
    public void getEnablePlanList(thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetEnablePlanListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取启用的方案详情(查询其他信息拼装)
     * </pre>
     */
    public void getEnablePlanListWithGrpcInfo(thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetEnablePlanListWithGrpcInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据 disease_code 和 syndrome_code 获取外治方案
     * </pre>
     */
    public void getPlansToAssistedConsultation(thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlansToAssistedConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据 disease_name 和 syndrome_name 获取外治方案
     * </pre>
     */
    public void getPlansToQiBoConsultation(thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPlansToQiBoConsultationMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ListPlanRequest,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getGetByCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest,
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>(
                  this, METHODID_GET_BY_CODE)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getGetDetailsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_GET_DETAILS)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getBatchChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_BATCH_CHANGE_STATUS)))
          .addMethod(
            getGetAuthorizedPlanListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_GET_AUTHORIZED_PLAN_LIST)))
          .addMethod(
            getAndroidPlanListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq,
                thallo.ThalloExternalTreatmentPlan.ListPlanResponse>(
                  this, METHODID_ANDROID_PLAN_LIST)))
          .addMethod(
            getAndroidGetAcupointListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest,
                thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse>(
                  this, METHODID_ANDROID_GET_ACUPOINT_LIST)))
          .addMethod(
            getGetEnablePlanListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest,
                thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse>(
                  this, METHODID_GET_ENABLE_PLAN_LIST)))
          .addMethod(
            getGetEnablePlanListWithGrpcInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest,
                thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse>(
                  this, METHODID_GET_ENABLE_PLAN_LIST_WITH_GRPC_INFO)))
          .addMethod(
            getGetPlansToAssistedConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest,
                thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse>(
                  this, METHODID_GET_PLANS_TO_ASSISTED_CONSULTATION)))
          .addMethod(
            getGetPlansToQiBoConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest,
                thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse>(
                  this, METHODID_GET_PLANS_TO_QI_BO_CONSULTATION)))
          .build();
    }
  }

  /**
   */
  public static final class PlanServiceStub extends io.grpc.stub.AbstractAsyncStub<PlanServiceStub> {
    private PlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlanServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public void getByCode(thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetByCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public void getDetails(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDetailsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public void batchChangeStatus(thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 分页查询机构下已启用的方案
     * </pre>
     */
    public void getAuthorizedPlanList(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAuthorizedPlanListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 外治屏上启用方案查询
     * </pre>
     */
    public void androidPlanList(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAndroidPlanListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据方案code获取穴位集合
     * </pre>
     */
    public void androidGetAcupointList(thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAndroidGetAcupointListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取启用的方案详情
     * </pre>
     */
    public void getEnablePlanList(thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetEnablePlanListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取启用的方案详情(查询其他信息拼装)
     * </pre>
     */
    public void getEnablePlanListWithGrpcInfo(thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetEnablePlanListWithGrpcInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据 disease_code 和 syndrome_code 获取外治方案
     * </pre>
     */
    public void getPlansToAssistedConsultation(thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlansToAssistedConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据 disease_name 和 syndrome_name 获取外治方案
     * </pre>
     */
    public void getPlansToQiBoConsultation(thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPlansToQiBoConsultationMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PlanServiceBlockingStub> {
    private PlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlanServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse list(thallo.ThalloExternalTreatmentPlan.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan getByCode(thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetByCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.protobuf.Empty create(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.protobuf.Empty update(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse getDetails(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDetailsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty batchChangeStatus(thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 分页查询机构下已启用的方案
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse getAuthorizedPlanList(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAuthorizedPlanListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 外治屏上启用方案查询
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.ListPlanResponse androidPlanList(thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAndroidPlanListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据方案code获取穴位集合
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse androidGetAcupointList(thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAndroidGetAcupointListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取启用的方案详情
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse getEnablePlanList(thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetEnablePlanListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取启用的方案详情(查询其他信息拼装)
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse getEnablePlanListWithGrpcInfo(thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetEnablePlanListWithGrpcInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据 disease_code 和 syndrome_code 获取外治方案
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse getPlansToAssistedConsultation(thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlansToAssistedConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据 disease_name 和 syndrome_name 获取外治方案
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse getPlansToQiBoConsultation(thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPlansToQiBoConsultationMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PlanServiceFutureStub> {
    private PlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlanServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> list(
        thallo.ThalloExternalTreatmentPlan.ListPlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据方案编码获取方案详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan> getByCode(
        thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetByCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构支持的外治详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getDetails(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDetailsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> batchChangeStatus(
        thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 分页查询机构下已启用的方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> getAuthorizedPlanList(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAuthorizedPlanListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 外治屏上启用方案查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.ListPlanResponse> androidPlanList(
        thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAndroidPlanListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据方案code获取穴位集合
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse> androidGetAcupointList(
        thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAndroidGetAcupointListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取启用的方案详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getEnablePlanList(
        thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetEnablePlanListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取启用的方案详情(查询其他信息拼装)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse> getEnablePlanListWithGrpcInfo(
        thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetEnablePlanListWithGrpcInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据 disease_code 和 syndrome_code 获取外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getPlansToAssistedConsultation(
        thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlansToAssistedConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据 disease_name 和 syndrome_name 获取外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse> getPlansToQiBoConsultation(
        thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPlansToQiBoConsultationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_GET_BY_CODE = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_UPDATE = 3;
  private static final int METHODID_GET_DETAILS = 4;
  private static final int METHODID_CHANGE_STATUS = 5;
  private static final int METHODID_BATCH_CHANGE_STATUS = 6;
  private static final int METHODID_GET_AUTHORIZED_PLAN_LIST = 7;
  private static final int METHODID_ANDROID_PLAN_LIST = 8;
  private static final int METHODID_ANDROID_GET_ACUPOINT_LIST = 9;
  private static final int METHODID_GET_ENABLE_PLAN_LIST = 10;
  private static final int METHODID_GET_ENABLE_PLAN_LIST_WITH_GRPC_INFO = 11;
  private static final int METHODID_GET_PLANS_TO_ASSISTED_CONSULTATION = 12;
  private static final int METHODID_GET_PLANS_TO_QI_BO_CONSULTATION = 13;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PlanServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((thallo.ThalloExternalTreatmentPlan.ListPlanRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_GET_BY_CODE:
          serviceImpl.getByCode((thallo.ThalloExternalTreatmentPlan.GetPlanByCodeRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlan) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_DETAILS:
          serviceImpl.getDetails((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((thallo.ThalloExternalTreatmentPlan.ChangePlanStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_BATCH_CHANGE_STATUS:
          serviceImpl.batchChangeStatus((thallo.ThalloExternalTreatmentPlan.BatchChangePlanStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_AUTHORIZED_PLAN_LIST:
          serviceImpl.getAuthorizedPlanList((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoReq) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_ANDROID_PLAN_LIST:
          serviceImpl.androidPlanList((thallo.ThalloExternalTreatmentPlan.ExternalTreatmentPlanInfoAndroidReq) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.ListPlanResponse>) responseObserver);
          break;
        case METHODID_ANDROID_GET_ACUPOINT_LIST:
          serviceImpl.androidGetAcupointList((thallo.ThalloExternalTreatmentPlan.GetAcupointListRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetAcupointListResponse>) responseObserver);
          break;
        case METHODID_GET_ENABLE_PLAN_LIST:
          serviceImpl.getEnablePlanList((thallo.ThalloExternalTreatmentPlan.GetEnablePlanListRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse>) responseObserver);
          break;
        case METHODID_GET_ENABLE_PLAN_LIST_WITH_GRPC_INFO:
          serviceImpl.getEnablePlanListWithGrpcInfo((thallo.ThalloExternalTreatmentPlan.GetEnablePlanListWithGrpcInfoRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetEnablePlanListResponse>) responseObserver);
          break;
        case METHODID_GET_PLANS_TO_ASSISTED_CONSULTATION:
          serviceImpl.getPlansToAssistedConsultation((thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse>) responseObserver);
          break;
        case METHODID_GET_PLANS_TO_QI_BO_CONSULTATION:
          serviceImpl.getPlansToQiBoConsultation((thallo.ThalloExternalTreatmentPlan.GetPlansToQiBoConsultationRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlan.GetPlansToAssistedConsultationResponse>) responseObserver);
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

  private static abstract class PlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloExternalTreatmentPlan.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PlanService");
    }
  }

  private static final class PlanServiceFileDescriptorSupplier
      extends PlanServiceBaseDescriptorSupplier {
    PlanServiceFileDescriptorSupplier() {}
  }

  private static final class PlanServiceMethodDescriptorSupplier
      extends PlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PlanServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getGetByCodeMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getGetDetailsMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getBatchChangeStatusMethod())
              .addMethod(getGetAuthorizedPlanListMethod())
              .addMethod(getAndroidPlanListMethod())
              .addMethod(getAndroidGetAcupointListMethod())
              .addMethod(getGetEnablePlanListMethod())
              .addMethod(getGetEnablePlanListWithGrpcInfoMethod())
              .addMethod(getGetPlansToAssistedConsultationMethod())
              .addMethod(getGetPlansToQiBoConsultationMethod())
              .build();
        }
      }
    }
    return result;
  }
}
