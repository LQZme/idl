package apollo.qibo_assistant;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/qibo_assistant/qibo_assistant.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class QiboAssistantServiceGrpc {

  private QiboAssistantServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.qibo_assistant.QiboAssistantService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.qibo_assistant.QiboAssistantClass.QuestionInfo,
      apollo.qibo_assistant.QiboAssistantClass.AssistantLog> getQuestionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Question",
      requestType = apollo.qibo_assistant.QiboAssistantClass.QuestionInfo.class,
      responseType = apollo.qibo_assistant.QiboAssistantClass.AssistantLog.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.qibo_assistant.QiboAssistantClass.QuestionInfo,
      apollo.qibo_assistant.QiboAssistantClass.AssistantLog> getQuestionMethod() {
    io.grpc.MethodDescriptor<apollo.qibo_assistant.QiboAssistantClass.QuestionInfo, apollo.qibo_assistant.QiboAssistantClass.AssistantLog> getQuestionMethod;
    if ((getQuestionMethod = QiboAssistantServiceGrpc.getQuestionMethod) == null) {
      synchronized (QiboAssistantServiceGrpc.class) {
        if ((getQuestionMethod = QiboAssistantServiceGrpc.getQuestionMethod) == null) {
          QiboAssistantServiceGrpc.getQuestionMethod = getQuestionMethod =
              io.grpc.MethodDescriptor.<apollo.qibo_assistant.QiboAssistantClass.QuestionInfo, apollo.qibo_assistant.QiboAssistantClass.AssistantLog>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Question"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_assistant.QiboAssistantClass.QuestionInfo.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.qibo_assistant.QiboAssistantClass.AssistantLog.getDefaultInstance()))
              .setSchemaDescriptor(new QiboAssistantServiceMethodDescriptorSupplier("Question"))
              .build();
        }
      }
    }
    return getQuestionMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static QiboAssistantServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QiboAssistantServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QiboAssistantServiceStub>() {
        @java.lang.Override
        public QiboAssistantServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QiboAssistantServiceStub(channel, callOptions);
        }
      };
    return QiboAssistantServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static QiboAssistantServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QiboAssistantServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QiboAssistantServiceBlockingStub>() {
        @java.lang.Override
        public QiboAssistantServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QiboAssistantServiceBlockingStub(channel, callOptions);
        }
      };
    return QiboAssistantServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static QiboAssistantServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QiboAssistantServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QiboAssistantServiceFutureStub>() {
        @java.lang.Override
        public QiboAssistantServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QiboAssistantServiceFutureStub(channel, callOptions);
        }
      };
    return QiboAssistantServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class QiboAssistantServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void question(apollo.qibo_assistant.QiboAssistantClass.QuestionInfo request,
        io.grpc.stub.StreamObserver<apollo.qibo_assistant.QiboAssistantClass.AssistantLog> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQuestionMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQuestionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.qibo_assistant.QiboAssistantClass.QuestionInfo,
                apollo.qibo_assistant.QiboAssistantClass.AssistantLog>(
                  this, METHODID_QUESTION)))
          .build();
    }
  }

  /**
   */
  public static final class QiboAssistantServiceStub extends io.grpc.stub.AbstractAsyncStub<QiboAssistantServiceStub> {
    private QiboAssistantServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QiboAssistantServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QiboAssistantServiceStub(channel, callOptions);
    }

    /**
     */
    public void question(apollo.qibo_assistant.QiboAssistantClass.QuestionInfo request,
        io.grpc.stub.StreamObserver<apollo.qibo_assistant.QiboAssistantClass.AssistantLog> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQuestionMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class QiboAssistantServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<QiboAssistantServiceBlockingStub> {
    private QiboAssistantServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QiboAssistantServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QiboAssistantServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public apollo.qibo_assistant.QiboAssistantClass.AssistantLog question(apollo.qibo_assistant.QiboAssistantClass.QuestionInfo request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQuestionMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class QiboAssistantServiceFutureStub extends io.grpc.stub.AbstractFutureStub<QiboAssistantServiceFutureStub> {
    private QiboAssistantServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QiboAssistantServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QiboAssistantServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.qibo_assistant.QiboAssistantClass.AssistantLog> question(
        apollo.qibo_assistant.QiboAssistantClass.QuestionInfo request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQuestionMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUESTION = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final QiboAssistantServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(QiboAssistantServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUESTION:
          serviceImpl.question((apollo.qibo_assistant.QiboAssistantClass.QuestionInfo) request,
              (io.grpc.stub.StreamObserver<apollo.qibo_assistant.QiboAssistantClass.AssistantLog>) responseObserver);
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

  private static abstract class QiboAssistantServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    QiboAssistantServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.qibo_assistant.QiboAssistantClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("QiboAssistantService");
    }
  }

  private static final class QiboAssistantServiceFileDescriptorSupplier
      extends QiboAssistantServiceBaseDescriptorSupplier {
    QiboAssistantServiceFileDescriptorSupplier() {}
  }

  private static final class QiboAssistantServiceMethodDescriptorSupplier
      extends QiboAssistantServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    QiboAssistantServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (QiboAssistantServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new QiboAssistantServiceFileDescriptorSupplier())
              .addMethod(getQuestionMethod())
              .build();
        }
      }
    }
    return result;
  }
}
