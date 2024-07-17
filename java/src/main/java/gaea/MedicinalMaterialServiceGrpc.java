package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/medicinal_material.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicinalMaterialServiceGrpc {

  private MedicinalMaterialServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.MedicinalMaterialService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.GaeaMedicinalMaterial.GaeaListRequest,
      gaea.GaeaMedicinalMaterial.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = gaea.GaeaMedicinalMaterial.GaeaListRequest.class,
      responseType = gaea.GaeaMedicinalMaterial.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaMedicinalMaterial.GaeaListRequest,
      gaea.GaeaMedicinalMaterial.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaMedicinalMaterial.GaeaListRequest, gaea.GaeaMedicinalMaterial.ListResponse> getListMethod;
    if ((getListMethod = MedicinalMaterialServiceGrpc.getListMethod) == null) {
      synchronized (MedicinalMaterialServiceGrpc.class) {
        if ((getListMethod = MedicinalMaterialServiceGrpc.getListMethod) == null) {
          MedicinalMaterialServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaMedicinalMaterial.GaeaListRequest, gaea.GaeaMedicinalMaterial.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaMedicinalMaterial.GaeaListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaMedicinalMaterial.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicinalMaterialServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.GaeaMedicinalMaterial.GaeaSearchRequest,
      gaea.GaeaMedicinalMaterial.ListResponse> getSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Search",
      requestType = gaea.GaeaMedicinalMaterial.GaeaSearchRequest.class,
      responseType = gaea.GaeaMedicinalMaterial.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.GaeaMedicinalMaterial.GaeaSearchRequest,
      gaea.GaeaMedicinalMaterial.ListResponse> getSearchMethod() {
    io.grpc.MethodDescriptor<gaea.GaeaMedicinalMaterial.GaeaSearchRequest, gaea.GaeaMedicinalMaterial.ListResponse> getSearchMethod;
    if ((getSearchMethod = MedicinalMaterialServiceGrpc.getSearchMethod) == null) {
      synchronized (MedicinalMaterialServiceGrpc.class) {
        if ((getSearchMethod = MedicinalMaterialServiceGrpc.getSearchMethod) == null) {
          MedicinalMaterialServiceGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<gaea.GaeaMedicinalMaterial.GaeaSearchRequest, gaea.GaeaMedicinalMaterial.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaMedicinalMaterial.GaeaSearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.GaeaMedicinalMaterial.ListResponse.getDefaultInstance()))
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
    public void list(gaea.GaeaMedicinalMaterial.GaeaListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaMedicinalMaterial.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(gaea.GaeaMedicinalMaterial.GaeaSearchRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaMedicinalMaterial.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaMedicinalMaterial.GaeaListRequest,
                gaea.GaeaMedicinalMaterial.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.GaeaMedicinalMaterial.GaeaSearchRequest,
                gaea.GaeaMedicinalMaterial.ListResponse>(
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
    public void list(gaea.GaeaMedicinalMaterial.GaeaListRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaMedicinalMaterial.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(gaea.GaeaMedicinalMaterial.GaeaSearchRequest request,
        io.grpc.stub.StreamObserver<gaea.GaeaMedicinalMaterial.ListResponse> responseObserver) {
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
    public gaea.GaeaMedicinalMaterial.ListResponse list(gaea.GaeaMedicinalMaterial.GaeaListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public gaea.GaeaMedicinalMaterial.ListResponse search(gaea.GaeaMedicinalMaterial.GaeaSearchRequest request) {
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
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaMedicinalMaterial.ListResponse> list(
        gaea.GaeaMedicinalMaterial.GaeaListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.GaeaMedicinalMaterial.ListResponse> search(
        gaea.GaeaMedicinalMaterial.GaeaSearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_SEARCH = 1;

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
          serviceImpl.list((gaea.GaeaMedicinalMaterial.GaeaListRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaMedicinalMaterial.ListResponse>) responseObserver);
          break;
        case METHODID_SEARCH:
          serviceImpl.search((gaea.GaeaMedicinalMaterial.GaeaSearchRequest) request,
              (io.grpc.stub.StreamObserver<gaea.GaeaMedicinalMaterial.ListResponse>) responseObserver);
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
      return gaea.GaeaMedicinalMaterial.getDescriptor();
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
              .addMethod(getSearchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
