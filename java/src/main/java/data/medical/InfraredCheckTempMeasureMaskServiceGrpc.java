package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 红外测温工具
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TInfraredCheckTempMeasureMask.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InfraredCheckTempMeasureMaskServiceGrpc {

  private InfraredCheckTempMeasureMaskServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.InfraredCheckTempMeasureMaskService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest,
      data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest.class,
      responseType = data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest,
      data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest, data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse> getListMethod;
    if ((getListMethod = InfraredCheckTempMeasureMaskServiceGrpc.getListMethod) == null) {
      synchronized (InfraredCheckTempMeasureMaskServiceGrpc.class) {
        if ((getListMethod = InfraredCheckTempMeasureMaskServiceGrpc.getListMethod) == null) {
          InfraredCheckTempMeasureMaskServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest, data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckTempMeasureMaskServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem,
      data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.class,
      responseType = data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem,
      data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> getCreateMethod() {
    io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem, data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> getCreateMethod;
    if ((getCreateMethod = InfraredCheckTempMeasureMaskServiceGrpc.getCreateMethod) == null) {
      synchronized (InfraredCheckTempMeasureMaskServiceGrpc.class) {
        if ((getCreateMethod = InfraredCheckTempMeasureMaskServiceGrpc.getCreateMethod) == null) {
          InfraredCheckTempMeasureMaskServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem, data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckTempMeasureMaskServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem,
      data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.class,
      responseType = data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem,
      data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> getUpdateMethod() {
    io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem, data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> getUpdateMethod;
    if ((getUpdateMethod = InfraredCheckTempMeasureMaskServiceGrpc.getUpdateMethod) == null) {
      synchronized (InfraredCheckTempMeasureMaskServiceGrpc.class) {
        if ((getUpdateMethod = InfraredCheckTempMeasureMaskServiceGrpc.getUpdateMethod) == null) {
          InfraredCheckTempMeasureMaskServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem, data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckTempMeasureMaskServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = InfraredCheckTempMeasureMaskServiceGrpc.getDeleteMethod) == null) {
      synchronized (InfraredCheckTempMeasureMaskServiceGrpc.class) {
        if ((getDeleteMethod = InfraredCheckTempMeasureMaskServiceGrpc.getDeleteMethod) == null) {
          InfraredCheckTempMeasureMaskServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckTempMeasureMaskServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest,
      com.google.protobuf.Empty> getDeleteAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteAll",
      requestType = data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest,
      com.google.protobuf.Empty> getDeleteAllMethod() {
    io.grpc.MethodDescriptor<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest, com.google.protobuf.Empty> getDeleteAllMethod;
    if ((getDeleteAllMethod = InfraredCheckTempMeasureMaskServiceGrpc.getDeleteAllMethod) == null) {
      synchronized (InfraredCheckTempMeasureMaskServiceGrpc.class) {
        if ((getDeleteAllMethod = InfraredCheckTempMeasureMaskServiceGrpc.getDeleteAllMethod) == null) {
          InfraredCheckTempMeasureMaskServiceGrpc.getDeleteAllMethod = getDeleteAllMethod =
              io.grpc.MethodDescriptor.<data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredCheckTempMeasureMaskServiceMethodDescriptorSupplier("DeleteAll"))
              .build();
        }
      }
    }
    return getDeleteAllMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InfraredCheckTempMeasureMaskServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckTempMeasureMaskServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckTempMeasureMaskServiceStub>() {
        @java.lang.Override
        public InfraredCheckTempMeasureMaskServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckTempMeasureMaskServiceStub(channel, callOptions);
        }
      };
    return InfraredCheckTempMeasureMaskServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InfraredCheckTempMeasureMaskServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckTempMeasureMaskServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckTempMeasureMaskServiceBlockingStub>() {
        @java.lang.Override
        public InfraredCheckTempMeasureMaskServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckTempMeasureMaskServiceBlockingStub(channel, callOptions);
        }
      };
    return InfraredCheckTempMeasureMaskServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InfraredCheckTempMeasureMaskServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredCheckTempMeasureMaskServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredCheckTempMeasureMaskServiceFutureStub>() {
        @java.lang.Override
        public InfraredCheckTempMeasureMaskServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredCheckTempMeasureMaskServiceFutureStub(channel, callOptions);
        }
      };
    return InfraredCheckTempMeasureMaskServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 红外测温工具
   * </pre>
   */
  public static abstract class InfraredCheckTempMeasureMaskServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest request,
        io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public void deleteAll(data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAllMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest,
                data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem,
                data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem,
                data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getDeleteAllMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_ALL)))
          .build();
    }
  }

  /**
   * <pre>
   * 红外测温工具
   * </pre>
   */
  public static final class InfraredCheckTempMeasureMaskServiceStub extends io.grpc.stub.AbstractAsyncStub<InfraredCheckTempMeasureMaskServiceStub> {
    private InfraredCheckTempMeasureMaskServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckTempMeasureMaskServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckTempMeasureMaskServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest request,
        io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request,
        io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public void deleteAll(data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAllMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 红外测温工具
   * </pre>
   */
  public static final class InfraredCheckTempMeasureMaskServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InfraredCheckTempMeasureMaskServiceBlockingStub> {
    private InfraredCheckTempMeasureMaskServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckTempMeasureMaskServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckTempMeasureMaskServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse list(data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem create(data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem update(data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public com.google.protobuf.Empty deleteAll(data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAllMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 红外测温工具
   * </pre>
   */
  public static final class InfraredCheckTempMeasureMaskServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InfraredCheckTempMeasureMaskServiceFutureStub> {
    private InfraredCheckTempMeasureMaskServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredCheckTempMeasureMaskServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredCheckTempMeasureMaskServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse> list(
        data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> create(
        data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem> update(
        data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除全部
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteAll(
        data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest request) {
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
    private final InfraredCheckTempMeasureMaskServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InfraredCheckTempMeasureMaskServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((data.medical.TInfraredCheckTempMeasureMaskClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem) request,
              (io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem) request,
              (io.grpc.stub.StreamObserver<data.medical.TInfraredCheckTempMeasureMaskClass.TemperatureMeasurementToolsItem>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((data.medical.TInfraredCheckTempMeasureMaskClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_ALL:
          serviceImpl.deleteAll((data.medical.TInfraredCheckTempMeasureMaskClass.DeleteAllRequest) request,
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

  private static abstract class InfraredCheckTempMeasureMaskServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InfraredCheckTempMeasureMaskServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.TInfraredCheckTempMeasureMaskClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InfraredCheckTempMeasureMaskService");
    }
  }

  private static final class InfraredCheckTempMeasureMaskServiceFileDescriptorSupplier
      extends InfraredCheckTempMeasureMaskServiceBaseDescriptorSupplier {
    InfraredCheckTempMeasureMaskServiceFileDescriptorSupplier() {}
  }

  private static final class InfraredCheckTempMeasureMaskServiceMethodDescriptorSupplier
      extends InfraredCheckTempMeasureMaskServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InfraredCheckTempMeasureMaskServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InfraredCheckTempMeasureMaskServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InfraredCheckTempMeasureMaskServiceFileDescriptorSupplier())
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
