package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/prescription.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PrescriptionServiceGrpc {

  private PrescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.PrescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionCreateUpdateRequest,
      gaea.GaeaPrescription.PrescriptionCreateUpdateResponse> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = gaea.GaeaPrescription.PrescriptionCreateUpdateRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionCreateUpdateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionCreateUpdateRequest,
      gaea.GaeaPrescription.PrescriptionCreateUpdateResponse> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionCreateUpdateRequest, gaea.GaeaPrescription.PrescriptionCreateUpdateResponse> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = PrescriptionServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getCreateUpdateMethod = PrescriptionServiceGrpc.getCreateUpdateMethod) == null) {
          PrescriptionServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionCreateUpdateRequest, gaea.GaeaPrescription.PrescriptionCreateUpdateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionCreateUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionCreateUpdateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeletePrescription",
      requestType = gaea.GaeaPrescription.DeletePrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.DeletePrescriptionRequest,
      com.google.protobuf.Empty> getDeletePrescriptionMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.DeletePrescriptionRequest, com.google.protobuf.Empty> getDeletePrescriptionMethod;
    if ((getDeletePrescriptionMethod = PrescriptionServiceGrpc.getDeletePrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getDeletePrescriptionMethod = PrescriptionServiceGrpc.getDeletePrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getDeletePrescriptionMethod = getDeletePrescriptionMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.DeletePrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeletePrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.DeletePrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("DeletePrescription"))
              .build();
        }
      }
    }
    return getDeletePrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetRequest,
      gaea.GaeaPrescription.PrescriptionGetResponse> getGetPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPrescription",
      requestType = gaea.GaeaPrescription.PrescriptionGetRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionGetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetRequest,
      gaea.GaeaPrescription.PrescriptionGetResponse> getGetPrescriptionMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetRequest, gaea.GaeaPrescription.PrescriptionGetResponse> getGetPrescriptionMethod;
    if ((getGetPrescriptionMethod = PrescriptionServiceGrpc.getGetPrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetPrescriptionMethod = PrescriptionServiceGrpc.getGetPrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getGetPrescriptionMethod = getGetPrescriptionMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionGetRequest, gaea.GaeaPrescription.PrescriptionGetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionGetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionGetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetPrescription"))
              .build();
        }
      }
    }
    return getGetPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionListRequest,
      gaea.GaeaPrescription.PrescriptionListResponse> getGetPrescriptionListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPrescriptionList",
      requestType = gaea.GaeaPrescription.PrescriptionListRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionListRequest,
      gaea.GaeaPrescription.PrescriptionListResponse> getGetPrescriptionListMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionListRequest, gaea.GaeaPrescription.PrescriptionListResponse> getGetPrescriptionListMethod;
    if ((getGetPrescriptionListMethod = PrescriptionServiceGrpc.getGetPrescriptionListMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetPrescriptionListMethod = PrescriptionServiceGrpc.getGetPrescriptionListMethod) == null) {
          PrescriptionServiceGrpc.getGetPrescriptionListMethod = getGetPrescriptionListMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionListRequest, gaea.GaeaPrescription.PrescriptionListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPrescriptionList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetPrescriptionList"))
              .build();
        }
      }
    }
    return getGetPrescriptionListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionDrugListRequest,
      gaea.GaeaPrescription.PrescriptionDrugListResponse> getGetDrugListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDrugList",
      requestType = gaea.GaeaPrescription.PrescriptionDrugListRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionDrugListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionDrugListRequest,
      gaea.GaeaPrescription.PrescriptionDrugListResponse> getGetDrugListMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionDrugListRequest, gaea.GaeaPrescription.PrescriptionDrugListResponse> getGetDrugListMethod;
    if ((getGetDrugListMethod = PrescriptionServiceGrpc.getGetDrugListMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetDrugListMethod = PrescriptionServiceGrpc.getGetDrugListMethod) == null) {
          PrescriptionServiceGrpc.getGetDrugListMethod = getGetDrugListMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionDrugListRequest, gaea.GaeaPrescription.PrescriptionDrugListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDrugList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionDrugListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionDrugListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetDrugList"))
              .build();
        }
      }
    }
    return getGetDrugListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionUpdateStateRequest,
      gaea.GaeaPrescription.PrescriptionUpdateStateResponse> getUpdateStateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateState",
      requestType = gaea.GaeaPrescription.PrescriptionUpdateStateRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionUpdateStateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionUpdateStateRequest,
      gaea.GaeaPrescription.PrescriptionUpdateStateResponse> getUpdateStateMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionUpdateStateRequest, gaea.GaeaPrescription.PrescriptionUpdateStateResponse> getUpdateStateMethod;
    if ((getUpdateStateMethod = PrescriptionServiceGrpc.getUpdateStateMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getUpdateStateMethod = PrescriptionServiceGrpc.getUpdateStateMethod) == null) {
          PrescriptionServiceGrpc.getUpdateStateMethod = getUpdateStateMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionUpdateStateRequest, gaea.GaeaPrescription.PrescriptionUpdateStateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateState"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionUpdateStateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionUpdateStateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("UpdateState"))
              .build();
        }
      }
    }
    return getUpdateStateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest,
      gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse> getGetOperationRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetOperationRecord",
      requestType = gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest,
      gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse> getGetOperationRecordMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest, gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse> getGetOperationRecordMethod;
    if ((getGetOperationRecordMethod = PrescriptionServiceGrpc.getGetOperationRecordMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetOperationRecordMethod = PrescriptionServiceGrpc.getGetOperationRecordMethod) == null) {
          PrescriptionServiceGrpc.getGetOperationRecordMethod = getGetOperationRecordMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest, gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetOperationRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetOperationRecord"))
              .build();
        }
      }
    }
    return getGetOperationRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetPrintDataRequest,
      gaea.GaeaPrescription.PrescriptionGetPrintDataResponse> getGetPrintDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPrintData",
      requestType = gaea.GaeaPrescription.PrescriptionGetPrintDataRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionGetPrintDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetPrintDataRequest,
      gaea.GaeaPrescription.PrescriptionGetPrintDataResponse> getGetPrintDataMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionGetPrintDataRequest, gaea.GaeaPrescription.PrescriptionGetPrintDataResponse> getGetPrintDataMethod;
    if ((getGetPrintDataMethod = PrescriptionServiceGrpc.getGetPrintDataMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetPrintDataMethod = PrescriptionServiceGrpc.getGetPrintDataMethod) == null) {
          PrescriptionServiceGrpc.getGetPrintDataMethod = getGetPrintDataMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionGetPrintDataRequest, gaea.GaeaPrescription.PrescriptionGetPrintDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPrintData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionGetPrintDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionGetPrintDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetPrintData"))
              .build();
        }
      }
    }
    return getGetPrintDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PaymentOrderPrintDataRequest,
      gaea.GaeaPrescription.PaymentOrderPrintDataResponse> getGetPaymentOrderPrintDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPaymentOrderPrintData",
      requestType = gaea.GaeaPrescription.PaymentOrderPrintDataRequest.class,
      responseType = gaea.GaeaPrescription.PaymentOrderPrintDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PaymentOrderPrintDataRequest,
      gaea.GaeaPrescription.PaymentOrderPrintDataResponse> getGetPaymentOrderPrintDataMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PaymentOrderPrintDataRequest, gaea.GaeaPrescription.PaymentOrderPrintDataResponse> getGetPaymentOrderPrintDataMethod;
    if ((getGetPaymentOrderPrintDataMethod = PrescriptionServiceGrpc.getGetPaymentOrderPrintDataMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetPaymentOrderPrintDataMethod = PrescriptionServiceGrpc.getGetPaymentOrderPrintDataMethod) == null) {
          PrescriptionServiceGrpc.getGetPaymentOrderPrintDataMethod = getGetPaymentOrderPrintDataMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PaymentOrderPrintDataRequest, gaea.GaeaPrescription.PaymentOrderPrintDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPaymentOrderPrintData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PaymentOrderPrintDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PaymentOrderPrintDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetPaymentOrderPrintData"))
              .build();
        }
      }
    }
    return getGetPaymentOrderPrintDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.SwitchPrescriptionTypeRequest,
      gaea.GaeaPrescription.SwitchPrescriptionTypeResponse> getSwitchPrescriptionTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SwitchPrescriptionType",
      requestType = gaea.GaeaPrescription.SwitchPrescriptionTypeRequest.class,
      responseType = gaea.GaeaPrescription.SwitchPrescriptionTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.SwitchPrescriptionTypeRequest,
      gaea.GaeaPrescription.SwitchPrescriptionTypeResponse> getSwitchPrescriptionTypeMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.SwitchPrescriptionTypeRequest, gaea.GaeaPrescription.SwitchPrescriptionTypeResponse> getSwitchPrescriptionTypeMethod;
    if ((getSwitchPrescriptionTypeMethod = PrescriptionServiceGrpc.getSwitchPrescriptionTypeMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getSwitchPrescriptionTypeMethod = PrescriptionServiceGrpc.getSwitchPrescriptionTypeMethod) == null) {
          PrescriptionServiceGrpc.getSwitchPrescriptionTypeMethod = getSwitchPrescriptionTypeMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.SwitchPrescriptionTypeRequest, gaea.GaeaPrescription.SwitchPrescriptionTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SwitchPrescriptionType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.SwitchPrescriptionTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.SwitchPrescriptionTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("SwitchPrescriptionType"))
              .build();
        }
      }
    }
    return getSwitchPrescriptionTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionNoRequest,
      gaea.GaeaPrescription.PrescriptionCheckResponse> getPrescriptionCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PrescriptionCheck",
      requestType = gaea.GaeaPrescription.PrescriptionNoRequest.class,
      responseType = gaea.GaeaPrescription.PrescriptionCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionNoRequest,
      gaea.GaeaPrescription.PrescriptionCheckResponse> getPrescriptionCheckMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.PrescriptionNoRequest, gaea.GaeaPrescription.PrescriptionCheckResponse> getPrescriptionCheckMethod;
    if ((getPrescriptionCheckMethod = PrescriptionServiceGrpc.getPrescriptionCheckMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getPrescriptionCheckMethod = PrescriptionServiceGrpc.getPrescriptionCheckMethod) == null) {
          PrescriptionServiceGrpc.getPrescriptionCheckMethod = getPrescriptionCheckMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.PrescriptionNoRequest, gaea.GaeaPrescription.PrescriptionCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PrescriptionCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.PrescriptionCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("PrescriptionCheck"))
              .build();
        }
      }
    }
    return getPrescriptionCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.CollectPrescriptionRequest,
      com.google.protobuf.Empty> getCollectPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CollectPrescription",
      requestType = gaea.GaeaPrescription.CollectPrescriptionRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.CollectPrescriptionRequest,
      com.google.protobuf.Empty> getCollectPrescriptionMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.CollectPrescriptionRequest, com.google.protobuf.Empty> getCollectPrescriptionMethod;
    if ((getCollectPrescriptionMethod = PrescriptionServiceGrpc.getCollectPrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getCollectPrescriptionMethod = PrescriptionServiceGrpc.getCollectPrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getCollectPrescriptionMethod = getCollectPrescriptionMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.CollectPrescriptionRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CollectPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.CollectPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("CollectPrescription"))
              .build();
        }
      }
    }
    return getCollectPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaPrescription.GetCollectedPrescriptionRequest,
      gaea.GaeaPrescription.GetCollectedPrescriptionResponse> getGetCollectedPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCollectedPrescription",
      requestType = gaea.GaeaPrescription.GetCollectedPrescriptionRequest.class,
      responseType = gaea.GaeaPrescription.GetCollectedPrescriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaPrescription.GetCollectedPrescriptionRequest,
      gaea.GaeaPrescription.GetCollectedPrescriptionResponse> getGetCollectedPrescriptionMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaPrescription.GetCollectedPrescriptionRequest, gaea.GaeaPrescription.GetCollectedPrescriptionResponse> getGetCollectedPrescriptionMethod;
    if ((getGetCollectedPrescriptionMethod = PrescriptionServiceGrpc.getGetCollectedPrescriptionMethod) == null) {
      synchronized (PrescriptionServiceGrpc.class) {
        if ((getGetCollectedPrescriptionMethod = PrescriptionServiceGrpc.getGetCollectedPrescriptionMethod) == null) {
          PrescriptionServiceGrpc.getGetCollectedPrescriptionMethod = getGetCollectedPrescriptionMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaPrescription.GetCollectedPrescriptionRequest, gaea.GaeaPrescription.GetCollectedPrescriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCollectedPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.GetCollectedPrescriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaPrescription.GetCollectedPrescriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PrescriptionServiceMethodDescriptorSupplier("GetCollectedPrescription"))
              .build();
        }
      }
    }
    return getGetCollectedPrescriptionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PrescriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceStub>() {
        @java.lang.Override
        public PrescriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceStub(channel, callOptions);
        }
      };
    return PrescriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PrescriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceBlockingStub>() {
        @java.lang.Override
        public PrescriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return PrescriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PrescriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PrescriptionServiceFutureStub>() {
        @java.lang.Override
        public PrescriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PrescriptionServiceFutureStub(channel, callOptions);
        }
      };
    return PrescriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PrescriptionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public void createUpdate(gaea.GaeaPrescription.PrescriptionCreateUpdateRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionCreateUpdateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(gaea.GaeaPrescription.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeletePrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据医嘱id获取处方详情
     * </pre>
     */
    public void getPrescription(gaea.GaeaPrescription.PrescriptionGetRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public void getPrescriptionList(gaea.GaeaPrescription.PrescriptionListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPrescriptionListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据处方id获取药材列表
     * </pre>
     */
    public void getDrugList(gaea.GaeaPrescription.PrescriptionDrugListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionDrugListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDrugListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public void updateState(gaea.GaeaPrescription.PrescriptionUpdateStateRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionUpdateStateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateStateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取处方单操作记录
     * </pre>
     */
    public void getOperationRecord(gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetOperationRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取处方单打印数据
     * </pre>
     */
    public void getPrintData(gaea.GaeaPrescription.PrescriptionGetPrintDataRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetPrintDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPrintDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 缴费单使用打印
     * </pre>
     */
    public void getPaymentOrderPrintData(gaea.GaeaPrescription.PaymentOrderPrintDataRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PaymentOrderPrintDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPaymentOrderPrintDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 切换处方类型
     * </pre>
     */
    public void switchPrescriptionType(gaea.GaeaPrescription.SwitchPrescriptionTypeRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.SwitchPrescriptionTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSwitchPrescriptionTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 处方单是否进行到调配(及已发药)阶段
     * </pre>
     */
    public void prescriptionCheck(gaea.GaeaPrescription.PrescriptionNoRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPrescriptionCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public void collectPrescription(gaea.GaeaPrescription.CollectPrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCollectPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public void getCollectedPrescription(gaea.GaeaPrescription.GetCollectedPrescriptionRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.GetCollectedPrescriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCollectedPrescriptionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionCreateUpdateRequest,
                gaea.GaeaPrescription.PrescriptionCreateUpdateResponse>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getDeletePrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.DeletePrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PRESCRIPTION)))
          .addMethod(
            getGetPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionGetRequest,
                gaea.GaeaPrescription.PrescriptionGetResponse>(
                  this, METHODID_GET_PRESCRIPTION)))
          .addMethod(
            getGetPrescriptionListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionListRequest,
                gaea.GaeaPrescription.PrescriptionListResponse>(
                  this, METHODID_GET_PRESCRIPTION_LIST)))
          .addMethod(
            getGetDrugListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionDrugListRequest,
                gaea.GaeaPrescription.PrescriptionDrugListResponse>(
                  this, METHODID_GET_DRUG_LIST)))
          .addMethod(
            getUpdateStateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionUpdateStateRequest,
                gaea.GaeaPrescription.PrescriptionUpdateStateResponse>(
                  this, METHODID_UPDATE_STATE)))
          .addMethod(
            getGetOperationRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest,
                gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse>(
                  this, METHODID_GET_OPERATION_RECORD)))
          .addMethod(
            getGetPrintDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionGetPrintDataRequest,
                gaea.GaeaPrescription.PrescriptionGetPrintDataResponse>(
                  this, METHODID_GET_PRINT_DATA)))
          .addMethod(
            getGetPaymentOrderPrintDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PaymentOrderPrintDataRequest,
                gaea.GaeaPrescription.PaymentOrderPrintDataResponse>(
                  this, METHODID_GET_PAYMENT_ORDER_PRINT_DATA)))
          .addMethod(
            getSwitchPrescriptionTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.SwitchPrescriptionTypeRequest,
                gaea.GaeaPrescription.SwitchPrescriptionTypeResponse>(
                  this, METHODID_SWITCH_PRESCRIPTION_TYPE)))
          .addMethod(
            getPrescriptionCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.PrescriptionNoRequest,
                gaea.GaeaPrescription.PrescriptionCheckResponse>(
                  this, METHODID_PRESCRIPTION_CHECK)))
          .addMethod(
            getCollectPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.CollectPrescriptionRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_COLLECT_PRESCRIPTION)))
          .addMethod(
            getGetCollectedPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaPrescription.GetCollectedPrescriptionRequest,
                gaea.GaeaPrescription.GetCollectedPrescriptionResponse>(
                  this, METHODID_GET_COLLECTED_PRESCRIPTION)))
          .build();
    }
  }

  /**
   */
  public static final class PrescriptionServiceStub extends io.grpc.stub.AbstractAsyncStub<PrescriptionServiceStub> {
    private PrescriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public void createUpdate(gaea.GaeaPrescription.PrescriptionCreateUpdateRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionCreateUpdateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public void deletePrescription(gaea.GaeaPrescription.DeletePrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据医嘱id获取处方详情
     * </pre>
     */
    public void getPrescription(gaea.GaeaPrescription.PrescriptionGetRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public void getPrescriptionList(gaea.GaeaPrescription.PrescriptionListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPrescriptionListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据处方id获取药材列表
     * </pre>
     */
    public void getDrugList(gaea.GaeaPrescription.PrescriptionDrugListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionDrugListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDrugListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public void updateState(gaea.GaeaPrescription.PrescriptionUpdateStateRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionUpdateStateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateStateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取处方单操作记录
     * </pre>
     */
    public void getOperationRecord(gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetOperationRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取处方单打印数据
     * </pre>
     */
    public void getPrintData(gaea.GaeaPrescription.PrescriptionGetPrintDataRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetPrintDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPrintDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 缴费单使用打印
     * </pre>
     */
    public void getPaymentOrderPrintData(gaea.GaeaPrescription.PaymentOrderPrintDataRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PaymentOrderPrintDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPaymentOrderPrintDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 切换处方类型
     * </pre>
     */
    public void switchPrescriptionType(gaea.GaeaPrescription.SwitchPrescriptionTypeRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.SwitchPrescriptionTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSwitchPrescriptionTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 处方单是否进行到调配(及已发药)阶段
     * </pre>
     */
    public void prescriptionCheck(gaea.GaeaPrescription.PrescriptionNoRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPrescriptionCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public void collectPrescription(gaea.GaeaPrescription.CollectPrescriptionRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCollectPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public void getCollectedPrescription(gaea.GaeaPrescription.GetCollectedPrescriptionRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaPrescription.GetCollectedPrescriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCollectedPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PrescriptionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PrescriptionServiceBlockingStub> {
    private PrescriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionCreateUpdateResponse createUpdate(gaea.GaeaPrescription.PrescriptionCreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.protobuf.Empty deletePrescription(gaea.GaeaPrescription.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeletePrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据医嘱id获取处方详情
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionGetResponse getPrescription(gaea.GaeaPrescription.PrescriptionGetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionListResponse getPrescriptionList(gaea.GaeaPrescription.PrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPrescriptionListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据处方id获取药材列表
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionDrugListResponse getDrugList(gaea.GaeaPrescription.PrescriptionDrugListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDrugListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionUpdateStateResponse updateState(gaea.GaeaPrescription.PrescriptionUpdateStateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateStateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取处方单操作记录
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse getOperationRecord(gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetOperationRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取处方单打印数据
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionGetPrintDataResponse getPrintData(gaea.GaeaPrescription.PrescriptionGetPrintDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPrintDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 缴费单使用打印
     * </pre>
     */
    public gaea.GaeaPrescription.PaymentOrderPrintDataResponse getPaymentOrderPrintData(gaea.GaeaPrescription.PaymentOrderPrintDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPaymentOrderPrintDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 切换处方类型
     * </pre>
     */
    public gaea.GaeaPrescription.SwitchPrescriptionTypeResponse switchPrescriptionType(gaea.GaeaPrescription.SwitchPrescriptionTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSwitchPrescriptionTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 处方单是否进行到调配(及已发药)阶段
     * </pre>
     */
    public gaea.GaeaPrescription.PrescriptionCheckResponse prescriptionCheck(gaea.GaeaPrescription.PrescriptionNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPrescriptionCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public com.google.protobuf.Empty collectPrescription(gaea.GaeaPrescription.CollectPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCollectPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public gaea.GaeaPrescription.GetCollectedPrescriptionResponse getCollectedPrescription(gaea.GaeaPrescription.GetCollectedPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCollectedPrescriptionMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PrescriptionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PrescriptionServiceFutureStub> {
    private PrescriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PrescriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PrescriptionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建或更新处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionCreateUpdateResponse> createUpdate(
        gaea.GaeaPrescription.PrescriptionCreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deletePrescription(
        gaea.GaeaPrescription.DeletePrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeletePrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据医嘱id获取处方详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionGetResponse> getPrescription(
        gaea.GaeaPrescription.PrescriptionGetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取处方列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionListResponse> getPrescriptionList(
        gaea.GaeaPrescription.PrescriptionListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPrescriptionListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据处方id获取药材列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionDrugListResponse> getDrugList(
        gaea.GaeaPrescription.PrescriptionDrugListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDrugListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新处方状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionUpdateStateResponse> updateState(
        gaea.GaeaPrescription.PrescriptionUpdateStateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateStateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取处方单操作记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse> getOperationRecord(
        gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetOperationRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取处方单打印数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionGetPrintDataResponse> getPrintData(
        gaea.GaeaPrescription.PrescriptionGetPrintDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPrintDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 缴费单使用打印
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PaymentOrderPrintDataResponse> getPaymentOrderPrintData(
        gaea.GaeaPrescription.PaymentOrderPrintDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPaymentOrderPrintDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 切换处方类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.SwitchPrescriptionTypeResponse> switchPrescriptionType(
        gaea.GaeaPrescription.SwitchPrescriptionTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSwitchPrescriptionTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 处方单是否进行到调配(及已发药)阶段
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.PrescriptionCheckResponse> prescriptionCheck(
        gaea.GaeaPrescription.PrescriptionNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPrescriptionCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 收藏处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> collectPrescription(
        gaea.GaeaPrescription.CollectPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCollectPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取已收藏的处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaPrescription.GetCollectedPrescriptionResponse> getCollectedPrescription(
        gaea.GaeaPrescription.GetCollectedPrescriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCollectedPrescriptionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;
  private static final int METHODID_DELETE_PRESCRIPTION = 1;
  private static final int METHODID_GET_PRESCRIPTION = 2;
  private static final int METHODID_GET_PRESCRIPTION_LIST = 3;
  private static final int METHODID_GET_DRUG_LIST = 4;
  private static final int METHODID_UPDATE_STATE = 5;
  private static final int METHODID_GET_OPERATION_RECORD = 6;
  private static final int METHODID_GET_PRINT_DATA = 7;
  private static final int METHODID_GET_PAYMENT_ORDER_PRINT_DATA = 8;
  private static final int METHODID_SWITCH_PRESCRIPTION_TYPE = 9;
  private static final int METHODID_PRESCRIPTION_CHECK = 10;
  private static final int METHODID_COLLECT_PRESCRIPTION = 11;
  private static final int METHODID_GET_COLLECTED_PRESCRIPTION = 12;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PrescriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PrescriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((gaea.GaeaPrescription.PrescriptionCreateUpdateRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionCreateUpdateResponse>) responseObserver);
          break;
        case METHODID_DELETE_PRESCRIPTION:
          serviceImpl.deletePrescription((gaea.GaeaPrescription.DeletePrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_PRESCRIPTION:
          serviceImpl.getPrescription((gaea.GaeaPrescription.PrescriptionGetRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetResponse>) responseObserver);
          break;
        case METHODID_GET_PRESCRIPTION_LIST:
          serviceImpl.getPrescriptionList((gaea.GaeaPrescription.PrescriptionListRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionListResponse>) responseObserver);
          break;
        case METHODID_GET_DRUG_LIST:
          serviceImpl.getDrugList((gaea.GaeaPrescription.PrescriptionDrugListRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionDrugListResponse>) responseObserver);
          break;
        case METHODID_UPDATE_STATE:
          serviceImpl.updateState((gaea.GaeaPrescription.PrescriptionUpdateStateRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionUpdateStateResponse>) responseObserver);
          break;
        case METHODID_GET_OPERATION_RECORD:
          serviceImpl.getOperationRecord((gaea.GaeaPrescription.PrescriptionGetOperationRecordRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetOperationRecordResponse>) responseObserver);
          break;
        case METHODID_GET_PRINT_DATA:
          serviceImpl.getPrintData((gaea.GaeaPrescription.PrescriptionGetPrintDataRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionGetPrintDataResponse>) responseObserver);
          break;
        case METHODID_GET_PAYMENT_ORDER_PRINT_DATA:
          serviceImpl.getPaymentOrderPrintData((gaea.GaeaPrescription.PaymentOrderPrintDataRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PaymentOrderPrintDataResponse>) responseObserver);
          break;
        case METHODID_SWITCH_PRESCRIPTION_TYPE:
          serviceImpl.switchPrescriptionType((gaea.GaeaPrescription.SwitchPrescriptionTypeRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.SwitchPrescriptionTypeResponse>) responseObserver);
          break;
        case METHODID_PRESCRIPTION_CHECK:
          serviceImpl.prescriptionCheck((gaea.GaeaPrescription.PrescriptionNoRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.PrescriptionCheckResponse>) responseObserver);
          break;
        case METHODID_COLLECT_PRESCRIPTION:
          serviceImpl.collectPrescription((gaea.GaeaPrescription.CollectPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_COLLECTED_PRESCRIPTION:
          serviceImpl.getCollectedPrescription((gaea.GaeaPrescription.GetCollectedPrescriptionRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaPrescription.GetCollectedPrescriptionResponse>) responseObserver);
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

  private static abstract class PrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PrescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.GaeaPrescription.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PrescriptionService");
    }
  }

  private static final class PrescriptionServiceFileDescriptorSupplier
      extends PrescriptionServiceBaseDescriptorSupplier {
    PrescriptionServiceFileDescriptorSupplier() {}
  }

  private static final class PrescriptionServiceMethodDescriptorSupplier
      extends PrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PrescriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PrescriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PrescriptionServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getDeletePrescriptionMethod())
              .addMethod(getGetPrescriptionMethod())
              .addMethod(getGetPrescriptionListMethod())
              .addMethod(getGetDrugListMethod())
              .addMethod(getUpdateStateMethod())
              .addMethod(getGetOperationRecordMethod())
              .addMethod(getGetPrintDataMethod())
              .addMethod(getGetPaymentOrderPrintDataMethod())
              .addMethod(getSwitchPrescriptionTypeMethod())
              .addMethod(getPrescriptionCheckMethod())
              .addMethod(getCollectPrescriptionMethod())
              .addMethod(getGetCollectedPrescriptionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
