package apollo.inspection_type;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/inspection_type/inspection_type.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InspectionTypeServiceGrpc {

  private InspectionTypeServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.inspection_type.InspectionTypeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.inspection_type.InspectionTypeOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.inspection_type.InspectionTypeOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.inspection_type.InspectionTypeOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.inspection_type.InspectionTypeOuterClass.ListResponse> getListMethod;
    if ((getListMethod = InspectionTypeServiceGrpc.getListMethod) == null) {
      synchronized (InspectionTypeServiceGrpc.class) {
        if ((getListMethod = InspectionTypeServiceGrpc.getListMethod) == null) {
          InspectionTypeServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.inspection_type.InspectionTypeOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_type.InspectionTypeOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionTypeServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.InspectionType,
      apollo.inspection_type.InspectionTypeOuterClass.InspectionType> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.inspection_type.InspectionTypeOuterClass.InspectionType.class,
      responseType = apollo.inspection_type.InspectionTypeOuterClass.InspectionType.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.InspectionType,
      apollo.inspection_type.InspectionTypeOuterClass.InspectionType> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.InspectionType, apollo.inspection_type.InspectionTypeOuterClass.InspectionType> getCreateMethod;
    if ((getCreateMethod = InspectionTypeServiceGrpc.getCreateMethod) == null) {
      synchronized (InspectionTypeServiceGrpc.class) {
        if ((getCreateMethod = InspectionTypeServiceGrpc.getCreateMethod) == null) {
          InspectionTypeServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.inspection_type.InspectionTypeOuterClass.InspectionType, apollo.inspection_type.InspectionTypeOuterClass.InspectionType>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_type.InspectionTypeOuterClass.InspectionType.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_type.InspectionTypeOuterClass.InspectionType.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionTypeServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.InspectionType,
      apollo.inspection_type.InspectionTypeOuterClass.InspectionType> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.inspection_type.InspectionTypeOuterClass.InspectionType.class,
      responseType = apollo.inspection_type.InspectionTypeOuterClass.InspectionType.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.InspectionType,
      apollo.inspection_type.InspectionTypeOuterClass.InspectionType> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.InspectionType, apollo.inspection_type.InspectionTypeOuterClass.InspectionType> getUpdateMethod;
    if ((getUpdateMethod = InspectionTypeServiceGrpc.getUpdateMethod) == null) {
      synchronized (InspectionTypeServiceGrpc.class) {
        if ((getUpdateMethod = InspectionTypeServiceGrpc.getUpdateMethod) == null) {
          InspectionTypeServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.inspection_type.InspectionTypeOuterClass.InspectionType, apollo.inspection_type.InspectionTypeOuterClass.InspectionType>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_type.InspectionTypeOuterClass.InspectionType.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_type.InspectionTypeOuterClass.InspectionType.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionTypeServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = InspectionTypeServiceGrpc.getDeleteMethod) == null) {
      synchronized (InspectionTypeServiceGrpc.class) {
        if ((getDeleteMethod = InspectionTypeServiceGrpc.getDeleteMethod) == null) {
          InspectionTypeServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new InspectionTypeServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InspectionTypeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InspectionTypeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InspectionTypeServiceStub>() {
        @java.lang.Override
        public InspectionTypeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InspectionTypeServiceStub(channel, callOptions);
        }
      };
    return InspectionTypeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InspectionTypeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InspectionTypeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InspectionTypeServiceBlockingStub>() {
        @java.lang.Override
        public InspectionTypeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InspectionTypeServiceBlockingStub(channel, callOptions);
        }
      };
    return InspectionTypeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InspectionTypeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InspectionTypeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InspectionTypeServiceFutureStub>() {
        @java.lang.Override
        public InspectionTypeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InspectionTypeServiceFutureStub(channel, callOptions);
        }
      };
    return InspectionTypeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InspectionTypeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.inspection_type.InspectionTypeOuterClass.InspectionType request,
        io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.InspectionType> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.inspection_type.InspectionTypeOuterClass.InspectionType request,
        io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.InspectionType> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest request,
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
                apollo.inspection_type.InspectionTypeOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.inspection_type.InspectionTypeOuterClass.InspectionType,
                apollo.inspection_type.InspectionTypeOuterClass.InspectionType>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.inspection_type.InspectionTypeOuterClass.InspectionType,
                apollo.inspection_type.InspectionTypeOuterClass.InspectionType>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class InspectionTypeServiceStub extends io.grpc.stub.AbstractAsyncStub<InspectionTypeServiceStub> {
    private InspectionTypeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionTypeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InspectionTypeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.inspection_type.InspectionTypeOuterClass.InspectionType request,
        io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.InspectionType> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.inspection_type.InspectionTypeOuterClass.InspectionType request,
        io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.InspectionType> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InspectionTypeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InspectionTypeServiceBlockingStub> {
    private InspectionTypeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionTypeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InspectionTypeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.inspection_type.InspectionTypeOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.inspection_type.InspectionTypeOuterClass.InspectionType create(apollo.inspection_type.InspectionTypeOuterClass.InspectionType request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.inspection_type.InspectionTypeOuterClass.InspectionType update(apollo.inspection_type.InspectionTypeOuterClass.InspectionType request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InspectionTypeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InspectionTypeServiceFutureStub> {
    private InspectionTypeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InspectionTypeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InspectionTypeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.inspection_type.InspectionTypeOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.inspection_type.InspectionTypeOuterClass.InspectionType> create(
        apollo.inspection_type.InspectionTypeOuterClass.InspectionType request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.inspection_type.InspectionTypeOuterClass.InspectionType> update(
        apollo.inspection_type.InspectionTypeOuterClass.InspectionType request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest request) {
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
    private final InspectionTypeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InspectionTypeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.inspection_type.InspectionTypeOuterClass.InspectionType) request,
              (io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.InspectionType>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.inspection_type.InspectionTypeOuterClass.InspectionType) request,
              (io.grpc.stub.StreamObserver<apollo.inspection_type.InspectionTypeOuterClass.InspectionType>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.inspection_type.InspectionTypeOuterClass.DeleteRequest) request,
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

  private static abstract class InspectionTypeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InspectionTypeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.inspection_type.InspectionTypeOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InspectionTypeService");
    }
  }

  private static final class InspectionTypeServiceFileDescriptorSupplier
      extends InspectionTypeServiceBaseDescriptorSupplier {
    InspectionTypeServiceFileDescriptorSupplier() {}
  }

  private static final class InspectionTypeServiceMethodDescriptorSupplier
      extends InspectionTypeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InspectionTypeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InspectionTypeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InspectionTypeServiceFileDescriptorSupplier())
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
