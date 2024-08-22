package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *电子病历-病历概要-患者基本信息数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordUserInfo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordUserInfoServiceGrpc {

  private MedicalRecordUserInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.MedicalRecordUserInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserInfo",
      requestType = data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoMethod;
    if ((getGetTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getGetTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoMethod = getGetTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("GetTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoByPatientIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserInfoByPatientId",
      requestType = data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoByPatientIdMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoByPatientIdMethod;
    if ((getGetTMedicalRecordUserInfoByPatientIdMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoByPatientIdMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getGetTMedicalRecordUserInfoByPatientIdMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoByPatientIdMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoByPatientIdMethod = getGetTMedicalRecordUserInfoByPatientIdMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserInfoByPatientId"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("GetTMedicalRecordUserInfoByPatientId"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserInfoByPatientIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getGetTMedicalRecordUserInfoByPidMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserInfoByPid",
      requestType = data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getGetTMedicalRecordUserInfoByPidMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getGetTMedicalRecordUserInfoByPidMethod;
    if ((getGetTMedicalRecordUserInfoByPidMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoByPidMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getGetTMedicalRecordUserInfoByPidMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoByPidMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoByPidMethod = getGetTMedicalRecordUserInfoByPidMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserInfoByPid"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("GetTMedicalRecordUserInfoByPid"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserInfoByPidMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getCreateTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordUserInfo",
      requestType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getCreateTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getCreateTMedicalRecordUserInfoMethod;
    if ((getCreateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getCreateTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getCreateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getCreateTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getCreateTMedicalRecordUserInfoMethod = getCreateTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("CreateTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getUpdateTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordUserInfo",
      requestType = data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getUpdateTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getUpdateTMedicalRecordUserInfoMethod;
    if ((getUpdateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getUpdateTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getUpdateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getUpdateTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getUpdateTMedicalRecordUserInfoMethod = getUpdateTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("UpdateTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordUserInfo",
      requestType = data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryTMedicalRecordUserInfoMethod;
    if ((getQueryTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getQueryTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getQueryTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getQueryTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getQueryTMedicalRecordUserInfoMethod = getQueryTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("QueryTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest,
      data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> getArchivesRelationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ArchivesRelation",
      requestType = data.medical.MedicalRecordUserInfo.ArchivesRelationRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.ArchivesRelationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest,
      data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> getArchivesRelationMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest, data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> getArchivesRelationMethod;
    if ((getArchivesRelationMethod = MedicalRecordUserInfoServiceGrpc.getArchivesRelationMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getArchivesRelationMethod = MedicalRecordUserInfoServiceGrpc.getArchivesRelationMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getArchivesRelationMethod = getArchivesRelationMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.ArchivesRelationRequest, data.medical.MedicalRecordUserInfo.ArchivesRelationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ArchivesRelation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ArchivesRelationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ArchivesRelationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("ArchivesRelation"))
              .build();
        }
      }
    }
    return getArchivesRelationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest,
      data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse> getQueryArchivesRelationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryArchivesRelation",
      requestType = data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest,
      data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse> getQueryArchivesRelationMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest, data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse> getQueryArchivesRelationMethod;
    if ((getQueryArchivesRelationMethod = MedicalRecordUserInfoServiceGrpc.getQueryArchivesRelationMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getQueryArchivesRelationMethod = MedicalRecordUserInfoServiceGrpc.getQueryArchivesRelationMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getQueryArchivesRelationMethod = getQueryArchivesRelationMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest, data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryArchivesRelation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("QueryArchivesRelation"))
              .build();
        }
      }
    }
    return getQueryArchivesRelationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UserInfoSubRequest,
      data.medical.MedicalRecordUserInfo.UserInfoSubResponse> getSubUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "subUserInfo",
      requestType = data.medical.MedicalRecordUserInfo.UserInfoSubRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.UserInfoSubResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UserInfoSubRequest,
      data.medical.MedicalRecordUserInfo.UserInfoSubResponse> getSubUserInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UserInfoSubRequest, data.medical.MedicalRecordUserInfo.UserInfoSubResponse> getSubUserInfoMethod;
    if ((getSubUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getSubUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getSubUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getSubUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getSubUserInfoMethod = getSubUserInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.UserInfoSubRequest, data.medical.MedicalRecordUserInfo.UserInfoSubResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "subUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UserInfoSubRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UserInfoSubResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("subUserInfo"))
              .build();
        }
      }
    }
    return getSubUserInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordUserInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserInfoServiceStub>() {
        @java.lang.Override
        public MedicalRecordUserInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserInfoServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordUserInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordUserInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserInfoServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordUserInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordUserInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordUserInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserInfoServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordUserInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserInfoServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordUserInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *电子病历-病历概要-患者基本信息数据
   * </pre>
   */
  public static abstract class MedicalRecordUserInfoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public void getTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public void getTMedicalRecordUserInfoByPatientId(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserInfoByPatientIdMethod(), responseObserver);
    }

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public void getTMedicalRecordUserInfoByPid(data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserInfoByPidMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加患者基本信息数据
     * </pre>
     */
    public void createTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新患者基本信息数据
     * </pre>
     */
    public void updateTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询患者基本信息数据列表
     * </pre>
     */
    public void queryTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordUserInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public void archivesRelation(data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getArchivesRelationMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取档案相关id
     * </pre>
     */
    public void queryArchivesRelation(data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryArchivesRelationMethod(), responseObserver);
    }

    /**
     * <pre>
     *患者订阅接口
     * </pre>
     */
    public void subUserInfo(data.medical.MedicalRecordUserInfo.UserInfoSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UserInfoSubResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubUserInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_INFO)))
          .addMethod(
            getGetTMedicalRecordUserInfoByPatientIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_INFO_BY_PATIENT_ID)))
          .addMethod(
            getGetTMedicalRecordUserInfoByPidMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest,
                data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_INFO_BY_PID)))
          .addMethod(
            getCreateTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_USER_INFO)))
          .addMethod(
            getUpdateTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_USER_INFO)))
          .addMethod(
            getQueryTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_USER_INFO)))
          .addMethod(
            getArchivesRelationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.ArchivesRelationRequest,
                data.medical.MedicalRecordUserInfo.ArchivesRelationResponse>(
                  this, METHODID_ARCHIVES_RELATION)))
          .addMethod(
            getQueryArchivesRelationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest,
                data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse>(
                  this, METHODID_QUERY_ARCHIVES_RELATION)))
          .addMethod(
            getSubUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.UserInfoSubRequest,
                data.medical.MedicalRecordUserInfo.UserInfoSubResponse>(
                  this, METHODID_SUB_USER_INFO)))
          .build();
    }
  }

  /**
   * <pre>
   *电子病历-病历概要-患者基本信息数据
   * </pre>
   */
  public static final class MedicalRecordUserInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordUserInfoServiceStub> {
    private MedicalRecordUserInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public void getTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public void getTMedicalRecordUserInfoByPatientId(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoByPatientIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public void getTMedicalRecordUserInfoByPid(data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoByPidMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加患者基本信息数据
     * </pre>
     */
    public void createTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新患者基本信息数据
     * </pre>
     */
    public void updateTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询患者基本信息数据列表
     * </pre>
     */
    public void queryTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public void archivesRelation(data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getArchivesRelationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取档案相关id
     * </pre>
     */
    public void queryArchivesRelation(data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryArchivesRelationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *患者订阅接口
     * </pre>
     */
    public void subUserInfo(data.medical.MedicalRecordUserInfo.UserInfoSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UserInfoSubResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubUserInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *电子病历-病历概要-患者基本信息数据
   * </pre>
   */
  public static final class MedicalRecordUserInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordUserInfoServiceBlockingStub> {
    private MedicalRecordUserInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo getTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo getTMedicalRecordUserInfoByPatientId(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserInfoByPatientIdMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse getTMedicalRecordUserInfoByPid(data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserInfoByPidMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加患者基本信息数据
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse createTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新患者基本信息数据
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse updateTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询患者基本信息数据列表
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse queryTMedicalRecordUserInfo(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.ArchivesRelationResponse archivesRelation(data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getArchivesRelationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取档案相关id
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse queryArchivesRelation(data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryArchivesRelationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *患者订阅接口
     * </pre>
     */
    public java.util.Iterator<data.medical.MedicalRecordUserInfo.UserInfoSubResponse> subUserInfo(
        data.medical.MedicalRecordUserInfo.UserInfoSubRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubUserInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *电子病历-病历概要-患者基本信息数据
   * </pre>
   */
  public static final class MedicalRecordUserInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordUserInfoServiceFutureStub> {
    private MedicalRecordUserInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getTMedicalRecordUserInfo(
        data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *通过患者id获取患者基本信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getTMedicalRecordUserInfoByPatientId(
        data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoByPatientIdMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *通过主键id获取患者基本信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getTMedicalRecordUserInfoByPid(
        data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoByPidMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加患者基本信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> createTMedicalRecordUserInfo(
        data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新患者基本信息数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> updateTMedicalRecordUserInfo(
        data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询患者基本信息数据列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> queryTMedicalRecordUserInfo(
        data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *主从关联档案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse> archivesRelation(
        data.medical.MedicalRecordUserInfo.ArchivesRelationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getArchivesRelationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取档案相关id
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse> queryArchivesRelation(
        data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryArchivesRelationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_USER_INFO = 0;
  private static final int METHODID_GET_TMEDICAL_RECORD_USER_INFO_BY_PATIENT_ID = 1;
  private static final int METHODID_GET_TMEDICAL_RECORD_USER_INFO_BY_PID = 2;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_USER_INFO = 3;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_USER_INFO = 4;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_USER_INFO = 5;
  private static final int METHODID_ARCHIVES_RELATION = 6;
  private static final int METHODID_QUERY_ARCHIVES_RELATION = 7;
  private static final int METHODID_SUB_USER_INFO = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordUserInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordUserInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_USER_INFO:
          serviceImpl.getTMedicalRecordUserInfo((data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>) responseObserver);
          break;
        case METHODID_GET_TMEDICAL_RECORD_USER_INFO_BY_PATIENT_ID:
          serviceImpl.getTMedicalRecordUserInfoByPatientId((data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>) responseObserver);
          break;
        case METHODID_GET_TMEDICAL_RECORD_USER_INFO_BY_PID:
          serviceImpl.getTMedicalRecordUserInfoByPid((data.medical.MedicalRecordUserInfo.RelationshipPatientIdRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_USER_INFO:
          serviceImpl.createTMedicalRecordUserInfo((data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_USER_INFO:
          serviceImpl.updateTMedicalRecordUserInfo((data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_USER_INFO:
          serviceImpl.queryTMedicalRecordUserInfo((data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_ARCHIVES_RELATION:
          serviceImpl.archivesRelation((data.medical.MedicalRecordUserInfo.ArchivesRelationRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ArchivesRelationResponse>) responseObserver);
          break;
        case METHODID_QUERY_ARCHIVES_RELATION:
          serviceImpl.queryArchivesRelation((data.medical.MedicalRecordUserInfo.QueryArchivesRelationRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.QueryArchivesRelationResponse>) responseObserver);
          break;
        case METHODID_SUB_USER_INFO:
          serviceImpl.subUserInfo((data.medical.MedicalRecordUserInfo.UserInfoSubRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UserInfoSubResponse>) responseObserver);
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

  private static abstract class MedicalRecordUserInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordUserInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.MedicalRecordUserInfo.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordUserInfoService");
    }
  }

  private static final class MedicalRecordUserInfoServiceFileDescriptorSupplier
      extends MedicalRecordUserInfoServiceBaseDescriptorSupplier {
    MedicalRecordUserInfoServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordUserInfoServiceMethodDescriptorSupplier
      extends MedicalRecordUserInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordUserInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordUserInfoMethod())
              .addMethod(getGetTMedicalRecordUserInfoByPatientIdMethod())
              .addMethod(getGetTMedicalRecordUserInfoByPidMethod())
              .addMethod(getCreateTMedicalRecordUserInfoMethod())
              .addMethod(getUpdateTMedicalRecordUserInfoMethod())
              .addMethod(getQueryTMedicalRecordUserInfoMethod())
              .addMethod(getArchivesRelationMethod())
              .addMethod(getQueryArchivesRelationMethod())
              .addMethod(getSubUserInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
