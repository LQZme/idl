package device;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *红外检查管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: device/check.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CheckServiceGrpc {

  private CheckServiceGrpc() {}

  public static final String SERVICE_NAME = "device.CheckService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<device.Check.InfraredDataRequest,
      device.Check.InfraredVoResponse> getUploadInfraredMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UploadInfrared",
      requestType = device.Check.InfraredDataRequest.class,
      responseType = device.Check.InfraredVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.InfraredDataRequest,
      device.Check.InfraredVoResponse> getUploadInfraredMethod() {
    io.grpc.MethodDescriptor<device.Check.InfraredDataRequest, device.Check.InfraredVoResponse> getUploadInfraredMethod;
    if ((getUploadInfraredMethod = CheckServiceGrpc.getUploadInfraredMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getUploadInfraredMethod = CheckServiceGrpc.getUploadInfraredMethod) == null) {
          CheckServiceGrpc.getUploadInfraredMethod = getUploadInfraredMethod =
              io.grpc.MethodDescriptor.<device.Check.InfraredDataRequest, device.Check.InfraredVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadInfrared"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.InfraredDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.InfraredVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("UploadInfrared"))
              .build();
        }
      }
    }
    return getUploadInfraredMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryClinicCheckListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryClinicCheckList",
      requestType = device.Check.ClinicCheckQueryDtoRequest.class,
      responseType = device.Check.CheckInfoListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryClinicCheckListMethod() {
    io.grpc.MethodDescriptor<device.Check.ClinicCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse> getQueryClinicCheckListMethod;
    if ((getQueryClinicCheckListMethod = CheckServiceGrpc.getQueryClinicCheckListMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getQueryClinicCheckListMethod = CheckServiceGrpc.getQueryClinicCheckListMethod) == null) {
          CheckServiceGrpc.getQueryClinicCheckListMethod = getQueryClinicCheckListMethod =
              io.grpc.MethodDescriptor.<device.Check.ClinicCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryClinicCheckList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.ClinicCheckQueryDtoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckInfoListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("QueryClinicCheckList"))
              .build();
        }
      }
    }
    return getQueryClinicCheckListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.DtoParamRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryListByParamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryListByParam",
      requestType = device.Check.DtoParamRequest.class,
      responseType = device.Check.CheckInfoListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.DtoParamRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryListByParamMethod() {
    io.grpc.MethodDescriptor<device.Check.DtoParamRequest, device.Check.CheckInfoListVoPageResponse> getQueryListByParamMethod;
    if ((getQueryListByParamMethod = CheckServiceGrpc.getQueryListByParamMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getQueryListByParamMethod = CheckServiceGrpc.getQueryListByParamMethod) == null) {
          CheckServiceGrpc.getQueryListByParamMethod = getQueryListByParamMethod =
              io.grpc.MethodDescriptor.<device.Check.DtoParamRequest, device.Check.CheckInfoListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryListByParam"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.DtoParamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckInfoListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("QueryListByParam"))
              .build();
        }
      }
    }
    return getQueryListByParamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.DeviceCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryDeviceCheckListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceCheckList",
      requestType = device.Check.DeviceCheckQueryDtoRequest.class,
      responseType = device.Check.CheckInfoListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.DeviceCheckQueryDtoRequest,
      device.Check.CheckInfoListVoPageResponse> getQueryDeviceCheckListMethod() {
    io.grpc.MethodDescriptor<device.Check.DeviceCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse> getQueryDeviceCheckListMethod;
    if ((getQueryDeviceCheckListMethod = CheckServiceGrpc.getQueryDeviceCheckListMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getQueryDeviceCheckListMethod = CheckServiceGrpc.getQueryDeviceCheckListMethod) == null) {
          CheckServiceGrpc.getQueryDeviceCheckListMethod = getQueryDeviceCheckListMethod =
              io.grpc.MethodDescriptor.<device.Check.DeviceCheckQueryDtoRequest, device.Check.CheckInfoListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceCheckList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.DeviceCheckQueryDtoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckInfoListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("QueryDeviceCheckList"))
              .build();
        }
      }
    }
    return getQueryDeviceCheckListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckIdRequest,
      device.Check.RefundCheckResponse> getRefundCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RefundCheck",
      requestType = device.Check.CheckIdRequest.class,
      responseType = device.Check.RefundCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckIdRequest,
      device.Check.RefundCheckResponse> getRefundCheckMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckIdRequest, device.Check.RefundCheckResponse> getRefundCheckMethod;
    if ((getRefundCheckMethod = CheckServiceGrpc.getRefundCheckMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getRefundCheckMethod = CheckServiceGrpc.getRefundCheckMethod) == null) {
          CheckServiceGrpc.getRefundCheckMethod = getRefundCheckMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckIdRequest, device.Check.RefundCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RefundCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.RefundCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("RefundCheck"))
              .build();
        }
      }
    }
    return getRefundCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckRecord,
      device.Check.CreateCheckResponse> getCreateClinicCheckRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateClinicCheckRecord",
      requestType = device.Check.CheckRecord.class,
      responseType = device.Check.CreateCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckRecord,
      device.Check.CreateCheckResponse> getCreateClinicCheckRecordMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckRecord, device.Check.CreateCheckResponse> getCreateClinicCheckRecordMethod;
    if ((getCreateClinicCheckRecordMethod = CheckServiceGrpc.getCreateClinicCheckRecordMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getCreateClinicCheckRecordMethod = CheckServiceGrpc.getCreateClinicCheckRecordMethod) == null) {
          CheckServiceGrpc.getCreateClinicCheckRecordMethod = getCreateClinicCheckRecordMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckRecord, device.Check.CreateCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateClinicCheckRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CreateCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("CreateClinicCheckRecord"))
              .build();
        }
      }
    }
    return getCreateClinicCheckRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CreateCheckRecordInsertDtoRequest,
      device.Check.CheckRecordVo> getCreateDeviceCheckRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateDeviceCheckRecord",
      requestType = device.Check.CreateCheckRecordInsertDtoRequest.class,
      responseType = device.Check.CheckRecordVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CreateCheckRecordInsertDtoRequest,
      device.Check.CheckRecordVo> getCreateDeviceCheckRecordMethod() {
    io.grpc.MethodDescriptor<device.Check.CreateCheckRecordInsertDtoRequest, device.Check.CheckRecordVo> getCreateDeviceCheckRecordMethod;
    if ((getCreateDeviceCheckRecordMethod = CheckServiceGrpc.getCreateDeviceCheckRecordMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getCreateDeviceCheckRecordMethod = CheckServiceGrpc.getCreateDeviceCheckRecordMethod) == null) {
          CheckServiceGrpc.getCreateDeviceCheckRecordMethod = getCreateDeviceCheckRecordMethod =
              io.grpc.MethodDescriptor.<device.Check.CreateCheckRecordInsertDtoRequest, device.Check.CheckRecordVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateDeviceCheckRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CreateCheckRecordInsertDtoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckRecordVo.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("CreateDeviceCheckRecord"))
              .build();
        }
      }
    }
    return getCreateDeviceCheckRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.DeviceSnRequest,
      device.Check.CheckAliasVoResponse> getGetDeviceCheckAliasMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDeviceCheckAlias",
      requestType = device.Check.DeviceSnRequest.class,
      responseType = device.Check.CheckAliasVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.DeviceSnRequest,
      device.Check.CheckAliasVoResponse> getGetDeviceCheckAliasMethod() {
    io.grpc.MethodDescriptor<device.Check.DeviceSnRequest, device.Check.CheckAliasVoResponse> getGetDeviceCheckAliasMethod;
    if ((getGetDeviceCheckAliasMethod = CheckServiceGrpc.getGetDeviceCheckAliasMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetDeviceCheckAliasMethod = CheckServiceGrpc.getGetDeviceCheckAliasMethod) == null) {
          CheckServiceGrpc.getGetDeviceCheckAliasMethod = getGetDeviceCheckAliasMethod =
              io.grpc.MethodDescriptor.<device.Check.DeviceSnRequest, device.Check.CheckAliasVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDeviceCheckAlias"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.DeviceSnRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckAliasVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetDeviceCheckAlias"))
              .build();
        }
      }
    }
    return getGetDeviceCheckAliasMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckIdRequest,
      device.Check.CheckRecordVo> getGetRecordByIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRecordById",
      requestType = device.Check.CheckIdRequest.class,
      responseType = device.Check.CheckRecordVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckIdRequest,
      device.Check.CheckRecordVo> getGetRecordByIdMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckIdRequest, device.Check.CheckRecordVo> getGetRecordByIdMethod;
    if ((getGetRecordByIdMethod = CheckServiceGrpc.getGetRecordByIdMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetRecordByIdMethod = CheckServiceGrpc.getGetRecordByIdMethod) == null) {
          CheckServiceGrpc.getGetRecordByIdMethod = getGetRecordByIdMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckIdRequest, device.Check.CheckRecordVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRecordById"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckRecordVo.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetRecordById"))
              .build();
        }
      }
    }
    return getGetRecordByIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckIdStatusRequest,
      device.Check.CheckIdStatusResponse> getUpdateStatusByCheckIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateStatusByCheckId",
      requestType = device.Check.CheckIdStatusRequest.class,
      responseType = device.Check.CheckIdStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckIdStatusRequest,
      device.Check.CheckIdStatusResponse> getUpdateStatusByCheckIdMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckIdStatusRequest, device.Check.CheckIdStatusResponse> getUpdateStatusByCheckIdMethod;
    if ((getUpdateStatusByCheckIdMethod = CheckServiceGrpc.getUpdateStatusByCheckIdMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getUpdateStatusByCheckIdMethod = CheckServiceGrpc.getUpdateStatusByCheckIdMethod) == null) {
          CheckServiceGrpc.getUpdateStatusByCheckIdMethod = getUpdateStatusByCheckIdMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckIdStatusRequest, device.Check.CheckIdStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateStatusByCheckId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("UpdateStatusByCheckId"))
              .build();
        }
      }
    }
    return getUpdateStatusByCheckIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckLastRequest,
      device.Check.CheckRecordVo> getGetLastCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLastCheck",
      requestType = device.Check.CheckLastRequest.class,
      responseType = device.Check.CheckRecordVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckLastRequest,
      device.Check.CheckRecordVo> getGetLastCheckMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckLastRequest, device.Check.CheckRecordVo> getGetLastCheckMethod;
    if ((getGetLastCheckMethod = CheckServiceGrpc.getGetLastCheckMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetLastCheckMethod = CheckServiceGrpc.getGetLastCheckMethod) == null) {
          CheckServiceGrpc.getGetLastCheckMethod = getGetLastCheckMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckLastRequest, device.Check.CheckRecordVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLastCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckLastRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckRecordVo.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetLastCheck"))
              .build();
        }
      }
    }
    return getGetLastCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckLastRequest,
      device.Check.CheckRecordVo> getGetLastCheckAllStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLastCheckAllStatus",
      requestType = device.Check.CheckLastRequest.class,
      responseType = device.Check.CheckRecordVo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckLastRequest,
      device.Check.CheckRecordVo> getGetLastCheckAllStatusMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckLastRequest, device.Check.CheckRecordVo> getGetLastCheckAllStatusMethod;
    if ((getGetLastCheckAllStatusMethod = CheckServiceGrpc.getGetLastCheckAllStatusMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetLastCheckAllStatusMethod = CheckServiceGrpc.getGetLastCheckAllStatusMethod) == null) {
          CheckServiceGrpc.getGetLastCheckAllStatusMethod = getGetLastCheckAllStatusMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckLastRequest, device.Check.CheckRecordVo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLastCheckAllStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckLastRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckRecordVo.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetLastCheckAllStatus"))
              .build();
        }
      }
    }
    return getGetLastCheckAllStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckParamsRequest,
      device.Check.CheckListVoResponse> getGetCheckListByParamsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCheckListByParams",
      requestType = device.Check.CheckParamsRequest.class,
      responseType = device.Check.CheckListVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckParamsRequest,
      device.Check.CheckListVoResponse> getGetCheckListByParamsMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckParamsRequest, device.Check.CheckListVoResponse> getGetCheckListByParamsMethod;
    if ((getGetCheckListByParamsMethod = CheckServiceGrpc.getGetCheckListByParamsMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetCheckListByParamsMethod = CheckServiceGrpc.getGetCheckListByParamsMethod) == null) {
          CheckServiceGrpc.getGetCheckListByParamsMethod = getGetCheckListByParamsMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckParamsRequest, device.Check.CheckListVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCheckListByParams"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckParamsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckListVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetCheckListByParams"))
              .build();
        }
      }
    }
    return getGetCheckListByParamsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.BatchUpdateCheckInfoRequest,
      device.Check.BatchUpdateCheckInfoResponse> getBatchUpdateCheckInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchUpdateCheckInfo",
      requestType = device.Check.BatchUpdateCheckInfoRequest.class,
      responseType = device.Check.BatchUpdateCheckInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.BatchUpdateCheckInfoRequest,
      device.Check.BatchUpdateCheckInfoResponse> getBatchUpdateCheckInfoMethod() {
    io.grpc.MethodDescriptor<device.Check.BatchUpdateCheckInfoRequest, device.Check.BatchUpdateCheckInfoResponse> getBatchUpdateCheckInfoMethod;
    if ((getBatchUpdateCheckInfoMethod = CheckServiceGrpc.getBatchUpdateCheckInfoMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getBatchUpdateCheckInfoMethod = CheckServiceGrpc.getBatchUpdateCheckInfoMethod) == null) {
          CheckServiceGrpc.getBatchUpdateCheckInfoMethod = getBatchUpdateCheckInfoMethod =
              io.grpc.MethodDescriptor.<device.Check.BatchUpdateCheckInfoRequest, device.Check.BatchUpdateCheckInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchUpdateCheckInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.BatchUpdateCheckInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.BatchUpdateCheckInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("BatchUpdateCheckInfo"))
              .build();
        }
      }
    }
    return getBatchUpdateCheckInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.ConstitutionPatientRequest,
      device.Check.ConstitutionPatientListVoPageResponse> getGetConstitutionPatientListByParamsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConstitutionPatientListByParams",
      requestType = device.Check.ConstitutionPatientRequest.class,
      responseType = device.Check.ConstitutionPatientListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.ConstitutionPatientRequest,
      device.Check.ConstitutionPatientListVoPageResponse> getGetConstitutionPatientListByParamsMethod() {
    io.grpc.MethodDescriptor<device.Check.ConstitutionPatientRequest, device.Check.ConstitutionPatientListVoPageResponse> getGetConstitutionPatientListByParamsMethod;
    if ((getGetConstitutionPatientListByParamsMethod = CheckServiceGrpc.getGetConstitutionPatientListByParamsMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetConstitutionPatientListByParamsMethod = CheckServiceGrpc.getGetConstitutionPatientListByParamsMethod) == null) {
          CheckServiceGrpc.getGetConstitutionPatientListByParamsMethod = getGetConstitutionPatientListByParamsMethod =
              io.grpc.MethodDescriptor.<device.Check.ConstitutionPatientRequest, device.Check.ConstitutionPatientListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConstitutionPatientListByParams"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.ConstitutionPatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.ConstitutionPatientListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetConstitutionPatientListByParams"))
              .build();
        }
      }
    }
    return getGetConstitutionPatientListByParamsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.ConstitutionPatientIdRequest,
      device.Check.ConstitutionCheckListVoResponse> getGetConstitutionCheckListByConstitutionPatientIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConstitutionCheckListByConstitutionPatientId",
      requestType = device.Check.ConstitutionPatientIdRequest.class,
      responseType = device.Check.ConstitutionCheckListVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.ConstitutionPatientIdRequest,
      device.Check.ConstitutionCheckListVoResponse> getGetConstitutionCheckListByConstitutionPatientIdMethod() {
    io.grpc.MethodDescriptor<device.Check.ConstitutionPatientIdRequest, device.Check.ConstitutionCheckListVoResponse> getGetConstitutionCheckListByConstitutionPatientIdMethod;
    if ((getGetConstitutionCheckListByConstitutionPatientIdMethod = CheckServiceGrpc.getGetConstitutionCheckListByConstitutionPatientIdMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetConstitutionCheckListByConstitutionPatientIdMethod = CheckServiceGrpc.getGetConstitutionCheckListByConstitutionPatientIdMethod) == null) {
          CheckServiceGrpc.getGetConstitutionCheckListByConstitutionPatientIdMethod = getGetConstitutionCheckListByConstitutionPatientIdMethod =
              io.grpc.MethodDescriptor.<device.Check.ConstitutionPatientIdRequest, device.Check.ConstitutionCheckListVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConstitutionCheckListByConstitutionPatientId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.ConstitutionPatientIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.ConstitutionCheckListVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetConstitutionCheckListByConstitutionPatientId"))
              .build();
        }
      }
    }
    return getGetConstitutionCheckListByConstitutionPatientIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckIdContentRequest,
      device.Check.CheckIdStatusResponse> getUpdateContentByCheckIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateContentByCheckId",
      requestType = device.Check.CheckIdContentRequest.class,
      responseType = device.Check.CheckIdStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckIdContentRequest,
      device.Check.CheckIdStatusResponse> getUpdateContentByCheckIdMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckIdContentRequest, device.Check.CheckIdStatusResponse> getUpdateContentByCheckIdMethod;
    if ((getUpdateContentByCheckIdMethod = CheckServiceGrpc.getUpdateContentByCheckIdMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getUpdateContentByCheckIdMethod = CheckServiceGrpc.getUpdateContentByCheckIdMethod) == null) {
          CheckServiceGrpc.getUpdateContentByCheckIdMethod = getUpdateContentByCheckIdMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckIdContentRequest, device.Check.CheckIdStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateContentByCheckId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdContentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("UpdateContentByCheckId"))
              .build();
        }
      }
    }
    return getUpdateContentByCheckIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.CheckIdsRequest,
      device.Check.CheckInfoListVoResponse> getGetCheckListByCheckIdsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCheckListByCheckIds",
      requestType = device.Check.CheckIdsRequest.class,
      responseType = device.Check.CheckInfoListVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.CheckIdsRequest,
      device.Check.CheckInfoListVoResponse> getGetCheckListByCheckIdsMethod() {
    io.grpc.MethodDescriptor<device.Check.CheckIdsRequest, device.Check.CheckInfoListVoResponse> getGetCheckListByCheckIdsMethod;
    if ((getGetCheckListByCheckIdsMethod = CheckServiceGrpc.getGetCheckListByCheckIdsMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getGetCheckListByCheckIdsMethod = CheckServiceGrpc.getGetCheckListByCheckIdsMethod) == null) {
          CheckServiceGrpc.getGetCheckListByCheckIdsMethod = getGetCheckListByCheckIdsMethod =
              io.grpc.MethodDescriptor.<device.Check.CheckIdsRequest, device.Check.CheckInfoListVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCheckListByCheckIds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckIdsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.CheckInfoListVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("GetCheckListByCheckIds"))
              .build();
        }
      }
    }
    return getGetCheckListByCheckIdsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Check.SaveInfraredTempRequest,
      device.Check.SaveInfraredTempResponse> getSaveInfraredTempMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveInfraredTemp",
      requestType = device.Check.SaveInfraredTempRequest.class,
      responseType = device.Check.SaveInfraredTempResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Check.SaveInfraredTempRequest,
      device.Check.SaveInfraredTempResponse> getSaveInfraredTempMethod() {
    io.grpc.MethodDescriptor<device.Check.SaveInfraredTempRequest, device.Check.SaveInfraredTempResponse> getSaveInfraredTempMethod;
    if ((getSaveInfraredTempMethod = CheckServiceGrpc.getSaveInfraredTempMethod) == null) {
      synchronized (CheckServiceGrpc.class) {
        if ((getSaveInfraredTempMethod = CheckServiceGrpc.getSaveInfraredTempMethod) == null) {
          CheckServiceGrpc.getSaveInfraredTempMethod = getSaveInfraredTempMethod =
              io.grpc.MethodDescriptor.<device.Check.SaveInfraredTempRequest, device.Check.SaveInfraredTempResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveInfraredTemp"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.SaveInfraredTempRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Check.SaveInfraredTempResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckServiceMethodDescriptorSupplier("SaveInfraredTemp"))
              .build();
        }
      }
    }
    return getSaveInfraredTempMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CheckServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceStub>() {
        @java.lang.Override
        public CheckServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceStub(channel, callOptions);
        }
      };
    return CheckServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CheckServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceBlockingStub>() {
        @java.lang.Override
        public CheckServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceBlockingStub(channel, callOptions);
        }
      };
    return CheckServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CheckServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckServiceFutureStub>() {
        @java.lang.Override
        public CheckServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckServiceFutureStub(channel, callOptions);
        }
      };
    return CheckServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static abstract class CheckServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public void uploadInfrared(device.Check.InfraredDataRequest request,
        io.grpc.stub.StreamObserver<device.Check.InfraredVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUploadInfraredMethod(), responseObserver);
    }

    /**
     * <pre>
     * 素问前台红外舌面检查列表
     * </pre>
     */
    public void queryClinicCheckList(device.Check.ClinicCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryClinicCheckListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据参数查询检查列表
     * </pre>
     */
    public void queryListByParam(device.Check.DtoParamRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryListByParamMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设备端红外舌面检查列表
     * </pre>
     */
    public void queryDeviceCheckList(device.Check.DeviceCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceCheckListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 判断检查是否符合退款条件
     * </pre>
     */
    public void refundCheck(device.Check.CheckIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.RefundCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRefundCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     * 外部his,素问检查创建接口
     * </pre>
     */
    public void createClinicCheckRecord(device.Check.CheckRecord request,
        io.grpc.stub.StreamObserver<device.Check.CreateCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateClinicCheckRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设备检查创建接口
     * </pre>
     */
    public void createDeviceCheckRecord(device.Check.CreateCheckRecordInsertDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateDeviceCheckRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设备端拉取所属机构服务别名列表接口
     * </pre>
     */
    public void getDeviceCheckAlias(device.Check.DeviceSnRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckAliasVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDeviceCheckAliasMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据检查id获取检查详情
     * </pre>
     */
    public void getRecordById(device.Check.CheckIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRecordByIdMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据检查id修改检查状态
     * </pre>
     */
    public void updateStatusByCheckId(device.Check.CheckIdStatusRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateStatusByCheckIdMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据条件查询最近一次检查的接口
     * </pre>
     */
    public void getLastCheck(device.Check.CheckLastRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLastCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据条件查询所有状态下最近一次检查的接口
     * </pre>
     */
    public void getLastCheckAllStatus(device.Check.CheckLastRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLastCheckAllStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据条件查询除了已取消状态的所有检查
     * </pre>
     */
    public void getCheckListByParams(device.Check.CheckParamsRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckListVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCheckListByParamsMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据检查ids批量更新检查信息某些字段接口
     * </pre>
     */
    public void batchUpdateCheckInfo(device.Check.BatchUpdateCheckInfoRequest request,
        io.grpc.stub.StreamObserver<device.Check.BatchUpdateCheckInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchUpdateCheckInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据条件查询已发布体质健康报告的患者列表
     * </pre>
     */
    public void getConstitutionPatientListByParams(device.Check.ConstitutionPatientRequest request,
        io.grpc.stub.StreamObserver<device.Check.ConstitutionPatientListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConstitutionPatientListByParamsMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据体质患者记录id查询相应的检查列表
     * </pre>
     */
    public void getConstitutionCheckListByConstitutionPatientId(device.Check.ConstitutionPatientIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.ConstitutionCheckListVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConstitutionCheckListByConstitutionPatientIdMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据检查id修改检查内容
     * </pre>
     */
    public void updateContentByCheckId(device.Check.CheckIdContentRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateContentByCheckIdMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据checkIds批量获取检查列表信息
     * </pre>
     */
    public void getCheckListByCheckIds(device.Check.CheckIdsRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCheckListByCheckIdsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 保存红外图像温窗温宽
     * </pre>
     */
    public void saveInfraredTemp(device.Check.SaveInfraredTempRequest request,
        io.grpc.stub.StreamObserver<device.Check.SaveInfraredTempResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveInfraredTempMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getUploadInfraredMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.InfraredDataRequest,
                device.Check.InfraredVoResponse>(
                  this, METHODID_UPLOAD_INFRARED)))
          .addMethod(
            getQueryClinicCheckListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.ClinicCheckQueryDtoRequest,
                device.Check.CheckInfoListVoPageResponse>(
                  this, METHODID_QUERY_CLINIC_CHECK_LIST)))
          .addMethod(
            getQueryListByParamMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.DtoParamRequest,
                device.Check.CheckInfoListVoPageResponse>(
                  this, METHODID_QUERY_LIST_BY_PARAM)))
          .addMethod(
            getQueryDeviceCheckListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.DeviceCheckQueryDtoRequest,
                device.Check.CheckInfoListVoPageResponse>(
                  this, METHODID_QUERY_DEVICE_CHECK_LIST)))
          .addMethod(
            getRefundCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckIdRequest,
                device.Check.RefundCheckResponse>(
                  this, METHODID_REFUND_CHECK)))
          .addMethod(
            getCreateClinicCheckRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckRecord,
                device.Check.CreateCheckResponse>(
                  this, METHODID_CREATE_CLINIC_CHECK_RECORD)))
          .addMethod(
            getCreateDeviceCheckRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CreateCheckRecordInsertDtoRequest,
                device.Check.CheckRecordVo>(
                  this, METHODID_CREATE_DEVICE_CHECK_RECORD)))
          .addMethod(
            getGetDeviceCheckAliasMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.DeviceSnRequest,
                device.Check.CheckAliasVoResponse>(
                  this, METHODID_GET_DEVICE_CHECK_ALIAS)))
          .addMethod(
            getGetRecordByIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckIdRequest,
                device.Check.CheckRecordVo>(
                  this, METHODID_GET_RECORD_BY_ID)))
          .addMethod(
            getUpdateStatusByCheckIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckIdStatusRequest,
                device.Check.CheckIdStatusResponse>(
                  this, METHODID_UPDATE_STATUS_BY_CHECK_ID)))
          .addMethod(
            getGetLastCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckLastRequest,
                device.Check.CheckRecordVo>(
                  this, METHODID_GET_LAST_CHECK)))
          .addMethod(
            getGetLastCheckAllStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckLastRequest,
                device.Check.CheckRecordVo>(
                  this, METHODID_GET_LAST_CHECK_ALL_STATUS)))
          .addMethod(
            getGetCheckListByParamsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckParamsRequest,
                device.Check.CheckListVoResponse>(
                  this, METHODID_GET_CHECK_LIST_BY_PARAMS)))
          .addMethod(
            getBatchUpdateCheckInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.BatchUpdateCheckInfoRequest,
                device.Check.BatchUpdateCheckInfoResponse>(
                  this, METHODID_BATCH_UPDATE_CHECK_INFO)))
          .addMethod(
            getGetConstitutionPatientListByParamsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.ConstitutionPatientRequest,
                device.Check.ConstitutionPatientListVoPageResponse>(
                  this, METHODID_GET_CONSTITUTION_PATIENT_LIST_BY_PARAMS)))
          .addMethod(
            getGetConstitutionCheckListByConstitutionPatientIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.ConstitutionPatientIdRequest,
                device.Check.ConstitutionCheckListVoResponse>(
                  this, METHODID_GET_CONSTITUTION_CHECK_LIST_BY_CONSTITUTION_PATIENT_ID)))
          .addMethod(
            getUpdateContentByCheckIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckIdContentRequest,
                device.Check.CheckIdStatusResponse>(
                  this, METHODID_UPDATE_CONTENT_BY_CHECK_ID)))
          .addMethod(
            getGetCheckListByCheckIdsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.CheckIdsRequest,
                device.Check.CheckInfoListVoResponse>(
                  this, METHODID_GET_CHECK_LIST_BY_CHECK_IDS)))
          .addMethod(
            getSaveInfraredTempMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Check.SaveInfraredTempRequest,
                device.Check.SaveInfraredTempResponse>(
                  this, METHODID_SAVE_INFRARED_TEMP)))
          .build();
    }
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static final class CheckServiceStub extends io.grpc.stub.AbstractAsyncStub<CheckServiceStub> {
    private CheckServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public void uploadInfrared(device.Check.InfraredDataRequest request,
        io.grpc.stub.StreamObserver<device.Check.InfraredVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUploadInfraredMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 素问前台红外舌面检查列表
     * </pre>
     */
    public void queryClinicCheckList(device.Check.ClinicCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryClinicCheckListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据参数查询检查列表
     * </pre>
     */
    public void queryListByParam(device.Check.DtoParamRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryListByParamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设备端红外舌面检查列表
     * </pre>
     */
    public void queryDeviceCheckList(device.Check.DeviceCheckQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceCheckListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 判断检查是否符合退款条件
     * </pre>
     */
    public void refundCheck(device.Check.CheckIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.RefundCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRefundCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 外部his,素问检查创建接口
     * </pre>
     */
    public void createClinicCheckRecord(device.Check.CheckRecord request,
        io.grpc.stub.StreamObserver<device.Check.CreateCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateClinicCheckRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设备检查创建接口
     * </pre>
     */
    public void createDeviceCheckRecord(device.Check.CreateCheckRecordInsertDtoRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateDeviceCheckRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设备端拉取所属机构服务别名列表接口
     * </pre>
     */
    public void getDeviceCheckAlias(device.Check.DeviceSnRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckAliasVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDeviceCheckAliasMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据检查id获取检查详情
     * </pre>
     */
    public void getRecordById(device.Check.CheckIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRecordByIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据检查id修改检查状态
     * </pre>
     */
    public void updateStatusByCheckId(device.Check.CheckIdStatusRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateStatusByCheckIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据条件查询最近一次检查的接口
     * </pre>
     */
    public void getLastCheck(device.Check.CheckLastRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLastCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据条件查询所有状态下最近一次检查的接口
     * </pre>
     */
    public void getLastCheckAllStatus(device.Check.CheckLastRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckRecordVo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLastCheckAllStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据条件查询除了已取消状态的所有检查
     * </pre>
     */
    public void getCheckListByParams(device.Check.CheckParamsRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckListVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCheckListByParamsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据检查ids批量更新检查信息某些字段接口
     * </pre>
     */
    public void batchUpdateCheckInfo(device.Check.BatchUpdateCheckInfoRequest request,
        io.grpc.stub.StreamObserver<device.Check.BatchUpdateCheckInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchUpdateCheckInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据条件查询已发布体质健康报告的患者列表
     * </pre>
     */
    public void getConstitutionPatientListByParams(device.Check.ConstitutionPatientRequest request,
        io.grpc.stub.StreamObserver<device.Check.ConstitutionPatientListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConstitutionPatientListByParamsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据体质患者记录id查询相应的检查列表
     * </pre>
     */
    public void getConstitutionCheckListByConstitutionPatientId(device.Check.ConstitutionPatientIdRequest request,
        io.grpc.stub.StreamObserver<device.Check.ConstitutionCheckListVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConstitutionCheckListByConstitutionPatientIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据检查id修改检查内容
     * </pre>
     */
    public void updateContentByCheckId(device.Check.CheckIdContentRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateContentByCheckIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据checkIds批量获取检查列表信息
     * </pre>
     */
    public void getCheckListByCheckIds(device.Check.CheckIdsRequest request,
        io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCheckListByCheckIdsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 保存红外图像温窗温宽
     * </pre>
     */
    public void saveInfraredTemp(device.Check.SaveInfraredTempRequest request,
        io.grpc.stub.StreamObserver<device.Check.SaveInfraredTempResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveInfraredTempMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static final class CheckServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CheckServiceBlockingStub> {
    private CheckServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public device.Check.InfraredVoResponse uploadInfrared(device.Check.InfraredDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUploadInfraredMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 素问前台红外舌面检查列表
     * </pre>
     */
    public device.Check.CheckInfoListVoPageResponse queryClinicCheckList(device.Check.ClinicCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryClinicCheckListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据参数查询检查列表
     * </pre>
     */
    public device.Check.CheckInfoListVoPageResponse queryListByParam(device.Check.DtoParamRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryListByParamMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设备端红外舌面检查列表
     * </pre>
     */
    public device.Check.CheckInfoListVoPageResponse queryDeviceCheckList(device.Check.DeviceCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceCheckListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 判断检查是否符合退款条件
     * </pre>
     */
    public device.Check.RefundCheckResponse refundCheck(device.Check.CheckIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRefundCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 外部his,素问检查创建接口
     * </pre>
     */
    public device.Check.CreateCheckResponse createClinicCheckRecord(device.Check.CheckRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateClinicCheckRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设备检查创建接口
     * </pre>
     */
    public device.Check.CheckRecordVo createDeviceCheckRecord(device.Check.CreateCheckRecordInsertDtoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateDeviceCheckRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设备端拉取所属机构服务别名列表接口
     * </pre>
     */
    public device.Check.CheckAliasVoResponse getDeviceCheckAlias(device.Check.DeviceSnRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDeviceCheckAliasMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据检查id获取检查详情
     * </pre>
     */
    public device.Check.CheckRecordVo getRecordById(device.Check.CheckIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRecordByIdMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据检查id修改检查状态
     * </pre>
     */
    public device.Check.CheckIdStatusResponse updateStatusByCheckId(device.Check.CheckIdStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateStatusByCheckIdMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据条件查询最近一次检查的接口
     * </pre>
     */
    public device.Check.CheckRecordVo getLastCheck(device.Check.CheckLastRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLastCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据条件查询所有状态下最近一次检查的接口
     * </pre>
     */
    public device.Check.CheckRecordVo getLastCheckAllStatus(device.Check.CheckLastRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLastCheckAllStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据条件查询除了已取消状态的所有检查
     * </pre>
     */
    public device.Check.CheckListVoResponse getCheckListByParams(device.Check.CheckParamsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCheckListByParamsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据检查ids批量更新检查信息某些字段接口
     * </pre>
     */
    public device.Check.BatchUpdateCheckInfoResponse batchUpdateCheckInfo(device.Check.BatchUpdateCheckInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchUpdateCheckInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据条件查询已发布体质健康报告的患者列表
     * </pre>
     */
    public device.Check.ConstitutionPatientListVoPageResponse getConstitutionPatientListByParams(device.Check.ConstitutionPatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConstitutionPatientListByParamsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据体质患者记录id查询相应的检查列表
     * </pre>
     */
    public device.Check.ConstitutionCheckListVoResponse getConstitutionCheckListByConstitutionPatientId(device.Check.ConstitutionPatientIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConstitutionCheckListByConstitutionPatientIdMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据检查id修改检查内容
     * </pre>
     */
    public device.Check.CheckIdStatusResponse updateContentByCheckId(device.Check.CheckIdContentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateContentByCheckIdMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据checkIds批量获取检查列表信息
     * </pre>
     */
    public device.Check.CheckInfoListVoResponse getCheckListByCheckIds(device.Check.CheckIdsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCheckListByCheckIdsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 保存红外图像温窗温宽
     * </pre>
     */
    public device.Check.SaveInfraredTempResponse saveInfraredTemp(device.Check.SaveInfraredTempRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveInfraredTempMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *红外检查管理
   * </pre>
   */
  public static final class CheckServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CheckServiceFutureStub> {
    private CheckServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 红外图像上传处理接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.InfraredVoResponse> uploadInfrared(
        device.Check.InfraredDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUploadInfraredMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 素问前台红外舌面检查列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckInfoListVoPageResponse> queryClinicCheckList(
        device.Check.ClinicCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryClinicCheckListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据参数查询检查列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckInfoListVoPageResponse> queryListByParam(
        device.Check.DtoParamRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryListByParamMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设备端红外舌面检查列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckInfoListVoPageResponse> queryDeviceCheckList(
        device.Check.DeviceCheckQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceCheckListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 判断检查是否符合退款条件
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.RefundCheckResponse> refundCheck(
        device.Check.CheckIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRefundCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 外部his,素问检查创建接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CreateCheckResponse> createClinicCheckRecord(
        device.Check.CheckRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateClinicCheckRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设备检查创建接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckRecordVo> createDeviceCheckRecord(
        device.Check.CreateCheckRecordInsertDtoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateDeviceCheckRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设备端拉取所属机构服务别名列表接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckAliasVoResponse> getDeviceCheckAlias(
        device.Check.DeviceSnRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDeviceCheckAliasMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据检查id获取检查详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckRecordVo> getRecordById(
        device.Check.CheckIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRecordByIdMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据检查id修改检查状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckIdStatusResponse> updateStatusByCheckId(
        device.Check.CheckIdStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateStatusByCheckIdMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据条件查询最近一次检查的接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckRecordVo> getLastCheck(
        device.Check.CheckLastRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLastCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据条件查询所有状态下最近一次检查的接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckRecordVo> getLastCheckAllStatus(
        device.Check.CheckLastRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLastCheckAllStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据条件查询除了已取消状态的所有检查
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckListVoResponse> getCheckListByParams(
        device.Check.CheckParamsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCheckListByParamsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据检查ids批量更新检查信息某些字段接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.BatchUpdateCheckInfoResponse> batchUpdateCheckInfo(
        device.Check.BatchUpdateCheckInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchUpdateCheckInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据条件查询已发布体质健康报告的患者列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.ConstitutionPatientListVoPageResponse> getConstitutionPatientListByParams(
        device.Check.ConstitutionPatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConstitutionPatientListByParamsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据体质患者记录id查询相应的检查列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.ConstitutionCheckListVoResponse> getConstitutionCheckListByConstitutionPatientId(
        device.Check.ConstitutionPatientIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConstitutionCheckListByConstitutionPatientIdMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据检查id修改检查内容
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckIdStatusResponse> updateContentByCheckId(
        device.Check.CheckIdContentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateContentByCheckIdMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据checkIds批量获取检查列表信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.CheckInfoListVoResponse> getCheckListByCheckIds(
        device.Check.CheckIdsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCheckListByCheckIdsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 保存红外图像温窗温宽
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Check.SaveInfraredTempResponse> saveInfraredTemp(
        device.Check.SaveInfraredTempRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveInfraredTempMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_UPLOAD_INFRARED = 0;
  private static final int METHODID_QUERY_CLINIC_CHECK_LIST = 1;
  private static final int METHODID_QUERY_LIST_BY_PARAM = 2;
  private static final int METHODID_QUERY_DEVICE_CHECK_LIST = 3;
  private static final int METHODID_REFUND_CHECK = 4;
  private static final int METHODID_CREATE_CLINIC_CHECK_RECORD = 5;
  private static final int METHODID_CREATE_DEVICE_CHECK_RECORD = 6;
  private static final int METHODID_GET_DEVICE_CHECK_ALIAS = 7;
  private static final int METHODID_GET_RECORD_BY_ID = 8;
  private static final int METHODID_UPDATE_STATUS_BY_CHECK_ID = 9;
  private static final int METHODID_GET_LAST_CHECK = 10;
  private static final int METHODID_GET_LAST_CHECK_ALL_STATUS = 11;
  private static final int METHODID_GET_CHECK_LIST_BY_PARAMS = 12;
  private static final int METHODID_BATCH_UPDATE_CHECK_INFO = 13;
  private static final int METHODID_GET_CONSTITUTION_PATIENT_LIST_BY_PARAMS = 14;
  private static final int METHODID_GET_CONSTITUTION_CHECK_LIST_BY_CONSTITUTION_PATIENT_ID = 15;
  private static final int METHODID_UPDATE_CONTENT_BY_CHECK_ID = 16;
  private static final int METHODID_GET_CHECK_LIST_BY_CHECK_IDS = 17;
  private static final int METHODID_SAVE_INFRARED_TEMP = 18;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CheckServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CheckServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_UPLOAD_INFRARED:
          serviceImpl.uploadInfrared((device.Check.InfraredDataRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.InfraredVoResponse>) responseObserver);
          break;
        case METHODID_QUERY_CLINIC_CHECK_LIST:
          serviceImpl.queryClinicCheckList((device.Check.ClinicCheckQueryDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_QUERY_LIST_BY_PARAM:
          serviceImpl.queryListByParam((device.Check.DtoParamRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_CHECK_LIST:
          serviceImpl.queryDeviceCheckList((device.Check.DeviceCheckQueryDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_REFUND_CHECK:
          serviceImpl.refundCheck((device.Check.CheckIdRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.RefundCheckResponse>) responseObserver);
          break;
        case METHODID_CREATE_CLINIC_CHECK_RECORD:
          serviceImpl.createClinicCheckRecord((device.Check.CheckRecord) request,
              (io.grpc.stub.StreamObserver<device.Check.CreateCheckResponse>) responseObserver);
          break;
        case METHODID_CREATE_DEVICE_CHECK_RECORD:
          serviceImpl.createDeviceCheckRecord((device.Check.CreateCheckRecordInsertDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckRecordVo>) responseObserver);
          break;
        case METHODID_GET_DEVICE_CHECK_ALIAS:
          serviceImpl.getDeviceCheckAlias((device.Check.DeviceSnRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckAliasVoResponse>) responseObserver);
          break;
        case METHODID_GET_RECORD_BY_ID:
          serviceImpl.getRecordById((device.Check.CheckIdRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckRecordVo>) responseObserver);
          break;
        case METHODID_UPDATE_STATUS_BY_CHECK_ID:
          serviceImpl.updateStatusByCheckId((device.Check.CheckIdStatusRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse>) responseObserver);
          break;
        case METHODID_GET_LAST_CHECK:
          serviceImpl.getLastCheck((device.Check.CheckLastRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckRecordVo>) responseObserver);
          break;
        case METHODID_GET_LAST_CHECK_ALL_STATUS:
          serviceImpl.getLastCheckAllStatus((device.Check.CheckLastRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckRecordVo>) responseObserver);
          break;
        case METHODID_GET_CHECK_LIST_BY_PARAMS:
          serviceImpl.getCheckListByParams((device.Check.CheckParamsRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckListVoResponse>) responseObserver);
          break;
        case METHODID_BATCH_UPDATE_CHECK_INFO:
          serviceImpl.batchUpdateCheckInfo((device.Check.BatchUpdateCheckInfoRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.BatchUpdateCheckInfoResponse>) responseObserver);
          break;
        case METHODID_GET_CONSTITUTION_PATIENT_LIST_BY_PARAMS:
          serviceImpl.getConstitutionPatientListByParams((device.Check.ConstitutionPatientRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.ConstitutionPatientListVoPageResponse>) responseObserver);
          break;
        case METHODID_GET_CONSTITUTION_CHECK_LIST_BY_CONSTITUTION_PATIENT_ID:
          serviceImpl.getConstitutionCheckListByConstitutionPatientId((device.Check.ConstitutionPatientIdRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.ConstitutionCheckListVoResponse>) responseObserver);
          break;
        case METHODID_UPDATE_CONTENT_BY_CHECK_ID:
          serviceImpl.updateContentByCheckId((device.Check.CheckIdContentRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckIdStatusResponse>) responseObserver);
          break;
        case METHODID_GET_CHECK_LIST_BY_CHECK_IDS:
          serviceImpl.getCheckListByCheckIds((device.Check.CheckIdsRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.CheckInfoListVoResponse>) responseObserver);
          break;
        case METHODID_SAVE_INFRARED_TEMP:
          serviceImpl.saveInfraredTemp((device.Check.SaveInfraredTempRequest) request,
              (io.grpc.stub.StreamObserver<device.Check.SaveInfraredTempResponse>) responseObserver);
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

  private static abstract class CheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CheckServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return device.Check.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CheckService");
    }
  }

  private static final class CheckServiceFileDescriptorSupplier
      extends CheckServiceBaseDescriptorSupplier {
    CheckServiceFileDescriptorSupplier() {}
  }

  private static final class CheckServiceMethodDescriptorSupplier
      extends CheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CheckServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CheckServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CheckServiceFileDescriptorSupplier())
              .addMethod(getUploadInfraredMethod())
              .addMethod(getQueryClinicCheckListMethod())
              .addMethod(getQueryListByParamMethod())
              .addMethod(getQueryDeviceCheckListMethod())
              .addMethod(getRefundCheckMethod())
              .addMethod(getCreateClinicCheckRecordMethod())
              .addMethod(getCreateDeviceCheckRecordMethod())
              .addMethod(getGetDeviceCheckAliasMethod())
              .addMethod(getGetRecordByIdMethod())
              .addMethod(getUpdateStatusByCheckIdMethod())
              .addMethod(getGetLastCheckMethod())
              .addMethod(getGetLastCheckAllStatusMethod())
              .addMethod(getGetCheckListByParamsMethod())
              .addMethod(getBatchUpdateCheckInfoMethod())
              .addMethod(getGetConstitutionPatientListByParamsMethod())
              .addMethod(getGetConstitutionCheckListByConstitutionPatientIdMethod())
              .addMethod(getUpdateContentByCheckIdMethod())
              .addMethod(getGetCheckListByCheckIdsMethod())
              .addMethod(getSaveInfraredTempMethod())
              .build();
        }
      }
    }
    return result;
  }
}
