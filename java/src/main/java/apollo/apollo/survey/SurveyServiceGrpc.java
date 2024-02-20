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
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.survey.SurveyClass.SurveyAllResponse> getSurveyAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SurveyAll",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.survey.SurveyClass.SurveyAllResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.survey.SurveyClass.SurveyAllResponse> getSurveyAllMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.survey.SurveyClass.SurveyAllResponse> getSurveyAllMethod;
    if ((getSurveyAllMethod = SurveyServiceGrpc.getSurveyAllMethod) == null) {
      synchronized (SurveyServiceGrpc.class) {
        if ((getSurveyAllMethod = SurveyServiceGrpc.getSurveyAllMethod) == null) {
          SurveyServiceGrpc.getSurveyAllMethod = getSurveyAllMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.survey.SurveyClass.SurveyAllResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SurveyAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.SurveyAllResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SurveyServiceMethodDescriptorSupplier("SurveyAll"))
              .build();
        }
      }
    }
    return getSurveyAllMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionCreateRequest,
      com.google.protobuf.Empty> getSurveyQuestionCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SurveyQuestionCreate",
      requestType = apollo.survey.SurveyClass.SurveyQuestionCreateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionCreateRequest,
      com.google.protobuf.Empty> getSurveyQuestionCreateMethod() {
    io.grpc.MethodDescriptor<apollo.survey.SurveyClass.SurveyQuestionCreateRequest, com.google.protobuf.Empty> getSurveyQuestionCreateMethod;
    if ((getSurveyQuestionCreateMethod = SurveyServiceGrpc.getSurveyQuestionCreateMethod) == null) {
      synchronized (SurveyServiceGrpc.class) {
        if ((getSurveyQuestionCreateMethod = SurveyServiceGrpc.getSurveyQuestionCreateMethod) == null) {
          SurveyServiceGrpc.getSurveyQuestionCreateMethod = getSurveyQuestionCreateMethod =
              io.grpc.MethodDescriptor.<apollo.survey.SurveyClass.SurveyQuestionCreateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SurveyQuestionCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.SurveyQuestionCreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SurveyServiceMethodDescriptorSupplier("SurveyQuestionCreate"))
              .build();
        }
      }
    }
    return getSurveyQuestionCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.survey.SurveyClass.AnswerInfoListRequest,
      apollo.survey.SurveyClass.AnswerInfoListResponse> getAnswerInfoListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AnswerInfoList",
      requestType = apollo.survey.SurveyClass.AnswerInfoListRequest.class,
      responseType = apollo.survey.SurveyClass.AnswerInfoListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.survey.SurveyClass.AnswerInfoListRequest,
      apollo.survey.SurveyClass.AnswerInfoListResponse> getAnswerInfoListMethod() {
    io.grpc.MethodDescriptor<apollo.survey.SurveyClass.AnswerInfoListRequest, apollo.survey.SurveyClass.AnswerInfoListResponse> getAnswerInfoListMethod;
    if ((getAnswerInfoListMethod = SurveyServiceGrpc.getAnswerInfoListMethod) == null) {
      synchronized (SurveyServiceGrpc.class) {
        if ((getAnswerInfoListMethod = SurveyServiceGrpc.getAnswerInfoListMethod) == null) {
          SurveyServiceGrpc.getAnswerInfoListMethod = getAnswerInfoListMethod =
              io.grpc.MethodDescriptor.<apollo.survey.SurveyClass.AnswerInfoListRequest, apollo.survey.SurveyClass.AnswerInfoListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AnswerInfoList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.AnswerInfoListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.survey.SurveyClass.AnswerInfoListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SurveyServiceMethodDescriptorSupplier("AnswerInfoList"))
              .build();
        }
      }
    }
    return getAnswerInfoListMethod;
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
     * 问卷列表
     * </pre>
     */
    public void surveyAll(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyAllResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSurveyAllMethod(), responseObserver);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public void surveyQuestionCreate(apollo.survey.SurveyClass.SurveyQuestionCreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSurveyQuestionCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 答案列表
     * </pre>
     */
    public void answerInfoList(apollo.survey.SurveyClass.AnswerInfoListRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.AnswerInfoListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAnswerInfoListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSurveyAllMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.survey.SurveyClass.SurveyAllResponse>(
                  this, METHODID_SURVEY_ALL)))
          .addMethod(
            getSurveyQuestionCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.survey.SurveyClass.SurveyQuestionCreateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SURVEY_QUESTION_CREATE)))
          .addMethod(
            getAnswerInfoListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.survey.SurveyClass.AnswerInfoListRequest,
                apollo.survey.SurveyClass.AnswerInfoListResponse>(
                  this, METHODID_ANSWER_INFO_LIST)))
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
     * 问卷列表
     * </pre>
     */
    public void surveyAll(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyAllResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSurveyAllMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public void surveyQuestionCreate(apollo.survey.SurveyClass.SurveyQuestionCreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSurveyQuestionCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 答案列表
     * </pre>
     */
    public void answerInfoList(apollo.survey.SurveyClass.AnswerInfoListRequest request,
        io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.AnswerInfoListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAnswerInfoListMethod(), getCallOptions()), request, responseObserver);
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
     * 问卷列表
     * </pre>
     */
    public apollo.survey.SurveyClass.SurveyAllResponse surveyAll(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSurveyAllMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public com.google.protobuf.Empty surveyQuestionCreate(apollo.survey.SurveyClass.SurveyQuestionCreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSurveyQuestionCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 答案列表
     * </pre>
     */
    public apollo.survey.SurveyClass.AnswerInfoListResponse answerInfoList(apollo.survey.SurveyClass.AnswerInfoListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAnswerInfoListMethod(), getCallOptions(), request);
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
     * 问卷列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.survey.SurveyClass.SurveyAllResponse> surveyAll(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSurveyAllMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 问卷提交
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> surveyQuestionCreate(
        apollo.survey.SurveyClass.SurveyQuestionCreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSurveyQuestionCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 答案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.survey.SurveyClass.AnswerInfoListResponse> answerInfoList(
        apollo.survey.SurveyClass.AnswerInfoListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAnswerInfoListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SURVEY_ALL = 0;
  private static final int METHODID_SURVEY_QUESTION_CREATE = 1;
  private static final int METHODID_ANSWER_INFO_LIST = 2;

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
        case METHODID_SURVEY_ALL:
          serviceImpl.surveyAll((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.SurveyAllResponse>) responseObserver);
          break;
        case METHODID_SURVEY_QUESTION_CREATE:
          serviceImpl.surveyQuestionCreate((apollo.survey.SurveyClass.SurveyQuestionCreateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_ANSWER_INFO_LIST:
          serviceImpl.answerInfoList((apollo.survey.SurveyClass.AnswerInfoListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.survey.SurveyClass.AnswerInfoListResponse>) responseObserver);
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
              .addMethod(getSurveyAllMethod())
              .addMethod(getSurveyQuestionCreateMethod())
              .addMethod(getAnswerInfoListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
