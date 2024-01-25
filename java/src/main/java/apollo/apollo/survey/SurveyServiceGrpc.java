package apollo.survey;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/survey/survey.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SurveyServiceGrpc {

  private SurveyServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.survey.SurveyService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionRequest,
      apollo.survey.SurveyClass.SurveyQuestionResponse> getSurveyQuestionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SurveyQuestion",
      requestType = apollo.survey.SurveyClass.SurveyQuestionRequest.class,
      responseType = apollo.survey.SurveyClass.SurveyQuestionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionRequest,
      apollo.survey.SurveyClass.SurveyQuestionResponse> getSurveyQuestionMethod() {
    io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionRequest, apollo.survey.SurveyClass.SurveyQuestionResponse> getSurveyQuestionMethod;
    if ((getSurveyQuestionMethod = SurveyServiceGrpc.getSurveyQuestionMethod) == null) {
      synchronized (SurveyServiceGrpc.class) {
        if ((getSurveyQuestionMethod = SurveyServiceGrpc.getSurveyQuestionMethod) == null) {
          SurveyServiceGrpc.getSurveyQuestionMethod = getSurveyQuestionMethod =
              io.grpc.MethodDescriptor.<apollo.survey.SurveyClass.SurveyQuestionRequest, apollo.survey.SurveyClass.SurveyQuestionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SurveyQuestion"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.SurveyQuestionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.SurveyQuestionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SurveyServiceMethodDescriptorSupplier("SurveyQuestion"))
              .build();
        }
      }
    }
    return getSurveyQuestionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionCreateRequest,
      apollo.survey.SurveyClass.SurveyQuestionResponse> getSurveyQuestionCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SurveyQuestionCreate",
      requestType = apollo.survey.SurveyClass.SurveyQuestionCreateRequest.class,
      responseType = apollo.survey.SurveyClass.SurveyQuestionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionCreateRequest,
      apollo.survey.SurveyClass.SurveyQuestionResponse> getSurveyQuestionCreateMethod() {
    io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionCreateRequest, apollo.survey.SurveyClass.SurveyQuestionResponse> getSurveyQuestionCreateMethod;
    if ((getSurveyQuestionCreateMethod = SurveyServiceGrpc.getSurveyQuestionCreateMethod) == null) {
      synchronized (SurveyServiceGrpc.class) {
        if ((getSurveyQuestionCreateMethod = SurveyServiceGrpc.getSurveyQuestionCreateMethod) == null) {
          SurveyServiceGrpc.getSurveyQuestionCreateMethod = getSurveyQuestionCreateMethod =
              io.grpc.MethodDescriptor.<apollo.survey.SurveyClass.SurveyQuestionCreateRequest, apollo.survey.SurveyClass.SurveyQuestionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SurveyQuestionCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.SurveyQuestionCreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.SurveyQuestionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SurveyServiceMethodDescriptorSupplier("SurveyQuestionCreate"))
              .build();
        }
      }
    }
    return getSurveyQuestionCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.survey.SurveyClass.GetAnswerInfoRequest,
      apollo.survey.SurveyClass.GetAnswerInfoResponse> getGetAnswerInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAnswerInfo",
      requestType = apollo.survey.SurveyClass.GetAnswerInfoRequest.class,
      responseType = apollo.survey.SurveyClass.GetAnswerInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.survey.SurveyClass.GetAnswerInfoRequest,
      apollo.survey.SurveyClass.GetAnswerInfoResponse> getGetAnswerInfoMethod() {
    io.grpc.MethodDescriptor<apollo.survey.SurveyClass.GetAnswerInfoRequest, apollo.survey.SurveyClass.GetAnswerInfoResponse> getGetAnswerInfoMethod;
    if ((getGetAnswerInfoMethod = SurveyServiceGrpc.getGetAnswerInfoMethod) == null) {
      synchronized (SurveyServiceGrpc.class) {
        if ((getGetAnswerInfoMethod = SurveyServiceGrpc.getGetAnswerInfoMethod) == null) {
          SurveyServiceGrpc.getGetAnswerInfoMethod = getGetAnswerInfoMethod =
              io.grpc.MethodDescriptor.<apollo.survey.SurveyClass.GetAnswerInfoRequest, apollo.survey.SurveyClass.GetAnswerInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAnswerInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.GetAnswerInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.GetAnswerInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SurveyServiceMethodDescriptorSupplier("GetAnswerInfo"))
              .build();
        }
      }
    }
    return getGetAnswerInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SurveyServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SurveyServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SurveyServiceStub>() {
        @java.lang.Override
        public SurveyServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SurveyServiceStub(channel, callOptions);
        }
      };
    return SurveyServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SurveyServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SurveyServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SurveyServiceBlockingStub>() {
        @java.lang.Override
        public SurveyServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SurveyServiceBlockingStub(channel, callOptions);
        }
      };
    return SurveyServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SurveyServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SurveyServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SurveyServiceFutureStub>() {
        @java.lang.Override
        public SurveyServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SurveyServiceFutureStub(channel, callOptions);
        }
      };
    return SurveyServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SurveyServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public void surveyQuestion(apollo.survey.SurveyClass.SurveyQuestionRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyQuestionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSurveyQuestionMethod(), responseObserver);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public void surveyQuestionCreate(apollo.survey.SurveyClass.SurveyQuestionCreateRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyQuestionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSurveyQuestionCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查看答案
     * </pre>
     */
    public void getAnswerInfo(apollo.survey.SurveyClass.GetAnswerInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.GetAnswerInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAnswerInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSurveyQuestionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.survey.SurveyClass.SurveyQuestionRequest,
                apollo.survey.SurveyClass.SurveyQuestionResponse>(
                  this, METHODID_SURVEY_QUESTION)))
          .addMethod(
            getSurveyQuestionCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.survey.SurveyClass.SurveyQuestionCreateRequest,
                apollo.survey.SurveyClass.SurveyQuestionResponse>(
                  this, METHODID_SURVEY_QUESTION_CREATE)))
          .addMethod(
            getGetAnswerInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.survey.SurveyClass.GetAnswerInfoRequest,
                apollo.survey.SurveyClass.GetAnswerInfoResponse>(
                  this, METHODID_GET_ANSWER_INFO)))
          .build();
    }
  }

  /**
   */
  public static final class SurveyServiceStub extends io.grpc.stub.AbstractAsyncStub<SurveyServiceStub> {
    private SurveyServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SurveyServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SurveyServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public void surveyQuestion(apollo.survey.SurveyClass.SurveyQuestionRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyQuestionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSurveyQuestionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public void surveyQuestionCreate(apollo.survey.SurveyClass.SurveyQuestionCreateRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyQuestionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSurveyQuestionCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查看答案
     * </pre>
     */
    public void getAnswerInfo(apollo.survey.SurveyClass.GetAnswerInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.GetAnswerInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAnswerInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SurveyServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SurveyServiceBlockingStub> {
    private SurveyServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SurveyServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SurveyServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public apollo.survey.SurveyClass.SurveyQuestionResponse surveyQuestion(apollo.survey.SurveyClass.SurveyQuestionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSurveyQuestionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public apollo.survey.SurveyClass.SurveyQuestionResponse surveyQuestionCreate(apollo.survey.SurveyClass.SurveyQuestionCreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSurveyQuestionCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查看答案
     * </pre>
     */
    public apollo.survey.SurveyClass.GetAnswerInfoResponse getAnswerInfo(apollo.survey.SurveyClass.GetAnswerInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAnswerInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SurveyServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SurveyServiceFutureStub> {
    private SurveyServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SurveyServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SurveyServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 脑卒中风险等级对应描述及解决方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.survey.SurveyClass.SurveyQuestionResponse> surveyQuestion(
        apollo.survey.SurveyClass.SurveyQuestionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSurveyQuestionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.survey.SurveyClass.SurveyQuestionResponse> surveyQuestionCreate(
        apollo.survey.SurveyClass.SurveyQuestionCreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSurveyQuestionCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查看答案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.survey.SurveyClass.GetAnswerInfoResponse> getAnswerInfo(
        apollo.survey.SurveyClass.GetAnswerInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAnswerInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SURVEY_QUESTION = 0;
  private static final int METHODID_SURVEY_QUESTION_CREATE = 1;
  private static final int METHODID_GET_ANSWER_INFO = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SurveyServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SurveyServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SURVEY_QUESTION:
          serviceImpl.surveyQuestion((apollo.survey.SurveyClass.SurveyQuestionRequest) request,
              (io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyQuestionResponse>) responseObserver);
          break;
        case METHODID_SURVEY_QUESTION_CREATE:
          serviceImpl.surveyQuestionCreate((apollo.survey.SurveyClass.SurveyQuestionCreateRequest) request,
              (io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyQuestionResponse>) responseObserver);
          break;
        case METHODID_GET_ANSWER_INFO:
          serviceImpl.getAnswerInfo((apollo.survey.SurveyClass.GetAnswerInfoRequest) request,
              (io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.GetAnswerInfoResponse>) responseObserver);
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

  private static abstract class SurveyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SurveyServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.survey.SurveyClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SurveyService");
    }
  }

  private static final class SurveyServiceFileDescriptorSupplier
      extends SurveyServiceBaseDescriptorSupplier {
    SurveyServiceFileDescriptorSupplier() {}
  }

  private static final class SurveyServiceMethodDescriptorSupplier
      extends SurveyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SurveyServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SurveyServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SurveyServiceFileDescriptorSupplier())
              .addMethod(getSurveyQuestionMethod())
              .addMethod(getSurveyQuestionCreateMethod())
              .addMethod(getGetAnswerInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
