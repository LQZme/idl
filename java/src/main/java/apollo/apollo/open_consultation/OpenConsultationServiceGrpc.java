package apollo.open_consultation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 开放式问诊
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/open_consultation/open_consultation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OpenConsultationServiceGrpc {

  private OpenConsultationServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.open_consultation.OpenConsultationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.Conversation,
      apollo.open_consultation.OpenConsultationOuterClass.Conversation> getConversationCallMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ConversationCall",
      requestType = apollo.open_consultation.OpenConsultationOuterClass.Conversation.class,
      responseType = apollo.open_consultation.OpenConsultationOuterClass.Conversation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.Conversation,
      apollo.open_consultation.OpenConsultationOuterClass.Conversation> getConversationCallMethod() {
    io.grpc.MethodDescriptor<apollo.open_consultation.OpenConsultationOuterClass.Conversation, apollo.open_consultation.OpenConsultationOuterClass.Conversation> getConversationCallMethod;
    if ((getConversationCallMethod = OpenConsultationServiceGrpc.getConversationCallMethod) == null) {
      synchronized (OpenConsultationServiceGrpc.class) {
        if ((getConversationCallMethod = OpenConsultationServiceGrpc.getConversationCallMethod) == null) {
          OpenConsultationServiceGrpc.getConversationCallMethod = getConversationCallMethod =
              io.grpc.MethodDescriptor.<apollo.open_consultation.OpenConsultationOuterClass.Conversation, apollo.open_consultation.OpenConsultationOuterClass.Conversation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ConversationCall"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.Conversation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.open_consultation.OpenConsultationOuterClass.Conversation.getDefaultInstance()))
              .setSchemaDescriptor(new OpenConsultationServiceMethodDescriptorSupplier("ConversationCall"))
              .build();
        }
      }
    }
    return getConversationCallMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OpenConsultationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceStub>() {
        @java.lang.Override
        public OpenConsultationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenConsultationServiceStub(channel, callOptions);
        }
      };
    return OpenConsultationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OpenConsultationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceBlockingStub>() {
        @java.lang.Override
        public OpenConsultationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenConsultationServiceBlockingStub(channel, callOptions);
        }
      };
    return OpenConsultationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OpenConsultationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenConsultationServiceFutureStub>() {
        @java.lang.Override
        public OpenConsultationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenConsultationServiceFutureStub(channel, callOptions);
        }
      };
    return OpenConsultationServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static abstract class OpenConsultationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 对话
     * </pre>
     */
    public void conversationCall(apollo.open_consultation.OpenConsultationOuterClass.Conversation request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.Conversation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConversationCallMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getConversationCallMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.open_consultation.OpenConsultationOuterClass.Conversation,
                apollo.open_consultation.OpenConsultationOuterClass.Conversation>(
                  this, METHODID_CONVERSATION_CALL)))
          .build();
    }
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static final class OpenConsultationServiceStub extends io.grpc.stub.AbstractAsyncStub<OpenConsultationServiceStub> {
    private OpenConsultationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenConsultationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenConsultationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 对话
     * </pre>
     */
    public void conversationCall(apollo.open_consultation.OpenConsultationOuterClass.Conversation request,
        io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.Conversation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getConversationCallMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static final class OpenConsultationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<OpenConsultationServiceBlockingStub> {
    private OpenConsultationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenConsultationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenConsultationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 对话
     * </pre>
     */
    public apollo.open_consultation.OpenConsultationOuterClass.Conversation conversationCall(apollo.open_consultation.OpenConsultationOuterClass.Conversation request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getConversationCallMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 开放式问诊
   * </pre>
   */
  public static final class OpenConsultationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<OpenConsultationServiceFutureStub> {
    private OpenConsultationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenConsultationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenConsultationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 对话
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.open_consultation.OpenConsultationOuterClass.Conversation> conversationCall(
        apollo.open_consultation.OpenConsultationOuterClass.Conversation request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getConversationCallMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CONVERSATION_CALL = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OpenConsultationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OpenConsultationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CONVERSATION_CALL:
          serviceImpl.conversationCall((apollo.open_consultation.OpenConsultationOuterClass.Conversation) request,
              (io.grpc.stub.StreamObserver<apollo.open_consultation.OpenConsultationOuterClass.Conversation>) responseObserver);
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

  private static abstract class OpenConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OpenConsultationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.open_consultation.OpenConsultationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OpenConsultationService");
    }
  }

  private static final class OpenConsultationServiceFileDescriptorSupplier
      extends OpenConsultationServiceBaseDescriptorSupplier {
    OpenConsultationServiceFileDescriptorSupplier() {}
  }

  private static final class OpenConsultationServiceMethodDescriptorSupplier
      extends OpenConsultationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OpenConsultationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (OpenConsultationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OpenConsultationServiceFileDescriptorSupplier())
              .addMethod(getConversationCallMethod())
              .build();
        }
      }
    }
    return result;
  }
}
