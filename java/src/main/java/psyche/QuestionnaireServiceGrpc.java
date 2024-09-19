package psyche;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: psyche/questionnaire.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class QuestionnaireServiceGrpc {

  private QuestionnaireServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.QuestionnaireService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.QuestionnaireListReq,
      psyche.PsyCheQuestionnaireService.QuestionnaireListResponse> getQuestionnaireListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QuestionnaireList",
      requestType = psyche.PsyCheQuestionnaireService.QuestionnaireListReq.class,
      responseType = psyche.PsyCheQuestionnaireService.QuestionnaireListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.QuestionnaireListReq,
      psyche.PsyCheQuestionnaireService.QuestionnaireListResponse> getQuestionnaireListMethod() {
    io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.QuestionnaireListReq, psyche.PsyCheQuestionnaireService.QuestionnaireListResponse> getQuestionnaireListMethod;
    if ((getQuestionnaireListMethod = QuestionnaireServiceGrpc.getQuestionnaireListMethod) == null) {
      synchronized (QuestionnaireServiceGrpc.class) {
        if ((getQuestionnaireListMethod = QuestionnaireServiceGrpc.getQuestionnaireListMethod) == null) {
          QuestionnaireServiceGrpc.getQuestionnaireListMethod = getQuestionnaireListMethod =
              io.grpc.MethodDescriptor.<psyche.PsyCheQuestionnaireService.QuestionnaireListReq, psyche.PsyCheQuestionnaireService.QuestionnaireListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QuestionnaireList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.QuestionnaireListReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.QuestionnaireListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QuestionnaireServiceMethodDescriptorSupplier("QuestionnaireList"))
              .build();
        }
      }
    }
    return getQuestionnaireListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq,
      psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse> getSubmitQuestionnaireMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubmitQuestionnaire",
      requestType = psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq.class,
      responseType = psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq,
      psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse> getSubmitQuestionnaireMethod() {
    io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq, psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse> getSubmitQuestionnaireMethod;
    if ((getSubmitQuestionnaireMethod = QuestionnaireServiceGrpc.getSubmitQuestionnaireMethod) == null) {
      synchronized (QuestionnaireServiceGrpc.class) {
        if ((getSubmitQuestionnaireMethod = QuestionnaireServiceGrpc.getSubmitQuestionnaireMethod) == null) {
          QuestionnaireServiceGrpc.getSubmitQuestionnaireMethod = getSubmitQuestionnaireMethod =
              io.grpc.MethodDescriptor.<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq, psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubmitQuestionnaire"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QuestionnaireServiceMethodDescriptorSupplier("SubmitQuestionnaire"))
              .build();
        }
      }
    }
    return getSubmitQuestionnaireMethod;
  }

  private static volatile io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq,
      psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse> getGetQuestionnaireDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetQuestionnaireDetail",
      requestType = psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq.class,
      responseType = psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq,
      psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse> getGetQuestionnaireDetailMethod() {
    io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq, psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse> getGetQuestionnaireDetailMethod;
    if ((getGetQuestionnaireDetailMethod = QuestionnaireServiceGrpc.getGetQuestionnaireDetailMethod) == null) {
      synchronized (QuestionnaireServiceGrpc.class) {
        if ((getGetQuestionnaireDetailMethod = QuestionnaireServiceGrpc.getGetQuestionnaireDetailMethod) == null) {
          QuestionnaireServiceGrpc.getGetQuestionnaireDetailMethod = getGetQuestionnaireDetailMethod =
              io.grpc.MethodDescriptor.<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq, psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetQuestionnaireDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QuestionnaireServiceMethodDescriptorSupplier("GetQuestionnaireDetail"))
              .build();
        }
      }
    }
    return getGetQuestionnaireDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq,
      psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse> getGetQuestionnaireResultListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetQuestionnaireResultList",
      requestType = psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq.class,
      responseType = psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq,
      psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse> getGetQuestionnaireResultListMethod() {
    io.grpc.MethodDescriptor<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq, psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse> getGetQuestionnaireResultListMethod;
    if ((getGetQuestionnaireResultListMethod = QuestionnaireServiceGrpc.getGetQuestionnaireResultListMethod) == null) {
      synchronized (QuestionnaireServiceGrpc.class) {
        if ((getGetQuestionnaireResultListMethod = QuestionnaireServiceGrpc.getGetQuestionnaireResultListMethod) == null) {
          QuestionnaireServiceGrpc.getGetQuestionnaireResultListMethod = getGetQuestionnaireResultListMethod =
              io.grpc.MethodDescriptor.<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq, psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetQuestionnaireResultList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new QuestionnaireServiceMethodDescriptorSupplier("GetQuestionnaireResultList"))
              .build();
        }
      }
    }
    return getGetQuestionnaireResultListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static QuestionnaireServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QuestionnaireServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QuestionnaireServiceStub>() {
        @java.lang.Override
        public QuestionnaireServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QuestionnaireServiceStub(channel, callOptions);
        }
      };
    return QuestionnaireServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static QuestionnaireServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QuestionnaireServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QuestionnaireServiceBlockingStub>() {
        @java.lang.Override
        public QuestionnaireServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QuestionnaireServiceBlockingStub(channel, callOptions);
        }
      };
    return QuestionnaireServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static QuestionnaireServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<QuestionnaireServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<QuestionnaireServiceFutureStub>() {
        @java.lang.Override
        public QuestionnaireServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new QuestionnaireServiceFutureStub(channel, callOptions);
        }
      };
    return QuestionnaireServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class QuestionnaireServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *获取问题模板
     * </pre>
     */
    public void questionnaireList(psyche.PsyCheQuestionnaireService.QuestionnaireListReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.QuestionnaireListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQuestionnaireListMethod(), responseObserver);
    }

    /**
     * <pre>
     *提交问题
     * </pre>
     */
    public void submitQuestionnaire(psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubmitQuestionnaireMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取检查下问卷填写详情
     * </pre>
     */
    public void getQuestionnaireDetail(psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetQuestionnaireDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取检查下问卷结果
     * </pre>
     */
    public void getQuestionnaireResultList(psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetQuestionnaireResultListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQuestionnaireListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                psyche.PsyCheQuestionnaireService.QuestionnaireListReq,
                psyche.PsyCheQuestionnaireService.QuestionnaireListResponse>(
                  this, METHODID_QUESTIONNAIRE_LIST)))
          .addMethod(
            getSubmitQuestionnaireMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq,
                psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse>(
                  this, METHODID_SUBMIT_QUESTIONNAIRE)))
          .addMethod(
            getGetQuestionnaireDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq,
                psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse>(
                  this, METHODID_GET_QUESTIONNAIRE_DETAIL)))
          .addMethod(
            getGetQuestionnaireResultListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq,
                psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse>(
                  this, METHODID_GET_QUESTIONNAIRE_RESULT_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class QuestionnaireServiceStub extends io.grpc.stub.AbstractAsyncStub<QuestionnaireServiceStub> {
    private QuestionnaireServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QuestionnaireServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QuestionnaireServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取问题模板
     * </pre>
     */
    public void questionnaireList(psyche.PsyCheQuestionnaireService.QuestionnaireListReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.QuestionnaireListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQuestionnaireListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *提交问题
     * </pre>
     */
    public void submitQuestionnaire(psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSubmitQuestionnaireMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取检查下问卷填写详情
     * </pre>
     */
    public void getQuestionnaireDetail(psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetQuestionnaireDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取检查下问卷结果
     * </pre>
     */
    public void getQuestionnaireResultList(psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq request,
        io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetQuestionnaireResultListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class QuestionnaireServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<QuestionnaireServiceBlockingStub> {
    private QuestionnaireServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QuestionnaireServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QuestionnaireServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取问题模板
     * </pre>
     */
    public psyche.PsyCheQuestionnaireService.QuestionnaireListResponse questionnaireList(psyche.PsyCheQuestionnaireService.QuestionnaireListReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQuestionnaireListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *提交问题
     * </pre>
     */
    public psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse submitQuestionnaire(psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSubmitQuestionnaireMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取检查下问卷填写详情
     * </pre>
     */
    public psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse getQuestionnaireDetail(psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetQuestionnaireDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取检查下问卷结果
     * </pre>
     */
    public psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse getQuestionnaireResultList(psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetQuestionnaireResultListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class QuestionnaireServiceFutureStub extends io.grpc.stub.AbstractFutureStub<QuestionnaireServiceFutureStub> {
    private QuestionnaireServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected QuestionnaireServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new QuestionnaireServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *获取问题模板
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<psyche.PsyCheQuestionnaireService.QuestionnaireListResponse> questionnaireList(
        psyche.PsyCheQuestionnaireService.QuestionnaireListReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQuestionnaireListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *提交问题
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse> submitQuestionnaire(
        psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSubmitQuestionnaireMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取检查下问卷填写详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse> getQuestionnaireDetail(
        psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetQuestionnaireDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取检查下问卷结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse> getQuestionnaireResultList(
        psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetQuestionnaireResultListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUESTIONNAIRE_LIST = 0;
  private static final int METHODID_SUBMIT_QUESTIONNAIRE = 1;
  private static final int METHODID_GET_QUESTIONNAIRE_DETAIL = 2;
  private static final int METHODID_GET_QUESTIONNAIRE_RESULT_LIST = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final QuestionnaireServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(QuestionnaireServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUESTIONNAIRE_LIST:
          serviceImpl.questionnaireList((psyche.PsyCheQuestionnaireService.QuestionnaireListReq) request,
              (io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.QuestionnaireListResponse>) responseObserver);
          break;
        case METHODID_SUBMIT_QUESTIONNAIRE:
          serviceImpl.submitQuestionnaire((psyche.PsyCheQuestionnaireService.SubmitQuestionnaireReq) request,
              (io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.SubmitQuestionnaireResponse>) responseObserver);
          break;
        case METHODID_GET_QUESTIONNAIRE_DETAIL:
          serviceImpl.getQuestionnaireDetail((psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailReq) request,
              (io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.GetQuestionnaireDetailResponse>) responseObserver);
          break;
        case METHODID_GET_QUESTIONNAIRE_RESULT_LIST:
          serviceImpl.getQuestionnaireResultList((psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListReq) request,
              (io.grpc.stub.StreamObserver<psyche.PsyCheQuestionnaireService.GetQuestionnaireResultListResponse>) responseObserver);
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

  private static abstract class QuestionnaireServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    QuestionnaireServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return psyche.PsyCheQuestionnaireService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("QuestionnaireService");
    }
  }

  private static final class QuestionnaireServiceFileDescriptorSupplier
      extends QuestionnaireServiceBaseDescriptorSupplier {
    QuestionnaireServiceFileDescriptorSupplier() {}
  }

  private static final class QuestionnaireServiceMethodDescriptorSupplier
      extends QuestionnaireServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    QuestionnaireServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (QuestionnaireServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new QuestionnaireServiceFileDescriptorSupplier())
              .addMethod(getQuestionnaireListMethod())
              .addMethod(getSubmitQuestionnaireMethod())
              .addMethod(getGetQuestionnaireDetailMethod())
              .addMethod(getGetQuestionnaireResultListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
