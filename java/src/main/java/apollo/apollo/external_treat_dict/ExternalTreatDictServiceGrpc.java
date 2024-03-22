package apollo.external_treat_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_treat_dict/external_treat_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatDictServiceGrpc {

  private ExternalTreatDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_treat_dict.ExternalTreatDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest,
      apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest.class,
      responseType = apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest,
      apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest, apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict> getGetMethod;
    if ((getGetMethod = ExternalTreatDictServiceGrpc.getGetMethod) == null) {
      synchronized (ExternalTreatDictServiceGrpc.class) {
        if ((getGetMethod = ExternalTreatDictServiceGrpc.getGetMethod) == null) {
          ExternalTreatDictServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest, apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatDictServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatDictServiceStub>() {
        @java.lang.Override
        public ExternalTreatDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatDictServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatDictServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatDictServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatDictServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatDictServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatDictServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void get(apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest,
                apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict>(
                  this, METHODID_GET)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatDictServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatDictServiceStub> {
    private ExternalTreatDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatDictServiceStub(channel, callOptions);
    }

    /**
     */
    public void get(apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatDictServiceBlockingStub> {
    private ExternalTreatDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatDictServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict get(apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatDictServiceFutureStub> {
    private ExternalTreatDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatDictServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict> get(
        apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET:
          serviceImpl.get((apollo.external_treat_dict.ExternalTreatDictOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treat_dict.ExternalTreatDictOuterClass.ExternalTreatDict>) responseObserver);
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

  private static abstract class ExternalTreatDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.external_treat_dict.ExternalTreatDictOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatDictService");
    }
  }

  private static final class ExternalTreatDictServiceFileDescriptorSupplier
      extends ExternalTreatDictServiceBaseDescriptorSupplier {
    ExternalTreatDictServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatDictServiceMethodDescriptorSupplier
      extends ExternalTreatDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatDictServiceFileDescriptorSupplier())
              .addMethod(getGetMethod())
              .build();
        }
      }
    }
    return result;
  }
}
