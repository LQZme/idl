package apollo.inspection_item;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/inspection_item/inspection_item.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InspectionItemServiceGrpc {

  private InspectionItemServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.inspection_item.InspectionItemService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.inspection_item.InspectionItemOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.inspection_item.InspectionItemOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.inspection_item.InspectionItemOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.inspection_item.InspectionItemOuterClass.ListResponse> getListMethod;
    if ((getListMethod = InspectionItemServiceGrpc.getListMethod) == null) {
      synchronized (InspectionItemServiceGrpc.class) {
        if ((getListMethod = InspectionItemServiceGrpc.getListMethod) == null) {
          InspectionItemServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.inspection_item.InspectionItemOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_item.InspectionItemOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionItemServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.InspectionItem,
      apollo.inspection_item.InspectionItemOuterClass.InspectionItem> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.inspection_item.InspectionItemOuterClass.InspectionItem.class,
      responseType = apollo.inspection_item.InspectionItemOuterClass.InspectionItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.InspectionItem,
      apollo.inspection_item.InspectionItemOuterClass.InspectionItem> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.InspectionItem, apollo.inspection_item.InspectionItemOuterClass.InspectionItem> getCreateMethod;
    if ((getCreateMethod = InspectionItemServiceGrpc.getCreateMethod) == null) {
      synchronized (InspectionItemServiceGrpc.class) {
        if ((getCreateMethod = InspectionItemServiceGrpc.getCreateMethod) == null) {
          InspectionItemServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.inspection_item.InspectionItemOuterClass.InspectionItem, apollo.inspection_item.InspectionItemOuterClass.InspectionItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_item.InspectionItemOuterClass.InspectionItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_item.InspectionItemOuterClass.InspectionItem.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionItemServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.InspectionItem,
      apollo.inspection_item.InspectionItemOuterClass.InspectionItem> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.inspection_item.InspectionItemOuterClass.InspectionItem.class,
      responseType = apollo.inspection_item.InspectionItemOuterClass.InspectionItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.InspectionItem,
      apollo.inspection_item.InspectionItemOuterClass.InspectionItem> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.InspectionItem, apollo.inspection_item.InspectionItemOuterClass.InspectionItem> getUpdateMethod;
    if ((getUpdateMethod = InspectionItemServiceGrpc.getUpdateMethod) == null) {
      synchronized (InspectionItemServiceGrpc.class) {
        if ((getUpdateMethod = InspectionItemServiceGrpc.getUpdateMethod) == null) {
          InspectionItemServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.inspection_item.InspectionItemOuterClass.InspectionItem, apollo.inspection_item.InspectionItemOuterClass.InspectionItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_item.InspectionItemOuterClass.InspectionItem.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_item.InspectionItemOuterClass.InspectionItem.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionItemServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.inspection_item.InspectionItemOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.inspection_item.InspectionItemOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = InspectionItemServiceGrpc.getDeleteMethod) == null) {
      synchronized (InspectionItemServiceGrpc.class) {
        if ((getDeleteMethod = InspectionItemServiceGrpc.getDeleteMethod) == null) {
          InspectionItemServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.inspection_item.InspectionItemOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_item.InspectionItemOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionItemServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InspectionItemServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InspectionItemServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InspectionItemServiceStub>() {
        @java.lang.Override
        public InspectionItemServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InspectionItemServiceStub(channel, callOptions);
        }
      };
    return InspectionItemServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InspectionItemServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InspectionItemServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InspectionItemServiceBlockingStub>() {
        @java.lang.Override
        public InspectionItemServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InspectionItemServiceBlockingStub(channel, callOptions);
        }
      };
    return InspectionItemServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InspectionItemServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InspectionItemServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InspectionItemServiceFutureStub>() {
        @java.lang.Override
        public InspectionItemServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InspectionItemServiceFutureStub(channel, callOptions);
        }
      };
    return InspectionItemServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InspectionItemServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.inspection_item.InspectionItemOuterClass.InspectionItem request,
        io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.InspectionItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.inspection_item.InspectionItemOuterClass.InspectionItem request,
        io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.InspectionItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.inspection_item.InspectionItemOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.inspection_item.InspectionItemOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.inspection_item.InspectionItemOuterClass.InspectionItem,
                apollo.inspection_item.InspectionItemOuterClass.InspectionItem>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.inspection_item.InspectionItemOuterClass.InspectionItem,
                apollo.inspection_item.InspectionItemOuterClass.InspectionItem>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.inspection_item.InspectionItemOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class InspectionItemServiceStub extends io.grpc.stub.AbstractAsyncStub<InspectionItemServiceStub> {
    private InspectionItemServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionItemServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InspectionItemServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.inspection_item.InspectionItemOuterClass.InspectionItem request,
        io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.InspectionItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.inspection_item.InspectionItemOuterClass.InspectionItem request,
        io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.InspectionItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.inspection_item.InspectionItemOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InspectionItemServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InspectionItemServiceBlockingStub> {
    private InspectionItemServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionItemServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InspectionItemServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.inspection_item.InspectionItemOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.inspection_item.InspectionItemOuterClass.InspectionItem create(apollo.inspection_item.InspectionItemOuterClass.InspectionItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.inspection_item.InspectionItemOuterClass.InspectionItem update(apollo.inspection_item.InspectionItemOuterClass.InspectionItem request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.inspection_item.InspectionItemOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InspectionItemServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InspectionItemServiceFutureStub> {
    private InspectionItemServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionItemServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InspectionItemServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.inspection_item.InspectionItemOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.inspection_item.InspectionItemOuterClass.InspectionItem> create(
        apollo.inspection_item.InspectionItemOuterClass.InspectionItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.inspection_item.InspectionItemOuterClass.InspectionItem> update(
        apollo.inspection_item.InspectionItemOuterClass.InspectionItem request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.inspection_item.InspectionItemOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_DELETE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InspectionItemServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InspectionItemServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.inspection_item.InspectionItemOuterClass.InspectionItem) request,
              (io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.InspectionItem>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.inspection_item.InspectionItemOuterClass.InspectionItem) request,
              (io.grpc.stub.StreamObserver<apollo.inspection_item.InspectionItemOuterClass.InspectionItem>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.inspection_item.InspectionItemOuterClass.DeleteRequest) request,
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

  private static abstract class InspectionItemServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InspectionItemServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.inspection_item.InspectionItemOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InspectionItemService");
    }
  }

  private static final class InspectionItemServiceFileDescriptorSupplier
      extends InspectionItemServiceBaseDescriptorSupplier {
    InspectionItemServiceFileDescriptorSupplier() {}
  }

  private static final class InspectionItemServiceMethodDescriptorSupplier
      extends InspectionItemServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InspectionItemServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InspectionItemServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InspectionItemServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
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
