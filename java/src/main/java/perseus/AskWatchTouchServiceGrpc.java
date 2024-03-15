package perseus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 问、望、触 问卷相关service
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: perseus/AskWatchTouch.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AskWatchTouchServiceGrpc {

  private AskWatchTouchServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.AskWatchTouchService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryInquiryAnswerRequest,
      perseus.AskWatchTouch.QueryInquiryAnswerResponse> getQueryInquiryAnswerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryInquiryAnswer",
      requestType = perseus.AskWatchTouch.QueryInquiryAnswerRequest.class,
      responseType = perseus.AskWatchTouch.QueryInquiryAnswerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryInquiryAnswerRequest,
      perseus.AskWatchTouch.QueryInquiryAnswerResponse> getQueryInquiryAnswerMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryInquiryAnswerRequest, perseus.AskWatchTouch.QueryInquiryAnswerResponse> getQueryInquiryAnswerMethod;
    if ((getQueryInquiryAnswerMethod = AskWatchTouchServiceGrpc.getQueryInquiryAnswerMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getQueryInquiryAnswerMethod = AskWatchTouchServiceGrpc.getQueryInquiryAnswerMethod) == null) {
          AskWatchTouchServiceGrpc.getQueryInquiryAnswerMethod = getQueryInquiryAnswerMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.QueryInquiryAnswerRequest, perseus.AskWatchTouch.QueryInquiryAnswerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryInquiryAnswer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryInquiryAnswerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryInquiryAnswerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("QueryInquiryAnswer"))
              .build();
        }
      }
    }
    return getQueryInquiryAnswerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveInquiryAnswerRequest,
      perseus.AskWatchTouch.SaveInquiryAnswerResponse> getSaveInquiryAnswerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveInquiryAnswer",
      requestType = perseus.AskWatchTouch.SaveInquiryAnswerRequest.class,
      responseType = perseus.AskWatchTouch.SaveInquiryAnswerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveInquiryAnswerRequest,
      perseus.AskWatchTouch.SaveInquiryAnswerResponse> getSaveInquiryAnswerMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveInquiryAnswerRequest, perseus.AskWatchTouch.SaveInquiryAnswerResponse> getSaveInquiryAnswerMethod;
    if ((getSaveInquiryAnswerMethod = AskWatchTouchServiceGrpc.getSaveInquiryAnswerMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getSaveInquiryAnswerMethod = AskWatchTouchServiceGrpc.getSaveInquiryAnswerMethod) == null) {
          AskWatchTouchServiceGrpc.getSaveInquiryAnswerMethod = getSaveInquiryAnswerMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.SaveInquiryAnswerRequest, perseus.AskWatchTouch.SaveInquiryAnswerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveInquiryAnswer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.SaveInquiryAnswerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.SaveInquiryAnswerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("SaveInquiryAnswer"))
              .build();
        }
      }
    }
    return getSaveInquiryAnswerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryInfraredReportRequest,
      perseus.AskWatchTouch.QueryInfraredReportResponse> getQueryInfraredReportMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryInfraredReport",
      requestType = perseus.AskWatchTouch.QueryInfraredReportRequest.class,
      responseType = perseus.AskWatchTouch.QueryInfraredReportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryInfraredReportRequest,
      perseus.AskWatchTouch.QueryInfraredReportResponse> getQueryInfraredReportMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryInfraredReportRequest, perseus.AskWatchTouch.QueryInfraredReportResponse> getQueryInfraredReportMethod;
    if ((getQueryInfraredReportMethod = AskWatchTouchServiceGrpc.getQueryInfraredReportMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getQueryInfraredReportMethod = AskWatchTouchServiceGrpc.getQueryInfraredReportMethod) == null) {
          AskWatchTouchServiceGrpc.getQueryInfraredReportMethod = getQueryInfraredReportMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.QueryInfraredReportRequest, perseus.AskWatchTouch.QueryInfraredReportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryInfraredReport"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryInfraredReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryInfraredReportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("QueryInfraredReport"))
              .build();
        }
      }
    }
    return getQueryInfraredReportMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryWatchAnswerRequest,
      perseus.AskWatchTouch.QueryWatchAnswerResponse> getQueryWatchAnswerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryWatchAnswer",
      requestType = perseus.AskWatchTouch.QueryWatchAnswerRequest.class,
      responseType = perseus.AskWatchTouch.QueryWatchAnswerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryWatchAnswerRequest,
      perseus.AskWatchTouch.QueryWatchAnswerResponse> getQueryWatchAnswerMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryWatchAnswerRequest, perseus.AskWatchTouch.QueryWatchAnswerResponse> getQueryWatchAnswerMethod;
    if ((getQueryWatchAnswerMethod = AskWatchTouchServiceGrpc.getQueryWatchAnswerMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getQueryWatchAnswerMethod = AskWatchTouchServiceGrpc.getQueryWatchAnswerMethod) == null) {
          AskWatchTouchServiceGrpc.getQueryWatchAnswerMethod = getQueryWatchAnswerMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.QueryWatchAnswerRequest, perseus.AskWatchTouch.QueryWatchAnswerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryWatchAnswer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryWatchAnswerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryWatchAnswerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("QueryWatchAnswer"))
              .build();
        }
      }
    }
    return getQueryWatchAnswerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveWatchRequest,
      perseus.AskWatchTouch.SaveWatchResponse> getSaveWatchResultMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveWatchResult",
      requestType = perseus.AskWatchTouch.SaveWatchRequest.class,
      responseType = perseus.AskWatchTouch.SaveWatchResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveWatchRequest,
      perseus.AskWatchTouch.SaveWatchResponse> getSaveWatchResultMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveWatchRequest, perseus.AskWatchTouch.SaveWatchResponse> getSaveWatchResultMethod;
    if ((getSaveWatchResultMethod = AskWatchTouchServiceGrpc.getSaveWatchResultMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getSaveWatchResultMethod = AskWatchTouchServiceGrpc.getSaveWatchResultMethod) == null) {
          AskWatchTouchServiceGrpc.getSaveWatchResultMethod = getSaveWatchResultMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.SaveWatchRequest, perseus.AskWatchTouch.SaveWatchResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveWatchResult"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.SaveWatchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.SaveWatchResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("SaveWatchResult"))
              .build();
        }
      }
    }
    return getSaveWatchResultMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest,
      perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse> getQueryTouchAnswerFromAiMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTouchAnswerFromAi",
      requestType = perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest.class,
      responseType = perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest,
      perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse> getQueryTouchAnswerFromAiMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest, perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse> getQueryTouchAnswerFromAiMethod;
    if ((getQueryTouchAnswerFromAiMethod = AskWatchTouchServiceGrpc.getQueryTouchAnswerFromAiMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getQueryTouchAnswerFromAiMethod = AskWatchTouchServiceGrpc.getQueryTouchAnswerFromAiMethod) == null) {
          AskWatchTouchServiceGrpc.getQueryTouchAnswerFromAiMethod = getQueryTouchAnswerFromAiMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest, perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTouchAnswerFromAi"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("QueryTouchAnswerFromAi"))
              .build();
        }
      }
    }
    return getQueryTouchAnswerFromAiMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest,
      perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse> getQueryTouchAnswerFormUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTouchAnswerFormUser",
      requestType = perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest.class,
      responseType = perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest,
      perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse> getQueryTouchAnswerFormUserMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest, perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse> getQueryTouchAnswerFormUserMethod;
    if ((getQueryTouchAnswerFormUserMethod = AskWatchTouchServiceGrpc.getQueryTouchAnswerFormUserMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getQueryTouchAnswerFormUserMethod = AskWatchTouchServiceGrpc.getQueryTouchAnswerFormUserMethod) == null) {
          AskWatchTouchServiceGrpc.getQueryTouchAnswerFormUserMethod = getQueryTouchAnswerFormUserMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest, perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTouchAnswerFormUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("QueryTouchAnswerFormUser"))
              .build();
        }
      }
    }
    return getQueryTouchAnswerFormUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveTouchAnswerRequest,
      perseus.AskWatchTouch.SaveTouchAnswerResponse> getSaveTouchAnswerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveTouchAnswer",
      requestType = perseus.AskWatchTouch.SaveTouchAnswerRequest.class,
      responseType = perseus.AskWatchTouch.SaveTouchAnswerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveTouchAnswerRequest,
      perseus.AskWatchTouch.SaveTouchAnswerResponse> getSaveTouchAnswerMethod() {
    io.grpc.MethodDescriptor<perseus.AskWatchTouch.SaveTouchAnswerRequest, perseus.AskWatchTouch.SaveTouchAnswerResponse> getSaveTouchAnswerMethod;
    if ((getSaveTouchAnswerMethod = AskWatchTouchServiceGrpc.getSaveTouchAnswerMethod) == null) {
      synchronized (AskWatchTouchServiceGrpc.class) {
        if ((getSaveTouchAnswerMethod = AskWatchTouchServiceGrpc.getSaveTouchAnswerMethod) == null) {
          AskWatchTouchServiceGrpc.getSaveTouchAnswerMethod = getSaveTouchAnswerMethod =
              io.grpc.MethodDescriptor.<perseus.AskWatchTouch.SaveTouchAnswerRequest, perseus.AskWatchTouch.SaveTouchAnswerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveTouchAnswer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.SaveTouchAnswerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.AskWatchTouch.SaveTouchAnswerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AskWatchTouchServiceMethodDescriptorSupplier("SaveTouchAnswer"))
              .build();
        }
      }
    }
    return getSaveTouchAnswerMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AskWatchTouchServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AskWatchTouchServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AskWatchTouchServiceStub>() {
        @java.lang.Override
        public AskWatchTouchServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AskWatchTouchServiceStub(channel, callOptions);
        }
      };
    return AskWatchTouchServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AskWatchTouchServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AskWatchTouchServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AskWatchTouchServiceBlockingStub>() {
        @java.lang.Override
        public AskWatchTouchServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AskWatchTouchServiceBlockingStub(channel, callOptions);
        }
      };
    return AskWatchTouchServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AskWatchTouchServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AskWatchTouchServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AskWatchTouchServiceFutureStub>() {
        @java.lang.Override
        public AskWatchTouchServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AskWatchTouchServiceFutureStub(channel, callOptions);
        }
      };
    return AskWatchTouchServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 问、望、触 问卷相关service
   * </pre>
   */
  public static abstract class AskWatchTouchServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取问诊问卷答案内容
     * </pre>
     */
    public void queryInquiryAnswer(perseus.AskWatchTouch.QueryInquiryAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryInquiryAnswerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryInquiryAnswerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 保存问诊问卷结果
     * </pre>
     */
    public void saveInquiryAnswer(perseus.AskWatchTouch.SaveInquiryAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveInquiryAnswerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveInquiryAnswerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取红外报告检查情况
     * </pre>
     */
    public void queryInfraredReport(perseus.AskWatchTouch.QueryInfraredReportRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryInfraredReportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryInfraredReportMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取望诊结果
     * </pre>
     */
    public void queryWatchAnswer(perseus.AskWatchTouch.QueryWatchAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryWatchAnswerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryWatchAnswerMethod(), responseObserver);
    }

    /**
     * <pre>
     * 保存望诊结果
     * </pre>
     */
    public void saveWatchResult(perseus.AskWatchTouch.SaveWatchRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveWatchResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveWatchResultMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取算法推荐的触诊问卷结果
     * </pre>
     */
    public void queryTouchAnswerFromAi(perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTouchAnswerFromAiMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取触诊问卷结果
     * </pre>
     */
    public void queryTouchAnswerFormUser(perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTouchAnswerFormUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * 保存触诊问卷结果
     * </pre>
     */
    public void saveTouchAnswer(perseus.AskWatchTouch.SaveTouchAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveTouchAnswerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveTouchAnswerMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryInquiryAnswerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.QueryInquiryAnswerRequest,
                perseus.AskWatchTouch.QueryInquiryAnswerResponse>(
                  this, METHODID_QUERY_INQUIRY_ANSWER)))
          .addMethod(
            getSaveInquiryAnswerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.SaveInquiryAnswerRequest,
                perseus.AskWatchTouch.SaveInquiryAnswerResponse>(
                  this, METHODID_SAVE_INQUIRY_ANSWER)))
          .addMethod(
            getQueryInfraredReportMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.QueryInfraredReportRequest,
                perseus.AskWatchTouch.QueryInfraredReportResponse>(
                  this, METHODID_QUERY_INFRARED_REPORT)))
          .addMethod(
            getQueryWatchAnswerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.QueryWatchAnswerRequest,
                perseus.AskWatchTouch.QueryWatchAnswerResponse>(
                  this, METHODID_QUERY_WATCH_ANSWER)))
          .addMethod(
            getSaveWatchResultMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.SaveWatchRequest,
                perseus.AskWatchTouch.SaveWatchResponse>(
                  this, METHODID_SAVE_WATCH_RESULT)))
          .addMethod(
            getQueryTouchAnswerFromAiMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest,
                perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse>(
                  this, METHODID_QUERY_TOUCH_ANSWER_FROM_AI)))
          .addMethod(
            getQueryTouchAnswerFormUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest,
                perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse>(
                  this, METHODID_QUERY_TOUCH_ANSWER_FORM_USER)))
          .addMethod(
            getSaveTouchAnswerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.AskWatchTouch.SaveTouchAnswerRequest,
                perseus.AskWatchTouch.SaveTouchAnswerResponse>(
                  this, METHODID_SAVE_TOUCH_ANSWER)))
          .build();
    }
  }

  /**
   * <pre>
   * 问、望、触 问卷相关service
   * </pre>
   */
  public static final class AskWatchTouchServiceStub extends io.grpc.stub.AbstractAsyncStub<AskWatchTouchServiceStub> {
    private AskWatchTouchServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AskWatchTouchServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AskWatchTouchServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取问诊问卷答案内容
     * </pre>
     */
    public void queryInquiryAnswer(perseus.AskWatchTouch.QueryInquiryAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryInquiryAnswerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryInquiryAnswerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 保存问诊问卷结果
     * </pre>
     */
    public void saveInquiryAnswer(perseus.AskWatchTouch.SaveInquiryAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveInquiryAnswerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveInquiryAnswerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取红外报告检查情况
     * </pre>
     */
    public void queryInfraredReport(perseus.AskWatchTouch.QueryInfraredReportRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryInfraredReportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryInfraredReportMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取望诊结果
     * </pre>
     */
    public void queryWatchAnswer(perseus.AskWatchTouch.QueryWatchAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryWatchAnswerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryWatchAnswerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 保存望诊结果
     * </pre>
     */
    public void saveWatchResult(perseus.AskWatchTouch.SaveWatchRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveWatchResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveWatchResultMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取算法推荐的触诊问卷结果
     * </pre>
     */
    public void queryTouchAnswerFromAi(perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTouchAnswerFromAiMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取触诊问卷结果
     * </pre>
     */
    public void queryTouchAnswerFormUser(perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTouchAnswerFormUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 保存触诊问卷结果
     * </pre>
     */
    public void saveTouchAnswer(perseus.AskWatchTouch.SaveTouchAnswerRequest request,
        io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveTouchAnswerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveTouchAnswerMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 问、望、触 问卷相关service
   * </pre>
   */
  public static final class AskWatchTouchServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AskWatchTouchServiceBlockingStub> {
    private AskWatchTouchServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AskWatchTouchServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AskWatchTouchServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取问诊问卷答案内容
     * </pre>
     */
    public perseus.AskWatchTouch.QueryInquiryAnswerResponse queryInquiryAnswer(perseus.AskWatchTouch.QueryInquiryAnswerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryInquiryAnswerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 保存问诊问卷结果
     * </pre>
     */
    public perseus.AskWatchTouch.SaveInquiryAnswerResponse saveInquiryAnswer(perseus.AskWatchTouch.SaveInquiryAnswerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveInquiryAnswerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取红外报告检查情况
     * </pre>
     */
    public perseus.AskWatchTouch.QueryInfraredReportResponse queryInfraredReport(perseus.AskWatchTouch.QueryInfraredReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryInfraredReportMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取望诊结果
     * </pre>
     */
    public perseus.AskWatchTouch.QueryWatchAnswerResponse queryWatchAnswer(perseus.AskWatchTouch.QueryWatchAnswerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryWatchAnswerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 保存望诊结果
     * </pre>
     */
    public perseus.AskWatchTouch.SaveWatchResponse saveWatchResult(perseus.AskWatchTouch.SaveWatchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveWatchResultMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取算法推荐的触诊问卷结果
     * </pre>
     */
    public perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse queryTouchAnswerFromAi(perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTouchAnswerFromAiMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取触诊问卷结果
     * </pre>
     */
    public perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse queryTouchAnswerFormUser(perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTouchAnswerFormUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 保存触诊问卷结果
     * </pre>
     */
    public perseus.AskWatchTouch.SaveTouchAnswerResponse saveTouchAnswer(perseus.AskWatchTouch.SaveTouchAnswerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveTouchAnswerMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 问、望、触 问卷相关service
   * </pre>
   */
  public static final class AskWatchTouchServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AskWatchTouchServiceFutureStub> {
    private AskWatchTouchServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AskWatchTouchServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AskWatchTouchServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取问诊问卷答案内容
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.QueryInquiryAnswerResponse> queryInquiryAnswer(
        perseus.AskWatchTouch.QueryInquiryAnswerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryInquiryAnswerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 保存问诊问卷结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.SaveInquiryAnswerResponse> saveInquiryAnswer(
        perseus.AskWatchTouch.SaveInquiryAnswerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveInquiryAnswerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取红外报告检查情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.QueryInfraredReportResponse> queryInfraredReport(
        perseus.AskWatchTouch.QueryInfraredReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryInfraredReportMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取望诊结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.QueryWatchAnswerResponse> queryWatchAnswer(
        perseus.AskWatchTouch.QueryWatchAnswerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryWatchAnswerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 保存望诊结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.SaveWatchResponse> saveWatchResult(
        perseus.AskWatchTouch.SaveWatchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveWatchResultMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取算法推荐的触诊问卷结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse> queryTouchAnswerFromAi(
        perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTouchAnswerFromAiMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取触诊问卷结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse> queryTouchAnswerFormUser(
        perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTouchAnswerFormUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 保存触诊问卷结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.AskWatchTouch.SaveTouchAnswerResponse> saveTouchAnswer(
        perseus.AskWatchTouch.SaveTouchAnswerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveTouchAnswerMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_INQUIRY_ANSWER = 0;
  private static final int METHODID_SAVE_INQUIRY_ANSWER = 1;
  private static final int METHODID_QUERY_INFRARED_REPORT = 2;
  private static final int METHODID_QUERY_WATCH_ANSWER = 3;
  private static final int METHODID_SAVE_WATCH_RESULT = 4;
  private static final int METHODID_QUERY_TOUCH_ANSWER_FROM_AI = 5;
  private static final int METHODID_QUERY_TOUCH_ANSWER_FORM_USER = 6;
  private static final int METHODID_SAVE_TOUCH_ANSWER = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AskWatchTouchServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AskWatchTouchServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_INQUIRY_ANSWER:
          serviceImpl.queryInquiryAnswer((perseus.AskWatchTouch.QueryInquiryAnswerRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryInquiryAnswerResponse>) responseObserver);
          break;
        case METHODID_SAVE_INQUIRY_ANSWER:
          serviceImpl.saveInquiryAnswer((perseus.AskWatchTouch.SaveInquiryAnswerRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveInquiryAnswerResponse>) responseObserver);
          break;
        case METHODID_QUERY_INFRARED_REPORT:
          serviceImpl.queryInfraredReport((perseus.AskWatchTouch.QueryInfraredReportRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryInfraredReportResponse>) responseObserver);
          break;
        case METHODID_QUERY_WATCH_ANSWER:
          serviceImpl.queryWatchAnswer((perseus.AskWatchTouch.QueryWatchAnswerRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryWatchAnswerResponse>) responseObserver);
          break;
        case METHODID_SAVE_WATCH_RESULT:
          serviceImpl.saveWatchResult((perseus.AskWatchTouch.SaveWatchRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveWatchResponse>) responseObserver);
          break;
        case METHODID_QUERY_TOUCH_ANSWER_FROM_AI:
          serviceImpl.queryTouchAnswerFromAi((perseus.AskWatchTouch.QueryTouchAnswerFromAiRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryTouchAnswerFromAiResponse>) responseObserver);
          break;
        case METHODID_QUERY_TOUCH_ANSWER_FORM_USER:
          serviceImpl.queryTouchAnswerFormUser((perseus.AskWatchTouch.QueryTouchAnswerFormUserRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.QueryTouchAnswerFormUserResponse>) responseObserver);
          break;
        case METHODID_SAVE_TOUCH_ANSWER:
          serviceImpl.saveTouchAnswer((perseus.AskWatchTouch.SaveTouchAnswerRequest) request,
              (io.grpc.stub.StreamObserver<perseus.AskWatchTouch.SaveTouchAnswerResponse>) responseObserver);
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

  private static abstract class AskWatchTouchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AskWatchTouchServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return perseus.AskWatchTouch.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AskWatchTouchService");
    }
  }

  private static final class AskWatchTouchServiceFileDescriptorSupplier
      extends AskWatchTouchServiceBaseDescriptorSupplier {
    AskWatchTouchServiceFileDescriptorSupplier() {}
  }

  private static final class AskWatchTouchServiceMethodDescriptorSupplier
      extends AskWatchTouchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AskWatchTouchServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AskWatchTouchServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AskWatchTouchServiceFileDescriptorSupplier())
              .addMethod(getQueryInquiryAnswerMethod())
              .addMethod(getSaveInquiryAnswerMethod())
              .addMethod(getQueryInfraredReportMethod())
              .addMethod(getQueryWatchAnswerMethod())
              .addMethod(getSaveWatchResultMethod())
              .addMethod(getQueryTouchAnswerFromAiMethod())
              .addMethod(getQueryTouchAnswerFormUserMethod())
              .addMethod(getSaveTouchAnswerMethod())
              .build();
        }
      }
    }
    return result;
  }
}
