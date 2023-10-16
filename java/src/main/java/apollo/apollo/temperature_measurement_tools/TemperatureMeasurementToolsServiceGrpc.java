package apollo.temperature_measurement_tools;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/temperature_measurement_tools/temperature_measurement_tools.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TemperatureMeasurementToolsServiceGrpc {

  private TemperatureMeasurementToolsServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.temperature_measurement_tools.TemperatureMeasurementToolsService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest,
      apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest.class,
      responseType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest,
      apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest, apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse> getListMethod;
    if ((getListMethod = TemperatureMeasurementToolsServiceGrpc.getListMethod) == null) {
      synchronized (TemperatureMeasurementToolsServiceGrpc.class) {
        if ((getListMethod = TemperatureMeasurementToolsServiceGrpc.getListMethod) == null) {
          TemperatureMeasurementToolsServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest, apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TemperatureMeasurementToolsServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem,
      apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.class,
      responseType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem,
      apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem, apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> getCreateMethod;
    if ((getCreateMethod = TemperatureMeasurementToolsServiceGrpc.getCreateMethod) == null) {
      synchronized (TemperatureMeasurementToolsServiceGrpc.class) {
        if ((getCreateMethod = TemperatureMeasurementToolsServiceGrpc.getCreateMethod) == null) {
          TemperatureMeasurementToolsServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem, apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setSchemaDescriptor(new TemperatureMeasurementToolsServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem,
      apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.class,
      responseType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem,
      apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem, apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> getUpdateMethod;
    if ((getUpdateMethod = TemperatureMeasurementToolsServiceGrpc.getUpdateMethod) == null) {
      synchronized (TemperatureMeasurementToolsServiceGrpc.class) {
        if ((getUpdateMethod = TemperatureMeasurementToolsServiceGrpc.getUpdateMethod) == null) {
          TemperatureMeasurementToolsServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem, apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setSchemaDescriptor(new TemperatureMeasurementToolsServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = TemperatureMeasurementToolsServiceGrpc.getDeleteMethod) == null) {
      synchronized (TemperatureMeasurementToolsServiceGrpc.class) {
        if ((getDeleteMethod = TemperatureMeasurementToolsServiceGrpc.getDeleteMethod) == null) {
          TemperatureMeasurementToolsServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new TemperatureMeasurementToolsServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest,
      com.google.protobuf.Empty> getDeleteAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteAll",
      requestType = apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest,
      com.google.protobuf.Empty> getDeleteAllMethod() {
    io.grpc.MethodDescriptor<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest, com.google.protobuf.Empty> getDeleteAllMethod;
    if ((getDeleteAllMethod = TemperatureMeasurementToolsServiceGrpc.getDeleteAllMethod) == null) {
      synchronized (TemperatureMeasurementToolsServiceGrpc.class) {
        if ((getDeleteAllMethod = TemperatureMeasurementToolsServiceGrpc.getDeleteAllMethod) == null) {
          TemperatureMeasurementToolsServiceGrpc.getDeleteAllMethod = getDeleteAllMethod =
              io.grpc.MethodDescriptor.<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new TemperatureMeasurementToolsServiceMethodDescriptorSupplier("DeleteAll"))
              .build();
        }
      }
    }
    return getDeleteAllMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TemperatureMeasurementToolsServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TemperatureMeasurementToolsServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TemperatureMeasurementToolsServiceStub>() {
        @java.lang.Override
        public TemperatureMeasurementToolsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TemperatureMeasurementToolsServiceStub(channel, callOptions);
        }
      };
    return TemperatureMeasurementToolsServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TemperatureMeasurementToolsServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TemperatureMeasurementToolsServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TemperatureMeasurementToolsServiceBlockingStub>() {
        @java.lang.Override
        public TemperatureMeasurementToolsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TemperatureMeasurementToolsServiceBlockingStub(channel, callOptions);
        }
      };
    return TemperatureMeasurementToolsServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TemperatureMeasurementToolsServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TemperatureMeasurementToolsServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TemperatureMeasurementToolsServiceFutureStub>() {
        @java.lang.Override
        public TemperatureMeasurementToolsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TemperatureMeasurementToolsServiceFutureStub(channel, callOptions);
        }
      };
    return TemperatureMeasurementToolsServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TemperatureMeasurementToolsServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public void deleteAll(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAllMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest,
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem,
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem,
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getDeleteAllMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_ALL)))
          .build();
    }
  }

  /**
   */
  public static final class TemperatureMeasurementToolsServiceStub extends io.grpc.stub.AbstractAsyncStub<TemperatureMeasurementToolsServiceStub> {
    private TemperatureMeasurementToolsServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TemperatureMeasurementToolsServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TemperatureMeasurementToolsServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public void deleteAll(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAllMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TemperatureMeasurementToolsServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TemperatureMeasurementToolsServiceBlockingStub> {
    private TemperatureMeasurementToolsServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TemperatureMeasurementToolsServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TemperatureMeasurementToolsServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse list(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem create(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem update(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public com.google.protobuf.Empty deleteAll(apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAllMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TemperatureMeasurementToolsServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TemperatureMeasurementToolsServiceFutureStub> {
    private TemperatureMeasurementToolsServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TemperatureMeasurementToolsServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TemperatureMeasurementToolsServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse> list(
        apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> create(
        apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem> update(
        apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteAll(
        apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAllMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_DELETE = 3;
  private static final int METHODID_DELETE_ALL = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TemperatureMeasurementToolsServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TemperatureMeasurementToolsServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem) request,
              (io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem) request,
              (io.grpc.stub.StreamObserver<apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.TemperatureMeasurementToolsItem>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_ALL:
          serviceImpl.deleteAll((apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.DeleteAllRequest) request,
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

  private static abstract class TemperatureMeasurementToolsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TemperatureMeasurementToolsServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.temperature_measurement_tools.TemperatureMeasurementToolsClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TemperatureMeasurementToolsService");
    }
  }

  private static final class TemperatureMeasurementToolsServiceFileDescriptorSupplier
      extends TemperatureMeasurementToolsServiceBaseDescriptorSupplier {
    TemperatureMeasurementToolsServiceFileDescriptorSupplier() {}
  }

  private static final class TemperatureMeasurementToolsServiceMethodDescriptorSupplier
      extends TemperatureMeasurementToolsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TemperatureMeasurementToolsServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TemperatureMeasurementToolsServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TemperatureMeasurementToolsServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getDeleteAllMethod())
              .build();
        }
      }
    }
    return result;
  }
}
