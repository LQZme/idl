package cn.ihawk.data.service.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TMedicalRecordUserMedicalExpense.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicalRecordUserMedicalExpenseServiceGrpc {

  private MedicalRecordUserMedicalExpenseServiceGrpc() {}

  public static final String SERVICE_NAME = "cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpenseService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getGetTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTMedicalRecordUserMedicalExpense",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getGetTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getGetTMedicalRecordUserMedicalExpenseMethod;
    if ((getGetTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getGetTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getGetTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getGetTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getGetTMedicalRecordUserMedicalExpenseMethod = getGetTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("GetTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getGetTMedicalRecordUserMedicalExpenseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> getCreateTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTMedicalRecordUserMedicalExpense",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> getCreateTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> getCreateTMedicalRecordUserMedicalExpenseMethod;
    if ((getCreateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getCreateTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getCreateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getCreateTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getCreateTMedicalRecordUserMedicalExpenseMethod = getCreateTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("CreateTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getCreateTMedicalRecordUserMedicalExpenseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> getUpdateTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTMedicalRecordUserMedicalExpense",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> getUpdateTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> getUpdateTMedicalRecordUserMedicalExpenseMethod;
    if ((getUpdateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getUpdateTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getUpdateTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getUpdateTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getUpdateTMedicalRecordUserMedicalExpenseMethod = getUpdateTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("UpdateTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getUpdateTMedicalRecordUserMedicalExpenseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> getQueryTMedicalRecordUserMedicalExpenseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTMedicalRecordUserMedicalExpense",
      requestType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest.class,
      responseType = cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest,
      cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> getQueryTMedicalRecordUserMedicalExpenseMethod() {
    io.grpc.MethodDescriptor<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> getQueryTMedicalRecordUserMedicalExpenseMethod;
    if ((getQueryTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getQueryTMedicalRecordUserMedicalExpenseMethod) == null) {
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        if ((getQueryTMedicalRecordUserMedicalExpenseMethod = MedicalRecordUserMedicalExpenseServiceGrpc.getQueryTMedicalRecordUserMedicalExpenseMethod) == null) {
          MedicalRecordUserMedicalExpenseServiceGrpc.getQueryTMedicalRecordUserMedicalExpenseMethod = getQueryTMedicalRecordUserMedicalExpenseMethod =
              io.grpc.MethodDescriptor.<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest, cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTMedicalRecordUserMedicalExpense"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier("QueryTMedicalRecordUserMedicalExpense"))
              .build();
        }
      }
    }
    return getQueryTMedicalRecordUserMedicalExpenseMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicalRecordUserMedicalExpenseServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceStub>() {
        @java.lang.Override
        public MedicalRecordUserMedicalExpenseServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserMedicalExpenseServiceStub(channel, callOptions);
        }
      };
    return MedicalRecordUserMedicalExpenseServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicalRecordUserMedicalExpenseServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceBlockingStub>() {
        @java.lang.Override
        public MedicalRecordUserMedicalExpenseServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserMedicalExpenseServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicalRecordUserMedicalExpenseServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicalRecordUserMedicalExpenseServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicalRecordUserMedicalExpenseServiceFutureStub>() {
        @java.lang.Override
        public MedicalRecordUserMedicalExpenseServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicalRecordUserMedicalExpenseServiceFutureStub(channel, callOptions);
        }
      };
    return MedicalRecordUserMedicalExpenseServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicalRecordUserMedicalExpenseServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTMedicalRecordUserMedicalExpenseMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense>(
                  this, METHODID_GET_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .addMethod(
            getCreateTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse>(
                  this, METHODID_CREATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .addMethod(
            getUpdateTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse>(
                  this, METHODID_UPDATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .addMethod(
            getQueryTMedicalRecordUserMedicalExpenseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest,
                cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse>(
                  this, METHODID_QUERY_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicalRecordUserMedicalExpenseServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicalRecordUserMedicalExpenseServiceStub> {
    private MedicalRecordUserMedicalExpenseServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserMedicalExpenseServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserMedicalExpenseServiceStub(channel, callOptions);
    }

    /**
     */
    public void getTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void queryTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request,
        io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicalRecordUserMedicalExpenseServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicalRecordUserMedicalExpenseServiceBlockingStub> {
    private MedicalRecordUserMedicalExpenseServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserMedicalExpenseServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserMedicalExpenseServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense getTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse createTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse updateTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }

    /**
     */
    public cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse queryTMedicalRecordUserMedicalExpense(cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTMedicalRecordUserMedicalExpenseMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicalRecordUserMedicalExpenseServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicalRecordUserMedicalExpenseServiceFutureStub> {
    private MedicalRecordUserMedicalExpenseServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicalRecordUserMedicalExpenseServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicalRecordUserMedicalExpenseServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense> getTMedicalRecordUserMedicalExpense(
        cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse> createTMedicalRecordUserMedicalExpense(
        cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse> updateTMedicalRecordUserMedicalExpense(
        cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse> queryTMedicalRecordUserMedicalExpense(
        cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTMedicalRecordUserMedicalExpenseMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 0;
  private static final int METHODID_CREATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 1;
  private static final int METHODID_UPDATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 2;
  private static final int METHODID_QUERY_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicalRecordUserMedicalExpenseServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicalRecordUserMedicalExpenseServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.getTMedicalRecordUserMedicalExpense((cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.GetTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.TMedicalRecordUserMedicalExpense>) responseObserver);
          break;
        case METHODID_CREATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.createTMedicalRecordUserMedicalExpense((cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.CreateTMedicalRecordUserMedicalExpenseResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.updateTMedicalRecordUserMedicalExpense((cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.UpdateTMedicalRecordUserMedicalExpenseResponse>) responseObserver);
          break;
        case METHODID_QUERY_TMEDICAL_RECORD_USER_MEDICAL_EXPENSE:
          serviceImpl.queryTMedicalRecordUserMedicalExpense((cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.QueryTMedicalRecordUserMedicalExpenseRequest) request,
              (io.grpc.stub.StreamObserver<cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.ListMedicalRecordUserMedicalExpenseResponse>) responseObserver);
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

  private static abstract class MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return cn.ihawk.data.service.proto.MedicalRecordUserMedicalExpense.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicalRecordUserMedicalExpenseService");
    }
  }

  private static final class MedicalRecordUserMedicalExpenseServiceFileDescriptorSupplier
      extends MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier {
    MedicalRecordUserMedicalExpenseServiceFileDescriptorSupplier() {}
  }

  private static final class MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier
      extends MedicalRecordUserMedicalExpenseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicalRecordUserMedicalExpenseServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicalRecordUserMedicalExpenseServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicalRecordUserMedicalExpenseServiceFileDescriptorSupplier())
              .addMethod(getGetTMedicalRecordUserMedicalExpenseMethod())
              .addMethod(getCreateTMedicalRecordUserMedicalExpenseMethod())
              .addMethod(getUpdateTMedicalRecordUserMedicalExpenseMethod())
              .addMethod(getQueryTMedicalRecordUserMedicalExpenseMethod())
              .build();
        }
      }
    }
    return result;
  }
}
