package cn.ihawk.data.service.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordOutpatient.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordOutpatientServiceGrpc {

  private MedicalRecordOutpatientServiceGrpc() {}

  public static final String SERVICE_NAME = "cn.ihawk.data.service.proto.MedicalRecordOutpatientService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient> getGetTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordOutpatient",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient> getGetTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient> getGetTMedicalRecordOutpatientMethod;
    if ((getGetTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getGetTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getGetTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getGetTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getGetTMedicalRecordOutpatientMethod = getGetTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("GetTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordOutpatient",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getCreateTMedicalRecordOutpatientMethod;
    if ((getCreateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getCreateTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getCreateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getCreateTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getCreateTMedicalRecordOutpatientMethod = getCreateTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("CreateTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getUpdateTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordOutpatient",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getUpdateTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getUpdateTMedicalRecordOutpatientMethod;
    if ((getUpdateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getUpdateTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getUpdateTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getUpdateTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getUpdateTMedicalRecordOutpatientMethod = getUpdateTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("UpdateTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordOutpatientMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getQueryTMedicalRecordOutpatientMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordOutpatient",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getQueryTMedicalRecordOutpatientMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getQueryTMedicalRecordOutpatientMethod;
    if ((getQueryTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getQueryTMedicalRecordOutpatientMethod) == null) {
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        if ((getQueryTMedicalRecordOutpatientMethod = MedicalRecordOutpatientServiceGrpc.getQueryTMedicalRecordOutpatientMethod) == null) {
          MedicalRecordOutpatientServiceGrpc.getQueryTMedicalRecordOutpatientMethod = getQueryTMedicalRecordOutpatientMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordOutpatient"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceMethodDescriptorSupplier("QueryTMedicalRecordOutpatient"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordOutpatientMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordOutpatientServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordOutpatientServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordOutpatientServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalRecordOutpatientServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     */
    public void createTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordOutpatientMethod(), responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordOutpatientMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient>(
                  this, METHODID_GET_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getCreateTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getUpdateTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT)))
          .addMethod(
            getQueryTMedicalRecordOutpatientMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalRecordOutpatientServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordOutpatientServiceStub> {
    private MedicalRecordOutpatientServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientServiceStub(channel, callOptions);
    }

    /**
     */
    public void getTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalRecordOutpatientServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordOutpatientServiceBlockingStub> {
    private MedicalRecordOutpatientServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient getTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse createTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse updateTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse queryTMedicalRecordOutpatient(cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordOutpatientMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalRecordOutpatientServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordOutpatientServiceFutureStub> {
    private MedicalRecordOutpatientServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient> getTMedicalRecordOutpatient(
        cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> createTMedicalRecordOutpatient(
        cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> updateTMedicalRecordOutpatient(
        cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> queryTMedicalRecordOutpatient(
        cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_OUTPATIENT = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordOutpatientServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordOutpatientServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.getTMedicalRecordOutpatient((cn.ihawk.data.service.proto.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.TMedicalRecordOutpatient>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.createTMedicalRecordOutpatient((cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.updateTMedicalRecordOutpatient((cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT:
          serviceImpl.queryTMedicalRecordOutpatient((cn.ihawk.data.service.proto.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>) responseObserver);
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

  private static abstract class MedicalRecordOutpatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordOutpatientServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cn.ihawk.data.service.proto.MedicalRecordOutpatient.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordOutpatientService");
    }
  }

  private static final class MedicalRecordOutpatientServiceFileDescriptorSupplier
      extends MedicalRecordOutpatientServiceBaseDescriptorSupplier {
    MedicalRecordOutpatientServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordOutpatientServiceMethodDescriptorSupplier
      extends MedicalRecordOutpatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordOutpatientServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordOutpatientServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordOutpatientServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordOutpatientMethod())
              .addMethod(getCreateTMedicalRecordOutpatientMethod())
              .addMethod(getUpdateTMedicalRecordOutpatientMethod())
              .addMethod(getQueryTMedicalRecordOutpatientMethod())
              .build();
        }
      }
    }
    return result;
  }
}
