package apollo.metadata_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/metadata_dict/metadata_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MetadataDictServiceGrpc {

  private MetadataDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.metadata_dict.MetadataDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.metadata_dict.MetadataDictOuterClass.SearchRequest,
      apollo.metadata_dict.MetadataDictOuterClass.ListResponse> getSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Search",
      requestType = apollo.metadata_dict.MetadataDictOuterClass.SearchRequest.class,
      responseType = apollo.metadata_dict.MetadataDictOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.metadata_dict.MetadataDictOuterClass.SearchRequest,
      apollo.metadata_dict.MetadataDictOuterClass.ListResponse> getSearchMethod() {
    io.grpc.MethodDescriptor<apollo.metadata_dict.MetadataDictOuterClass.SearchRequest, apollo.metadata_dict.MetadataDictOuterClass.ListResponse> getSearchMethod;
    if ((getSearchMethod = MetadataDictServiceGrpc.getSearchMethod) == null) {
      synchronized (MetadataDictServiceGrpc.class) {
        if ((getSearchMethod = MetadataDictServiceGrpc.getSearchMethod) == null) {
          MetadataDictServiceGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<apollo.metadata_dict.MetadataDictOuterClass.SearchRequest, apollo.metadata_dict.MetadataDictOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.metadata_dict.MetadataDictOuterClass.SearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.metadata_dict.MetadataDictOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MetadataDictServiceMethodDescriptorSupplier("Search"))
              .build();
        }
      }
    }
    return getSearchMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MetadataDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MetadataDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MetadataDictServiceStub>() {
        @java.lang.Override
        public MetadataDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MetadataDictServiceStub(channel, callOptions);
        }
      };
    return MetadataDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MetadataDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MetadataDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MetadataDictServiceBlockingStub>() {
        @java.lang.Override
        public MetadataDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MetadataDictServiceBlockingStub(channel, callOptions);
        }
      };
    return MetadataDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MetadataDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MetadataDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MetadataDictServiceFutureStub>() {
        @java.lang.Override
        public MetadataDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MetadataDictServiceFutureStub(channel, callOptions);
        }
      };
    return MetadataDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MetadataDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(apollo.metadata_dict.MetadataDictOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.metadata_dict.MetadataDictOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.metadata_dict.MetadataDictOuterClass.SearchRequest,
                apollo.metadata_dict.MetadataDictOuterClass.ListResponse>(
                  this, METHODID_SEARCH)))
          .build();
    }
  }

  /**
   */
  public static final class MetadataDictServiceStub extends io.grpc.stub.AbstractAsyncStub<MetadataDictServiceStub> {
    private MetadataDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MetadataDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MetadataDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(apollo.metadata_dict.MetadataDictOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.metadata_dict.MetadataDictOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MetadataDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MetadataDictServiceBlockingStub> {
    private MetadataDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MetadataDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MetadataDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public apollo.metadata_dict.MetadataDictOuterClass.ListResponse search(apollo.metadata_dict.MetadataDictOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MetadataDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MetadataDictServiceFutureStub> {
    private MetadataDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MetadataDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MetadataDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.metadata_dict.MetadataDictOuterClass.ListResponse> search(
        apollo.metadata_dict.MetadataDictOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SEARCH = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MetadataDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MetadataDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SEARCH:
          serviceImpl.search((apollo.metadata_dict.MetadataDictOuterClass.SearchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.metadata_dict.MetadataDictOuterClass.ListResponse>) responseObserver);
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

  private static abstract class MetadataDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MetadataDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.metadata_dict.MetadataDictOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MetadataDictService");
    }
  }

  private static final class MetadataDictServiceFileDescriptorSupplier
      extends MetadataDictServiceBaseDescriptorSupplier {
    MetadataDictServiceFileDescriptorSupplier() {}
  }

  private static final class MetadataDictServiceMethodDescriptorSupplier
      extends MetadataDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MetadataDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MetadataDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MetadataDictServiceFileDescriptorSupplier())
              .addMethod(getSearchMethod())
              .build();
        }
      }
    }
    return result;
  }
}
