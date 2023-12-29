package apollo.mechanism_code_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/mechanism_code_dict/mechanism_code_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismCodeDictServiceGrpc {

  private MechanismCodeDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.mechanism_code_dict.MechanismCodeDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict,
      apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict.class,
      responseType = apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict,
      apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict, apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict> getCreateMethod;
    if ((getCreateMethod = MechanismCodeDictServiceGrpc.getCreateMethod) == null) {
      synchronized (MechanismCodeDictServiceGrpc.class) {
        if ((getCreateMethod = MechanismCodeDictServiceGrpc.getCreateMethod) == null) {
          MechanismCodeDictServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict, apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismCodeDictServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismCodeDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismCodeDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismCodeDictServiceStub>() {
        @java.lang.Override
        public MechanismCodeDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismCodeDictServiceStub(channel, callOptions);
        }
      };
    return MechanismCodeDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismCodeDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismCodeDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismCodeDictServiceBlockingStub>() {
        @java.lang.Override
        public MechanismCodeDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismCodeDictServiceBlockingStub(channel, callOptions);
        }
      };
    return MechanismCodeDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismCodeDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismCodeDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismCodeDictServiceFutureStub>() {
        @java.lang.Override
        public MechanismCodeDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismCodeDictServiceFutureStub(channel, callOptions);
        }
      };
    return MechanismCodeDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismCodeDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict request,
        io.grpc.stub.StreamObserver<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict,
                apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict>(
                  this, METHODID_CREATE)))
          .build();
    }
  }

  /**
   */
  public static final class MechanismCodeDictServiceStub extends io.grpc.stub.AbstractAsyncStub<MechanismCodeDictServiceStub> {
    private MechanismCodeDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismCodeDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismCodeDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict request,
        io.grpc.stub.StreamObserver<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MechanismCodeDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismCodeDictServiceBlockingStub> {
    private MechanismCodeDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismCodeDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismCodeDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict create(apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MechanismCodeDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismCodeDictServiceFutureStub> {
    private MechanismCodeDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismCodeDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismCodeDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict> create(
        apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MechanismCodeDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismCodeDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict) request,
              (io.grpc.stub.StreamObserver<apollo.mechanism_code_dict.MechanismCodeDictOuterClass.MechanismCodeDict>) responseObserver);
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

  private static abstract class MechanismCodeDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismCodeDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.mechanism_code_dict.MechanismCodeDictOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismCodeDictService");
    }
  }

  private static final class MechanismCodeDictServiceFileDescriptorSupplier
      extends MechanismCodeDictServiceBaseDescriptorSupplier {
    MechanismCodeDictServiceFileDescriptorSupplier() {}
  }

  private static final class MechanismCodeDictServiceMethodDescriptorSupplier
      extends MechanismCodeDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismCodeDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismCodeDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismCodeDictServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
