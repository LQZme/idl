package hera.external_treatment_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/external_treatment_plan/external_treatment_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class GlobalExternalTreatmentPlanServiceGrpc {

  private GlobalExternalTreatmentPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.external_treatment_plan.GlobalExternalTreatmentPlanService";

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
    if ((getCreateUpdateMassagePlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMassagePlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMassagePlanMethod = getCreateUpdateMassagePlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateMassagePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MassageTreat.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdateMassagePlan"))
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
    if ((getCreateUpdatePotPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdatePotPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePotPlanMethod = getCreateUpdatePotPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePotPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PotTreat.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdatePotPlan"))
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
    if ((getCreateUpdateMoxibustionPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMoxibustionPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMoxibustionPlanMethod = getCreateUpdateMoxibustionPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdateMoxibustionPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.MoxibustionTreat.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdateMoxibustionPlan"))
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
    if ((getCreateUpdateMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdateMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ExternalTreat.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdate"))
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
    if ((getCreateUpdatePhysicalPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePhysicalPlanMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdatePhysicalPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePhysicalPlanMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePhysicalPlanMethod = getCreateUpdatePhysicalPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePhysicalPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PhysicalTreat.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdatePhysicalPlan"))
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
    if ((getCreateUpdatePatPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePatPlanMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getCreateUpdatePatPlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePatPlanMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getCreateUpdatePatPlanMethod = getCreateUpdatePatPlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePatPlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.PatTreat.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("CreateUpdatePatPlan"))
              .build();
        }
      }
    }
    return getCreateUpdatePatPlanMethod;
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
    if ((getGetByCodeMethod = GlobalExternalTreatmentPlanServiceGrpc.getGetByCodeMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getGetByCodeMethod = GlobalExternalTreatmentPlanServiceGrpc.getGetByCodeMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getGetByCodeMethod = getGetByCodeMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanByCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.GetPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("GetByCode"))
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
    if ((getListMethod = GlobalExternalTreatmentPlanServiceGrpc.getListMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getListMethod = GlobalExternalTreatmentPlanServiceGrpc.getListMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest, apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ListPlanResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("List"))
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
    if ((getDeletePlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getDeletePlanMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getDeletePlanMethod = GlobalExternalTreatmentPlanServiceGrpc.getDeletePlanMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getDeletePlanMethod = getDeletePlanMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePlan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.DeletePlanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("DeletePlan"))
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
    if ((getChangeStatusMethod = GlobalExternalTreatmentPlanServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        if ((getChangeStatusMethod = GlobalExternalTreatmentPlanServiceGrpc.getChangeStatusMethod) == null) {
          GlobalExternalTreatmentPlanServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_plan.ExternalTreatmentPlanOuterClass.ChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GlobalExternalTreatmentPlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalExternalTreatmentPlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalExternalTreatmentPlanServiceStub>() {
        @java.lang.Override
        public GlobalExternalTreatmentPlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalExternalTreatmentPlanServiceStub(channel, callOptions);
        }
      };
    return GlobalExternalTreatmentPlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GlobalExternalTreatmentPlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalExternalTreatmentPlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalExternalTreatmentPlanServiceBlockingStub>() {
        @java.lang.Override
        public GlobalExternalTreatmentPlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalExternalTreatmentPlanServiceBlockingStub(channel, callOptions);
        }
      };
    return GlobalExternalTreatmentPlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GlobalExternalTreatmentPlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalExternalTreatmentPlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalExternalTreatmentPlanServiceFutureStub>() {
        @java.lang.Override
        public GlobalExternalTreatmentPlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalExternalTreatmentPlanServiceFutureStub(channel, callOptions);
        }
      };
    return GlobalExternalTreatmentPlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class GlobalExternalTreatmentPlanServiceImplBase implements io.grpc.BindableService {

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
          .build();
    }
  }

  /**
   */
  public static final class GlobalExternalTreatmentPlanServiceStub extends io.grpc.stub.AbstractAsyncStub<GlobalExternalTreatmentPlanServiceStub> {
    private GlobalExternalTreatmentPlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalExternalTreatmentPlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalExternalTreatmentPlanServiceStub(channel, callOptions);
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
  }

  /**
   */
  public static final class GlobalExternalTreatmentPlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<GlobalExternalTreatmentPlanServiceBlockingStub> {
    private GlobalExternalTreatmentPlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalExternalTreatmentPlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalExternalTreatmentPlanServiceBlockingStub(channel, callOptions);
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
  }

  /**
   */
  public static final class GlobalExternalTreatmentPlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<GlobalExternalTreatmentPlanServiceFutureStub> {
    private GlobalExternalTreatmentPlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalExternalTreatmentPlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalExternalTreatmentPlanServiceFutureStub(channel, callOptions);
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
  }

  private static final int METHODID_CREATE_UPDATE_MASSAGE_PLAN = 0;
  private static final int METHODID_CREATE_UPDATE_POT_PLAN = 1;
  private static final int METHODID_CREATE_UPDATE_MOXIBUSTION_PLAN = 2;
  private static final int METHODID_CREATE_UPDATE = 3;
  private static final int METHODID_CREATE_UPDATE_PHYSICAL_PLAN = 4;
  private static final int METHODID_CREATE_UPDATE_PAT_PLAN = 5;
  private static final int METHODID_GET_BY_CODE = 6;
  private static final int METHODID_LIST = 7;
  private static final int METHODID_DELETE_PLAN = 8;
  private static final int METHODID_CHANGE_STATUS = 9;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GlobalExternalTreatmentPlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GlobalExternalTreatmentPlanServiceImplBase serviceImpl, int methodId) {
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

  private static abstract class GlobalExternalTreatmentPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GlobalExternalTreatmentPlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.external_treatment_plan.ExternalTreatmentPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GlobalExternalTreatmentPlanService");
    }
  }

  private static final class GlobalExternalTreatmentPlanServiceFileDescriptorSupplier
      extends GlobalExternalTreatmentPlanServiceBaseDescriptorSupplier {
    GlobalExternalTreatmentPlanServiceFileDescriptorSupplier() {}
  }

  private static final class GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier
      extends GlobalExternalTreatmentPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GlobalExternalTreatmentPlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (GlobalExternalTreatmentPlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GlobalExternalTreatmentPlanServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMassagePlanMethod())
              .addMethod(getCreateUpdatePotPlanMethod())
              .addMethod(getCreateUpdateMoxibustionPlanMethod())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getCreateUpdatePhysicalPlanMethod())
              .addMethod(getCreateUpdatePatPlanMethod())
              .addMethod(getGetByCodeMethod())
              .addMethod(getListMethod())
              .addMethod(getDeletePlanMethod())
              .addMethod(getChangeStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
