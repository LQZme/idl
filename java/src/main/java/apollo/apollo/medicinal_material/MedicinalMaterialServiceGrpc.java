package apollo.medicinal_material;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/medicinal_material/medicinal_material.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicinalMaterialServiceGrpc {

  private MedicinalMaterialServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.medicinal_material.MedicinalMaterialService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> getListMethod;
    if ((getListMethod = MedicinalMaterialServiceGrpc.getListMethod) == null) {
      synchronized (MedicinalMaterialServiceGrpc.class) {
        if ((getListMethod = MedicinalMaterialServiceGrpc.getListMethod) == null) {
          MedicinalMaterialServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicinalMaterialServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial,
      apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.class,
      responseType = apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial,
      apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial, apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> getCreateMethod;
    if ((getCreateMethod = MedicinalMaterialServiceGrpc.getCreateMethod) == null) {
      synchronized (MedicinalMaterialServiceGrpc.class) {
        if ((getCreateMethod = MedicinalMaterialServiceGrpc.getCreateMethod) == null) {
          MedicinalMaterialServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial, apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.getDefaultInstance()))
              .setSchemaDescriptor(new MedicinalMaterialServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial,
      apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.class,
      responseType = apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial,
      apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial, apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> getUpdateMethod;
    if ((getUpdateMethod = MedicinalMaterialServiceGrpc.getUpdateMethod) == null) {
      synchronized (MedicinalMaterialServiceGrpc.class) {
        if ((getUpdateMethod = MedicinalMaterialServiceGrpc.getUpdateMethod) == null) {
          MedicinalMaterialServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial, apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial.getDefaultInstance()))
              .setSchemaDescriptor(new MedicinalMaterialServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = MedicinalMaterialServiceGrpc.getDeleteMethod) == null) {
      synchronized (MedicinalMaterialServiceGrpc.class) {
        if ((getDeleteMethod = MedicinalMaterialServiceGrpc.getDeleteMethod) == null) {
          MedicinalMaterialServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicinalMaterialServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest,
      apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> getSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Search",
      requestType = apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest.class,
      responseType = apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest,
      apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> getSearchMethod() {
    io.grpc.MethodDescriptor<apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest, apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> getSearchMethod;
    if ((getSearchMethod = MedicinalMaterialServiceGrpc.getSearchMethod) == null) {
      synchronized (MedicinalMaterialServiceGrpc.class) {
        if ((getSearchMethod = MedicinalMaterialServiceGrpc.getSearchMethod) == null) {
          MedicinalMaterialServiceGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest, apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicinalMaterialServiceMethodDescriptorSupplier("Search"))
              .build();
        }
      }
    }
    return getSearchMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicinalMaterialServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialServiceStub>() {
        @java.lang.Override
        public MedicinalMaterialServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicinalMaterialServiceStub(channel, callOptions);
        }
      };
    return MedicinalMaterialServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicinalMaterialServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialServiceBlockingStub>() {
        @java.lang.Override
        public MedicinalMaterialServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicinalMaterialServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicinalMaterialServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicinalMaterialServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialServiceFutureStub>() {
        @java.lang.Override
        public MedicinalMaterialServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicinalMaterialServiceFutureStub(channel, callOptions);
        }
      };
    return MedicinalMaterialServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicinalMaterialServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索列表
     * </pre>
     */
    public void search(apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial,
                apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial,
                apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest,
                apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse>(
                  this, METHODID_SEARCH)))
          .build();
    }
  }

  /**
   */
  public static final class MedicinalMaterialServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicinalMaterialServiceStub> {
    private MedicinalMaterialServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicinalMaterialServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicinalMaterialServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索列表
     * </pre>
     */
    public void search(apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicinalMaterialServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicinalMaterialServiceBlockingStub> {
    private MedicinalMaterialServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicinalMaterialServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicinalMaterialServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial create(apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial update(apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索列表
     * </pre>
     */
    public apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse search(apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicinalMaterialServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicinalMaterialServiceFutureStub> {
    private MedicinalMaterialServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicinalMaterialServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicinalMaterialServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> create(
        apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial> update(
        apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse> search(
        apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_DELETE = 3;
  private static final int METHODID_SEARCH = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicinalMaterialServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicinalMaterialServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial) request,
              (io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial) request,
              (io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.MedicinalMaterial>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.medicinal_material.MedicinalMaterialOuterClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SEARCH:
          serviceImpl.search((apollo.medicinal_material.MedicinalMaterialOuterClass.SearchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medicinal_material.MedicinalMaterialOuterClass.ListResponse>) responseObserver);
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

  private static abstract class MedicinalMaterialServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicinalMaterialServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.medicinal_material.MedicinalMaterialOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicinalMaterialService");
    }
  }

  private static final class MedicinalMaterialServiceFileDescriptorSupplier
      extends MedicinalMaterialServiceBaseDescriptorSupplier {
    MedicinalMaterialServiceFileDescriptorSupplier() {}
  }

  private static final class MedicinalMaterialServiceMethodDescriptorSupplier
      extends MedicinalMaterialServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicinalMaterialServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicinalMaterialServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicinalMaterialServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getSearchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
