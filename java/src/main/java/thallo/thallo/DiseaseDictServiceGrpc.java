package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/disease/disease.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DiseaseDictServiceGrpc {

  private DiseaseDictServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.DiseaseDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloDisease.DiseaseDictListRequest,
      thallo.ThalloDisease.DiseaseDictListResponse> getDiseaseDictListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DiseaseDictList",
      requestType = thallo.ThalloDisease.DiseaseDictListRequest.class,
      responseType = thallo.ThalloDisease.DiseaseDictListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloDisease.DiseaseDictListRequest,
      thallo.ThalloDisease.DiseaseDictListResponse> getDiseaseDictListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloDisease.DiseaseDictListRequest, thallo.ThalloDisease.DiseaseDictListResponse> getDiseaseDictListMethod;
    if ((getDiseaseDictListMethod = DiseaseDictServiceGrpc.getDiseaseDictListMethod) == null) {
      synchronized (DiseaseDictServiceGrpc.class) {
        if ((getDiseaseDictListMethod = DiseaseDictServiceGrpc.getDiseaseDictListMethod) == null) {
          DiseaseDictServiceGrpc.getDiseaseDictListMethod = getDiseaseDictListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloDisease.DiseaseDictListRequest, thallo.ThalloDisease.DiseaseDictListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DiseaseDictList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloDisease.DiseaseDictListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloDisease.DiseaseDictListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DiseaseDictServiceMethodDescriptorSupplier("DiseaseDictList"))
              .build();
        }
      }
    }
    return getDiseaseDictListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DiseaseDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DiseaseDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DiseaseDictServiceStub>() {
        @java.lang.Override
        public DiseaseDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DiseaseDictServiceStub(channel, callOptions);
        }
      };
    return DiseaseDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DiseaseDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DiseaseDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DiseaseDictServiceBlockingStub>() {
        @java.lang.Override
        public DiseaseDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DiseaseDictServiceBlockingStub(channel, callOptions);
        }
      };
    return DiseaseDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DiseaseDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DiseaseDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DiseaseDictServiceFutureStub>() {
        @java.lang.Override
        public DiseaseDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DiseaseDictServiceFutureStub(channel, callOptions);
        }
      };
    return DiseaseDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class DiseaseDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *国标疾病列表
     * </pre>
     */
    public void diseaseDictList(thallo.ThalloDisease.DiseaseDictListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloDisease.DiseaseDictListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDiseaseDictListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getDiseaseDictListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloDisease.DiseaseDictListRequest,
                thallo.ThalloDisease.DiseaseDictListResponse>(
                  this, METHODID_DISEASE_DICT_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class DiseaseDictServiceStub extends io.grpc.stub.AbstractAsyncStub<DiseaseDictServiceStub> {
    private DiseaseDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DiseaseDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DiseaseDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *国标疾病列表
     * </pre>
     */
    public void diseaseDictList(thallo.ThalloDisease.DiseaseDictListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloDisease.DiseaseDictListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDiseaseDictListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DiseaseDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DiseaseDictServiceBlockingStub> {
    private DiseaseDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DiseaseDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DiseaseDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *国标疾病列表
     * </pre>
     */
    public thallo.ThalloDisease.DiseaseDictListResponse diseaseDictList(thallo.ThalloDisease.DiseaseDictListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDiseaseDictListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DiseaseDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DiseaseDictServiceFutureStub> {
    private DiseaseDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DiseaseDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DiseaseDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *国标疾病列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloDisease.DiseaseDictListResponse> diseaseDictList(
        thallo.ThalloDisease.DiseaseDictListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDiseaseDictListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DISEASE_DICT_LIST = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DiseaseDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DiseaseDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DISEASE_DICT_LIST:
          serviceImpl.diseaseDictList((thallo.ThalloDisease.DiseaseDictListRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloDisease.DiseaseDictListResponse>) responseObserver);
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

  private static abstract class DiseaseDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DiseaseDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloDisease.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DiseaseDictService");
    }
  }

  private static final class DiseaseDictServiceFileDescriptorSupplier
      extends DiseaseDictServiceBaseDescriptorSupplier {
    DiseaseDictServiceFileDescriptorSupplier() {}
  }

  private static final class DiseaseDictServiceMethodDescriptorSupplier
      extends DiseaseDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DiseaseDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DiseaseDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DiseaseDictServiceFileDescriptorSupplier())
              .addMethod(getDiseaseDictListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
