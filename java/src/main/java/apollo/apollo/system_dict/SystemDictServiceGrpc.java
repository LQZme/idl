package apollo.system_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/system_dict/system_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SystemDictServiceGrpc {

  private SystemDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.system_dict.SystemDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.system_dict.SystemDictClass.SystemDictServiceRequest,
      apollo.system_dict.SystemDictClass.SystemDictResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.system_dict.SystemDictClass.SystemDictServiceRequest.class,
      responseType = apollo.system_dict.SystemDictClass.SystemDictResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_dict.SystemDictClass.SystemDictServiceRequest,
      apollo.system_dict.SystemDictClass.SystemDictResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.system_dict.SystemDictClass.SystemDictServiceRequest, apollo.system_dict.SystemDictClass.SystemDictResponse> getListMethod;
    if ((getListMethod = SystemDictServiceGrpc.getListMethod) == null) {
      synchronized (SystemDictServiceGrpc.class) {
        if ((getListMethod = SystemDictServiceGrpc.getListMethod) == null) {
          SystemDictServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.system_dict.SystemDictClass.SystemDictServiceRequest, apollo.system_dict.SystemDictClass.SystemDictResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_dict.SystemDictClass.SystemDictServiceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_dict.SystemDictClass.SystemDictResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SystemDictServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SystemDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemDictServiceStub>() {
        @java.lang.Override
        public SystemDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemDictServiceStub(channel, callOptions);
        }
      };
    return SystemDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SystemDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemDictServiceBlockingStub>() {
        @java.lang.Override
        public SystemDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemDictServiceBlockingStub(channel, callOptions);
        }
      };
    return SystemDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SystemDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemDictServiceFutureStub>() {
        @java.lang.Override
        public SystemDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemDictServiceFutureStub(channel, callOptions);
        }
      };
    return SystemDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SystemDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取配置项字典列表
     * </pre>
     */
    public void list(apollo.system_dict.SystemDictClass.SystemDictServiceRequest request,
        io.grpc.stub.StreamObserver<apollo.system_dict.SystemDictClass.SystemDictResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_dict.SystemDictClass.SystemDictServiceRequest,
                apollo.system_dict.SystemDictClass.SystemDictResponse>(
                  this, METHODID_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class SystemDictServiceStub extends io.grpc.stub.AbstractAsyncStub<SystemDictServiceStub> {
    private SystemDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置项字典列表
     * </pre>
     */
    public void list(apollo.system_dict.SystemDictClass.SystemDictServiceRequest request,
        io.grpc.stub.StreamObserver<apollo.system_dict.SystemDictClass.SystemDictResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SystemDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SystemDictServiceBlockingStub> {
    private SystemDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置项字典列表
     * </pre>
     */
    public apollo.system_dict.SystemDictClass.SystemDictResponse list(apollo.system_dict.SystemDictClass.SystemDictServiceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SystemDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SystemDictServiceFutureStub> {
    private SystemDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置项字典列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_dict.SystemDictClass.SystemDictResponse> list(
        apollo.system_dict.SystemDictClass.SystemDictServiceRequest request) {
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
    private final SystemDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SystemDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.system_dict.SystemDictClass.SystemDictServiceRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_dict.SystemDictClass.SystemDictResponse>) responseObserver);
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

  private static abstract class SystemDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SystemDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.system_dict.SystemDictClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SystemDictService");
    }
  }

  private static final class SystemDictServiceFileDescriptorSupplier
      extends SystemDictServiceBaseDescriptorSupplier {
    SystemDictServiceFileDescriptorSupplier() {}
  }

  private static final class SystemDictServiceMethodDescriptorSupplier
      extends SystemDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SystemDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SystemDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SystemDictServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
