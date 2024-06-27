package apollo.inquiry_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/inquiry_dict/inquiry_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InquiryDictServiceGrpc {

  private InquiryDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.inquiry_dict.InquiryDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse> getListMethod;
    if ((getListMethod = InquiryDictServiceGrpc.getListMethod) == null) {
      synchronized (InquiryDictServiceGrpc.class) {
        if ((getListMethod = InquiryDictServiceGrpc.getListMethod) == null) {
          InquiryDictServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InquiryDictServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InquiryDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InquiryDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InquiryDictServiceStub>() {
        @java.lang.Override
        public InquiryDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InquiryDictServiceStub(channel, callOptions);
        }
      };
    return InquiryDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InquiryDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InquiryDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InquiryDictServiceBlockingStub>() {
        @java.lang.Override
        public InquiryDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InquiryDictServiceBlockingStub(channel, callOptions);
        }
      };
    return InquiryDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InquiryDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InquiryDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InquiryDictServiceFutureStub>() {
        @java.lang.Override
        public InquiryDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InquiryDictServiceFutureStub(channel, callOptions);
        }
      };
    return InquiryDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InquiryDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 问询字典列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse>(
                  this, METHODID_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class InquiryDictServiceStub extends io.grpc.stub.AbstractAsyncStub<InquiryDictServiceStub> {
    private InquiryDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InquiryDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InquiryDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 问询字典列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InquiryDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InquiryDictServiceBlockingStub> {
    private InquiryDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InquiryDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InquiryDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 问询字典列表
     * </pre>
     */
    public apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InquiryDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InquiryDictServiceFutureStub> {
    private InquiryDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InquiryDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InquiryDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 问询字典列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse> list(
        com.google.protobuf.Empty request) {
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
    private final InquiryDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InquiryDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.inquiry_dict.InquiryDictClass.InquiryDictResponse>) responseObserver);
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

  private static abstract class InquiryDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InquiryDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.inquiry_dict.InquiryDictClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InquiryDictService");
    }
  }

  private static final class InquiryDictServiceFileDescriptorSupplier
      extends InquiryDictServiceBaseDescriptorSupplier {
    InquiryDictServiceFileDescriptorSupplier() {}
  }

  private static final class InquiryDictServiceMethodDescriptorSupplier
      extends InquiryDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InquiryDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InquiryDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InquiryDictServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
