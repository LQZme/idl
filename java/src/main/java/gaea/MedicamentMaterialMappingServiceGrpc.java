package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medicament_material_mapping.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicamentMaterialMappingServiceGrpc {

  private MedicamentMaterialMappingServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicamentMaterialMappingService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingAddRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = gaea.MedicamentMaterialMapping.MappingAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingAddRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingAddRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = MedicamentMaterialMappingServiceGrpc.getCreateMethod) == null) {
      synchronized (MedicamentMaterialMappingServiceGrpc.class) {
        if ((getCreateMethod = MedicamentMaterialMappingServiceGrpc.getCreateMethod) == null) {
          MedicamentMaterialMappingServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentMaterialMapping.MappingAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentMaterialMapping.MappingAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentMaterialMappingServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingUpdateRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = gaea.MedicamentMaterialMapping.MappingUpdateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingUpdateRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingUpdateRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = MedicamentMaterialMappingServiceGrpc.getUpdateMethod) == null) {
      synchronized (MedicamentMaterialMappingServiceGrpc.class) {
        if ((getUpdateMethod = MedicamentMaterialMappingServiceGrpc.getUpdateMethod) == null) {
          MedicamentMaterialMappingServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentMaterialMapping.MappingUpdateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentMaterialMapping.MappingUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentMaterialMappingServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingDeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = gaea.MedicamentMaterialMapping.MappingDeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingDeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingDeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = MedicamentMaterialMappingServiceGrpc.getDeleteMethod) == null) {
      synchronized (MedicamentMaterialMappingServiceGrpc.class) {
        if ((getDeleteMethod = MedicamentMaterialMappingServiceGrpc.getDeleteMethod) == null) {
          MedicamentMaterialMappingServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentMaterialMapping.MappingDeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentMaterialMapping.MappingDeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentMaterialMappingServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingPageResponse,
      gaea.MedicamentMaterialMapping.MappingPageResponse> getPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Page",
      requestType = gaea.MedicamentMaterialMapping.MappingPageResponse.class,
      responseType = gaea.MedicamentMaterialMapping.MappingPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingPageResponse,
      gaea.MedicamentMaterialMapping.MappingPageResponse> getPageMethod() {
    io.grpc.MethodDescriptor<gaea.MedicamentMaterialMapping.MappingPageResponse, gaea.MedicamentMaterialMapping.MappingPageResponse> getPageMethod;
    if ((getPageMethod = MedicamentMaterialMappingServiceGrpc.getPageMethod) == null) {
      synchronized (MedicamentMaterialMappingServiceGrpc.class) {
        if ((getPageMethod = MedicamentMaterialMappingServiceGrpc.getPageMethod) == null) {
          MedicamentMaterialMappingServiceGrpc.getPageMethod = getPageMethod =
              io.grpc.MethodDescriptor.<gaea.MedicamentMaterialMapping.MappingPageResponse, gaea.MedicamentMaterialMapping.MappingPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Page"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentMaterialMapping.MappingPageResponse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.MedicamentMaterialMapping.MappingPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicamentMaterialMappingServiceMethodDescriptorSupplier("Page"))
              .build();
        }
      }
    }
    return getPageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicamentMaterialMappingServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentMaterialMappingServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentMaterialMappingServiceStub>() {
        @java.lang.Override
        public MedicamentMaterialMappingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentMaterialMappingServiceStub(channel, callOptions);
        }
      };
    return MedicamentMaterialMappingServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicamentMaterialMappingServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentMaterialMappingServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentMaterialMappingServiceBlockingStub>() {
        @java.lang.Override
        public MedicamentMaterialMappingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentMaterialMappingServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicamentMaterialMappingServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicamentMaterialMappingServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicamentMaterialMappingServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicamentMaterialMappingServiceFutureStub>() {
        @java.lang.Override
        public MedicamentMaterialMappingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicamentMaterialMappingServiceFutureStub(channel, callOptions);
        }
      };
    return MedicamentMaterialMappingServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicamentMaterialMappingServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 新建
     * </pre>
     */
    public void create(gaea.MedicamentMaterialMapping.MappingAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(gaea.MedicamentMaterialMapping.MappingUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(gaea.MedicamentMaterialMapping.MappingDeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 分页
     * </pre>
     */
    public void page(gaea.MedicamentMaterialMapping.MappingPageResponse request,
        io.grpc.stub.StreamObserver<gaea.MedicamentMaterialMapping.MappingPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentMaterialMapping.MappingAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentMaterialMapping.MappingUpdateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentMaterialMapping.MappingDeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.MedicamentMaterialMapping.MappingPageResponse,
                gaea.MedicamentMaterialMapping.MappingPageResponse>(
                  this, METHODID_PAGE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicamentMaterialMappingServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicamentMaterialMappingServiceStub> {
    private MedicamentMaterialMappingServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentMaterialMappingServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentMaterialMappingServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建
     * </pre>
     */
    public void create(gaea.MedicamentMaterialMapping.MappingAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(gaea.MedicamentMaterialMapping.MappingUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(gaea.MedicamentMaterialMapping.MappingDeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 分页
     * </pre>
     */
    public void page(gaea.MedicamentMaterialMapping.MappingPageResponse request,
        io.grpc.stub.StreamObserver<gaea.MedicamentMaterialMapping.MappingPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicamentMaterialMappingServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicamentMaterialMappingServiceBlockingStub> {
    private MedicamentMaterialMappingServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentMaterialMappingServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentMaterialMappingServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建
     * </pre>
     */
    public com.google.protobuf.Empty create(gaea.MedicamentMaterialMapping.MappingAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.protobuf.Empty update(gaea.MedicamentMaterialMapping.MappingUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(gaea.MedicamentMaterialMapping.MappingDeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 分页
     * </pre>
     */
    public gaea.MedicamentMaterialMapping.MappingPageResponse page(gaea.MedicamentMaterialMapping.MappingPageResponse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPageMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicamentMaterialMappingServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicamentMaterialMappingServiceFutureStub> {
    private MedicamentMaterialMappingServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicamentMaterialMappingServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicamentMaterialMappingServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 新建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        gaea.MedicamentMaterialMapping.MappingAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        gaea.MedicamentMaterialMapping.MappingUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        gaea.MedicamentMaterialMapping.MappingDeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 分页
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.MedicamentMaterialMapping.MappingPageResponse> page(
        gaea.MedicamentMaterialMapping.MappingPageResponse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_UPDATE = 1;
  private static final int METHODID_DELETE = 2;
  private static final int METHODID_PAGE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicamentMaterialMappingServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicamentMaterialMappingServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((gaea.MedicamentMaterialMapping.MappingAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((gaea.MedicamentMaterialMapping.MappingUpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((gaea.MedicamentMaterialMapping.MappingDeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_PAGE:
          serviceImpl.page((gaea.MedicamentMaterialMapping.MappingPageResponse) request,
              (io.grpc.stub.StreamObserver<gaea.MedicamentMaterialMapping.MappingPageResponse>) responseObserver);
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

  private static abstract class MedicamentMaterialMappingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicamentMaterialMappingServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.MedicamentMaterialMapping.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicamentMaterialMappingService");
    }
  }

  private static final class MedicamentMaterialMappingServiceFileDescriptorSupplier
      extends MedicamentMaterialMappingServiceBaseDescriptorSupplier {
    MedicamentMaterialMappingServiceFileDescriptorSupplier() {}
  }

  private static final class MedicamentMaterialMappingServiceMethodDescriptorSupplier
      extends MedicamentMaterialMappingServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicamentMaterialMappingServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicamentMaterialMappingServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicamentMaterialMappingServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getPageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
