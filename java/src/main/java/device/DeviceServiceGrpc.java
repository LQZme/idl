package device;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 设备管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: device/device.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DeviceServiceGrpc {

  private DeviceServiceGrpc() {}

  public static final String SERVICE_NAME = "device.DeviceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<device.Device.DeviceInfoQueryDto,
      device.Device.DeviceInfoListVoPageResponse> getQueryDeviceListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceList",
      requestType = device.Device.DeviceInfoQueryDto.class,
      responseType = device.Device.DeviceInfoListVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.DeviceInfoQueryDto,
      device.Device.DeviceInfoListVoPageResponse> getQueryDeviceListMethod() {
    io.grpc.MethodDescriptor<device.Device.DeviceInfoQueryDto, device.Device.DeviceInfoListVoPageResponse> getQueryDeviceListMethod;
    if ((getQueryDeviceListMethod = DeviceServiceGrpc.getQueryDeviceListMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getQueryDeviceListMethod = DeviceServiceGrpc.getQueryDeviceListMethod) == null) {
          DeviceServiceGrpc.getQueryDeviceListMethod = getQueryDeviceListMethod =
              io.grpc.MethodDescriptor.<device.Device.DeviceInfoQueryDto, device.Device.DeviceInfoListVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceInfoQueryDto.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceInfoListVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("QueryDeviceList"))
              .build();
        }
      }
    }
    return getQueryDeviceListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.QueryDeviceCountRequest,
      device.Device.DeviceCountVoResponse> getQueryDeviceCountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceCount",
      requestType = device.Device.QueryDeviceCountRequest.class,
      responseType = device.Device.DeviceCountVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.QueryDeviceCountRequest,
      device.Device.DeviceCountVoResponse> getQueryDeviceCountMethod() {
    io.grpc.MethodDescriptor<device.Device.QueryDeviceCountRequest, device.Device.DeviceCountVoResponse> getQueryDeviceCountMethod;
    if ((getQueryDeviceCountMethod = DeviceServiceGrpc.getQueryDeviceCountMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getQueryDeviceCountMethod = DeviceServiceGrpc.getQueryDeviceCountMethod) == null) {
          DeviceServiceGrpc.getQueryDeviceCountMethod = getQueryDeviceCountMethod =
              io.grpc.MethodDescriptor.<device.Device.QueryDeviceCountRequest, device.Device.DeviceCountVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceCount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.QueryDeviceCountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceCountVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("QueryDeviceCount"))
              .build();
        }
      }
    }
    return getQueryDeviceCountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.QueryDeviceInfoRequest,
      device.Device.DeviceInfoVoResponse> getQueryDeviceInfoBySnMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceInfoBySn",
      requestType = device.Device.QueryDeviceInfoRequest.class,
      responseType = device.Device.DeviceInfoVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.QueryDeviceInfoRequest,
      device.Device.DeviceInfoVoResponse> getQueryDeviceInfoBySnMethod() {
    io.grpc.MethodDescriptor<device.Device.QueryDeviceInfoRequest, device.Device.DeviceInfoVoResponse> getQueryDeviceInfoBySnMethod;
    if ((getQueryDeviceInfoBySnMethod = DeviceServiceGrpc.getQueryDeviceInfoBySnMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getQueryDeviceInfoBySnMethod = DeviceServiceGrpc.getQueryDeviceInfoBySnMethod) == null) {
          DeviceServiceGrpc.getQueryDeviceInfoBySnMethod = getQueryDeviceInfoBySnMethod =
              io.grpc.MethodDescriptor.<device.Device.QueryDeviceInfoRequest, device.Device.DeviceInfoVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceInfoBySn"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.QueryDeviceInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceInfoVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("QueryDeviceInfoBySn"))
              .build();
        }
      }
    }
    return getQueryDeviceInfoBySnMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.QueryDeviceServiceNumRequest,
      device.Device.DeviceServiceNumVoResponse> getQueryServiceNumByTimeRangeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryServiceNumByTimeRange",
      requestType = device.Device.QueryDeviceServiceNumRequest.class,
      responseType = device.Device.DeviceServiceNumVoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.QueryDeviceServiceNumRequest,
      device.Device.DeviceServiceNumVoResponse> getQueryServiceNumByTimeRangeMethod() {
    io.grpc.MethodDescriptor<device.Device.QueryDeviceServiceNumRequest, device.Device.DeviceServiceNumVoResponse> getQueryServiceNumByTimeRangeMethod;
    if ((getQueryServiceNumByTimeRangeMethod = DeviceServiceGrpc.getQueryServiceNumByTimeRangeMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getQueryServiceNumByTimeRangeMethod = DeviceServiceGrpc.getQueryServiceNumByTimeRangeMethod) == null) {
          DeviceServiceGrpc.getQueryServiceNumByTimeRangeMethod = getQueryServiceNumByTimeRangeMethod =
              io.grpc.MethodDescriptor.<device.Device.QueryDeviceServiceNumRequest, device.Device.DeviceServiceNumVoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryServiceNumByTimeRange"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.QueryDeviceServiceNumRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceServiceNumVoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("QueryServiceNumByTimeRange"))
              .build();
        }
      }
    }
    return getQueryServiceNumByTimeRangeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.DeviceLogQueryDtoRequest,
      device.Device.DeviceLogVoPageResponse> getQueryDeviceLogMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceLog",
      requestType = device.Device.DeviceLogQueryDtoRequest.class,
      responseType = device.Device.DeviceLogVoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.DeviceLogQueryDtoRequest,
      device.Device.DeviceLogVoPageResponse> getQueryDeviceLogMethod() {
    io.grpc.MethodDescriptor<device.Device.DeviceLogQueryDtoRequest, device.Device.DeviceLogVoPageResponse> getQueryDeviceLogMethod;
    if ((getQueryDeviceLogMethod = DeviceServiceGrpc.getQueryDeviceLogMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getQueryDeviceLogMethod = DeviceServiceGrpc.getQueryDeviceLogMethod) == null) {
          DeviceServiceGrpc.getQueryDeviceLogMethod = getQueryDeviceLogMethod =
              io.grpc.MethodDescriptor.<device.Device.DeviceLogQueryDtoRequest, device.Device.DeviceLogVoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceLog"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceLogQueryDtoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceLogVoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("QueryDeviceLog"))
              .build();
        }
      }
    }
    return getQueryDeviceLogMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.DeactivateDeviceRequest,
      device.Device.DeactivateDeviceResponse> getDeactivateDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeactivateDevice",
      requestType = device.Device.DeactivateDeviceRequest.class,
      responseType = device.Device.DeactivateDeviceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.DeactivateDeviceRequest,
      device.Device.DeactivateDeviceResponse> getDeactivateDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.DeactivateDeviceRequest, device.Device.DeactivateDeviceResponse> getDeactivateDeviceMethod;
    if ((getDeactivateDeviceMethod = DeviceServiceGrpc.getDeactivateDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getDeactivateDeviceMethod = DeviceServiceGrpc.getDeactivateDeviceMethod) == null) {
          DeviceServiceGrpc.getDeactivateDeviceMethod = getDeactivateDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.DeactivateDeviceRequest, device.Device.DeactivateDeviceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeactivateDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeactivateDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeactivateDeviceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("DeactivateDevice"))
              .build();
        }
      }
    }
    return getDeactivateDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.UnboundDeviceListRequest,
      device.Device.UnboundDeviceListResponse> getQueryUnboundDeviceListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryUnboundDeviceList",
      requestType = device.Device.UnboundDeviceListRequest.class,
      responseType = device.Device.UnboundDeviceListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.UnboundDeviceListRequest,
      device.Device.UnboundDeviceListResponse> getQueryUnboundDeviceListMethod() {
    io.grpc.MethodDescriptor<device.Device.UnboundDeviceListRequest, device.Device.UnboundDeviceListResponse> getQueryUnboundDeviceListMethod;
    if ((getQueryUnboundDeviceListMethod = DeviceServiceGrpc.getQueryUnboundDeviceListMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getQueryUnboundDeviceListMethod = DeviceServiceGrpc.getQueryUnboundDeviceListMethod) == null) {
          DeviceServiceGrpc.getQueryUnboundDeviceListMethod = getQueryUnboundDeviceListMethod =
              io.grpc.MethodDescriptor.<device.Device.UnboundDeviceListRequest, device.Device.UnboundDeviceListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryUnboundDeviceList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UnboundDeviceListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UnboundDeviceListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("QueryUnboundDeviceList"))
              .build();
        }
      }
    }
    return getQueryUnboundDeviceListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.BindDeviceRequest,
      device.Device.BindDeviceResponse> getBindDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BindDevice",
      requestType = device.Device.BindDeviceRequest.class,
      responseType = device.Device.BindDeviceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.BindDeviceRequest,
      device.Device.BindDeviceResponse> getBindDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.BindDeviceRequest, device.Device.BindDeviceResponse> getBindDeviceMethod;
    if ((getBindDeviceMethod = DeviceServiceGrpc.getBindDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getBindDeviceMethod = DeviceServiceGrpc.getBindDeviceMethod) == null) {
          DeviceServiceGrpc.getBindDeviceMethod = getBindDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.BindDeviceRequest, device.Device.BindDeviceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BindDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.BindDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.BindDeviceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("BindDevice"))
              .build();
        }
      }
    }
    return getBindDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.HeartbeatRequest,
      device.Device.HeartbeatResponse> getHeartbeatMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Heartbeat",
      requestType = device.Device.HeartbeatRequest.class,
      responseType = device.Device.HeartbeatResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.HeartbeatRequest,
      device.Device.HeartbeatResponse> getHeartbeatMethod() {
    io.grpc.MethodDescriptor<device.Device.HeartbeatRequest, device.Device.HeartbeatResponse> getHeartbeatMethod;
    if ((getHeartbeatMethod = DeviceServiceGrpc.getHeartbeatMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getHeartbeatMethod = DeviceServiceGrpc.getHeartbeatMethod) == null) {
          DeviceServiceGrpc.getHeartbeatMethod = getHeartbeatMethod =
              io.grpc.MethodDescriptor.<device.Device.HeartbeatRequest, device.Device.HeartbeatResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Heartbeat"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.HeartbeatRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.HeartbeatResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("Heartbeat"))
              .build();
        }
      }
    }
    return getHeartbeatMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.SnCodesQueryRequest,
      device.Device.DeviceInfoListResponse> getQueryDeviceAllInfoBySnMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDeviceAllInfoBySn",
      requestType = device.Device.SnCodesQueryRequest.class,
      responseType = device.Device.DeviceInfoListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.SnCodesQueryRequest,
      device.Device.DeviceInfoListResponse> getQueryDeviceAllInfoBySnMethod() {
    io.grpc.MethodDescriptor<device.Device.SnCodesQueryRequest, device.Device.DeviceInfoListResponse> getQueryDeviceAllInfoBySnMethod;
    if ((getQueryDeviceAllInfoBySnMethod = DeviceServiceGrpc.getQueryDeviceAllInfoBySnMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getQueryDeviceAllInfoBySnMethod = DeviceServiceGrpc.getQueryDeviceAllInfoBySnMethod) == null) {
          DeviceServiceGrpc.getQueryDeviceAllInfoBySnMethod = getQueryDeviceAllInfoBySnMethod =
              io.grpc.MethodDescriptor.<device.Device.SnCodesQueryRequest, device.Device.DeviceInfoListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDeviceAllInfoBySn"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.SnCodesQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeviceInfoListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("QueryDeviceAllInfoBySn"))
              .build();
        }
      }
    }
    return getQueryDeviceAllInfoBySnMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.UnBindRequest,
      device.Device.UnBindResponse> getUnbindMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Unbind",
      requestType = device.Device.UnBindRequest.class,
      responseType = device.Device.UnBindResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.UnBindRequest,
      device.Device.UnBindResponse> getUnbindMethod() {
    io.grpc.MethodDescriptor<device.Device.UnBindRequest, device.Device.UnBindResponse> getUnbindMethod;
    if ((getUnbindMethod = DeviceServiceGrpc.getUnbindMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getUnbindMethod = DeviceServiceGrpc.getUnbindMethod) == null) {
          DeviceServiceGrpc.getUnbindMethod = getUnbindMethod =
              io.grpc.MethodDescriptor.<device.Device.UnBindRequest, device.Device.UnBindResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Unbind"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UnBindRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UnBindResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("Unbind"))
              .build();
        }
      }
    }
    return getUnbindMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.CreateDeviceRequest,
      device.Device.CreateDeviceFlagResponse> getCreateDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateDevice",
      requestType = device.Device.CreateDeviceRequest.class,
      responseType = device.Device.CreateDeviceFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.CreateDeviceRequest,
      device.Device.CreateDeviceFlagResponse> getCreateDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.CreateDeviceRequest, device.Device.CreateDeviceFlagResponse> getCreateDeviceMethod;
    if ((getCreateDeviceMethod = DeviceServiceGrpc.getCreateDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getCreateDeviceMethod = DeviceServiceGrpc.getCreateDeviceMethod) == null) {
          DeviceServiceGrpc.getCreateDeviceMethod = getCreateDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.CreateDeviceRequest, device.Device.CreateDeviceFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.CreateDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.CreateDeviceFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("CreateDevice"))
              .build();
        }
      }
    }
    return getCreateDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.BatchCreateDeviceRequest,
      device.Device.BatchCreateDeviceFlagResponse> getBatchCreateDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchCreateDevice",
      requestType = device.Device.BatchCreateDeviceRequest.class,
      responseType = device.Device.BatchCreateDeviceFlagResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.BatchCreateDeviceRequest,
      device.Device.BatchCreateDeviceFlagResponse> getBatchCreateDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.BatchCreateDeviceRequest, device.Device.BatchCreateDeviceFlagResponse> getBatchCreateDeviceMethod;
    if ((getBatchCreateDeviceMethod = DeviceServiceGrpc.getBatchCreateDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getBatchCreateDeviceMethod = DeviceServiceGrpc.getBatchCreateDeviceMethod) == null) {
          DeviceServiceGrpc.getBatchCreateDeviceMethod = getBatchCreateDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.BatchCreateDeviceRequest, device.Device.BatchCreateDeviceFlagResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchCreateDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.BatchCreateDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.BatchCreateDeviceFlagResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("BatchCreateDevice"))
              .build();
        }
      }
    }
    return getBatchCreateDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.DeleteDeviceRequest,
      device.Device.DeleteDeviceResponse> getDeleteDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteDevice",
      requestType = device.Device.DeleteDeviceRequest.class,
      responseType = device.Device.DeleteDeviceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.DeleteDeviceRequest,
      device.Device.DeleteDeviceResponse> getDeleteDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.DeleteDeviceRequest, device.Device.DeleteDeviceResponse> getDeleteDeviceMethod;
    if ((getDeleteDeviceMethod = DeviceServiceGrpc.getDeleteDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getDeleteDeviceMethod = DeviceServiceGrpc.getDeleteDeviceMethod) == null) {
          DeviceServiceGrpc.getDeleteDeviceMethod = getDeleteDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.DeleteDeviceRequest, device.Device.DeleteDeviceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeleteDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.DeleteDeviceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("DeleteDevice"))
              .build();
        }
      }
    }
    return getDeleteDeviceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.SelectDeviceListRequest,
      device.Device.SelectDeviceListResponse> getSelectDeviceListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "selectDeviceList",
      requestType = device.Device.SelectDeviceListRequest.class,
      responseType = device.Device.SelectDeviceListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.SelectDeviceListRequest,
      device.Device.SelectDeviceListResponse> getSelectDeviceListMethod() {
    io.grpc.MethodDescriptor<device.Device.SelectDeviceListRequest, device.Device.SelectDeviceListResponse> getSelectDeviceListMethod;
    if ((getSelectDeviceListMethod = DeviceServiceGrpc.getSelectDeviceListMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getSelectDeviceListMethod = DeviceServiceGrpc.getSelectDeviceListMethod) == null) {
          DeviceServiceGrpc.getSelectDeviceListMethod = getSelectDeviceListMethod =
              io.grpc.MethodDescriptor.<device.Device.SelectDeviceListRequest, device.Device.SelectDeviceListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "selectDeviceList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.SelectDeviceListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.SelectDeviceListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("selectDeviceList"))
              .build();
        }
      }
    }
    return getSelectDeviceListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<device.Device.UpdateDeviceRequest,
      device.Device.UpdateDeviceResponse> getUpdateDeviceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateDevice",
      requestType = device.Device.UpdateDeviceRequest.class,
      responseType = device.Device.UpdateDeviceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<device.Device.UpdateDeviceRequest,
      device.Device.UpdateDeviceResponse> getUpdateDeviceMethod() {
    io.grpc.MethodDescriptor<device.Device.UpdateDeviceRequest, device.Device.UpdateDeviceResponse> getUpdateDeviceMethod;
    if ((getUpdateDeviceMethod = DeviceServiceGrpc.getUpdateDeviceMethod) == null) {
      synchronized (DeviceServiceGrpc.class) {
        if ((getUpdateDeviceMethod = DeviceServiceGrpc.getUpdateDeviceMethod) == null) {
          DeviceServiceGrpc.getUpdateDeviceMethod = getUpdateDeviceMethod =
              io.grpc.MethodDescriptor.<device.Device.UpdateDeviceRequest, device.Device.UpdateDeviceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateDevice"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UpdateDeviceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  device.Device.UpdateDeviceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DeviceServiceMethodDescriptorSupplier("UpdateDevice"))
              .build();
        }
      }
    }
    return getUpdateDeviceMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DeviceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceServiceStub>() {
        @java.lang.Override
        public DeviceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceServiceStub(channel, callOptions);
        }
      };
    return DeviceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DeviceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceServiceBlockingStub>() {
        @java.lang.Override
        public DeviceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceServiceBlockingStub(channel, callOptions);
        }
      };
    return DeviceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DeviceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DeviceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DeviceServiceFutureStub>() {
        @java.lang.Override
        public DeviceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DeviceServiceFutureStub(channel, callOptions);
        }
      };
    return DeviceServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static abstract class DeviceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 设备列表
     * </pre>
     */
    public void queryDeviceList(device.Device.DeviceInfoQueryDto request,
        io.grpc.stub.StreamObserver<device.Device.DeviceInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设备数量统计
     * </pre>
     */
    public void queryDeviceCount(device.Device.QueryDeviceCountRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceCountVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceCountMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过SN码获取设备详情接口
     * </pre>
     */
    public void queryDeviceInfoBySn(device.Device.QueryDeviceInfoRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceInfoVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceInfoBySnMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过sn码与时间标识获取时间段内服务次数
     * </pre>
     */
    public void queryServiceNumByTimeRange(device.Device.QueryDeviceServiceNumRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceServiceNumVoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryServiceNumByTimeRangeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取设备的使用情况记录信息
     * </pre>
     */
    public void queryDeviceLog(device.Device.DeviceLogQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceLogVoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceLogMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设备停用
     * </pre>
     */
    public void deactivateDevice(device.Device.DeactivateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeactivateDeviceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeactivateDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取未绑定的设备列表
     * </pre>
     */
    public void queryUnboundDeviceList(device.Device.UnboundDeviceListRequest request,
        io.grpc.stub.StreamObserver<device.Device.UnboundDeviceListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryUnboundDeviceListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 绑定并激活设备
     * </pre>
     */
    public void bindDevice(device.Device.BindDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.BindDeviceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBindDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 设备心跳
     * </pre>
     */
    public void heartbeat(device.Device.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<device.Device.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getHeartbeatMethod(), responseObserver);
    }

    /**
     * <pre>
     * 通过设备编码集合获取设备相应信息
     * </pre>
     */
    public void queryDeviceAllInfoBySn(device.Device.SnCodesQueryRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceInfoListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDeviceAllInfoBySnMethod(), responseObserver);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public void unbind(device.Device.UnBindRequest request,
        io.grpc.stub.StreamObserver<device.Device.UnBindResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUnbindMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public void createDevice(device.Device.CreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.CreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public void batchCreateDevice(device.Device.BatchCreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.BatchCreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchCreateDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除设备
     * </pre>
     */
    public void deleteDevice(device.Device.DeleteDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeleteDeviceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteDeviceMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取通用设备列表信息
     * </pre>
     */
    public void selectDeviceList(device.Device.SelectDeviceListRequest request,
        io.grpc.stub.StreamObserver<device.Device.SelectDeviceListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSelectDeviceListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public void updateDevice(device.Device.UpdateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.UpdateDeviceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateDeviceMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryDeviceListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.DeviceInfoQueryDto,
                device.Device.DeviceInfoListVoPageResponse>(
                  this, METHODID_QUERY_DEVICE_LIST)))
          .addMethod(
            getQueryDeviceCountMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.QueryDeviceCountRequest,
                device.Device.DeviceCountVoResponse>(
                  this, METHODID_QUERY_DEVICE_COUNT)))
          .addMethod(
            getQueryDeviceInfoBySnMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.QueryDeviceInfoRequest,
                device.Device.DeviceInfoVoResponse>(
                  this, METHODID_QUERY_DEVICE_INFO_BY_SN)))
          .addMethod(
            getQueryServiceNumByTimeRangeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.QueryDeviceServiceNumRequest,
                device.Device.DeviceServiceNumVoResponse>(
                  this, METHODID_QUERY_SERVICE_NUM_BY_TIME_RANGE)))
          .addMethod(
            getQueryDeviceLogMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.DeviceLogQueryDtoRequest,
                device.Device.DeviceLogVoPageResponse>(
                  this, METHODID_QUERY_DEVICE_LOG)))
          .addMethod(
            getDeactivateDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.DeactivateDeviceRequest,
                device.Device.DeactivateDeviceResponse>(
                  this, METHODID_DEACTIVATE_DEVICE)))
          .addMethod(
            getQueryUnboundDeviceListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.UnboundDeviceListRequest,
                device.Device.UnboundDeviceListResponse>(
                  this, METHODID_QUERY_UNBOUND_DEVICE_LIST)))
          .addMethod(
            getBindDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.BindDeviceRequest,
                device.Device.BindDeviceResponse>(
                  this, METHODID_BIND_DEVICE)))
          .addMethod(
            getHeartbeatMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.HeartbeatRequest,
                device.Device.HeartbeatResponse>(
                  this, METHODID_HEARTBEAT)))
          .addMethod(
            getQueryDeviceAllInfoBySnMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.SnCodesQueryRequest,
                device.Device.DeviceInfoListResponse>(
                  this, METHODID_QUERY_DEVICE_ALL_INFO_BY_SN)))
          .addMethod(
            getUnbindMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.UnBindRequest,
                device.Device.UnBindResponse>(
                  this, METHODID_UNBIND)))
          .addMethod(
            getCreateDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.CreateDeviceRequest,
                device.Device.CreateDeviceFlagResponse>(
                  this, METHODID_CREATE_DEVICE)))
          .addMethod(
            getBatchCreateDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.BatchCreateDeviceRequest,
                device.Device.BatchCreateDeviceFlagResponse>(
                  this, METHODID_BATCH_CREATE_DEVICE)))
          .addMethod(
            getDeleteDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.DeleteDeviceRequest,
                device.Device.DeleteDeviceResponse>(
                  this, METHODID_DELETE_DEVICE)))
          .addMethod(
            getSelectDeviceListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.SelectDeviceListRequest,
                device.Device.SelectDeviceListResponse>(
                  this, METHODID_SELECT_DEVICE_LIST)))
          .addMethod(
            getUpdateDeviceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                device.Device.UpdateDeviceRequest,
                device.Device.UpdateDeviceResponse>(
                  this, METHODID_UPDATE_DEVICE)))
          .build();
    }
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static final class DeviceServiceStub extends io.grpc.stub.AbstractAsyncStub<DeviceServiceStub> {
    private DeviceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 设备列表
     * </pre>
     */
    public void queryDeviceList(device.Device.DeviceInfoQueryDto request,
        io.grpc.stub.StreamObserver<device.Device.DeviceInfoListVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设备数量统计
     * </pre>
     */
    public void queryDeviceCount(device.Device.QueryDeviceCountRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceCountVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceCountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过SN码获取设备详情接口
     * </pre>
     */
    public void queryDeviceInfoBySn(device.Device.QueryDeviceInfoRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceInfoVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceInfoBySnMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过sn码与时间标识获取时间段内服务次数
     * </pre>
     */
    public void queryServiceNumByTimeRange(device.Device.QueryDeviceServiceNumRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceServiceNumVoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryServiceNumByTimeRangeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取设备的使用情况记录信息
     * </pre>
     */
    public void queryDeviceLog(device.Device.DeviceLogQueryDtoRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceLogVoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceLogMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设备停用
     * </pre>
     */
    public void deactivateDevice(device.Device.DeactivateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeactivateDeviceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeactivateDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取未绑定的设备列表
     * </pre>
     */
    public void queryUnboundDeviceList(device.Device.UnboundDeviceListRequest request,
        io.grpc.stub.StreamObserver<device.Device.UnboundDeviceListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryUnboundDeviceListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 绑定并激活设备
     * </pre>
     */
    public void bindDevice(device.Device.BindDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.BindDeviceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBindDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 设备心跳
     * </pre>
     */
    public void heartbeat(device.Device.HeartbeatRequest request,
        io.grpc.stub.StreamObserver<device.Device.HeartbeatResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 通过设备编码集合获取设备相应信息
     * </pre>
     */
    public void queryDeviceAllInfoBySn(device.Device.SnCodesQueryRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeviceInfoListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDeviceAllInfoBySnMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public void unbind(device.Device.UnBindRequest request,
        io.grpc.stub.StreamObserver<device.Device.UnBindResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUnbindMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public void createDevice(device.Device.CreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.CreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public void batchCreateDevice(device.Device.BatchCreateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.BatchCreateDeviceFlagResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchCreateDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除设备
     * </pre>
     */
    public void deleteDevice(device.Device.DeleteDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.DeleteDeviceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteDeviceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取通用设备列表信息
     * </pre>
     */
    public void selectDeviceList(device.Device.SelectDeviceListRequest request,
        io.grpc.stub.StreamObserver<device.Device.SelectDeviceListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSelectDeviceListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public void updateDevice(device.Device.UpdateDeviceRequest request,
        io.grpc.stub.StreamObserver<device.Device.UpdateDeviceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateDeviceMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static final class DeviceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DeviceServiceBlockingStub> {
    private DeviceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 设备列表
     * </pre>
     */
    public device.Device.DeviceInfoListVoPageResponse queryDeviceList(device.Device.DeviceInfoQueryDto request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设备数量统计
     * </pre>
     */
    public device.Device.DeviceCountVoResponse queryDeviceCount(device.Device.QueryDeviceCountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceCountMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过SN码获取设备详情接口
     * </pre>
     */
    public device.Device.DeviceInfoVoResponse queryDeviceInfoBySn(device.Device.QueryDeviceInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceInfoBySnMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过sn码与时间标识获取时间段内服务次数
     * </pre>
     */
    public device.Device.DeviceServiceNumVoResponse queryServiceNumByTimeRange(device.Device.QueryDeviceServiceNumRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryServiceNumByTimeRangeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取设备的使用情况记录信息
     * </pre>
     */
    public device.Device.DeviceLogVoPageResponse queryDeviceLog(device.Device.DeviceLogQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceLogMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设备停用
     * </pre>
     */
    public device.Device.DeactivateDeviceResponse deactivateDevice(device.Device.DeactivateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeactivateDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取未绑定的设备列表
     * </pre>
     */
    public device.Device.UnboundDeviceListResponse queryUnboundDeviceList(device.Device.UnboundDeviceListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryUnboundDeviceListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 绑定并激活设备
     * </pre>
     */
    public device.Device.BindDeviceResponse bindDevice(device.Device.BindDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBindDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 设备心跳
     * </pre>
     */
    public device.Device.HeartbeatResponse heartbeat(device.Device.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getHeartbeatMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 通过设备编码集合获取设备相应信息
     * </pre>
     */
    public device.Device.DeviceInfoListResponse queryDeviceAllInfoBySn(device.Device.SnCodesQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDeviceAllInfoBySnMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public device.Device.UnBindResponse unbind(device.Device.UnBindRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUnbindMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public device.Device.CreateDeviceFlagResponse createDevice(device.Device.CreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public device.Device.BatchCreateDeviceFlagResponse batchCreateDevice(device.Device.BatchCreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchCreateDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除设备
     * </pre>
     */
    public device.Device.DeleteDeviceResponse deleteDevice(device.Device.DeleteDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteDeviceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取通用设备列表信息
     * </pre>
     */
    public device.Device.SelectDeviceListResponse selectDeviceList(device.Device.SelectDeviceListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSelectDeviceListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public device.Device.UpdateDeviceResponse updateDevice(device.Device.UpdateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateDeviceMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 设备管理
   * </pre>
   */
  public static final class DeviceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DeviceServiceFutureStub> {
    private DeviceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DeviceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DeviceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 设备列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeviceInfoListVoPageResponse> queryDeviceList(
        device.Device.DeviceInfoQueryDto request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设备数量统计
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeviceCountVoResponse> queryDeviceCount(
        device.Device.QueryDeviceCountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceCountMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过SN码获取设备详情接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeviceInfoVoResponse> queryDeviceInfoBySn(
        device.Device.QueryDeviceInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceInfoBySnMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过sn码与时间标识获取时间段内服务次数
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeviceServiceNumVoResponse> queryServiceNumByTimeRange(
        device.Device.QueryDeviceServiceNumRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryServiceNumByTimeRangeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取设备的使用情况记录信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeviceLogVoPageResponse> queryDeviceLog(
        device.Device.DeviceLogQueryDtoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceLogMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设备停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeactivateDeviceResponse> deactivateDevice(
        device.Device.DeactivateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeactivateDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取未绑定的设备列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.UnboundDeviceListResponse> queryUnboundDeviceList(
        device.Device.UnboundDeviceListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryUnboundDeviceListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 绑定并激活设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.BindDeviceResponse> bindDevice(
        device.Device.BindDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBindDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 设备心跳
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.HeartbeatResponse> heartbeat(
        device.Device.HeartbeatRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getHeartbeatMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 通过设备编码集合获取设备相应信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeviceInfoListResponse> queryDeviceAllInfoBySn(
        device.Device.SnCodesQueryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDeviceAllInfoBySnMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 解除绑定
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.UnBindResponse> unbind(
        device.Device.UnBindRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUnbindMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建单个设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.CreateDeviceFlagResponse> createDevice(
        device.Device.CreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量创建设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.BatchCreateDeviceFlagResponse> batchCreateDevice(
        device.Device.BatchCreateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchCreateDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除设备
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.DeleteDeviceResponse> deleteDevice(
        device.Device.DeleteDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteDeviceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取通用设备列表信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.SelectDeviceListResponse> selectDeviceList(
        device.Device.SelectDeviceListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSelectDeviceListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新设备信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<device.Device.UpdateDeviceResponse> updateDevice(
        device.Device.UpdateDeviceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateDeviceMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_DEVICE_LIST = 0;
  private static final int METHODID_QUERY_DEVICE_COUNT = 1;
  private static final int METHODID_QUERY_DEVICE_INFO_BY_SN = 2;
  private static final int METHODID_QUERY_SERVICE_NUM_BY_TIME_RANGE = 3;
  private static final int METHODID_QUERY_DEVICE_LOG = 4;
  private static final int METHODID_DEACTIVATE_DEVICE = 5;
  private static final int METHODID_QUERY_UNBOUND_DEVICE_LIST = 6;
  private static final int METHODID_BIND_DEVICE = 7;
  private static final int METHODID_HEARTBEAT = 8;
  private static final int METHODID_QUERY_DEVICE_ALL_INFO_BY_SN = 9;
  private static final int METHODID_UNBIND = 10;
  private static final int METHODID_CREATE_DEVICE = 11;
  private static final int METHODID_BATCH_CREATE_DEVICE = 12;
  private static final int METHODID_DELETE_DEVICE = 13;
  private static final int METHODID_SELECT_DEVICE_LIST = 14;
  private static final int METHODID_UPDATE_DEVICE = 15;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DeviceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DeviceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_DEVICE_LIST:
          serviceImpl.queryDeviceList((device.Device.DeviceInfoQueryDto) request,
              (io.grpc.stub.StreamObserver<device.Device.DeviceInfoListVoPageResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_COUNT:
          serviceImpl.queryDeviceCount((device.Device.QueryDeviceCountRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.DeviceCountVoResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_INFO_BY_SN:
          serviceImpl.queryDeviceInfoBySn((device.Device.QueryDeviceInfoRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.DeviceInfoVoResponse>) responseObserver);
          break;
        case METHODID_QUERY_SERVICE_NUM_BY_TIME_RANGE:
          serviceImpl.queryServiceNumByTimeRange((device.Device.QueryDeviceServiceNumRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.DeviceServiceNumVoResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_LOG:
          serviceImpl.queryDeviceLog((device.Device.DeviceLogQueryDtoRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.DeviceLogVoPageResponse>) responseObserver);
          break;
        case METHODID_DEACTIVATE_DEVICE:
          serviceImpl.deactivateDevice((device.Device.DeactivateDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.DeactivateDeviceResponse>) responseObserver);
          break;
        case METHODID_QUERY_UNBOUND_DEVICE_LIST:
          serviceImpl.queryUnboundDeviceList((device.Device.UnboundDeviceListRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.UnboundDeviceListResponse>) responseObserver);
          break;
        case METHODID_BIND_DEVICE:
          serviceImpl.bindDevice((device.Device.BindDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.BindDeviceResponse>) responseObserver);
          break;
        case METHODID_HEARTBEAT:
          serviceImpl.heartbeat((device.Device.HeartbeatRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.HeartbeatResponse>) responseObserver);
          break;
        case METHODID_QUERY_DEVICE_ALL_INFO_BY_SN:
          serviceImpl.queryDeviceAllInfoBySn((device.Device.SnCodesQueryRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.DeviceInfoListResponse>) responseObserver);
          break;
        case METHODID_UNBIND:
          serviceImpl.unbind((device.Device.UnBindRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.UnBindResponse>) responseObserver);
          break;
        case METHODID_CREATE_DEVICE:
          serviceImpl.createDevice((device.Device.CreateDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.CreateDeviceFlagResponse>) responseObserver);
          break;
        case METHODID_BATCH_CREATE_DEVICE:
          serviceImpl.batchCreateDevice((device.Device.BatchCreateDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.BatchCreateDeviceFlagResponse>) responseObserver);
          break;
        case METHODID_DELETE_DEVICE:
          serviceImpl.deleteDevice((device.Device.DeleteDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.DeleteDeviceResponse>) responseObserver);
          break;
        case METHODID_SELECT_DEVICE_LIST:
          serviceImpl.selectDeviceList((device.Device.SelectDeviceListRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.SelectDeviceListResponse>) responseObserver);
          break;
        case METHODID_UPDATE_DEVICE:
          serviceImpl.updateDevice((device.Device.UpdateDeviceRequest) request,
              (io.grpc.stub.StreamObserver<device.Device.UpdateDeviceResponse>) responseObserver);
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

  private static abstract class DeviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DeviceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return device.Device.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DeviceService");
    }
  }

  private static final class DeviceServiceFileDescriptorSupplier
      extends DeviceServiceBaseDescriptorSupplier {
    DeviceServiceFileDescriptorSupplier() {}
  }

  private static final class DeviceServiceMethodDescriptorSupplier
      extends DeviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DeviceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DeviceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DeviceServiceFileDescriptorSupplier())
              .addMethod(getQueryDeviceListMethod())
              .addMethod(getQueryDeviceCountMethod())
              .addMethod(getQueryDeviceInfoBySnMethod())
              .addMethod(getQueryServiceNumByTimeRangeMethod())
              .addMethod(getQueryDeviceLogMethod())
              .addMethod(getDeactivateDeviceMethod())
              .addMethod(getQueryUnboundDeviceListMethod())
              .addMethod(getBindDeviceMethod())
              .addMethod(getHeartbeatMethod())
              .addMethod(getQueryDeviceAllInfoBySnMethod())
              .addMethod(getUnbindMethod())
              .addMethod(getCreateDeviceMethod())
              .addMethod(getBatchCreateDeviceMethod())
              .addMethod(getDeleteDeviceMethod())
              .addMethod(getSelectDeviceListMethod())
              .addMethod(getUpdateDeviceMethod())
              .build();
        }
      }
    }
    return result;
  }
}
