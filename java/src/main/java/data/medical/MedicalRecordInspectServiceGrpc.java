package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-检验检查记录-检查记录数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordInspect.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordInspectServiceGrpc {

  private MedicalRecordInspectServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalRecordInspectService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.TMedicalRecordInspect> getGetTMedicalRecordInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordInspect",
      requestType = data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest.class,
      responseType = data.medical.MedicalRecordInspect.TMedicalRecordInspect.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.TMedicalRecordInspect> getGetTMedicalRecordInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.TMedicalRecordInspect> getGetTMedicalRecordInspectMethod;
    if ((getGetTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getGetTMedicalRecordInspectMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getGetTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getGetTMedicalRecordInspectMethod) == null) {
          MedicalRecordInspectServiceGrpc.getGetTMedicalRecordInspectMethod = getGetTMedicalRecordInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.TMedicalRecordInspect>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.TMedicalRecordInspect.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("GetTMedicalRecordInspect"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> getCreateTMedicalRecordInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordInspect",
      requestType = data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest.class,
      responseType = data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> getCreateTMedicalRecordInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> getCreateTMedicalRecordInspectMethod;
    if ((getCreateTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getCreateTMedicalRecordInspectMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getCreateTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getCreateTMedicalRecordInspectMethod) == null) {
          MedicalRecordInspectServiceGrpc.getCreateTMedicalRecordInspectMethod = getCreateTMedicalRecordInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("CreateTMedicalRecordInspect"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateTMedicalRecordInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordInspect",
      requestType = data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest.class,
      responseType = data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateTMedicalRecordInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateTMedicalRecordInspectMethod;
    if ((getUpdateTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getUpdateTMedicalRecordInspectMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getUpdateTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getUpdateTMedicalRecordInspectMethod) == null) {
          MedicalRecordInspectServiceGrpc.getUpdateTMedicalRecordInspectMethod = getUpdateTMedicalRecordInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("UpdateTMedicalRecordInspect"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse> getQueryTMedicalRecordInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordInspect",
      requestType = data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest.class,
      responseType = data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest,
      data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse> getQueryTMedicalRecordInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse> getQueryTMedicalRecordInspectMethod;
    if ((getQueryTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getQueryTMedicalRecordInspectMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getQueryTMedicalRecordInspectMethod = MedicalRecordInspectServiceGrpc.getQueryTMedicalRecordInspectMethod) == null) {
          MedicalRecordInspectServiceGrpc.getQueryTMedicalRecordInspectMethod = getQueryTMedicalRecordInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest, data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("QueryTMedicalRecordInspect"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest,
      data.medical.MedicalRecordInspect.inspectReportResponse> getGetInspectByCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetInspectByCheck",
      requestType = data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest.class,
      responseType = data.medical.MedicalRecordInspect.inspectReportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest,
      data.medical.MedicalRecordInspect.inspectReportResponse> getGetInspectByCheckMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest, data.medical.MedicalRecordInspect.inspectReportResponse> getGetInspectByCheckMethod;
    if ((getGetInspectByCheckMethod = MedicalRecordInspectServiceGrpc.getGetInspectByCheckMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getGetInspectByCheckMethod = MedicalRecordInspectServiceGrpc.getGetInspectByCheckMethod) == null) {
          MedicalRecordInspectServiceGrpc.getGetInspectByCheckMethod = getGetInspectByCheckMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest, data.medical.MedicalRecordInspect.inspectReportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetInspectByCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.inspectReportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("GetInspectByCheck"))
              .build();
        }
      }
    }
    return getGetInspectByCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.inspectSubRequest,
      data.medical.MedicalRecordInspect.inspectSubResponse> getSubInspectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "subInspect",
      requestType = data.medical.MedicalRecordInspect.inspectSubRequest.class,
      responseType = data.medical.MedicalRecordInspect.inspectSubResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.inspectSubRequest,
      data.medical.MedicalRecordInspect.inspectSubResponse> getSubInspectMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.inspectSubRequest, data.medical.MedicalRecordInspect.inspectSubResponse> getSubInspectMethod;
    if ((getSubInspectMethod = MedicalRecordInspectServiceGrpc.getSubInspectMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getSubInspectMethod = MedicalRecordInspectServiceGrpc.getSubInspectMethod) == null) {
          MedicalRecordInspectServiceGrpc.getSubInspectMethod = getSubInspectMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.inspectSubRequest, data.medical.MedicalRecordInspect.inspectSubResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "subInspect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.inspectSubRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.inspectSubResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("subInspect"))
              .build();
        }
      }
    }
    return getSubInspectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest,
      data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse> getBatchUpdateTMedicalRecordInspectByCheckIdsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "batchUpdateTMedicalRecordInspectByCheckIds",
      requestType = data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest.class,
      responseType = data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest,
      data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse> getBatchUpdateTMedicalRecordInspectByCheckIdsMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest, data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse> getBatchUpdateTMedicalRecordInspectByCheckIdsMethod;
    if ((getBatchUpdateTMedicalRecordInspectByCheckIdsMethod = MedicalRecordInspectServiceGrpc.getBatchUpdateTMedicalRecordInspectByCheckIdsMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getBatchUpdateTMedicalRecordInspectByCheckIdsMethod = MedicalRecordInspectServiceGrpc.getBatchUpdateTMedicalRecordInspectByCheckIdsMethod) == null) {
          MedicalRecordInspectServiceGrpc.getBatchUpdateTMedicalRecordInspectByCheckIdsMethod = getBatchUpdateTMedicalRecordInspectByCheckIdsMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest, data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "batchUpdateTMedicalRecordInspectByCheckIds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("batchUpdateTMedicalRecordInspectByCheckIds"))
              .build();
        }
      }
    }
    return getBatchUpdateTMedicalRecordInspectByCheckIdsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest,
      data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateTMedicalRecordInspectByCheckIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordInspectByCheckId",
      requestType = data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest.class,
      responseType = data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest,
      data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateTMedicalRecordInspectByCheckIdMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest, data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateTMedicalRecordInspectByCheckIdMethod;
    if ((getUpdateTMedicalRecordInspectByCheckIdMethod = MedicalRecordInspectServiceGrpc.getUpdateTMedicalRecordInspectByCheckIdMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getUpdateTMedicalRecordInspectByCheckIdMethod = MedicalRecordInspectServiceGrpc.getUpdateTMedicalRecordInspectByCheckIdMethod) == null) {
          MedicalRecordInspectServiceGrpc.getUpdateTMedicalRecordInspectByCheckIdMethod = getUpdateTMedicalRecordInspectByCheckIdMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest, data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordInspectByCheckId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("UpdateTMedicalRecordInspectByCheckId"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordInspectByCheckIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest,
      data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateInspectByCheckIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateInspectByCheckId",
      requestType = data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest.class,
      responseType = data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest,
      data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateInspectByCheckIdMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest, data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> getUpdateInspectByCheckIdMethod;
    if ((getUpdateInspectByCheckIdMethod = MedicalRecordInspectServiceGrpc.getUpdateInspectByCheckIdMethod) == null) {
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        if ((getUpdateInspectByCheckIdMethod = MedicalRecordInspectServiceGrpc.getUpdateInspectByCheckIdMethod) == null) {
          MedicalRecordInspectServiceGrpc.getUpdateInspectByCheckIdMethod = getUpdateInspectByCheckIdMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest, data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateInspectByCheckId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordInspectServiceMethodDescriptorSupplier("UpdateInspectByCheckId"))
              .build();
        }
      }
    }
    return getUpdateInspectByCheckIdMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordInspectServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordInspectServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordInspectServiceStub>() {
        @java.lang.Override
        public MedicalRecordInspectServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordInspectServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordInspectServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordInspectServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordInspectServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordInspectServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordInspectServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordInspectServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordInspectServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordInspectServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordInspectServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordInspectServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordInspectServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordInspectServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordInspectServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检查记录数据
   * </pre>
   */
  public static abstract class MedicalRecordInspectServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id检查记录数据
     * </pre>
     */
    public void getTMedicalRecordInspect(data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.TMedicalRecordInspect> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加检查记录数据
     * </pre>
     */
    public void createTMedicalRecordInspect(data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public void updateTMedicalRecordInspect(data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询检查记录数据
     * </pre>
     */
    public void queryTMedicalRecordInspect(data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordInspectMethod(), responseObserver);
    }

    /**
     */
    public void getInspectByCheck(data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.inspectReportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetInspectByCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public void subInspect(data.medical.MedicalRecordInspect.inspectSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.inspectSubResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubInspectMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public void batchUpdateTMedicalRecordInspectByCheckIds(data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchUpdateTMedicalRecordInspectByCheckIdsMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public void updateTMedicalRecordInspectByCheckId(data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordInspectByCheckIdMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新检查记录部分属性数据
     * </pre>
     */
    public void updateInspectByCheckId(data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateInspectByCheckIdMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest,
                data.medical.MedicalRecordInspect.TMedicalRecordInspect>(
                  this, METHODID_GET_TMEDICAL_RECORD_INSPECT)))
          .addMethod(
            getCreateTMedicalRecordInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest,
                data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_INSPECT)))
          .addMethod(
            getUpdateTMedicalRecordInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest,
                data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_INSPECT)))
          .addMethod(
            getQueryTMedicalRecordInspectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest,
                data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_INSPECT)))
          .addMethod(
            getGetInspectByCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest,
                data.medical.MedicalRecordInspect.inspectReportResponse>(
                  this, METHODID_GET_INSPECT_BY_CHECK)))
          .addMethod(
            getSubInspectMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.inspectSubRequest,
                data.medical.MedicalRecordInspect.inspectSubResponse>(
                  this, METHODID_SUB_INSPECT)))
          .addMethod(
            getBatchUpdateTMedicalRecordInspectByCheckIdsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest,
                data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse>(
                  this, METHODID_BATCH_UPDATE_TMEDICAL_RECORD_INSPECT_BY_CHECK_IDS)))
          .addMethod(
            getUpdateTMedicalRecordInspectByCheckIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest,
                data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_INSPECT_BY_CHECK_ID)))
          .addMethod(
            getUpdateInspectByCheckIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest,
                data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>(
                  this, METHODID_UPDATE_INSPECT_BY_CHECK_ID)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检查记录数据
   * </pre>
   */
  public static final class MedicalRecordInspectServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordInspectServiceStub> {
    private MedicalRecordInspectServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordInspectServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordInspectServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id检查记录数据
     * </pre>
     */
    public void getTMedicalRecordInspect(data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.TMedicalRecordInspect> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加检查记录数据
     * </pre>
     */
    public void createTMedicalRecordInspect(data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public void updateTMedicalRecordInspect(data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询检查记录数据
     * </pre>
     */
    public void queryTMedicalRecordInspect(data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getInspectByCheck(data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.inspectReportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetInspectByCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public void subInspect(data.medical.MedicalRecordInspect.inspectSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.inspectSubResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubInspectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public void batchUpdateTMedicalRecordInspectByCheckIds(data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchUpdateTMedicalRecordInspectByCheckIdsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public void updateTMedicalRecordInspectByCheckId(data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordInspectByCheckIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新检查记录部分属性数据
     * </pre>
     */
    public void updateInspectByCheckId(data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateInspectByCheckIdMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检查记录数据
   * </pre>
   */
  public static final class MedicalRecordInspectServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordInspectServiceBlockingStub> {
    private MedicalRecordInspectServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordInspectServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordInspectServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id检查记录数据
     * </pre>
     */
    public data.medical.MedicalRecordInspect.TMedicalRecordInspect getTMedicalRecordInspect(data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加检查记录数据
     * </pre>
     */
    public data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse createTMedicalRecordInspect(data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse updateTMedicalRecordInspect(data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询检查记录数据
     * </pre>
     */
    public data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse queryTMedicalRecordInspect(data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordInspectMethod(), getCallOptions(), request);
    }

    /**
     */
    public data.medical.MedicalRecordInspect.inspectReportResponse getInspectByCheck(data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetInspectByCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public java.util.Iterator<data.medical.MedicalRecordInspect.inspectSubResponse> subInspect(
        data.medical.MedicalRecordInspect.inspectSubRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubInspectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse batchUpdateTMedicalRecordInspectByCheckIds(data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchUpdateTMedicalRecordInspectByCheckIdsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse updateTMedicalRecordInspectByCheckId(data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordInspectByCheckIdMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新检查记录部分属性数据
     * </pre>
     */
    public data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse updateInspectByCheckId(data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateInspectByCheckIdMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-检验检查记录-检查记录数据
   * </pre>
   */
  public static final class MedicalRecordInspectServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordInspectServiceFutureStub> {
    private MedicalRecordInspectServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordInspectServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordInspectServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id检查记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.TMedicalRecordInspect> getTMedicalRecordInspect(
        data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordInspectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加检查记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse> createTMedicalRecordInspect(
        data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordInspectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> updateTMedicalRecordInspect(
        data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordInspectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询检查记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse> queryTMedicalRecordInspect(
        data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordInspectMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.inspectReportResponse> getInspectByCheck(
        data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetInspectByCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse> batchUpdateTMedicalRecordInspectByCheckIds(
        data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchUpdateTMedicalRecordInspectByCheckIdsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新检查记录数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> updateTMedicalRecordInspectByCheckId(
        data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordInspectByCheckIdMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新检查记录部分属性数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse> updateInspectByCheckId(
        data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateInspectByCheckIdMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_INSPECT = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_INSPECT = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_INSPECT = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_INSPECT = 3;
  private static final int METHODID_GET_INSPECT_BY_CHECK = 4;
  private static final int METHODID_SUB_INSPECT = 5;
  private static final int METHODID_BATCH_UPDATE_TMEDICAL_RECORD_INSPECT_BY_CHECK_IDS = 6;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_INSPECT_BY_CHECK_ID = 7;
  private static final int METHODID_UPDATE_INSPECT_BY_CHECK_ID = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordInspectServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordInspectServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_INSPECT:
          serviceImpl.getTMedicalRecordInspect((data.medical.MedicalRecordInspect.GetTMedicalRecordInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.TMedicalRecordInspect>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_INSPECT:
          serviceImpl.createTMedicalRecordInspect((data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.CreateTMedicalRecordInspectResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_INSPECT:
          serviceImpl.updateTMedicalRecordInspect((data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_INSPECT:
          serviceImpl.queryTMedicalRecordInspect((data.medical.MedicalRecordInspect.QueryTMedicalRecordInspectRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.ListMedicalRecordInspectResponse>) responseObserver);
          break;
        case METHODID_GET_INSPECT_BY_CHECK:
          serviceImpl.getInspectByCheck((data.medical.MedicalRecordInspect.GetTMedicalRecordInspectByCheckRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.inspectReportResponse>) responseObserver);
          break;
        case METHODID_SUB_INSPECT:
          serviceImpl.subInspect((data.medical.MedicalRecordInspect.inspectSubRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.inspectSubResponse>) responseObserver);
          break;
        case METHODID_BATCH_UPDATE_TMEDICAL_RECORD_INSPECT_BY_CHECK_IDS:
          serviceImpl.batchUpdateTMedicalRecordInspectByCheckIds((data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.BatchUpdateTMedicalRecordInspectByCheckIdResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_INSPECT_BY_CHECK_ID:
          serviceImpl.updateTMedicalRecordInspectByCheckId((data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectByCheckIdRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>) responseObserver);
          break;
        case METHODID_UPDATE_INSPECT_BY_CHECK_ID:
          serviceImpl.updateInspectByCheckId((data.medical.MedicalRecordInspect.UpdateInspectByCheckIdRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordInspect.UpdateTMedicalRecordInspectResponse>) responseObserver);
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

  private static abstract class MedicalRecordInspectServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordInspectServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalRecordInspect.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordInspectService");
    }
  }

  private static final class MedicalRecordInspectServiceFileDescriptorSupplier
      extends MedicalRecordInspectServiceBaseDescriptorSupplier {
    MedicalRecordInspectServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordInspectServiceMethodDescriptorSupplier
      extends MedicalRecordInspectServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordInspectServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordInspectServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordInspectServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordInspectMethod())
              .addMethod(getCreateTMedicalRecordInspectMethod())
              .addMethod(getUpdateTMedicalRecordInspectMethod())
              .addMethod(getQueryTMedicalRecordInspectMethod())
              .addMethod(getGetInspectByCheckMethod())
              .addMethod(getSubInspectMethod())
              .addMethod(getBatchUpdateTMedicalRecordInspectByCheckIdsMethod())
              .addMethod(getUpdateTMedicalRecordInspectByCheckIdMethod())
              .addMethod(getUpdateInspectByCheckIdMethod())
              .build();
        }
      }
    }
    return result;
  }
}
