package cn.ihawk.data.service.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordUserHealthEvent.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordUserHealthEventServiceGrpc {

  private MedicalRecordUserHealthEventServiceGrpc() {}

  public static final String SERVICE_NAME = "cn.ihawk.data.service.proto.MedicalRecordUserHealthEventService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent> getGetTMedicalRecordUserHealthEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserHealthEvent",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent> getGetTMedicalRecordUserHealthEventMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent> getGetTMedicalRecordUserHealthEventMethod;
    if ((getGetTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getGetTMedicalRecordUserHealthEventMethod) == null) {
      synchronized (MedicalRecordUserHealthEventServiceGrpc.class) {
        if ((getGetTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getGetTMedicalRecordUserHealthEventMethod) == null) {
          MedicalRecordUserHealthEventServiceGrpc.getGetTMedicalRecordUserHealthEventMethod = getGetTMedicalRecordUserHealthEventMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserHealthEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthEventServiceMethodDescriptorSupplier("GetTMedicalRecordUserHealthEvent"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserHealthEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse> getCreateTMedicalRecordUserHealthEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordUserHealthEvent",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse> getCreateTMedicalRecordUserHealthEventMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse> getCreateTMedicalRecordUserHealthEventMethod;
    if ((getCreateTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getCreateTMedicalRecordUserHealthEventMethod) == null) {
      synchronized (MedicalRecordUserHealthEventServiceGrpc.class) {
        if ((getCreateTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getCreateTMedicalRecordUserHealthEventMethod) == null) {
          MedicalRecordUserHealthEventServiceGrpc.getCreateTMedicalRecordUserHealthEventMethod = getCreateTMedicalRecordUserHealthEventMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordUserHealthEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthEventServiceMethodDescriptorSupplier("CreateTMedicalRecordUserHealthEvent"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordUserHealthEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse> getUpdateTMedicalRecordUserHealthEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordUserHealthEvent",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse> getUpdateTMedicalRecordUserHealthEventMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse> getUpdateTMedicalRecordUserHealthEventMethod;
    if ((getUpdateTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getUpdateTMedicalRecordUserHealthEventMethod) == null) {
      synchronized (MedicalRecordUserHealthEventServiceGrpc.class) {
        if ((getUpdateTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getUpdateTMedicalRecordUserHealthEventMethod) == null) {
          MedicalRecordUserHealthEventServiceGrpc.getUpdateTMedicalRecordUserHealthEventMethod = getUpdateTMedicalRecordUserHealthEventMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordUserHealthEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthEventServiceMethodDescriptorSupplier("UpdateTMedicalRecordUserHealthEvent"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordUserHealthEventMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse> getQueryTMedicalRecordUserHealthEventMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordUserHealthEvent",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse> getQueryTMedicalRecordUserHealthEventMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse> getQueryTMedicalRecordUserHealthEventMethod;
    if ((getQueryTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getQueryTMedicalRecordUserHealthEventMethod) == null) {
      synchronized (MedicalRecordUserHealthEventServiceGrpc.class) {
        if ((getQueryTMedicalRecordUserHealthEventMethod = MedicalRecordUserHealthEventServiceGrpc.getQueryTMedicalRecordUserHealthEventMethod) == null) {
          MedicalRecordUserHealthEventServiceGrpc.getQueryTMedicalRecordUserHealthEventMethod = getQueryTMedicalRecordUserHealthEventMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest, cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordUserHealthEvent"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserHealthEventServiceMethodDescriptorSupplier("QueryTMedicalRecordUserHealthEvent"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordUserHealthEventMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordUserHealthEventServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthEventServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthEventServiceStub>() {
        @java.lang.Override
        public MedicalRecordUserHealthEventServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserHealthEventServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordUserHealthEventServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordUserHealthEventServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthEventServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthEventServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordUserHealthEventServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserHealthEventServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordUserHealthEventServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordUserHealthEventServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthEventServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserHealthEventServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordUserHealthEventServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserHealthEventServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordUserHealthEventServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalRecordUserHealthEventServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserHealthEventMethod(), responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordUserHealthEventMethod(), responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordUserHealthEventMethod(), responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordUserHealthEventMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordUserHealthEventMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_HEALTH_EVENT)))
          .addMethod(
            getCreateTMedicalRecordUserHealthEventMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_USER_HEALTH_EVENT)))
          .addMethod(
            getUpdateTMedicalRecordUserHealthEventMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_USER_HEALTH_EVENT)))
          .addMethod(
            getQueryTMedicalRecordUserHealthEventMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_USER_HEALTH_EVENT)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalRecordUserHealthEventServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordUserHealthEventServiceStub> {
    private MedicalRecordUserHealthEventServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserHealthEventServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserHealthEventServiceStub(channel, callOptions);
    }

    /**
     */
    public void getTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserHealthEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserHealthEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserHealthEventMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserHealthEventMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalRecordUserHealthEventServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordUserHealthEventServiceBlockingStub> {
    private MedicalRecordUserHealthEventServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserHealthEventServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserHealthEventServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent getTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserHealthEventMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse createTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordUserHealthEventMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse updateTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordUserHealthEventMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse queryTMedicalRecordUserHealthEvent(cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordUserHealthEventMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalRecordUserHealthEventServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordUserHealthEventServiceFutureStub> {
    private MedicalRecordUserHealthEventServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserHealthEventServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserHealthEventServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent> getTMedicalRecordUserHealthEvent(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserHealthEventMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse> createTMedicalRecordUserHealthEvent(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserHealthEventMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse> updateTMedicalRecordUserHealthEvent(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserHealthEventMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse> queryTMedicalRecordUserHealthEvent(
        cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserHealthEventMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_USER_HEALTH_EVENT = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_USER_HEALTH_EVENT = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_USER_HEALTH_EVENT = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_USER_HEALTH_EVENT = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordUserHealthEventServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordUserHealthEventServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_USER_HEALTH_EVENT:
          serviceImpl.getTMedicalRecordUserHealthEvent((cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.GetTMedicalRecordUserHealthEventRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.TMedicalRecordUserHealthEvent>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_USER_HEALTH_EVENT:
          serviceImpl.createTMedicalRecordUserHealthEvent((cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.CreateTMedicalRecordUserHealthEventResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_USER_HEALTH_EVENT:
          serviceImpl.updateTMedicalRecordUserHealthEvent((cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.UpdateTMedicalRecordUserHealthEventResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_USER_HEALTH_EVENT:
          serviceImpl.queryTMedicalRecordUserHealthEvent((cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.QueryTMedicalRecordUserHealthEventRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.ListMedicalRecordUserHealthEventResponse>) responseObserver);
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

  private static abstract class MedicalRecordUserHealthEventServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordUserHealthEventServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cn.ihawk.data.service.proto.MedicalRecordUserHealthEvent.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordUserHealthEventService");
    }
  }

  private static final class MedicalRecordUserHealthEventServiceFileDescriptorSupplier
      extends MedicalRecordUserHealthEventServiceBaseDescriptorSupplier {
    MedicalRecordUserHealthEventServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordUserHealthEventServiceMethodDescriptorSupplier
      extends MedicalRecordUserHealthEventServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordUserHealthEventServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordUserHealthEventServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordUserHealthEventServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordUserHealthEventMethod())
              .addMethod(getCreateTMedicalRecordUserHealthEventMethod())
              .addMethod(getUpdateTMedicalRecordUserHealthEventMethod())
              .addMethod(getQueryTMedicalRecordUserHealthEventMethod())
              .build();
        }
      }
    }
    return result;
  }
}
