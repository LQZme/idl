package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/order/OrderService.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OrderServiceGrpc {

  private OrderServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.OrderService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderCreateRequest,
      thallo.ThalloOrderService.ExternalTreatmentOrder> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = thallo.ThalloOrderService.OrderCreateRequest.class,
      responseType = thallo.ThalloOrderService.ExternalTreatmentOrder.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderCreateRequest,
      thallo.ThalloOrderService.ExternalTreatmentOrder> getCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderCreateRequest, thallo.ThalloOrderService.ExternalTreatmentOrder> getCreateMethod;
    if ((getCreateMethod = OrderServiceGrpc.getCreateMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getCreateMethod = OrderServiceGrpc.getCreateMethod) == null) {
          OrderServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderCreateRequest, thallo.ThalloOrderService.ExternalTreatmentOrder>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderCreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.ExternalTreatmentOrder.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderGetRequest,
      thallo.ThalloOrderService.OrderDetail> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = thallo.ThalloOrderService.OrderGetRequest.class,
      responseType = thallo.ThalloOrderService.OrderDetail.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderGetRequest,
      thallo.ThalloOrderService.OrderDetail> getGetMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderGetRequest, thallo.ThalloOrderService.OrderDetail> getGetMethod;
    if ((getGetMethod = OrderServiceGrpc.getGetMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getGetMethod = OrderServiceGrpc.getGetMethod) == null) {
          OrderServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderGetRequest, thallo.ThalloOrderService.OrderDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderGetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderDetail.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderPageRequest,
      thallo.ThalloOrderService.OrderPageResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = thallo.ThalloOrderService.OrderPageRequest.class,
      responseType = thallo.ThalloOrderService.OrderPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderPageRequest,
      thallo.ThalloOrderService.OrderPageResponse> getListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderPageRequest, thallo.ThalloOrderService.OrderPageResponse> getListMethod;
    if ((getListMethod = OrderServiceGrpc.getListMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getListMethod = OrderServiceGrpc.getListMethod) == null) {
          OrderServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderPageRequest, thallo.ThalloOrderService.OrderPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      thallo.ThalloOrderService.OrderPrintResponse> getOrderPrintMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OrderPrint",
      requestType = thallo.ThalloOrderService.OrderNoRequest.class,
      responseType = thallo.ThalloOrderService.OrderPrintResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      thallo.ThalloOrderService.OrderPrintResponse> getOrderPrintMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest, thallo.ThalloOrderService.OrderPrintResponse> getOrderPrintMethod;
    if ((getOrderPrintMethod = OrderServiceGrpc.getOrderPrintMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getOrderPrintMethod = OrderServiceGrpc.getOrderPrintMethod) == null) {
          OrderServiceGrpc.getOrderPrintMethod = getOrderPrintMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderNoRequest, thallo.ThalloOrderService.OrderPrintResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OrderPrint"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderPrintResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("OrderPrint"))
              .build();
        }
      }
    }
    return getOrderPrintMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      thallo.ThalloOrderService.OrderStatisticResponse> getOrderStatisticMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OrderStatistic",
      requestType = thallo.ThalloOrderService.OrderNoRequest.class,
      responseType = thallo.ThalloOrderService.OrderStatisticResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      thallo.ThalloOrderService.OrderStatisticResponse> getOrderStatisticMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest, thallo.ThalloOrderService.OrderStatisticResponse> getOrderStatisticMethod;
    if ((getOrderStatisticMethod = OrderServiceGrpc.getOrderStatisticMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getOrderStatisticMethod = OrderServiceGrpc.getOrderStatisticMethod) == null) {
          OrderServiceGrpc.getOrderStatisticMethod = getOrderStatisticMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderNoRequest, thallo.ThalloOrderService.OrderStatisticResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OrderStatistic"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderStatisticResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("OrderStatistic"))
              .build();
        }
      }
    }
    return getOrderStatisticMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.ListExecRecordRequest,
      thallo.ThalloOrderService.ListExecRecordResponse> getListExecRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListExecRecord",
      requestType = thallo.ThalloOrderService.ListExecRecordRequest.class,
      responseType = thallo.ThalloOrderService.ListExecRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.ListExecRecordRequest,
      thallo.ThalloOrderService.ListExecRecordResponse> getListExecRecordMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.ListExecRecordRequest, thallo.ThalloOrderService.ListExecRecordResponse> getListExecRecordMethod;
    if ((getListExecRecordMethod = OrderServiceGrpc.getListExecRecordMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getListExecRecordMethod = OrderServiceGrpc.getListExecRecordMethod) == null) {
          OrderServiceGrpc.getListExecRecordMethod = getListExecRecordMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.ListExecRecordRequest, thallo.ThalloOrderService.ListExecRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListExecRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.ListExecRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.ListExecRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("ListExecRecord"))
              .build();
        }
      }
    }
    return getListExecRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.AppointmentExecPageRequest,
      thallo.ThalloOrderService.AppointmentExecPageResponse> getAppointmentExecPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AppointmentExecPage",
      requestType = thallo.ThalloOrderService.AppointmentExecPageRequest.class,
      responseType = thallo.ThalloOrderService.AppointmentExecPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.AppointmentExecPageRequest,
      thallo.ThalloOrderService.AppointmentExecPageResponse> getAppointmentExecPageMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.AppointmentExecPageRequest, thallo.ThalloOrderService.AppointmentExecPageResponse> getAppointmentExecPageMethod;
    if ((getAppointmentExecPageMethod = OrderServiceGrpc.getAppointmentExecPageMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getAppointmentExecPageMethod = OrderServiceGrpc.getAppointmentExecPageMethod) == null) {
          OrderServiceGrpc.getAppointmentExecPageMethod = getAppointmentExecPageMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.AppointmentExecPageRequest, thallo.ThalloOrderService.AppointmentExecPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AppointmentExecPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.AppointmentExecPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.AppointmentExecPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("AppointmentExecPage"))
              .build();
        }
      }
    }
    return getAppointmentExecPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchAppointRequest,
      com.google.protobuf.Empty> getBatchAppointmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchAppointment",
      requestType = thallo.ThalloOrderService.BatchAppointRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchAppointRequest,
      com.google.protobuf.Empty> getBatchAppointmentMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchAppointRequest, com.google.protobuf.Empty> getBatchAppointmentMethod;
    if ((getBatchAppointmentMethod = OrderServiceGrpc.getBatchAppointmentMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getBatchAppointmentMethod = OrderServiceGrpc.getBatchAppointmentMethod) == null) {
          OrderServiceGrpc.getBatchAppointmentMethod = getBatchAppointmentMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.BatchAppointRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchAppointment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.BatchAppointRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("BatchAppointment"))
              .build();
        }
      }
    }
    return getBatchAppointmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.AppointmentCancelRequest,
      com.google.protobuf.Empty> getAppointmentCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AppointmentCancel",
      requestType = thallo.ThalloOrderService.AppointmentCancelRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.AppointmentCancelRequest,
      com.google.protobuf.Empty> getAppointmentCancelMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.AppointmentCancelRequest, com.google.protobuf.Empty> getAppointmentCancelMethod;
    if ((getAppointmentCancelMethod = OrderServiceGrpc.getAppointmentCancelMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getAppointmentCancelMethod = OrderServiceGrpc.getAppointmentCancelMethod) == null) {
          OrderServiceGrpc.getAppointmentCancelMethod = getAppointmentCancelMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.AppointmentCancelRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AppointmentCancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.AppointmentCancelRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("AppointmentCancel"))
              .build();
        }
      }
    }
    return getAppointmentCancelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderAndroidPageRequest,
      thallo.ThalloOrderService.OrderAndroidPageResponse> getQueryAllExecRecordPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryAllExecRecordPage",
      requestType = thallo.ThalloOrderService.OrderAndroidPageRequest.class,
      responseType = thallo.ThalloOrderService.OrderAndroidPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderAndroidPageRequest,
      thallo.ThalloOrderService.OrderAndroidPageResponse> getQueryAllExecRecordPageMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderAndroidPageRequest, thallo.ThalloOrderService.OrderAndroidPageResponse> getQueryAllExecRecordPageMethod;
    if ((getQueryAllExecRecordPageMethod = OrderServiceGrpc.getQueryAllExecRecordPageMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getQueryAllExecRecordPageMethod = OrderServiceGrpc.getQueryAllExecRecordPageMethod) == null) {
          OrderServiceGrpc.getQueryAllExecRecordPageMethod = getQueryAllExecRecordPageMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderAndroidPageRequest, thallo.ThalloOrderService.OrderAndroidPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryAllExecRecordPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderAndroidPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderAndroidPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("QueryAllExecRecordPage"))
              .build();
        }
      }
    }
    return getQueryAllExecRecordPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.ExecRequest,
      com.google.protobuf.Empty> getExecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Exec",
      requestType = thallo.ThalloOrderService.ExecRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.ExecRequest,
      com.google.protobuf.Empty> getExecMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.ExecRequest, com.google.protobuf.Empty> getExecMethod;
    if ((getExecMethod = OrderServiceGrpc.getExecMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getExecMethod = OrderServiceGrpc.getExecMethod) == null) {
          OrderServiceGrpc.getExecMethod = getExecMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.ExecRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Exec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.ExecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("Exec"))
              .build();
        }
      }
    }
    return getExecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchExecRequest,
      com.google.protobuf.Empty> getBatchExecMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchExec",
      requestType = thallo.ThalloOrderService.BatchExecRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchExecRequest,
      com.google.protobuf.Empty> getBatchExecMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchExecRequest, com.google.protobuf.Empty> getBatchExecMethod;
    if ((getBatchExecMethod = OrderServiceGrpc.getBatchExecMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getBatchExecMethod = OrderServiceGrpc.getBatchExecMethod) == null) {
          OrderServiceGrpc.getBatchExecMethod = getBatchExecMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.BatchExecRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchExec"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.BatchExecRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("BatchExec"))
              .build();
        }
      }
    }
    return getBatchExecMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.PrintSituationRequest,
      thallo.ThalloOrderService.PrintSituationResponse> getPrintSituationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PrintSituation",
      requestType = thallo.ThalloOrderService.PrintSituationRequest.class,
      responseType = thallo.ThalloOrderService.PrintSituationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.PrintSituationRequest,
      thallo.ThalloOrderService.PrintSituationResponse> getPrintSituationMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.PrintSituationRequest, thallo.ThalloOrderService.PrintSituationResponse> getPrintSituationMethod;
    if ((getPrintSituationMethod = OrderServiceGrpc.getPrintSituationMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getPrintSituationMethod = OrderServiceGrpc.getPrintSituationMethod) == null) {
          OrderServiceGrpc.getPrintSituationMethod = getPrintSituationMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.PrintSituationRequest, thallo.ThalloOrderService.PrintSituationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PrintSituation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.PrintSituationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.PrintSituationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("PrintSituation"))
              .build();
        }
      }
    }
    return getPrintSituationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.GetExecRecordRequest,
      thallo.ThalloOrderService.GetExecRecordResponse> getGetExecRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetExecRecord",
      requestType = thallo.ThalloOrderService.GetExecRecordRequest.class,
      responseType = thallo.ThalloOrderService.GetExecRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.GetExecRecordRequest,
      thallo.ThalloOrderService.GetExecRecordResponse> getGetExecRecordMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.GetExecRecordRequest, thallo.ThalloOrderService.GetExecRecordResponse> getGetExecRecordMethod;
    if ((getGetExecRecordMethod = OrderServiceGrpc.getGetExecRecordMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getGetExecRecordMethod = OrderServiceGrpc.getGetExecRecordMethod) == null) {
          OrderServiceGrpc.getGetExecRecordMethod = getGetExecRecordMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.GetExecRecordRequest, thallo.ThalloOrderService.GetExecRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetExecRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.GetExecRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.GetExecRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("GetExecRecord"))
              .build();
        }
      }
    }
    return getGetExecRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest,
      com.google.protobuf.Empty> getInvalidMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Invalid",
      requestType = thallo.ThalloOrderService.InvalidRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest,
      com.google.protobuf.Empty> getInvalidMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.InvalidRequest, com.google.protobuf.Empty> getInvalidMethod;
    if ((getInvalidMethod = OrderServiceGrpc.getInvalidMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getInvalidMethod = OrderServiceGrpc.getInvalidMethod) == null) {
          OrderServiceGrpc.getInvalidMethod = getInvalidMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.InvalidRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Invalid"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.InvalidRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("Invalid"))
              .build();
        }
      }
    }
    return getInvalidMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.UpdateTreatmentStateRequest,
      com.google.protobuf.Empty> getUpdateTreatmentStateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTreatmentState",
      requestType = thallo.ThalloOrderService.UpdateTreatmentStateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.UpdateTreatmentStateRequest,
      com.google.protobuf.Empty> getUpdateTreatmentStateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.UpdateTreatmentStateRequest, com.google.protobuf.Empty> getUpdateTreatmentStateMethod;
    if ((getUpdateTreatmentStateMethod = OrderServiceGrpc.getUpdateTreatmentStateMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getUpdateTreatmentStateMethod = OrderServiceGrpc.getUpdateTreatmentStateMethod) == null) {
          OrderServiceGrpc.getUpdateTreatmentStateMethod = getUpdateTreatmentStateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.UpdateTreatmentStateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTreatmentState"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.UpdateTreatmentStateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("UpdateTreatmentState"))
              .build();
        }
      }
    }
    return getUpdateTreatmentStateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.TreatmentBtnStateRequest,
      thallo.ThalloOrderService.TreatmentBtnStateResponse> getGetTreatmentBtnStateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTreatmentBtnState",
      requestType = thallo.ThalloOrderService.TreatmentBtnStateRequest.class,
      responseType = thallo.ThalloOrderService.TreatmentBtnStateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.TreatmentBtnStateRequest,
      thallo.ThalloOrderService.TreatmentBtnStateResponse> getGetTreatmentBtnStateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.TreatmentBtnStateRequest, thallo.ThalloOrderService.TreatmentBtnStateResponse> getGetTreatmentBtnStateMethod;
    if ((getGetTreatmentBtnStateMethod = OrderServiceGrpc.getGetTreatmentBtnStateMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getGetTreatmentBtnStateMethod = OrderServiceGrpc.getGetTreatmentBtnStateMethod) == null) {
          OrderServiceGrpc.getGetTreatmentBtnStateMethod = getGetTreatmentBtnStateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.TreatmentBtnStateRequest, thallo.ThalloOrderService.TreatmentBtnStateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTreatmentBtnState"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.TreatmentBtnStateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.TreatmentBtnStateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("GetTreatmentBtnState"))
              .build();
        }
      }
    }
    return getGetTreatmentBtnStateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchUpdateTreatmentListRequest,
      com.google.protobuf.Empty> getUpdatePhysiotherapistsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePhysiotherapists",
      requestType = thallo.ThalloOrderService.BatchUpdateTreatmentListRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchUpdateTreatmentListRequest,
      com.google.protobuf.Empty> getUpdatePhysiotherapistsMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.BatchUpdateTreatmentListRequest, com.google.protobuf.Empty> getUpdatePhysiotherapistsMethod;
    if ((getUpdatePhysiotherapistsMethod = OrderServiceGrpc.getUpdatePhysiotherapistsMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getUpdatePhysiotherapistsMethod = OrderServiceGrpc.getUpdatePhysiotherapistsMethod) == null) {
          OrderServiceGrpc.getUpdatePhysiotherapistsMethod = getUpdatePhysiotherapistsMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.BatchUpdateTreatmentListRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePhysiotherapists"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.BatchUpdateTreatmentListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("UpdatePhysiotherapists"))
              .build();
        }
      }
    }
    return getUpdatePhysiotherapistsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      com.google.protobuf.Empty> getCronJobMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "cronJob",
      requestType = com.google.protobuf.Empty.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      com.google.protobuf.Empty> getCronJobMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, com.google.protobuf.Empty> getCronJobMethod;
    if ((getCronJobMethod = OrderServiceGrpc.getCronJobMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getCronJobMethod = OrderServiceGrpc.getCronJobMethod) == null) {
          OrderServiceGrpc.getCronJobMethod = getCronJobMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "cronJob"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("cronJob"))
              .build();
        }
      }
    }
    return getCronJobMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.AndroidListRequest,
      thallo.ThalloOrderService.AndroidListResponse> getAndroidSelectListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AndroidSelectList",
      requestType = thallo.ThalloOrderService.AndroidListRequest.class,
      responseType = thallo.ThalloOrderService.AndroidListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.AndroidListRequest,
      thallo.ThalloOrderService.AndroidListResponse> getAndroidSelectListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.AndroidListRequest, thallo.ThalloOrderService.AndroidListResponse> getAndroidSelectListMethod;
    if ((getAndroidSelectListMethod = OrderServiceGrpc.getAndroidSelectListMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getAndroidSelectListMethod = OrderServiceGrpc.getAndroidSelectListMethod) == null) {
          OrderServiceGrpc.getAndroidSelectListMethod = getAndroidSelectListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.AndroidListRequest, thallo.ThalloOrderService.AndroidListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AndroidSelectList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.AndroidListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.AndroidListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("AndroidSelectList"))
              .build();
        }
      }
    }
    return getAndroidSelectListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      thallo.ThalloOrderService.OrderCheckResponse> getOrderCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "OrderCheck",
      requestType = thallo.ThalloOrderService.OrderNoRequest.class,
      responseType = thallo.ThalloOrderService.OrderCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      thallo.ThalloOrderService.OrderCheckResponse> getOrderCheckMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest, thallo.ThalloOrderService.OrderCheckResponse> getOrderCheckMethod;
    if ((getOrderCheckMethod = OrderServiceGrpc.getOrderCheckMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getOrderCheckMethod = OrderServiceGrpc.getOrderCheckMethod) == null) {
          OrderServiceGrpc.getOrderCheckMethod = getOrderCheckMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderNoRequest, thallo.ThalloOrderService.OrderCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "OrderCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("OrderCheck"))
              .build();
        }
      }
    }
    return getOrderCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      com.google.protobuf.Empty> getCreatePaymentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "createPayment",
      requestType = thallo.ThalloOrderService.OrderNoRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest,
      com.google.protobuf.Empty> getCreatePaymentMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloOrderService.OrderNoRequest, com.google.protobuf.Empty> getCreatePaymentMethod;
    if ((getCreatePaymentMethod = OrderServiceGrpc.getCreatePaymentMethod) == null) {
      synchronized (OrderServiceGrpc.class) {
        if ((getCreatePaymentMethod = OrderServiceGrpc.getCreatePaymentMethod) == null) {
          OrderServiceGrpc.getCreatePaymentMethod = getCreatePaymentMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloOrderService.OrderNoRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "createPayment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloOrderService.OrderNoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new OrderServiceMethodDescriptorSupplier("createPayment"))
              .build();
        }
      }
    }
    return getCreatePaymentMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OrderServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrderServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrderServiceStub>() {
        @java.lang.Override
        public OrderServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrderServiceStub(channel, callOptions);
        }
      };
    return OrderServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OrderServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrderServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrderServiceBlockingStub>() {
        @java.lang.Override
        public OrderServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrderServiceBlockingStub(channel, callOptions);
        }
      };
    return OrderServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OrderServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrderServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrderServiceFutureStub>() {
        @java.lang.Override
        public OrderServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrderServiceFutureStub(channel, callOptions);
        }
      };
    return OrderServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class OrderServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public void create(thallo.ThalloOrderService.OrderCreateRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ExternalTreatmentOrder> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(thallo.ThalloOrderService.OrderGetRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderDetail> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(thallo.ThalloOrderService.OrderPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     *外治订单打印
     * </pre>
     */
    public void orderPrint(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderPrintResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOrderPrintMethod(), responseObserver);
    }

    /**
     * <pre>
     *外治订单统计
     * </pre>
     */
    public void orderStatistic(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderStatisticResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOrderStatisticMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public void listExecRecord(thallo.ThalloOrderService.ListExecRecordRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ListExecRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListExecRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 预约列表
     * </pre>
     */
    public void appointmentExecPage(thallo.ThalloOrderService.AppointmentExecPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.AppointmentExecPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAppointmentExecPageMethod(), responseObserver);
    }

    /**
     * <pre>
     *预约
     * </pre>
     */
    public void batchAppointment(thallo.ThalloOrderService.BatchAppointRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchAppointmentMethod(), responseObserver);
    }

    /**
     * <pre>
     *取消预约
     * </pre>
     */
    public void appointmentCancel(thallo.ThalloOrderService.AppointmentCancelRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAppointmentCancelMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public void queryAllExecRecordPage(thallo.ThalloOrderService.OrderAndroidPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderAndroidPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryAllExecRecordPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public void exec(thallo.ThalloOrderService.ExecRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExecMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量执行
     * </pre>
     */
    public void batchExec(thallo.ThalloOrderService.BatchExecRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchExecMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public void printSituation(thallo.ThalloOrderService.PrintSituationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.PrintSituationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPrintSituationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public void getExecRecord(thallo.ThalloOrderService.GetExecRecordRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.GetExecRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetExecRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public void invalid(thallo.ThalloOrderService.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInvalidMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新治疗状态
     * </pre>
     */
    public void updateTreatmentState(thallo.ThalloOrderService.UpdateTreatmentStateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTreatmentStateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取治疗按钮状态
     * </pre>
     */
    public void getTreatmentBtnState(thallo.ThalloOrderService.TreatmentBtnStateRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.TreatmentBtnStateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTreatmentBtnStateMethod(), responseObserver);
    }

    /**
     * <pre>
     *外治屏批量保存理疗师
     * </pre>
     */
    public void updatePhysiotherapists(thallo.ThalloOrderService.BatchUpdateTreatmentListRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePhysiotherapistsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 外治屏执行中记录更新为执行完成
     * </pre>
     */
    public void cronJob(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCronJobMethod(), responseObserver);
    }

    /**
     * <pre>
     * 外治屏项目名称下拉选
     * </pre>
     */
    public void androidSelectList(thallo.ThalloOrderService.AndroidListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.AndroidListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAndroidSelectListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 外治订单下是否存在执行中(及已完成)项目
     * </pre>
     */
    public void orderCheck(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getOrderCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     *手动生成缴费单
     * </pre>
     */
    public void createPayment(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePaymentMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderCreateRequest,
                thallo.ThalloOrderService.ExternalTreatmentOrder>(
                  this, METHODID_CREATE)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderGetRequest,
                thallo.ThalloOrderService.OrderDetail>(
                  this, METHODID_GET)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderPageRequest,
                thallo.ThalloOrderService.OrderPageResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getOrderPrintMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderNoRequest,
                thallo.ThalloOrderService.OrderPrintResponse>(
                  this, METHODID_ORDER_PRINT)))
          .addMethod(
            getOrderStatisticMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderNoRequest,
                thallo.ThalloOrderService.OrderStatisticResponse>(
                  this, METHODID_ORDER_STATISTIC)))
          .addMethod(
            getListExecRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.ListExecRecordRequest,
                thallo.ThalloOrderService.ListExecRecordResponse>(
                  this, METHODID_LIST_EXEC_RECORD)))
          .addMethod(
            getAppointmentExecPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.AppointmentExecPageRequest,
                thallo.ThalloOrderService.AppointmentExecPageResponse>(
                  this, METHODID_APPOINTMENT_EXEC_PAGE)))
          .addMethod(
            getBatchAppointmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.BatchAppointRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_BATCH_APPOINTMENT)))
          .addMethod(
            getAppointmentCancelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.AppointmentCancelRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_APPOINTMENT_CANCEL)))
          .addMethod(
            getQueryAllExecRecordPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderAndroidPageRequest,
                thallo.ThalloOrderService.OrderAndroidPageResponse>(
                  this, METHODID_QUERY_ALL_EXEC_RECORD_PAGE)))
          .addMethod(
            getExecMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.ExecRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_EXEC)))
          .addMethod(
            getBatchExecMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.BatchExecRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_BATCH_EXEC)))
          .addMethod(
            getPrintSituationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.PrintSituationRequest,
                thallo.ThalloOrderService.PrintSituationResponse>(
                  this, METHODID_PRINT_SITUATION)))
          .addMethod(
            getGetExecRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.GetExecRecordRequest,
                thallo.ThalloOrderService.GetExecRecordResponse>(
                  this, METHODID_GET_EXEC_RECORD)))
          .addMethod(
            getInvalidMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.InvalidRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_INVALID)))
          .addMethod(
            getUpdateTreatmentStateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.UpdateTreatmentStateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_TREATMENT_STATE)))
          .addMethod(
            getGetTreatmentBtnStateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.TreatmentBtnStateRequest,
                thallo.ThalloOrderService.TreatmentBtnStateResponse>(
                  this, METHODID_GET_TREATMENT_BTN_STATE)))
          .addMethod(
            getUpdatePhysiotherapistsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.BatchUpdateTreatmentListRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_PHYSIOTHERAPISTS)))
          .addMethod(
            getCronJobMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                com.google.protobuf.Empty>(
                  this, METHODID_CRON_JOB)))
          .addMethod(
            getAndroidSelectListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.AndroidListRequest,
                thallo.ThalloOrderService.AndroidListResponse>(
                  this, METHODID_ANDROID_SELECT_LIST)))
          .addMethod(
            getOrderCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderNoRequest,
                thallo.ThalloOrderService.OrderCheckResponse>(
                  this, METHODID_ORDER_CHECK)))
          .addMethod(
            getCreatePaymentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloOrderService.OrderNoRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_PAYMENT)))
          .build();
    }
  }

  /**
   */
  public static final class OrderServiceStub extends io.grpc.stub.AbstractAsyncStub<OrderServiceStub> {
    private OrderServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrderServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public void create(thallo.ThalloOrderService.OrderCreateRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ExternalTreatmentOrder> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(thallo.ThalloOrderService.OrderGetRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderDetail> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(thallo.ThalloOrderService.OrderPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *外治订单打印
     * </pre>
     */
    public void orderPrint(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderPrintResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOrderPrintMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *外治订单统计
     * </pre>
     */
    public void orderStatistic(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderStatisticResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOrderStatisticMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public void listExecRecord(thallo.ThalloOrderService.ListExecRecordRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ListExecRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListExecRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 预约列表
     * </pre>
     */
    public void appointmentExecPage(thallo.ThalloOrderService.AppointmentExecPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.AppointmentExecPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAppointmentExecPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *预约
     * </pre>
     */
    public void batchAppointment(thallo.ThalloOrderService.BatchAppointRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchAppointmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *取消预约
     * </pre>
     */
    public void appointmentCancel(thallo.ThalloOrderService.AppointmentCancelRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAppointmentCancelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public void queryAllExecRecordPage(thallo.ThalloOrderService.OrderAndroidPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderAndroidPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryAllExecRecordPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public void exec(thallo.ThalloOrderService.ExecRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量执行
     * </pre>
     */
    public void batchExec(thallo.ThalloOrderService.BatchExecRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchExecMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public void printSituation(thallo.ThalloOrderService.PrintSituationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.PrintSituationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPrintSituationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public void getExecRecord(thallo.ThalloOrderService.GetExecRecordRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.GetExecRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetExecRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public void invalid(thallo.ThalloOrderService.InvalidRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInvalidMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新治疗状态
     * </pre>
     */
    public void updateTreatmentState(thallo.ThalloOrderService.UpdateTreatmentStateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTreatmentStateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取治疗按钮状态
     * </pre>
     */
    public void getTreatmentBtnState(thallo.ThalloOrderService.TreatmentBtnStateRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.TreatmentBtnStateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTreatmentBtnStateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *外治屏批量保存理疗师
     * </pre>
     */
    public void updatePhysiotherapists(thallo.ThalloOrderService.BatchUpdateTreatmentListRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePhysiotherapistsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 外治屏执行中记录更新为执行完成
     * </pre>
     */
    public void cronJob(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCronJobMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 外治屏项目名称下拉选
     * </pre>
     */
    public void androidSelectList(thallo.ThalloOrderService.AndroidListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.AndroidListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAndroidSelectListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 外治订单下是否存在执行中(及已完成)项目
     * </pre>
     */
    public void orderCheck(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getOrderCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *手动生成缴费单
     * </pre>
     */
    public void createPayment(thallo.ThalloOrderService.OrderNoRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePaymentMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class OrderServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<OrderServiceBlockingStub> {
    private OrderServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrderServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public thallo.ThalloOrderService.ExternalTreatmentOrder create(thallo.ThalloOrderService.OrderCreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public thallo.ThalloOrderService.OrderDetail get(thallo.ThalloOrderService.OrderGetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public thallo.ThalloOrderService.OrderPageResponse list(thallo.ThalloOrderService.OrderPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *外治订单打印
     * </pre>
     */
    public thallo.ThalloOrderService.OrderPrintResponse orderPrint(thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOrderPrintMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *外治订单统计
     * </pre>
     */
    public thallo.ThalloOrderService.OrderStatisticResponse orderStatistic(thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOrderStatisticMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public thallo.ThalloOrderService.ListExecRecordResponse listExecRecord(thallo.ThalloOrderService.ListExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListExecRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 预约列表
     * </pre>
     */
    public thallo.ThalloOrderService.AppointmentExecPageResponse appointmentExecPage(thallo.ThalloOrderService.AppointmentExecPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAppointmentExecPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *预约
     * </pre>
     */
    public com.google.protobuf.Empty batchAppointment(thallo.ThalloOrderService.BatchAppointRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchAppointmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *取消预约
     * </pre>
     */
    public com.google.protobuf.Empty appointmentCancel(thallo.ThalloOrderService.AppointmentCancelRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAppointmentCancelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public thallo.ThalloOrderService.OrderAndroidPageResponse queryAllExecRecordPage(thallo.ThalloOrderService.OrderAndroidPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryAllExecRecordPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public com.google.protobuf.Empty exec(thallo.ThalloOrderService.ExecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量执行
     * </pre>
     */
    public com.google.protobuf.Empty batchExec(thallo.ThalloOrderService.BatchExecRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchExecMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public thallo.ThalloOrderService.PrintSituationResponse printSituation(thallo.ThalloOrderService.PrintSituationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPrintSituationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public thallo.ThalloOrderService.GetExecRecordResponse getExecRecord(thallo.ThalloOrderService.GetExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetExecRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public com.google.protobuf.Empty invalid(thallo.ThalloOrderService.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInvalidMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新治疗状态
     * </pre>
     */
    public com.google.protobuf.Empty updateTreatmentState(thallo.ThalloOrderService.UpdateTreatmentStateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTreatmentStateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取治疗按钮状态
     * </pre>
     */
    public thallo.ThalloOrderService.TreatmentBtnStateResponse getTreatmentBtnState(thallo.ThalloOrderService.TreatmentBtnStateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTreatmentBtnStateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *外治屏批量保存理疗师
     * </pre>
     */
    public com.google.protobuf.Empty updatePhysiotherapists(thallo.ThalloOrderService.BatchUpdateTreatmentListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePhysiotherapistsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 外治屏执行中记录更新为执行完成
     * </pre>
     */
    public com.google.protobuf.Empty cronJob(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCronJobMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 外治屏项目名称下拉选
     * </pre>
     */
    public thallo.ThalloOrderService.AndroidListResponse androidSelectList(thallo.ThalloOrderService.AndroidListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAndroidSelectListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 外治订单下是否存在执行中(及已完成)项目
     * </pre>
     */
    public thallo.ThalloOrderService.OrderCheckResponse orderCheck(thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getOrderCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *手动生成缴费单
     * </pre>
     */
    public com.google.protobuf.Empty createPayment(thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePaymentMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class OrderServiceFutureStub extends io.grpc.stub.AbstractFutureStub<OrderServiceFutureStub> {
    private OrderServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrderServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrderServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建外治订单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.ExternalTreatmentOrder> create(
        thallo.ThalloOrderService.OrderCreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.OrderDetail> get(
        thallo.ThalloOrderService.OrderGetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.OrderPageResponse> list(
        thallo.ThalloOrderService.OrderPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *外治订单打印
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.OrderPrintResponse> orderPrint(
        thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOrderPrintMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *外治订单统计
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.OrderStatisticResponse> orderStatistic(
        thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOrderStatisticMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取各项目执行情况列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.ListExecRecordResponse> listExecRecord(
        thallo.ThalloOrderService.ListExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListExecRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 预约列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.AppointmentExecPageResponse> appointmentExecPage(
        thallo.ThalloOrderService.AppointmentExecPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAppointmentExecPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *预约
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> batchAppointment(
        thallo.ThalloOrderService.BatchAppointRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchAppointmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *取消预约
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> appointmentCancel(
        thallo.ThalloOrderService.AppointmentCancelRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAppointmentCancelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取该机构所有已开始的执行列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.OrderAndroidPageResponse> queryAllExecRecordPage(
        thallo.ThalloOrderService.OrderAndroidPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryAllExecRecordPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 执行某项目
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> exec(
        thallo.ThalloOrderService.ExecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量执行
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> batchExec(
        thallo.ThalloOrderService.BatchExecRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchExecMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取打印时项目执行情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.PrintSituationResponse> printSituation(
        thallo.ThalloOrderService.PrintSituationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPrintSituationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取执行详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.GetExecRecordResponse> getExecRecord(
        thallo.ThalloOrderService.GetExecRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetExecRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 作废
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> invalid(
        thallo.ThalloOrderService.InvalidRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInvalidMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新治疗状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateTreatmentState(
        thallo.ThalloOrderService.UpdateTreatmentStateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTreatmentStateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取治疗按钮状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.TreatmentBtnStateResponse> getTreatmentBtnState(
        thallo.ThalloOrderService.TreatmentBtnStateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTreatmentBtnStateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *外治屏批量保存理疗师
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updatePhysiotherapists(
        thallo.ThalloOrderService.BatchUpdateTreatmentListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePhysiotherapistsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 外治屏执行中记录更新为执行完成
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> cronJob(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCronJobMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 外治屏项目名称下拉选
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.AndroidListResponse> androidSelectList(
        thallo.ThalloOrderService.AndroidListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAndroidSelectListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 外治订单下是否存在执行中(及已完成)项目
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloOrderService.OrderCheckResponse> orderCheck(
        thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getOrderCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *手动生成缴费单
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createPayment(
        thallo.ThalloOrderService.OrderNoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePaymentMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_GET = 1;
  private static final int METHODID_LIST = 2;
  private static final int METHODID_ORDER_PRINT = 3;
  private static final int METHODID_ORDER_STATISTIC = 4;
  private static final int METHODID_LIST_EXEC_RECORD = 5;
  private static final int METHODID_APPOINTMENT_EXEC_PAGE = 6;
  private static final int METHODID_BATCH_APPOINTMENT = 7;
  private static final int METHODID_APPOINTMENT_CANCEL = 8;
  private static final int METHODID_QUERY_ALL_EXEC_RECORD_PAGE = 9;
  private static final int METHODID_EXEC = 10;
  private static final int METHODID_BATCH_EXEC = 11;
  private static final int METHODID_PRINT_SITUATION = 12;
  private static final int METHODID_GET_EXEC_RECORD = 13;
  private static final int METHODID_INVALID = 14;
  private static final int METHODID_UPDATE_TREATMENT_STATE = 15;
  private static final int METHODID_GET_TREATMENT_BTN_STATE = 16;
  private static final int METHODID_UPDATE_PHYSIOTHERAPISTS = 17;
  private static final int METHODID_CRON_JOB = 18;
  private static final int METHODID_ANDROID_SELECT_LIST = 19;
  private static final int METHODID_ORDER_CHECK = 20;
  private static final int METHODID_CREATE_PAYMENT = 21;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OrderServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OrderServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((thallo.ThalloOrderService.OrderCreateRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ExternalTreatmentOrder>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((thallo.ThalloOrderService.OrderGetRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderDetail>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((thallo.ThalloOrderService.OrderPageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderPageResponse>) responseObserver);
          break;
        case METHODID_ORDER_PRINT:
          serviceImpl.orderPrint((thallo.ThalloOrderService.OrderNoRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderPrintResponse>) responseObserver);
          break;
        case METHODID_ORDER_STATISTIC:
          serviceImpl.orderStatistic((thallo.ThalloOrderService.OrderNoRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderStatisticResponse>) responseObserver);
          break;
        case METHODID_LIST_EXEC_RECORD:
          serviceImpl.listExecRecord((thallo.ThalloOrderService.ListExecRecordRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.ListExecRecordResponse>) responseObserver);
          break;
        case METHODID_APPOINTMENT_EXEC_PAGE:
          serviceImpl.appointmentExecPage((thallo.ThalloOrderService.AppointmentExecPageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.AppointmentExecPageResponse>) responseObserver);
          break;
        case METHODID_BATCH_APPOINTMENT:
          serviceImpl.batchAppointment((thallo.ThalloOrderService.BatchAppointRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_APPOINTMENT_CANCEL:
          serviceImpl.appointmentCancel((thallo.ThalloOrderService.AppointmentCancelRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_QUERY_ALL_EXEC_RECORD_PAGE:
          serviceImpl.queryAllExecRecordPage((thallo.ThalloOrderService.OrderAndroidPageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderAndroidPageResponse>) responseObserver);
          break;
        case METHODID_EXEC:
          serviceImpl.exec((thallo.ThalloOrderService.ExecRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_BATCH_EXEC:
          serviceImpl.batchExec((thallo.ThalloOrderService.BatchExecRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_PRINT_SITUATION:
          serviceImpl.printSituation((thallo.ThalloOrderService.PrintSituationRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.PrintSituationResponse>) responseObserver);
          break;
        case METHODID_GET_EXEC_RECORD:
          serviceImpl.getExecRecord((thallo.ThalloOrderService.GetExecRecordRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.GetExecRecordResponse>) responseObserver);
          break;
        case METHODID_INVALID:
          serviceImpl.invalid((thallo.ThalloOrderService.InvalidRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_TREATMENT_STATE:
          serviceImpl.updateTreatmentState((thallo.ThalloOrderService.UpdateTreatmentStateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_TREATMENT_BTN_STATE:
          serviceImpl.getTreatmentBtnState((thallo.ThalloOrderService.TreatmentBtnStateRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.TreatmentBtnStateResponse>) responseObserver);
          break;
        case METHODID_UPDATE_PHYSIOTHERAPISTS:
          serviceImpl.updatePhysiotherapists((thallo.ThalloOrderService.BatchUpdateTreatmentListRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CRON_JOB:
          serviceImpl.cronJob((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_ANDROID_SELECT_LIST:
          serviceImpl.androidSelectList((thallo.ThalloOrderService.AndroidListRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.AndroidListResponse>) responseObserver);
          break;
        case METHODID_ORDER_CHECK:
          serviceImpl.orderCheck((thallo.ThalloOrderService.OrderNoRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloOrderService.OrderCheckResponse>) responseObserver);
          break;
        case METHODID_CREATE_PAYMENT:
          serviceImpl.createPayment((thallo.ThalloOrderService.OrderNoRequest) request,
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

  private static abstract class OrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OrderServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloOrderService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OrderService");
    }
  }

  private static final class OrderServiceFileDescriptorSupplier
      extends OrderServiceBaseDescriptorSupplier {
    OrderServiceFileDescriptorSupplier() {}
  }

  private static final class OrderServiceMethodDescriptorSupplier
      extends OrderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OrderServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OrderServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OrderServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getGetMethod())
              .addMethod(getListMethod())
              .addMethod(getOrderPrintMethod())
              .addMethod(getOrderStatisticMethod())
              .addMethod(getListExecRecordMethod())
              .addMethod(getAppointmentExecPageMethod())
              .addMethod(getBatchAppointmentMethod())
              .addMethod(getAppointmentCancelMethod())
              .addMethod(getQueryAllExecRecordPageMethod())
              .addMethod(getExecMethod())
              .addMethod(getBatchExecMethod())
              .addMethod(getPrintSituationMethod())
              .addMethod(getGetExecRecordMethod())
              .addMethod(getInvalidMethod())
              .addMethod(getUpdateTreatmentStateMethod())
              .addMethod(getGetTreatmentBtnStateMethod())
              .addMethod(getUpdatePhysiotherapistsMethod())
              .addMethod(getCronJobMethod())
              .addMethod(getAndroidSelectListMethod())
              .addMethod(getOrderCheckMethod())
              .addMethod(getCreatePaymentMethod())
              .build();
        }
      }
    }
    return result;
  }
}
