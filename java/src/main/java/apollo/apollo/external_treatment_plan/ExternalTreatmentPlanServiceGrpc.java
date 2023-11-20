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
    if ((getGetMethod = ExternalTreatmentPlanServiceGrpc.getGetMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getGetMethod = ExternalTreatmentPlanServiceGrpc.getGetMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> getGetByCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByCode",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest.class,
      responseType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest,
      apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> getGetByCodeMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> getGetByCodeMethod;
    if ((getGetByCodeMethod = ExternalTreatmentPlanServiceGrpc.getGetByCodeMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getGetByCodeMethod = ExternalTreatmentPlanServiceGrpc.getGetByCodeMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getGetByCodeMethod = getGetByCodeMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse.getDefaultInstance()))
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
    if ((getDeletePlanMethod = ExternalTreatmentPlanServiceGrpc.getDeletePlanMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getDeletePlanMethod = ExternalTreatmentPlanServiceGrpc.getDeletePlanMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getDeletePlanMethod = getDeletePlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("DeletePlan"))
              .build();
        }
      }
    }
    return getDeletePlanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = ExternalTreatmentPlanServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (ExternalTreatmentPlanServiceGrpc.class) {
        if ((getChangeStatusMethod = ExternalTreatmentPlanServiceGrpc.getChangeStatusMethod) == null) {
          ExternalTreatmentPlanServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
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
     * 创建/更新自定义/30病30症方案
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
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
     * 根据方案编码获取方案详情
     * </pre>
     */
    public void getByCode(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> responseObserver) {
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
     * 删除外治方案
     * </pre>
     */
    public void deletePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePlanMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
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
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>(
                  this, METHODID_GET)))
          .addMethod(
            getGetByCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest,
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>(
                  this, METHODID_GET_BY_CODE)))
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
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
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
     * 根据方案编码获取方案详情
     * </pre>
     */
    public void getByCode(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> responseObserver) {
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
     * 删除外治方案
     * </pre>
     */
    public void deletePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePlanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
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
     * 创建/更新自定义/30病30症方案
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat createUpdate(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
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
     * 根据方案编码获取方案详情
     * </pre>
     */
    public apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse getByCode(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest request) {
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
     * 删除外治方案
     * </pre>
     */
    public com.google.protobuf.Empty deletePlan(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePlanMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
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
     * 根据方案编码获取方案详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse> getByCode(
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
     * 删除外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePlan(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePlanMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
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

  private static final int METHODID_CREATE_UPDATE_MASSAGE_PLAN = 0;
  private static final int METHODID_CREATE_UPDATE_POT_PLAN = 1;
  private static final int METHODID_CREATE_UPDATE_MOXIBUSTION_PLAN = 2;
  private static final int METHODID_CREATE_UPDATE_PHYSICAL_PLAN = 3;
  private static final int METHODID_CREATE_UPDATE_PAT_PLAN = 4;
  private static final int METHODID_CREATE_UPDATE = 5;
  private static final int METHODID_GET = 6;
  private static final int METHODID_GET_BY_CODE = 7;
  private static final int METHODID_LIST = 8;
  private static final int METHODID_DELETE_PLAN = 9;
  private static final int METHODID_CHANGE_STATUS = 10;
  private static final int METHODID_CREATE = 11;
  private static final int METHODID_UPDATE = 12;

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
        case METHODID_CREATE_UPDATE_PHYSICAL_PLAN:
          serviceImpl.createUpdatePhysicalPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_PAT_PLAN:
          serviceImpl.createUpdatePatPlan((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>) responseObserver);
          break;
        case METHODID_GET_BY_CODE:
          serviceImpl.getByCode((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest) request,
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
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest) request,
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
              .addMethod(getCreateUpdateMassagePlanMethod())
              .addMethod(getCreateUpdatePotPlanMethod())
              .addMethod(getCreateUpdateMoxibustionPlanMethod())
              .addMethod(getCreateUpdatePhysicalPlanMethod())
              .addMethod(getCreateUpdatePatPlanMethod())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getGetMethod())
              .addMethod(getGetByCodeMethod())
              .addMethod(getListMethod())
              .addMethod(getDeletePlanMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
