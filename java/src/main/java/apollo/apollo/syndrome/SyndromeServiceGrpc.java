package apollo.syndrome;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/syndrome/syndrome.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SyndromeServiceGrpc {

  private SyndromeServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.syndrome.SyndromeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.syndrome.SyndromeOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.syndrome.SyndromeOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.syndrome.SyndromeOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.syndrome.SyndromeOuterClass.ListResponse> getListMethod;
    if ((getListMethod = SyndromeServiceGrpc.getListMethod) == null) {
      synchronized (SyndromeServiceGrpc.class) {
        if ((getListMethod = SyndromeServiceGrpc.getListMethod) == null) {
          SyndromeServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.syndrome.SyndromeOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SyndromeServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.SearchRequest,
      apollo.syndrome.SyndromeOuterClass.ListResponse> getSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Search",
      requestType = apollo.syndrome.SyndromeOuterClass.SearchRequest.class,
      responseType = apollo.syndrome.SyndromeOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.SearchRequest,
      apollo.syndrome.SyndromeOuterClass.ListResponse> getSearchMethod() {
    io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.SearchRequest, apollo.syndrome.SyndromeOuterClass.ListResponse> getSearchMethod;
    if ((getSearchMethod = SyndromeServiceGrpc.getSearchMethod) == null) {
      synchronized (SyndromeServiceGrpc.class) {
        if ((getSearchMethod = SyndromeServiceGrpc.getSearchMethod) == null) {
          SyndromeServiceGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<apollo.syndrome.SyndromeOuterClass.SearchRequest, apollo.syndrome.SyndromeOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.SearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SyndromeServiceMethodDescriptorSupplier("Search"))
              .build();
        }
      }
    }
    return getSearchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.Syndrome,
      apollo.syndrome.SyndromeOuterClass.Syndrome> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.syndrome.SyndromeOuterClass.Syndrome.class,
      responseType = apollo.syndrome.SyndromeOuterClass.Syndrome.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.Syndrome,
      apollo.syndrome.SyndromeOuterClass.Syndrome> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.Syndrome, apollo.syndrome.SyndromeOuterClass.Syndrome> getCreateMethod;
    if ((getCreateMethod = SyndromeServiceGrpc.getCreateMethod) == null) {
      synchronized (SyndromeServiceGrpc.class) {
        if ((getCreateMethod = SyndromeServiceGrpc.getCreateMethod) == null) {
          SyndromeServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.syndrome.SyndromeOuterClass.Syndrome, apollo.syndrome.SyndromeOuterClass.Syndrome>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.Syndrome.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.Syndrome.getDefaultInstance()))
              .setSchemaDescriptor(new SyndromeServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.Syndrome,
      apollo.syndrome.SyndromeOuterClass.Syndrome> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.syndrome.SyndromeOuterClass.Syndrome.class,
      responseType = apollo.syndrome.SyndromeOuterClass.Syndrome.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.Syndrome,
      apollo.syndrome.SyndromeOuterClass.Syndrome> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.Syndrome, apollo.syndrome.SyndromeOuterClass.Syndrome> getUpdateMethod;
    if ((getUpdateMethod = SyndromeServiceGrpc.getUpdateMethod) == null) {
      synchronized (SyndromeServiceGrpc.class) {
        if ((getUpdateMethod = SyndromeServiceGrpc.getUpdateMethod) == null) {
          SyndromeServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.syndrome.SyndromeOuterClass.Syndrome, apollo.syndrome.SyndromeOuterClass.Syndrome>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.Syndrome.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.Syndrome.getDefaultInstance()))
              .setSchemaDescriptor(new SyndromeServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.syndrome.SyndromeOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.syndrome.SyndromeOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = SyndromeServiceGrpc.getDeleteMethod) == null) {
      synchronized (SyndromeServiceGrpc.class) {
        if ((getDeleteMethod = SyndromeServiceGrpc.getDeleteMethod) == null) {
          SyndromeServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.syndrome.SyndromeOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.syndrome.SyndromeOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SyndromeServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SyndromeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceStub>() {
        @java.lang.Override
        public SyndromeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SyndromeServiceStub(channel, callOptions);
        }
      };
    return SyndromeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SyndromeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceBlockingStub>() {
        @java.lang.Override
        public SyndromeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SyndromeServiceBlockingStub(channel, callOptions);
        }
      };
    return SyndromeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SyndromeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SyndromeServiceFutureStub>() {
        @java.lang.Override
        public SyndromeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SyndromeServiceFutureStub(channel, callOptions);
        }
      };
    return SyndromeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SyndromeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(apollo.syndrome.SyndromeOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.syndrome.SyndromeOuterClass.Syndrome request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.Syndrome> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.syndrome.SyndromeOuterClass.Syndrome request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.Syndrome> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.syndrome.SyndromeOuterClass.DeleteRequest request,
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
                apollo.syndrome.SyndromeOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.syndrome.SyndromeOuterClass.SearchRequest,
                apollo.syndrome.SyndromeOuterClass.ListResponse>(
                  this, METHODID_SEARCH)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.syndrome.SyndromeOuterClass.Syndrome,
                apollo.syndrome.SyndromeOuterClass.Syndrome>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.syndrome.SyndromeOuterClass.Syndrome,
                apollo.syndrome.SyndromeOuterClass.Syndrome>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.syndrome.SyndromeOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class SyndromeServiceStub extends io.grpc.stub.AbstractAsyncStub<SyndromeServiceStub> {
    private SyndromeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SyndromeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SyndromeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(apollo.syndrome.SyndromeOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.syndrome.SyndromeOuterClass.Syndrome request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.Syndrome> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.syndrome.SyndromeOuterClass.Syndrome request,
        io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.Syndrome> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.syndrome.SyndromeOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SyndromeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SyndromeServiceBlockingStub> {
    private SyndromeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SyndromeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SyndromeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.syndrome.SyndromeOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public apollo.syndrome.SyndromeOuterClass.ListResponse search(apollo.syndrome.SyndromeOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.syndrome.SyndromeOuterClass.Syndrome create(apollo.syndrome.SyndromeOuterClass.Syndrome request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.syndrome.SyndromeOuterClass.Syndrome update(apollo.syndrome.SyndromeOuterClass.Syndrome request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.syndrome.SyndromeOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SyndromeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SyndromeServiceFutureStub> {
    private SyndromeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SyndromeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SyndromeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.syndrome.SyndromeOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.syndrome.SyndromeOuterClass.ListResponse> search(
        apollo.syndrome.SyndromeOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.syndrome.SyndromeOuterClass.Syndrome> create(
        apollo.syndrome.SyndromeOuterClass.Syndrome request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.syndrome.SyndromeOuterClass.Syndrome> update(
        apollo.syndrome.SyndromeOuterClass.Syndrome request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.syndrome.SyndromeOuterClass.DeleteRequest request) {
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
    private final SyndromeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SyndromeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_SEARCH:
          serviceImpl.search((apollo.syndrome.SyndromeOuterClass.SearchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.syndrome.SyndromeOuterClass.Syndrome) request,
              (io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.Syndrome>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.syndrome.SyndromeOuterClass.Syndrome) request,
              (io.grpc.stub.StreamObserver<apollo.syndrome.SyndromeOuterClass.Syndrome>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.syndrome.SyndromeOuterClass.DeleteRequest) request,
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

  private static abstract class SyndromeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SyndromeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.syndrome.SyndromeOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SyndromeService");
    }
  }

  private static final class SyndromeServiceFileDescriptorSupplier
      extends SyndromeServiceBaseDescriptorSupplier {
    SyndromeServiceFileDescriptorSupplier() {}
  }

  private static final class SyndromeServiceMethodDescriptorSupplier
      extends SyndromeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SyndromeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SyndromeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SyndromeServiceFileDescriptorSupplier())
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
