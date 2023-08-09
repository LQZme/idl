package cn.ihawk.data.service.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordUserInfo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordUserInfoServiceGrpc {

  private MedicalRecordUserInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "cn.ihawk.data.service.proto.MedicalRecordUserInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo> getGetTMedicalRecordUserInfoMethod;
    if ((getGetTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getGetTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getGetTMedicalRecordUserInfoMethod = getGetTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("GetTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getCreateTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordUserInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getCreateTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getCreateTMedicalRecordUserInfoMethod;
    if ((getCreateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getCreateTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getCreateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getCreateTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getCreateTMedicalRecordUserInfoMethod = getCreateTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("CreateTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getUpdateTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordUserInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getUpdateTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getUpdateTMedicalRecordUserInfoMethod;
    if ((getUpdateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getUpdateTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getUpdateTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getUpdateTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getUpdateTMedicalRecordUserInfoMethod = getUpdateTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("UpdateTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordUserInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryTMedicalRecordUserInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordUserInfo",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryTMedicalRecordUserInfoMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getQueryTMedicalRecordUserInfoMethod;
    if ((getQueryTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getQueryTMedicalRecordUserInfoMethod) == null) {
      synchronized (MedicalRecordUserInfoServiceGrpc.class) {
        if ((getQueryTMedicalRecordUserInfoMethod = MedicalRecordUserInfoServiceGrpc.getQueryTMedicalRecordUserInfoMethod) == null) {
          MedicalRecordUserInfoServiceGrpc.getQueryTMedicalRecordUserInfoMethod = getQueryTMedicalRecordUserInfoMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordUserInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserInfoServiceMethodDescriptorSupplier("QueryTMedicalRecordUserInfo"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordUserInfoMethod;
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
   */
  public static abstract class MedicalRecordUserInfoServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserInfoMethod(), responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordUserInfoMethod(), responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordUserInfoMethod(), responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordUserInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_INFO)))
          .addMethod(
            getCreateTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_USER_INFO)))
          .addMethod(
            getUpdateTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_USER_INFO)))
          .addMethod(
            getQueryTMedicalRecordUserInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_USER_INFO)))
          .build();
    }
  }

  /**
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
     */
    public void getTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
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
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo getTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse createTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse updateTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse queryTMedicalRecordUserInfo(cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordUserInfoMethod(), getCallOptions(), request);
    }
  }

  /**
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
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo> getTMedicalRecordUserInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> createTMedicalRecordUserInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> updateTMedicalRecordUserInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> queryTMedicalRecordUserInfo(
        cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_USER_INFO = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_USER_INFO = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_USER_INFO = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_USER_INFO = 3;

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
          serviceImpl.getTMedicalRecordUserInfo((cn.ihawk.data.service.proto.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.TMedicalRecordUserInfo>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_USER_INFO:
          serviceImpl.createTMedicalRecordUserInfo((cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_USER_INFO:
          serviceImpl.updateTMedicalRecordUserInfo((cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_USER_INFO:
          serviceImpl.queryTMedicalRecordUserInfo((cn.ihawk.data.service.proto.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>) responseObserver);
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
      return cn.ihawk.data.service.proto.MedicalRecordUserInfo.getDescriptor();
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
              .addMethod(getCreateTMedicalRecordUserInfoMethod())
              .addMethod(getUpdateTMedicalRecordUserInfoMethod())
              .addMethod(getQueryTMedicalRecordUserInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
