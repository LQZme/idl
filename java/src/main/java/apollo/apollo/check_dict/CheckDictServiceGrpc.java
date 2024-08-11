package apollo.check_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/check_dict/check_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CheckDictServiceGrpc {

  private CheckDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.check_dict.CheckDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictRequest,
      apollo.check_dict.CheckDictClass.CheckDictListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.check_dict.CheckDictClass.CheckDictRequest.class,
      responseType = apollo.check_dict.CheckDictClass.CheckDictListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictRequest,
      apollo.check_dict.CheckDictClass.CheckDictListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictRequest, apollo.check_dict.CheckDictClass.CheckDictListResponse> getListMethod;
    if ((getListMethod = CheckDictServiceGrpc.getListMethod) == null) {
      synchronized (CheckDictServiceGrpc.class) {
        if ((getListMethod = CheckDictServiceGrpc.getListMethod) == null) {
          CheckDictServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.check_dict.CheckDictClass.CheckDictRequest, apollo.check_dict.CheckDictClass.CheckDictListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDictRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDictListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckDictServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictInfoRequest,
      apollo.check_dict.CheckDictClass.CheckDictInfoResponse> getInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Info",
      requestType = apollo.check_dict.CheckDictClass.CheckDictInfoRequest.class,
      responseType = apollo.check_dict.CheckDictClass.CheckDictInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictInfoRequest,
      apollo.check_dict.CheckDictClass.CheckDictInfoResponse> getInfoMethod() {
    io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictInfoRequest, apollo.check_dict.CheckDictClass.CheckDictInfoResponse> getInfoMethod;
    if ((getInfoMethod = CheckDictServiceGrpc.getInfoMethod) == null) {
      synchronized (CheckDictServiceGrpc.class) {
        if ((getInfoMethod = CheckDictServiceGrpc.getInfoMethod) == null) {
          CheckDictServiceGrpc.getInfoMethod = getInfoMethod =
              io.grpc.MethodDescriptor.<apollo.check_dict.CheckDictClass.CheckDictInfoRequest, apollo.check_dict.CheckDictClass.CheckDictInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Info"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDictInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDictInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckDictServiceMethodDescriptorSupplier("Info"))
              .build();
        }
      }
    }
    return getInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = apollo.check_dict.CheckDictClass.CheckDictStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = CheckDictServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (CheckDictServiceGrpc.class) {
        if ((getChangeStatusMethod = CheckDictServiceGrpc.getChangeStatusMethod) == null) {
          CheckDictServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.check_dict.CheckDictClass.CheckDictStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDictStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CheckDictServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictCreateRequest,
      apollo.check_dict.CheckDictClass.CheckDict> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.check_dict.CheckDictClass.CheckDictCreateRequest.class,
      responseType = apollo.check_dict.CheckDictClass.CheckDict.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictCreateRequest,
      apollo.check_dict.CheckDictClass.CheckDict> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictCreateRequest, apollo.check_dict.CheckDictClass.CheckDict> getCreateMethod;
    if ((getCreateMethod = CheckDictServiceGrpc.getCreateMethod) == null) {
      synchronized (CheckDictServiceGrpc.class) {
        if ((getCreateMethod = CheckDictServiceGrpc.getCreateMethod) == null) {
          CheckDictServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.check_dict.CheckDictClass.CheckDictCreateRequest, apollo.check_dict.CheckDictClass.CheckDict>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDictCreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDict.getDefaultInstance()))
              .setSchemaDescriptor(new CheckDictServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictUpdateRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.check_dict.CheckDictClass.CheckDictUpdateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictUpdateRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.CheckDictUpdateRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = CheckDictServiceGrpc.getUpdateMethod) == null) {
      synchronized (CheckDictServiceGrpc.class) {
        if ((getUpdateMethod = CheckDictServiceGrpc.getUpdateMethod) == null) {
          CheckDictServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.check_dict.CheckDictClass.CheckDictUpdateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.CheckDictUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CheckDictServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.check_dict.CheckDictClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.check_dict.CheckDictClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = CheckDictServiceGrpc.getDeleteMethod) == null) {
      synchronized (CheckDictServiceGrpc.class) {
        if ((getDeleteMethod = CheckDictServiceGrpc.getDeleteMethod) == null) {
          CheckDictServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.check_dict.CheckDictClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_dict.CheckDictClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CheckDictServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CheckDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckDictServiceStub>() {
        @java.lang.Override
        public CheckDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckDictServiceStub(channel, callOptions);
        }
      };
    return CheckDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CheckDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckDictServiceBlockingStub>() {
        @java.lang.Override
        public CheckDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckDictServiceBlockingStub(channel, callOptions);
        }
      };
    return CheckDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CheckDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckDictServiceFutureStub>() {
        @java.lang.Override
        public CheckDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckDictServiceFutureStub(channel, callOptions);
        }
      };
    return CheckDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class CheckDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.check_dict.CheckDictClass.CheckDictRequest request,
        io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDictListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取检查详情
     * </pre>
     */
    public void info(apollo.check_dict.CheckDictClass.CheckDictInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDictInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.check_dict.CheckDictClass.CheckDictStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.check_dict.CheckDictClass.CheckDictCreateRequest request,
        io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDict> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.check_dict.CheckDictClass.CheckDictUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.check_dict.CheckDictClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.check_dict.CheckDictClass.CheckDictRequest,
                apollo.check_dict.CheckDictClass.CheckDictListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.check_dict.CheckDictClass.CheckDictInfoRequest,
                apollo.check_dict.CheckDictClass.CheckDictInfoResponse>(
                  this, METHODID_INFO)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.check_dict.CheckDictClass.CheckDictStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.check_dict.CheckDictClass.CheckDictCreateRequest,
                apollo.check_dict.CheckDictClass.CheckDict>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.check_dict.CheckDictClass.CheckDictUpdateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.check_dict.CheckDictClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class CheckDictServiceStub extends io.grpc.stub.AbstractAsyncStub<CheckDictServiceStub> {
    private CheckDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.check_dict.CheckDictClass.CheckDictRequest request,
        io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDictListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取检查详情
     * </pre>
     */
    public void info(apollo.check_dict.CheckDictClass.CheckDictInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDictInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.check_dict.CheckDictClass.CheckDictStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.check_dict.CheckDictClass.CheckDictCreateRequest request,
        io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDict> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.check_dict.CheckDictClass.CheckDictUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.check_dict.CheckDictClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CheckDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CheckDictServiceBlockingStub> {
    private CheckDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public apollo.check_dict.CheckDictClass.CheckDictListResponse list(apollo.check_dict.CheckDictClass.CheckDictRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取检查详情
     * </pre>
     */
    public apollo.check_dict.CheckDictClass.CheckDictInfoResponse info(apollo.check_dict.CheckDictClass.CheckDictInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(apollo.check_dict.CheckDictClass.CheckDictStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.check_dict.CheckDictClass.CheckDict create(apollo.check_dict.CheckDictClass.CheckDictCreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.protobuf.Empty update(apollo.check_dict.CheckDictClass.CheckDictUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.check_dict.CheckDictClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CheckDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CheckDictServiceFutureStub> {
    private CheckDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.check_dict.CheckDictClass.CheckDictListResponse> list(
        apollo.check_dict.CheckDictClass.CheckDictRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取检查详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.check_dict.CheckDictClass.CheckDictInfoResponse> info(
        apollo.check_dict.CheckDictClass.CheckDictInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        apollo.check_dict.CheckDictClass.CheckDictStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.check_dict.CheckDictClass.CheckDict> create(
        apollo.check_dict.CheckDictClass.CheckDictCreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        apollo.check_dict.CheckDictClass.CheckDictUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.check_dict.CheckDictClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_INFO = 1;
  private static final int METHODID_CHANGE_STATUS = 2;
  private static final int METHODID_CREATE = 3;
  private static final int METHODID_UPDATE = 4;
  private static final int METHODID_DELETE = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CheckDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CheckDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.check_dict.CheckDictClass.CheckDictRequest) request,
              (io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDictListResponse>) responseObserver);
          break;
        case METHODID_INFO:
          serviceImpl.info((apollo.check_dict.CheckDictClass.CheckDictInfoRequest) request,
              (io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDictInfoResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((apollo.check_dict.CheckDictClass.CheckDictStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.check_dict.CheckDictClass.CheckDictCreateRequest) request,
              (io.grpc.stub.StreamObserver<apollo.check_dict.CheckDictClass.CheckDict>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.check_dict.CheckDictClass.CheckDictUpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.check_dict.CheckDictClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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

  private static abstract class CheckDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CheckDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.check_dict.CheckDictClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CheckDictService");
    }
  }

  private static final class CheckDictServiceFileDescriptorSupplier
      extends CheckDictServiceBaseDescriptorSupplier {
    CheckDictServiceFileDescriptorSupplier() {}
  }

  private static final class CheckDictServiceMethodDescriptorSupplier
      extends CheckDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CheckDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CheckDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CheckDictServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getInfoMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
