package perseus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: perseus/Shoulder.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ShoulderServiceGrpc {

  private ShoulderServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.ShoulderService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.painLabelListQueryResponse> getPainLabelListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "painLabelList",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.painLabelListQueryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.painLabelListQueryResponse> getPainLabelListMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.painLabelListQueryResponse> getPainLabelListMethod;
    if ((getPainLabelListMethod = ShoulderServiceGrpc.getPainLabelListMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getPainLabelListMethod = ShoulderServiceGrpc.getPainLabelListMethod) == null) {
          ShoulderServiceGrpc.getPainLabelListMethod = getPainLabelListMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.painLabelListQueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "painLabelList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("painLabelList"))
              .build();
        }
      }
    }
    return getPainLabelListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getInspectRecordsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InspectRecords",
      requestType = perseus.ShoulderServiceClass.painLabelListQuery.class,
      responseType = perseus.ShoulderServiceClass.ShoulderInspectVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery,
      perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getInspectRecordsMethod() {
    io.grpc.MethodDescriptor<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderInspectVOResponse> getInspectRecordsMethod;
    if ((getInspectRecordsMethod = ShoulderServiceGrpc.getInspectRecordsMethod) == null) {
      synchronized (ShoulderServiceGrpc.class) {
        if ((getInspectRecordsMethod = ShoulderServiceGrpc.getInspectRecordsMethod) == null) {
          ShoulderServiceGrpc.getInspectRecordsMethod = getInspectRecordsMethod =
              io.grpc.MethodDescriptor.<perseus.ShoulderServiceClass.painLabelListQuery, perseus.ShoulderServiceClass.ShoulderInspectVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InspectRecords"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.ShoulderServiceClass.ShoulderInspectVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ShoulderServiceMethodDescriptorSupplier("InspectRecords"))
              .build();
        }
      }
    }
    return getInspectRecordsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ShoulderServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceStub>() {
        @java.lang.Override
        public ShoulderServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ShoulderServiceStub(channel, callOptions);
        }
      };
    return ShoulderServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ShoulderServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceBlockingStub>() {
        @java.lang.Override
        public ShoulderServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ShoulderServiceBlockingStub(channel, callOptions);
        }
      };
    return ShoulderServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ShoulderServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ShoulderServiceFutureStub>() {
        @java.lang.Override
        public ShoulderServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ShoulderServiceFutureStub(channel, callOptions);
        }
      };
    return ShoulderServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ShoulderServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public void painLabelList(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.painLabelListQueryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPainLabelListMethod(), responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public void inspectRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInspectRecordsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPainLabelListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.painLabelListQueryResponse>(
                  this, METHODID_PAIN_LABEL_LIST)))
          .addMethod(
            getInspectRecordsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.ShoulderServiceClass.painLabelListQuery,
                perseus.ShoulderServiceClass.ShoulderInspectVOResponse>(
                  this, METHODID_INSPECT_RECORDS)))
          .build();
    }
  }

  /**
   */
  public static final class ShoulderServiceStub extends io.grpc.stub.AbstractAsyncStub<ShoulderServiceStub> {
    private ShoulderServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShoulderServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ShoulderServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public void painLabelList(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.painLabelListQueryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPainLabelListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public void inspectRecords(perseus.ShoulderServiceClass.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInspectRecordsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ShoulderServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ShoulderServiceBlockingStub> {
    private ShoulderServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShoulderServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ShoulderServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public perseus.ShoulderServiceClass.painLabelListQueryResponse painLabelList(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPainLabelListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public perseus.ShoulderServiceClass.ShoulderInspectVOResponse inspectRecords(perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInspectRecordsMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ShoulderServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ShoulderServiceFutureStub> {
    private ShoulderServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ShoulderServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ShoulderServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.painLabelListQueryResponse> painLabelList(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPainLabelListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *根据单号查询检列表数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.ShoulderServiceClass.ShoulderInspectVOResponse> inspectRecords(
        perseus.ShoulderServiceClass.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInspectRecordsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PAIN_LABEL_LIST = 0;
  private static final int METHODID_INSPECT_RECORDS = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ShoulderServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ShoulderServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PAIN_LABEL_LIST:
          serviceImpl.painLabelList((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.painLabelListQueryResponse>) responseObserver);
          break;
        case METHODID_INSPECT_RECORDS:
          serviceImpl.inspectRecords((perseus.ShoulderServiceClass.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.ShoulderServiceClass.ShoulderInspectVOResponse>) responseObserver);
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

  private static abstract class ShoulderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ShoulderServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return perseus.ShoulderServiceClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ShoulderService");
    }
  }

  private static final class ShoulderServiceFileDescriptorSupplier
      extends ShoulderServiceBaseDescriptorSupplier {
    ShoulderServiceFileDescriptorSupplier() {}
  }

  private static final class ShoulderServiceMethodDescriptorSupplier
      extends ShoulderServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ShoulderServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ShoulderServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ShoulderServiceFileDescriptorSupplier())
              .addMethod(getPainLabelListMethod())
              .addMethod(getInspectRecordsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
