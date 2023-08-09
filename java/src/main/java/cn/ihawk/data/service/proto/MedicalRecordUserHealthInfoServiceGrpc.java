package cn.ihawk.data.service.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordUserHealthInfo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordUserHealthInfoServiceGrpc {

  private MedicalRecordUserHealthInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "cn.ihawk.data.service.proto.MedicalRecordUserHealthInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo> getGetTMedicalRecordUserHealthInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserHealthInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo> getGetTMedicalRecordUserHealthInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo> getGetTMedicalRecordUserHealthInfoMethod;
    if ((getGetTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getGetTMedicalRecordUserHealthInfoMethod) == null) {
      synchronized (MedicalRecordUserHealthInfoServiceGrpc.class) {
        if ((getGetTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getGetTMedicalRecordUserHealthInfoMethod) == null) {
          MedicalRecordUserHealthInfoServiceGrpc.getGetTMedicalRecordUserHealthInfoMethod = getGetTMedicalRecordUserHealthInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserHealthInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthInfoServiceMethodDescriptorSupplier("GetTMedicalRecordUserHealthInfo"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserHealthInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse> getCreateTMedicalRecordUserHealthInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordUserHealthInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse> getCreateTMedicalRecordUserHealthInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse> getCreateTMedicalRecordUserHealthInfoMethod;
    if ((getCreateTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getCreateTMedicalRecordUserHealthInfoMethod) == null) {
      synchronized (MedicalRecordUserHealthInfoServiceGrpc.class) {
        if ((getCreateTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getCreateTMedicalRecordUserHealthInfoMethod) == null) {
          MedicalRecordUserHealthInfoServiceGrpc.getCreateTMedicalRecordUserHealthInfoMethod = getCreateTMedicalRecordUserHealthInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordUserHealthInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthInfoServiceMethodDescriptorSupplier("CreateTMedicalRecordUserHealthInfo"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordUserHealthInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse> getUpdateTMedicalRecordUserHealthInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordUserHealthInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse> getUpdateTMedicalRecordUserHealthInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse> getUpdateTMedicalRecordUserHealthInfoMethod;
    if ((getUpdateTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getUpdateTMedicalRecordUserHealthInfoMethod) == null) {
      synchronized (MedicalRecordUserHealthInfoServiceGrpc.class) {
        if ((getUpdateTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getUpdateTMedicalRecordUserHealthInfoMethod) == null) {
          MedicalRecordUserHealthInfoServiceGrpc.getUpdateTMedicalRecordUserHealthInfoMethod = getUpdateTMedicalRecordUserHealthInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordUserHealthInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthInfoServiceMethodDescriptorSupplier("UpdateTMedicalRecordUserHealthInfo"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordUserHealthInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse> getQueryTMedicalRecordUserHealthInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordUserHealthInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse> getQueryTMedicalRecordUserHealthInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse> getQueryTMedicalRecordUserHealthInfoMethod;
    if ((getQueryTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getQueryTMedicalRecordUserHealthInfoMethod) == null) {
      synchronized (MedicalRecordUserHealthInfoServiceGrpc.class) {
        if ((getQueryTMedicalRecordUserHealthInfoMethod = MedicalRecordUserHealthInfoServiceGrpc.getQueryTMedicalRecordUserHealthInfoMethod) == null) {
          MedicalRecordUserHealthInfoServiceGrpc.getQueryTMedicalRecordUserHealthInfoMethod = getQueryTMedicalRecordUserHealthInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordUserHealthInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthInfoServiceMethodDescriptorSupplier("QueryTMedicalRecordUserHealthInfo"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordUserHealthInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordUserHealthInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthInfoServiceStub>() {
        @java.lang.Override
        public MedicalRecordUserHealthInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserHealthInfoServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordUserHealthInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordUserHealthInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthInfoServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordUserHealthInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserHealthInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordUserHealthInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordUserHealthInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthInfoServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordUserHealthInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserHealthInfoServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordUserHealthInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalRecordUserHealthInfoServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserHealthInfoMethod(), responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordUserHealthInfoMethod(), responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordUserHealthInfoMethod(), responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordUserHealthInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordUserHealthInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_HEALTH_INFO)))
          .addMethod(
            getCreateTMedicalRecordUserHealthInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_USER_HEALTH_INFO)))
          .addMethod(
            getUpdateTMedicalRecordUserHealthInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_USER_HEALTH_INFO)))
          .addMethod(
            getQueryTMedicalRecordUserHealthInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_USER_HEALTH_INFO)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalRecordUserHealthInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordUserHealthInfoServiceStub> {
    private MedicalRecordUserHealthInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserHealthInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserHealthInfoServiceStub(channel, callOptions);
    }

    /**
     */
    public void getTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalRecordUserHealthInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordUserHealthInfoServiceBlockingStub> {
    private MedicalRecordUserHealthInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserHealthInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserHealthInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo getTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserHealthInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse createTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordUserHealthInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse updateTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordUserHealthInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse queryTMedicalRecordUserHealthInfo(cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordUserHealthInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalRecordUserHealthInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordUserHealthInfoServiceFutureStub> {
    private MedicalRecordUserHealthInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserHealthInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserHealthInfoServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo> getTMedicalRecordUserHealthInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse> createTMedicalRecordUserHealthInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse> updateTMedicalRecordUserHealthInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse> queryTMedicalRecordUserHealthInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserHealthInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_USER_HEALTH_INFO = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_USER_HEALTH_INFO = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_USER_HEALTH_INFO = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_USER_HEALTH_INFO = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordUserHealthInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordUserHealthInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_USER_HEALTH_INFO:
          serviceImpl.getTMedicalRecordUserHealthInfo((cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.GetTMedicalRecordUserHealthInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.TMedicalRecordUserHealthInfo>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_USER_HEALTH_INFO:
          serviceImpl.createTMedicalRecordUserHealthInfo((cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.CreateTMedicalRecordUserHealthInfoResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_USER_HEALTH_INFO:
          serviceImpl.updateTMedicalRecordUserHealthInfo((cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.UpdateTMedicalRecordUserHealthInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_USER_HEALTH_INFO:
          serviceImpl.queryTMedicalRecordUserHealthInfo((cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.QueryTMedicalRecordUserHealthInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.ListMedicalRecordUserHealthInfoResponse>) responseObserver);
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

  private static abstract class MedicalRecordUserHealthInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordUserHealthInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cn.ihawk.data.service.proto.MedicalRecordUserHealthInfo.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordUserHealthInfoService");
    }
  }

  private static final class MedicalRecordUserHealthInfoServiceFileDescriptorSupplier
      extends MedicalRecordUserHealthInfoServiceBaseDescriptorSupplier {
    MedicalRecordUserHealthInfoServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordUserHealthInfoServiceMethodDescriptorSupplier
      extends MedicalRecordUserHealthInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordUserHealthInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordUserHealthInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordUserHealthInfoServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordUserHealthInfoMethod())
              .addMethod(getCreateTMedicalRecordUserHealthInfoMethod())
              .addMethod(getUpdateTMedicalRecordUserHealthInfoMethod())
              .addMethod(getQueryTMedicalRecordUserHealthInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
