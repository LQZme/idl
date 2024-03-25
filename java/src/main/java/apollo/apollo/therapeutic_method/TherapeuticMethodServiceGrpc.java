package apollo.therapeutic_method;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/therapeutic_method/therapeutic_method.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TherapeuticMethodServiceGrpc {

  private TherapeuticMethodServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.therapeutic_method.TherapeuticMethodService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> getListMethod;
    if ((getListMethod = TherapeuticMethodServiceGrpc.getListMethod) == null) {
      synchronized (TherapeuticMethodServiceGrpc.class) {
        if ((getListMethod = TherapeuticMethodServiceGrpc.getListMethod) == null) {
          TherapeuticMethodServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TherapeuticMethodServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> getSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Search",
      requestType = apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest.class,
      responseType = apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> getSearchMethod() {
    io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest, apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> getSearchMethod;
    if ((getSearchMethod = TherapeuticMethodServiceGrpc.getSearchMethod) == null) {
      synchronized (TherapeuticMethodServiceGrpc.class) {
        if ((getSearchMethod = TherapeuticMethodServiceGrpc.getSearchMethod) == null) {
          TherapeuticMethodServiceGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest, apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TherapeuticMethodServiceMethodDescriptorSupplier("Search"))
              .build();
        }
      }
    }
    return getSearchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.class,
      responseType = apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod, apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> getCreateMethod;
    if ((getCreateMethod = TherapeuticMethodServiceGrpc.getCreateMethod) == null) {
      synchronized (TherapeuticMethodServiceGrpc.class) {
        if ((getCreateMethod = TherapeuticMethodServiceGrpc.getCreateMethod) == null) {
          TherapeuticMethodServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod, apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.getDefaultInstance()))
              .setSchemaDescriptor(new TherapeuticMethodServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.class,
      responseType = apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod,
      apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod, apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> getUpdateMethod;
    if ((getUpdateMethod = TherapeuticMethodServiceGrpc.getUpdateMethod) == null) {
      synchronized (TherapeuticMethodServiceGrpc.class) {
        if ((getUpdateMethod = TherapeuticMethodServiceGrpc.getUpdateMethod) == null) {
          TherapeuticMethodServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod, apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod.getDefaultInstance()))
              .setSchemaDescriptor(new TherapeuticMethodServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = TherapeuticMethodServiceGrpc.getDeleteMethod) == null) {
      synchronized (TherapeuticMethodServiceGrpc.class) {
        if ((getDeleteMethod = TherapeuticMethodServiceGrpc.getDeleteMethod) == null) {
          TherapeuticMethodServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new TherapeuticMethodServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TherapeuticMethodServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TherapeuticMethodServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TherapeuticMethodServiceStub>() {
        @java.lang.Override
        public TherapeuticMethodServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TherapeuticMethodServiceStub(channel, callOptions);
        }
      };
    return TherapeuticMethodServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TherapeuticMethodServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TherapeuticMethodServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TherapeuticMethodServiceBlockingStub>() {
        @java.lang.Override
        public TherapeuticMethodServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TherapeuticMethodServiceBlockingStub(channel, callOptions);
        }
      };
    return TherapeuticMethodServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TherapeuticMethodServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TherapeuticMethodServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TherapeuticMethodServiceFutureStub>() {
        @java.lang.Override
        public TherapeuticMethodServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TherapeuticMethodServiceFutureStub(channel, callOptions);
        }
      };
    return TherapeuticMethodServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TherapeuticMethodServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void search(apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest request,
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
                apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest,
                apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse>(
                  this, METHODID_SEARCH)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod,
                apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod,
                apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class TherapeuticMethodServiceStub extends io.grpc.stub.AbstractAsyncStub<TherapeuticMethodServiceStub> {
    private TherapeuticMethodServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TherapeuticMethodServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TherapeuticMethodServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void search(apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request,
        io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TherapeuticMethodServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TherapeuticMethodServiceBlockingStub> {
    private TherapeuticMethodServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TherapeuticMethodServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TherapeuticMethodServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse search(apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod create(apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod update(apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TherapeuticMethodServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TherapeuticMethodServiceFutureStub> {
    private TherapeuticMethodServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TherapeuticMethodServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TherapeuticMethodServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse> search(
        apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> create(
        apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod> update(
        apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_SEARCH = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_UPDATE = 3;
  private static final int METHODID_DELETE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TherapeuticMethodServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TherapeuticMethodServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_SEARCH:
          serviceImpl.search((apollo.therapeutic_method.TherapeuticMethodOuterClass.SearchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod) request,
              (io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod) request,
              (io.grpc.stub.StreamObserver<apollo.therapeutic_method.TherapeuticMethodOuterClass.TherapeuticMethod>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.therapeutic_method.TherapeuticMethodOuterClass.DeleteRequest) request,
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

  private static abstract class TherapeuticMethodServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TherapeuticMethodServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.therapeutic_method.TherapeuticMethodOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TherapeuticMethodService");
    }
  }

  private static final class TherapeuticMethodServiceFileDescriptorSupplier
      extends TherapeuticMethodServiceBaseDescriptorSupplier {
    TherapeuticMethodServiceFileDescriptorSupplier() {}
  }

  private static final class TherapeuticMethodServiceMethodDescriptorSupplier
      extends TherapeuticMethodServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TherapeuticMethodServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TherapeuticMethodServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TherapeuticMethodServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getSearchMethod())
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
