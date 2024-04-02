package apollo.region;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/region/region.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RegionServiceGrpc {

  private RegionServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.region.RegionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.region.RegionOuterClass.ListRequest,
      apollo.region.RegionOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.region.RegionOuterClass.ListRequest.class,
      responseType = apollo.region.RegionOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.region.RegionOuterClass.ListRequest,
      apollo.region.RegionOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.region.RegionOuterClass.ListRequest, apollo.region.RegionOuterClass.ListResponse> getListMethod;
    if ((getListMethod = RegionServiceGrpc.getListMethod) == null) {
      synchronized (RegionServiceGrpc.class) {
        if ((getListMethod = RegionServiceGrpc.getListMethod) == null) {
          RegionServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.region.RegionOuterClass.ListRequest, apollo.region.RegionOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.region.RegionOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.region.RegionOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RegionServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RegionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegionServiceStub>() {
        @java.lang.Override
        public RegionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegionServiceStub(channel, callOptions);
        }
      };
    return RegionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RegionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegionServiceBlockingStub>() {
        @java.lang.Override
        public RegionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegionServiceBlockingStub(channel, callOptions);
        }
      };
    return RegionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RegionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RegionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RegionServiceFutureStub>() {
        @java.lang.Override
        public RegionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RegionServiceFutureStub(channel, callOptions);
        }
      };
    return RegionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RegionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取某级列表，parent_id为0则是省级
     * </pre>
     */
    public void list(apollo.region.RegionOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.region.RegionOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.region.RegionOuterClass.ListRequest,
                apollo.region.RegionOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class RegionServiceStub extends io.grpc.stub.AbstractAsyncStub<RegionServiceStub> {
    private RegionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取某级列表，parent_id为0则是省级
     * </pre>
     */
    public void list(apollo.region.RegionOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.region.RegionOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RegionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RegionServiceBlockingStub> {
    private RegionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取某级列表，parent_id为0则是省级
     * </pre>
     */
    public apollo.region.RegionOuterClass.ListResponse list(apollo.region.RegionOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RegionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RegionServiceFutureStub> {
    private RegionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RegionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RegionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取某级列表，parent_id为0则是省级
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.region.RegionOuterClass.ListResponse> list(
        apollo.region.RegionOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RegionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RegionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.region.RegionOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.region.RegionOuterClass.ListResponse>) responseObserver);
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

  private static abstract class RegionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RegionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.region.RegionOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RegionService");
    }
  }

  private static final class RegionServiceFileDescriptorSupplier
      extends RegionServiceBaseDescriptorSupplier {
    RegionServiceFileDescriptorSupplier() {}
  }

  private static final class RegionServiceMethodDescriptorSupplier
      extends RegionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RegionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RegionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RegionServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
