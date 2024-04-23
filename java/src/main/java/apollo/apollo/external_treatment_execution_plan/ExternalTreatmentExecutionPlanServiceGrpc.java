package apollo.external_treatment_execution_plan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_treatment_execution_plan/external_treatment_execution_plan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentExecutionPlanServiceGrpc {

  private ExternalTreatmentExecutionPlanServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder> getCreateMethod;
    if ((getCreateMethod = ExternalTreatmentExecutionPlanServiceGrpc.getCreateMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getCreateMethod = ExternalTreatmentExecutionPlanServiceGrpc.getCreateMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> getGetMethod;
    if ((getGetMethod = ExternalTreatmentExecutionPlanServiceGrpc.getGetMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getGetMethod = ExternalTreatmentExecutionPlanServiceGrpc.getGetMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> getListMethod;
    if ((getListMethod = ExternalTreatmentExecutionPlanServiceGrpc.getListMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getListMethod = ExternalTreatmentExecutionPlanServiceGrpc.getListMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> getListExecRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListExecRecord",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> getListExecRecordMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> getListExecRecordMethod;
    if ((getListExecRecordMethod = ExternalTreatmentExecutionPlanServiceGrpc.getListExecRecordMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getListExecRecordMethod = ExternalTreatmentExecutionPlanServiceGrpc.getListExecRecordMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getListExecRecordMethod = getListExecRecordMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListExecRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("ListExecRecord"))
              .build();
        }
      }
    }
    return getListExecRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> getListAllExecRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAllExecRecord",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> getListAllExecRecordMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> getListAllExecRecordMethod;
    if ((getListAllExecRecordMethod = ExternalTreatmentExecutionPlanServiceGrpc.getListAllExecRecordMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getListAllExecRecordMethod = ExternalTreatmentExecutionPlanServiceGrpc.getListAllExecRecordMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getListAllExecRecordMethod = getListAllExecRecordMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAllExecRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("ListAllExecRecord"))
              .build();
        }
      }
    }
    return getListAllExecRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest,
      com.google.protobuf.Empty> getExecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Exec",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest,
      com.google.protobuf.Empty> getExecMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest, com.google.protobuf.Empty> getExecMethod;
    if ((getExecMethod = ExternalTreatmentExecutionPlanServiceGrpc.getExecMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getExecMethod = ExternalTreatmentExecutionPlanServiceGrpc.getExecMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getExecMethod = getExecMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Exec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("Exec"))
              .build();
        }
      }
    }
    return getExecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse> getPrintSituationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PrintSituation",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse> getPrintSituationMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse> getPrintSituationMethod;
    if ((getPrintSituationMethod = ExternalTreatmentExecutionPlanServiceGrpc.getPrintSituationMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getPrintSituationMethod = ExternalTreatmentExecutionPlanServiceGrpc.getPrintSituationMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getPrintSituationMethod = getPrintSituationMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PrintSituation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("PrintSituation"))
              .build();
        }
      }
    }
    return getPrintSituationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse> getGetExecRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetExecRecord",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse> getGetExecRecordMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse> getGetExecRecordMethod;
    if ((getGetExecRecordMethod = ExternalTreatmentExecutionPlanServiceGrpc.getGetExecRecordMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getGetExecRecordMethod = ExternalTreatmentExecutionPlanServiceGrpc.getGetExecRecordMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getGetExecRecordMethod = getGetExecRecordMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetExecRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("GetExecRecord"))
              .build();
        }
      }
    }
    return getGetExecRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation> getSaveOrderCompensationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveOrderCompensation",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation.class,
      responseType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation,
      apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation> getSaveOrderCompensationMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation> getSaveOrderCompensationMethod;
    if ((getSaveOrderCompensationMethod = ExternalTreatmentExecutionPlanServiceGrpc.getSaveOrderCompensationMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getSaveOrderCompensationMethod = ExternalTreatmentExecutionPlanServiceGrpc.getSaveOrderCompensationMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getSaveOrderCompensationMethod = getSaveOrderCompensationMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation, apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveOrderCompensation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("SaveOrderCompensation"))
              .build();
        }
      }
    }
    return getSaveOrderCompensationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest,
      com.google.protobuf.Empty> getInvalidMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Invalid",
      requestType = apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest,
      com.google.protobuf.Empty> getInvalidMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest, com.google.protobuf.Empty> getInvalidMethod;
    if ((getInvalidMethod = ExternalTreatmentExecutionPlanServiceGrpc.getInvalidMethod) == null) {
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        if ((getInvalidMethod = ExternalTreatmentExecutionPlanServiceGrpc.getInvalidMethod) == null) {
          ExternalTreatmentExecutionPlanServiceGrpc.getInvalidMethod = getInvalidMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Invalid"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier("Invalid"))
              .build();
        }
      }
    }
    return getInvalidMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentExecutionPlanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecutionPlanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecutionPlanServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentExecutionPlanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentExecutionPlanServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentExecutionPlanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentExecutionPlanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecutionPlanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecutionPlanServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentExecutionPlanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentExecutionPlanServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentExecutionPlanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentExecutionPlanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecutionPlanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentExecutionPlanServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentExecutionPlanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentExecutionPlanServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentExecutionPlanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentExecutionPlanServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public void create(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public void listExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListExecRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public void listAllExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAllExecRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public void exec(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExecMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public void printSituation(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPrintSituationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public void getExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetExecRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 生成补偿记录
     * </pre>
     */
    public void saveOrderCompensation(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveOrderCompensationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public void invalid(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInvalidMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder>(
                  this, METHODID_CREATE)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>(
                  this, METHODID_GET)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getListExecRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse>(
                  this, METHODID_LIST_EXEC_RECORD)))
          .addMethod(
            getListAllExecRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse>(
                  this, METHODID_LIST_ALL_EXEC_RECORD)))
          .addMethod(
            getExecMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_EXEC)))
          .addMethod(
            getPrintSituationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse>(
                  this, METHODID_PRINT_SITUATION)))
          .addMethod(
            getGetExecRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse>(
                  this, METHODID_GET_EXEC_RECORD)))
          .addMethod(
            getSaveOrderCompensationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation,
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation>(
                  this, METHODID_SAVE_ORDER_COMPENSATION)))
          .addMethod(
            getInvalidMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_INVALID)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentExecutionPlanServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentExecutionPlanServiceStub> {
    private ExternalTreatmentExecutionPlanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentExecutionPlanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentExecutionPlanServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public void create(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public void listExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListExecRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public void listAllExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAllExecRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public void exec(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public void printSituation(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPrintSituationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public void getExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetExecRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 生成补偿记录
     * </pre>
     */
    public void saveOrderCompensation(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveOrderCompensationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public void invalid(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInvalidMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentExecutionPlanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentExecutionPlanServiceBlockingStub> {
    private ExternalTreatmentExecutionPlanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentExecutionPlanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentExecutionPlanServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder create(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail get(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse list(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse listExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListExecRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse listAllExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAllExecRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public com.google.protobuf.Empty exec(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse printSituation(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPrintSituationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse getExecRecord(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetExecRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 生成补偿记录
     * </pre>
     */
    public apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation saveOrderCompensation(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveOrderCompensationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public com.google.protobuf.Empty invalid(apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInvalidMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentExecutionPlanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentExecutionPlanServiceFutureStub> {
    private ExternalTreatmentExecutionPlanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentExecutionPlanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentExecutionPlanServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder> create(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail> get(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse> list(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> listExecRecord(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListExecRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse> listAllExecRecord(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAllExecRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> exec(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse> printSituation(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPrintSituationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse> getExecRecord(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetExecRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 生成补偿记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation> saveOrderCompensation(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveOrderCompensationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> invalid(
        apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInvalidMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_GET = 1;
  private static final int METHODID_LIST = 2;
  private static final int METHODID_LIST_EXEC_RECORD = 3;
  private static final int METHODID_LIST_ALL_EXEC_RECORD = 4;
  private static final int METHODID_EXEC = 5;
  private static final int METHODID_PRINT_SITUATION = 6;
  private static final int METHODID_GET_EXEC_RECORD = 7;
  private static final int METHODID_SAVE_ORDER_COMPENSATION = 8;
  private static final int METHODID_INVALID = 9;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentExecutionPlanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentExecutionPlanServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.CreateRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExternalTreatmentOrder>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderDetail>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_LIST_EXEC_RECORD:
          serviceImpl.listExecRecord((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse>) responseObserver);
          break;
        case METHODID_LIST_ALL_EXEC_RECORD:
          serviceImpl.listAllExecRecord((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListAllRecordRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ListExecRecordResponse>) responseObserver);
          break;
        case METHODID_EXEC:
          serviceImpl.exec((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.ExecRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_PRINT_SITUATION:
          serviceImpl.printSituation((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.PrintSituationResponse>) responseObserver);
          break;
        case METHODID_GET_EXEC_RECORD:
          serviceImpl.getExecRecord((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.GetExecRecordResponse>) responseObserver);
          break;
        case METHODID_SAVE_ORDER_COMPENSATION:
          serviceImpl.saveOrderCompensation((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.OrderCompensation>) responseObserver);
          break;
        case METHODID_INVALID:
          serviceImpl.invalid((apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.InvalidRequest) request,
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

  private static abstract class ExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.external_treatment_execution_plan.ExternalTreatmentExecutionPlanOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentExecutionPlanService");
    }
  }

  private static final class ExternalTreatmentExecutionPlanServiceFileDescriptorSupplier
      extends ExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier {
    ExternalTreatmentExecutionPlanServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier
      extends ExternalTreatmentExecutionPlanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentExecutionPlanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentExecutionPlanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentExecutionPlanServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getGetMethod())
              .addMethod(getListMethod())
              .addMethod(getListExecRecordMethod())
              .addMethod(getListAllExecRecordMethod())
              .addMethod(getExecMethod())
              .addMethod(getPrintSituationMethod())
              .addMethod(getGetExecRecordMethod())
              .addMethod(getSaveOrderCompensationMethod())
              .addMethod(getInvalidMethod())
              .build();
        }
      }
    }
    return result;
  }
}
