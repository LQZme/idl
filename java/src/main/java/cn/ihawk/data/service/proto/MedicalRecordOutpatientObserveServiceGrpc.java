package cn.ihawk.data.service.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordOutpatientObserve.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordOutpatientObserveServiceGrpc {

  private MedicalRecordOutpatientObserveServiceGrpc() {}

  public static final String SERVICE_NAME = "cn.ihawk.data.service.proto.MedicalRecordOutpatientObserveService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve> getGetTMedicalRecordOutpatientObserveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordOutpatientObserve",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve> getGetTMedicalRecordOutpatientObserveMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve> getGetTMedicalRecordOutpatientObserveMethod;
    if ((getGetTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getGetTMedicalRecordOutpatientObserveMethod) == null) {
      synchronized (MedicalRecordOutpatientObserveServiceGrpc.class) {
        if ((getGetTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getGetTMedicalRecordOutpatientObserveMethod) == null) {
          MedicalRecordOutpatientObserveServiceGrpc.getGetTMedicalRecordOutpatientObserveMethod = getGetTMedicalRecordOutpatientObserveMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordOutpatientObserve"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientObserveServiceMethodDescriptorSupplier("GetTMedicalRecordOutpatientObserve"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordOutpatientObserveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse> getCreateTMedicalRecordOutpatientObserveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordOutpatientObserve",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse> getCreateTMedicalRecordOutpatientObserveMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse> getCreateTMedicalRecordOutpatientObserveMethod;
    if ((getCreateTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getCreateTMedicalRecordOutpatientObserveMethod) == null) {
      synchronized (MedicalRecordOutpatientObserveServiceGrpc.class) {
        if ((getCreateTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getCreateTMedicalRecordOutpatientObserveMethod) == null) {
          MedicalRecordOutpatientObserveServiceGrpc.getCreateTMedicalRecordOutpatientObserveMethod = getCreateTMedicalRecordOutpatientObserveMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordOutpatientObserve"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientObserveServiceMethodDescriptorSupplier("CreateTMedicalRecordOutpatientObserve"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordOutpatientObserveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse> getUpdateTMedicalRecordOutpatientObserveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordOutpatientObserve",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse> getUpdateTMedicalRecordOutpatientObserveMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse> getUpdateTMedicalRecordOutpatientObserveMethod;
    if ((getUpdateTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getUpdateTMedicalRecordOutpatientObserveMethod) == null) {
      synchronized (MedicalRecordOutpatientObserveServiceGrpc.class) {
        if ((getUpdateTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getUpdateTMedicalRecordOutpatientObserveMethod) == null) {
          MedicalRecordOutpatientObserveServiceGrpc.getUpdateTMedicalRecordOutpatientObserveMethod = getUpdateTMedicalRecordOutpatientObserveMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordOutpatientObserve"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientObserveServiceMethodDescriptorSupplier("UpdateTMedicalRecordOutpatientObserve"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordOutpatientObserveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse> getQueryTMedicalRecordOutpatientObserveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordOutpatientObserve",
      requestType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest,
      cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse> getQueryTMedicalRecordOutpatientObserveMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse> getQueryTMedicalRecordOutpatientObserveMethod;
    if ((getQueryTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getQueryTMedicalRecordOutpatientObserveMethod) == null) {
      synchronized (MedicalRecordOutpatientObserveServiceGrpc.class) {
        if ((getQueryTMedicalRecordOutpatientObserveMethod = MedicalRecordOutpatientObserveServiceGrpc.getQueryTMedicalRecordOutpatientObserveMethod) == null) {
          MedicalRecordOutpatientObserveServiceGrpc.getQueryTMedicalRecordOutpatientObserveMethod = getQueryTMedicalRecordOutpatientObserveMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest, cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordOutpatientObserve"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordOutpatientObserveServiceMethodDescriptorSupplier("QueryTMedicalRecordOutpatientObserve"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordOutpatientObserveMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordOutpatientObserveServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientObserveServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientObserveServiceStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientObserveServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientObserveServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientObserveServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordOutpatientObserveServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientObserveServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientObserveServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientObserveServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientObserveServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientObserveServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordOutpatientObserveServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientObserveServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordOutpatientObserveServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordOutpatientObserveServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordOutpatientObserveServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordOutpatientObserveServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalRecordOutpatientObserveServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordOutpatientObserveMethod(), responseObserver);
    }

    /**
     */
    public void createTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordOutpatientObserveMethod(), responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordOutpatientObserveMethod(), responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordOutpatientObserveMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordOutpatientObserveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve>(
                  this, METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_OBSERVE)))
          .addMethod(
            getCreateTMedicalRecordOutpatientObserveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_OBSERVE)))
          .addMethod(
            getUpdateTMedicalRecordOutpatientObserveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_OBSERVE)))
          .addMethod(
            getQueryTMedicalRecordOutpatientObserveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest,
                cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_OBSERVE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalRecordOutpatientObserveServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordOutpatientObserveServiceStub> {
    private MedicalRecordOutpatientObserveServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientObserveServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientObserveServiceStub(channel, callOptions);
    }

    /**
     */
    public void getTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalRecordOutpatientObserveServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordOutpatientObserveServiceBlockingStub> {
    private MedicalRecordOutpatientObserveServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientObserveServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientObserveServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve getTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordOutpatientObserveMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse createTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordOutpatientObserveMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse updateTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordOutpatientObserveMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse queryTMedicalRecordOutpatientObserve(cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordOutpatientObserveMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalRecordOutpatientObserveServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordOutpatientObserveServiceFutureStub> {
    private MedicalRecordOutpatientObserveServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordOutpatientObserveServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordOutpatientObserveServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve> getTMedicalRecordOutpatientObserve(
        cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse> createTMedicalRecordOutpatientObserve(
        cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse> updateTMedicalRecordOutpatientObserve(
        cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse> queryTMedicalRecordOutpatientObserve(
        cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordOutpatientObserveMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_OBSERVE = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_OBSERVE = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_OBSERVE = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_OBSERVE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordOutpatientObserveServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordOutpatientObserveServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_OUTPATIENT_OBSERVE:
          serviceImpl.getTMedicalRecordOutpatientObserve((cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.GetTMedicalRecordOutpatientObserveRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.TMedicalRecordOutpatientObserve>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_OUTPATIENT_OBSERVE:
          serviceImpl.createTMedicalRecordOutpatientObserve((cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.CreateTMedicalRecordOutpatientObserveResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_OUTPATIENT_OBSERVE:
          serviceImpl.updateTMedicalRecordOutpatientObserve((cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.UpdateTMedicalRecordOutpatientObserveResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_OUTPATIENT_OBSERVE:
          serviceImpl.queryTMedicalRecordOutpatientObserve((cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.QueryTMedicalRecordOutpatientObserveRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.ListMedicalRecordOutpatientObserveResponse>) responseObserver);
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

  private static abstract class MedicalRecordOutpatientObserveServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordOutpatientObserveServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cn.ihawk.data.service.proto.MedicalRecordOutpatientObserve.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordOutpatientObserveService");
    }
  }

  private static final class MedicalRecordOutpatientObserveServiceFileDescriptorSupplier
      extends MedicalRecordOutpatientObserveServiceBaseDescriptorSupplier {
    MedicalRecordOutpatientObserveServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordOutpatientObserveServiceMethodDescriptorSupplier
      extends MedicalRecordOutpatientObserveServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordOutpatientObserveServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordOutpatientObserveServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordOutpatientObserveServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordOutpatientObserveMethod())
              .addMethod(getCreateTMedicalRecordOutpatientObserveMethod())
              .addMethod(getUpdateTMedicalRecordOutpatientObserveMethod())
              .addMethod(getQueryTMedicalRecordOutpatientObserveMethod())
              .build();
        }
      }
    }
    return result;
  }
}
