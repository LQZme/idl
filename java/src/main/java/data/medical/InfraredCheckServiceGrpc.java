package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TInfraredCheck.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InfraredCheckServiceGrpc {

  private InfraredCheckServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.InfraredCheckService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest,
      data.medical.InfraredCheck.ListInfraredCheckResponse> getGetTInfraredCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTInfraredCheck",
      requestType = data.medical.InfraredCheck.GetTInfraredCheckRequest.class,
      responseType = data.medical.InfraredCheck.ListInfraredCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest,
      data.medical.InfraredCheck.ListInfraredCheckResponse> getGetTInfraredCheckMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest, data.medical.InfraredCheck.ListInfraredCheckResponse> getGetTInfraredCheckMethod;
    if ((getGetTInfraredCheckMethod = InfraredCheckServiceGrpc.getGetTInfraredCheckMethod) == null) {
      synchronized (InfraredCheckServiceGrpc.class) {
        if ((getGetTInfraredCheckMethod = InfraredCheckServiceGrpc.getGetTInfraredCheckMethod) == null) {
          InfraredCheckServiceGrpc.getGetTInfraredCheckMethod = getGetTInfraredCheckMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredCheck.GetTInfraredCheckRequest, data.medical.InfraredCheck.ListInfraredCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTInfraredCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.GetTInfraredCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.ListInfraredCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckServiceMethodDescriptorSupplier("GetTInfraredCheck"))
              .build();
        }
      }
    }
    return getGetTInfraredCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredCheck.CreateTInfraredCheckRequest,
      data.medical.InfraredCheck.CreateTInfraredCheckResponse> getCreateTInfraredCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTInfraredCheck",
      requestType = data.medical.InfraredCheck.CreateTInfraredCheckRequest.class,
      responseType = data.medical.InfraredCheck.CreateTInfraredCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredCheck.CreateTInfraredCheckRequest,
      data.medical.InfraredCheck.CreateTInfraredCheckResponse> getCreateTInfraredCheckMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredCheck.CreateTInfraredCheckRequest, data.medical.InfraredCheck.CreateTInfraredCheckResponse> getCreateTInfraredCheckMethod;
    if ((getCreateTInfraredCheckMethod = InfraredCheckServiceGrpc.getCreateTInfraredCheckMethod) == null) {
      synchronized (InfraredCheckServiceGrpc.class) {
        if ((getCreateTInfraredCheckMethod = InfraredCheckServiceGrpc.getCreateTInfraredCheckMethod) == null) {
          InfraredCheckServiceGrpc.getCreateTInfraredCheckMethod = getCreateTInfraredCheckMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredCheck.CreateTInfraredCheckRequest, data.medical.InfraredCheck.CreateTInfraredCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTInfraredCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.CreateTInfraredCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.CreateTInfraredCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckServiceMethodDescriptorSupplier("CreateTInfraredCheck"))
              .build();
        }
      }
    }
    return getCreateTInfraredCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredCheck.UpdateTInfraredCheckRequest,
      data.medical.InfraredCheck.UpdateTInfraredCheckResponse> getUpdateTInfraredCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTInfraredCheck",
      requestType = data.medical.InfraredCheck.UpdateTInfraredCheckRequest.class,
      responseType = data.medical.InfraredCheck.UpdateTInfraredCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredCheck.UpdateTInfraredCheckRequest,
      data.medical.InfraredCheck.UpdateTInfraredCheckResponse> getUpdateTInfraredCheckMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredCheck.UpdateTInfraredCheckRequest, data.medical.InfraredCheck.UpdateTInfraredCheckResponse> getUpdateTInfraredCheckMethod;
    if ((getUpdateTInfraredCheckMethod = InfraredCheckServiceGrpc.getUpdateTInfraredCheckMethod) == null) {
      synchronized (InfraredCheckServiceGrpc.class) {
        if ((getUpdateTInfraredCheckMethod = InfraredCheckServiceGrpc.getUpdateTInfraredCheckMethod) == null) {
          InfraredCheckServiceGrpc.getUpdateTInfraredCheckMethod = getUpdateTInfraredCheckMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredCheck.UpdateTInfraredCheckRequest, data.medical.InfraredCheck.UpdateTInfraredCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTInfraredCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.UpdateTInfraredCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.UpdateTInfraredCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckServiceMethodDescriptorSupplier("UpdateTInfraredCheck"))
              .build();
        }
      }
    }
    return getUpdateTInfraredCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest,
      data.medical.InfraredCheck.UpdateTInfraredCheckResponse> getUpdateBatchTInfraredCheckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateBatchTInfraredCheck",
      requestType = data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest.class,
      responseType = data.medical.InfraredCheck.UpdateTInfraredCheckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest,
      data.medical.InfraredCheck.UpdateTInfraredCheckResponse> getUpdateBatchTInfraredCheckMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest, data.medical.InfraredCheck.UpdateTInfraredCheckResponse> getUpdateBatchTInfraredCheckMethod;
    if ((getUpdateBatchTInfraredCheckMethod = InfraredCheckServiceGrpc.getUpdateBatchTInfraredCheckMethod) == null) {
      synchronized (InfraredCheckServiceGrpc.class) {
        if ((getUpdateBatchTInfraredCheckMethod = InfraredCheckServiceGrpc.getUpdateBatchTInfraredCheckMethod) == null) {
          InfraredCheckServiceGrpc.getUpdateBatchTInfraredCheckMethod = getUpdateBatchTInfraredCheckMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest, data.medical.InfraredCheck.UpdateTInfraredCheckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateBatchTInfraredCheck"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.UpdateTInfraredCheckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckServiceMethodDescriptorSupplier("UpdateBatchTInfraredCheck"))
              .build();
        }
      }
    }
    return getUpdateBatchTInfraredCheckMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredCheck.InfraredCheckFinishRequest,
      data.medical.InfraredCheck.InfraredCheckFinishResponse> getNotifyInfraredCheckFinishMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NotifyInfraredCheckFinish",
      requestType = data.medical.InfraredCheck.InfraredCheckFinishRequest.class,
      responseType = data.medical.InfraredCheck.InfraredCheckFinishResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredCheck.InfraredCheckFinishRequest,
      data.medical.InfraredCheck.InfraredCheckFinishResponse> getNotifyInfraredCheckFinishMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredCheck.InfraredCheckFinishRequest, data.medical.InfraredCheck.InfraredCheckFinishResponse> getNotifyInfraredCheckFinishMethod;
    if ((getNotifyInfraredCheckFinishMethod = InfraredCheckServiceGrpc.getNotifyInfraredCheckFinishMethod) == null) {
      synchronized (InfraredCheckServiceGrpc.class) {
        if ((getNotifyInfraredCheckFinishMethod = InfraredCheckServiceGrpc.getNotifyInfraredCheckFinishMethod) == null) {
          InfraredCheckServiceGrpc.getNotifyInfraredCheckFinishMethod = getNotifyInfraredCheckFinishMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredCheck.InfraredCheckFinishRequest, data.medical.InfraredCheck.InfraredCheckFinishResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NotifyInfraredCheckFinish"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.InfraredCheckFinishRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.InfraredCheckFinishResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckServiceMethodDescriptorSupplier("NotifyInfraredCheckFinish"))
              .build();
        }
      }
    }
    return getNotifyInfraredCheckFinishMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest,
      data.medical.InfraredCheck.ListInfraredCheckRecordResponse> getGetTInfraredCheckRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTInfraredCheckRecord",
      requestType = data.medical.InfraredCheck.GetTInfraredCheckRequest.class,
      responseType = data.medical.InfraredCheck.ListInfraredCheckRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest,
      data.medical.InfraredCheck.ListInfraredCheckRecordResponse> getGetTInfraredCheckRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredCheck.GetTInfraredCheckRequest, data.medical.InfraredCheck.ListInfraredCheckRecordResponse> getGetTInfraredCheckRecordMethod;
    if ((getGetTInfraredCheckRecordMethod = InfraredCheckServiceGrpc.getGetTInfraredCheckRecordMethod) == null) {
      synchronized (InfraredCheckServiceGrpc.class) {
        if ((getGetTInfraredCheckRecordMethod = InfraredCheckServiceGrpc.getGetTInfraredCheckRecordMethod) == null) {
          InfraredCheckServiceGrpc.getGetTInfraredCheckRecordMethod = getGetTInfraredCheckRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredCheck.GetTInfraredCheckRequest, data.medical.InfraredCheck.ListInfraredCheckRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTInfraredCheckRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.GetTInfraredCheckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredCheck.ListInfraredCheckRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckServiceMethodDescriptorSupplier("GetTInfraredCheckRecord"))
              .build();
        }
      }
    }
    return getGetTInfraredCheckRecordMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InfraredCheckServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckServiceStub>() {
        @java.lang.Override
        public InfraredCheckServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckServiceStub(channel, callOptions);
        }
      };
    return InfraredCheckServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InfraredCheckServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckServiceBlockingStub>() {
        @java.lang.Override
        public InfraredCheckServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckServiceBlockingStub(channel, callOptions);
        }
      };
    return InfraredCheckServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InfraredCheckServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckServiceFutureStub>() {
        @java.lang.Override
        public InfraredCheckServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckServiceFutureStub(channel, callOptions);
        }
      };
    return InfraredCheckServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InfraredCheckServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public void getTInfraredCheck(data.medical.InfraredCheck.GetTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTInfraredCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建红外检查数据
     * </pre>
     */
    public void createTInfraredCheck(data.medical.InfraredCheck.CreateTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.CreateTInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTInfraredCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public void updateTInfraredCheck(data.medical.InfraredCheck.UpdateTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.UpdateTInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTInfraredCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public void updateBatchTInfraredCheck(data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.UpdateTInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateBatchTInfraredCheckMethod(), responseObserver);
    }

    /**
     * <pre>
     * 接收红外检查完成通知
     * </pre>
     */
    public void notifyInfraredCheckFinish(data.medical.InfraredCheck.InfraredCheckFinishRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.InfraredCheckFinishResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNotifyInfraredCheckFinishMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public void getTInfraredCheckRecord(data.medical.InfraredCheck.GetTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTInfraredCheckRecordMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTInfraredCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredCheck.GetTInfraredCheckRequest,
                data.medical.InfraredCheck.ListInfraredCheckResponse>(
                  this, METHODID_GET_TINFRARED_CHECK)))
          .addMethod(
            getCreateTInfraredCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredCheck.CreateTInfraredCheckRequest,
                data.medical.InfraredCheck.CreateTInfraredCheckResponse>(
                  this, METHODID_CREATE_TINFRARED_CHECK)))
          .addMethod(
            getUpdateTInfraredCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredCheck.UpdateTInfraredCheckRequest,
                data.medical.InfraredCheck.UpdateTInfraredCheckResponse>(
                  this, METHODID_UPDATE_TINFRARED_CHECK)))
          .addMethod(
            getUpdateBatchTInfraredCheckMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest,
                data.medical.InfraredCheck.UpdateTInfraredCheckResponse>(
                  this, METHODID_UPDATE_BATCH_TINFRARED_CHECK)))
          .addMethod(
            getNotifyInfraredCheckFinishMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredCheck.InfraredCheckFinishRequest,
                data.medical.InfraredCheck.InfraredCheckFinishResponse>(
                  this, METHODID_NOTIFY_INFRARED_CHECK_FINISH)))
          .addMethod(
            getGetTInfraredCheckRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredCheck.GetTInfraredCheckRequest,
                data.medical.InfraredCheck.ListInfraredCheckRecordResponse>(
                  this, METHODID_GET_TINFRARED_CHECK_RECORD)))
          .build();
    }
  }

  /**
   */
  public static final class InfraredCheckServiceStub extends io.grpc.stub.AbstractAsyncStub<InfraredCheckServiceStub> {
    private InfraredCheckServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public void getTInfraredCheck(data.medical.InfraredCheck.GetTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTInfraredCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建红外检查数据
     * </pre>
     */
    public void createTInfraredCheck(data.medical.InfraredCheck.CreateTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.CreateTInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTInfraredCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public void updateTInfraredCheck(data.medical.InfraredCheck.UpdateTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.UpdateTInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTInfraredCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public void updateBatchTInfraredCheck(data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.UpdateTInfraredCheckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateBatchTInfraredCheckMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 接收红外检查完成通知
     * </pre>
     */
    public void notifyInfraredCheckFinish(data.medical.InfraredCheck.InfraredCheckFinishRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.InfraredCheckFinishResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNotifyInfraredCheckFinishMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public void getTInfraredCheckRecord(data.medical.InfraredCheck.GetTInfraredCheckRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTInfraredCheckRecordMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InfraredCheckServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InfraredCheckServiceBlockingStub> {
    private InfraredCheckServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public data.medical.InfraredCheck.ListInfraredCheckResponse getTInfraredCheck(data.medical.InfraredCheck.GetTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTInfraredCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建红外检查数据
     * </pre>
     */
    public data.medical.InfraredCheck.CreateTInfraredCheckResponse createTInfraredCheck(data.medical.InfraredCheck.CreateTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTInfraredCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public data.medical.InfraredCheck.UpdateTInfraredCheckResponse updateTInfraredCheck(data.medical.InfraredCheck.UpdateTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTInfraredCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public data.medical.InfraredCheck.UpdateTInfraredCheckResponse updateBatchTInfraredCheck(data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateBatchTInfraredCheckMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 接收红外检查完成通知
     * </pre>
     */
    public data.medical.InfraredCheck.InfraredCheckFinishResponse notifyInfraredCheckFinish(data.medical.InfraredCheck.InfraredCheckFinishRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNotifyInfraredCheckFinishMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public data.medical.InfraredCheck.ListInfraredCheckRecordResponse getTInfraredCheckRecord(data.medical.InfraredCheck.GetTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTInfraredCheckRecordMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InfraredCheckServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InfraredCheckServiceFutureStub> {
    private InfraredCheckServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredCheck.ListInfraredCheckResponse> getTInfraredCheck(
        data.medical.InfraredCheck.GetTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTInfraredCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建红外检查数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredCheck.CreateTInfraredCheckResponse> createTInfraredCheck(
        data.medical.InfraredCheck.CreateTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTInfraredCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredCheck.UpdateTInfraredCheckResponse> updateTInfraredCheck(
        data.medical.InfraredCheck.UpdateTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTInfraredCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新红外检查数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredCheck.UpdateTInfraredCheckResponse> updateBatchTInfraredCheck(
        data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateBatchTInfraredCheckMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 接收红外检查完成通知
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredCheck.InfraredCheckFinishResponse> notifyInfraredCheckFinish(
        data.medical.InfraredCheck.InfraredCheckFinishRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNotifyInfraredCheckFinishMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询红外检查影像数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredCheck.ListInfraredCheckRecordResponse> getTInfraredCheckRecord(
        data.medical.InfraredCheck.GetTInfraredCheckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTInfraredCheckRecordMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TINFRARED_CHECK = 0;
  private static final int METHODID_CREATE_TINFRARED_CHECK = 1;
  private static final int METHODID_UPDATE_TINFRARED_CHECK = 2;
  private static final int METHODID_UPDATE_BATCH_TINFRARED_CHECK = 3;
  private static final int METHODID_NOTIFY_INFRARED_CHECK_FINISH = 4;
  private static final int METHODID_GET_TINFRARED_CHECK_RECORD = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InfraredCheckServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InfraredCheckServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TINFRARED_CHECK:
          serviceImpl.getTInfraredCheck((data.medical.InfraredCheck.GetTInfraredCheckRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckResponse>) responseObserver);
          break;
        case METHODID_CREATE_TINFRARED_CHECK:
          serviceImpl.createTInfraredCheck((data.medical.InfraredCheck.CreateTInfraredCheckRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredCheck.CreateTInfraredCheckResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TINFRARED_CHECK:
          serviceImpl.updateTInfraredCheck((data.medical.InfraredCheck.UpdateTInfraredCheckRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredCheck.UpdateTInfraredCheckResponse>) responseObserver);
          break;
        case METHODID_UPDATE_BATCH_TINFRARED_CHECK:
          serviceImpl.updateBatchTInfraredCheck((data.medical.InfraredCheck.UpdateBatchTInfraredCheckRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredCheck.UpdateTInfraredCheckResponse>) responseObserver);
          break;
        case METHODID_NOTIFY_INFRARED_CHECK_FINISH:
          serviceImpl.notifyInfraredCheckFinish((data.medical.InfraredCheck.InfraredCheckFinishRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredCheck.InfraredCheckFinishResponse>) responseObserver);
          break;
        case METHODID_GET_TINFRARED_CHECK_RECORD:
          serviceImpl.getTInfraredCheckRecord((data.medical.InfraredCheck.GetTInfraredCheckRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredCheck.ListInfraredCheckRecordResponse>) responseObserver);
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

  private static abstract class InfraredCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InfraredCheckServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.InfraredCheck.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InfraredCheckService");
    }
  }

  private static final class InfraredCheckServiceFileDescriptorSupplier
      extends InfraredCheckServiceBaseDescriptorSupplier {
    InfraredCheckServiceFileDescriptorSupplier() {}
  }

  private static final class InfraredCheckServiceMethodDescriptorSupplier
      extends InfraredCheckServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InfraredCheckServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InfraredCheckServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InfraredCheckServiceFileDescriptorSupplier())
              .addMethod(getGetTInfraredCheckMethod())
              .addMethod(getCreateTInfraredCheckMethod())
              .addMethod(getUpdateTInfraredCheckMethod())
              .addMethod(getUpdateBatchTInfraredCheckMethod())
              .addMethod(getNotifyInfraredCheckFinishMethod())
              .addMethod(getGetTInfraredCheckRecordMethod())
              .build();
        }
      }
    }
    return result;
  }
}
