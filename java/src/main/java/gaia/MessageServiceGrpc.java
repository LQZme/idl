package gaia;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaia/message.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MessageServiceGrpc {

  private MessageServiceGrpc() {}

  public static final String SERVICE_NAME = "gaia.MessageService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaia.Message.SendMsgDTO,
      com.google.protobuf.Empty> getSendMsgMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendMsg",
      requestType = gaia.Message.SendMsgDTO.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Message.SendMsgDTO,
      com.google.protobuf.Empty> getSendMsgMethod() {
    io.grpc.MethodDescriptor<gaia.Message.SendMsgDTO, com.google.protobuf.Empty> getSendMsgMethod;
    if ((getSendMsgMethod = MessageServiceGrpc.getSendMsgMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getSendMsgMethod = MessageServiceGrpc.getSendMsgMethod) == null) {
          MessageServiceGrpc.getSendMsgMethod = getSendMsgMethod =
              io.grpc.MethodDescriptor.<gaia.Message.SendMsgDTO, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendMsg"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.SendMsgDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("SendMsg"))
              .build();
        }
      }
    }
    return getSendMsgMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Message.QueryHistoryMsgReqDTO,
      gaia.Message.PageQueryHistoryMsgResponse> getPageQueryHistoryMsgMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PageQueryHistoryMsg",
      requestType = gaia.Message.QueryHistoryMsgReqDTO.class,
      responseType = gaia.Message.PageQueryHistoryMsgResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Message.QueryHistoryMsgReqDTO,
      gaia.Message.PageQueryHistoryMsgResponse> getPageQueryHistoryMsgMethod() {
    io.grpc.MethodDescriptor<gaia.Message.QueryHistoryMsgReqDTO, gaia.Message.PageQueryHistoryMsgResponse> getPageQueryHistoryMsgMethod;
    if ((getPageQueryHistoryMsgMethod = MessageServiceGrpc.getPageQueryHistoryMsgMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getPageQueryHistoryMsgMethod = MessageServiceGrpc.getPageQueryHistoryMsgMethod) == null) {
          MessageServiceGrpc.getPageQueryHistoryMsgMethod = getPageQueryHistoryMsgMethod =
              io.grpc.MethodDescriptor.<gaia.Message.QueryHistoryMsgReqDTO, gaia.Message.PageQueryHistoryMsgResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PageQueryHistoryMsg"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.QueryHistoryMsgReqDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.PageQueryHistoryMsgResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("PageQueryHistoryMsg"))
              .build();
        }
      }
    }
    return getPageQueryHistoryMsgMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Message.QueryMsgByOrderCodeReqDTO,
      gaia.Message.QueryMsgByOrderCodeResDTO> getQueryMsgByConsultationOrderCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryMsgByConsultationOrderCode",
      requestType = gaia.Message.QueryMsgByOrderCodeReqDTO.class,
      responseType = gaia.Message.QueryMsgByOrderCodeResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Message.QueryMsgByOrderCodeReqDTO,
      gaia.Message.QueryMsgByOrderCodeResDTO> getQueryMsgByConsultationOrderCodeMethod() {
    io.grpc.MethodDescriptor<gaia.Message.QueryMsgByOrderCodeReqDTO, gaia.Message.QueryMsgByOrderCodeResDTO> getQueryMsgByConsultationOrderCodeMethod;
    if ((getQueryMsgByConsultationOrderCodeMethod = MessageServiceGrpc.getQueryMsgByConsultationOrderCodeMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getQueryMsgByConsultationOrderCodeMethod = MessageServiceGrpc.getQueryMsgByConsultationOrderCodeMethod) == null) {
          MessageServiceGrpc.getQueryMsgByConsultationOrderCodeMethod = getQueryMsgByConsultationOrderCodeMethod =
              io.grpc.MethodDescriptor.<gaia.Message.QueryMsgByOrderCodeReqDTO, gaia.Message.QueryMsgByOrderCodeResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryMsgByConsultationOrderCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.QueryMsgByOrderCodeReqDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.QueryMsgByOrderCodeResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("QueryMsgByConsultationOrderCode"))
              .build();
        }
      }
    }
    return getQueryMsgByConsultationOrderCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Message.MarkMsgDTO,
      gaia.Message.MarkMsgResDTO> getMarkMsgMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MarkMsg",
      requestType = gaia.Message.MarkMsgDTO.class,
      responseType = gaia.Message.MarkMsgResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Message.MarkMsgDTO,
      gaia.Message.MarkMsgResDTO> getMarkMsgMethod() {
    io.grpc.MethodDescriptor<gaia.Message.MarkMsgDTO, gaia.Message.MarkMsgResDTO> getMarkMsgMethod;
    if ((getMarkMsgMethod = MessageServiceGrpc.getMarkMsgMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getMarkMsgMethod = MessageServiceGrpc.getMarkMsgMethod) == null) {
          MessageServiceGrpc.getMarkMsgMethod = getMarkMsgMethod =
              io.grpc.MethodDescriptor.<gaia.Message.MarkMsgDTO, gaia.Message.MarkMsgResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MarkMsg"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.MarkMsgDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.MarkMsgResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("MarkMsg"))
              .build();
        }
      }
    }
    return getMarkMsgMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Message.QueryHistoryMsgReqDTO,
      com.google.protobuf.Int64Value> getSearchMessageCountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SearchMessageCount",
      requestType = gaia.Message.QueryHistoryMsgReqDTO.class,
      responseType = com.google.protobuf.Int64Value.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Message.QueryHistoryMsgReqDTO,
      com.google.protobuf.Int64Value> getSearchMessageCountMethod() {
    io.grpc.MethodDescriptor<gaia.Message.QueryHistoryMsgReqDTO, com.google.protobuf.Int64Value> getSearchMessageCountMethod;
    if ((getSearchMessageCountMethod = MessageServiceGrpc.getSearchMessageCountMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getSearchMessageCountMethod = MessageServiceGrpc.getSearchMessageCountMethod) == null) {
          MessageServiceGrpc.getSearchMessageCountMethod = getSearchMessageCountMethod =
              io.grpc.MethodDescriptor.<gaia.Message.QueryHistoryMsgReqDTO, com.google.protobuf.Int64Value>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SearchMessageCount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Message.QueryHistoryMsgReqDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Int64Value.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("SearchMessageCount"))
              .build();
        }
      }
    }
    return getSearchMessageCountMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MessageServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MessageServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MessageServiceStub>() {
        @java.lang.Override
        public MessageServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MessageServiceStub(channel, callOptions);
        }
      };
    return MessageServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MessageServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MessageServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MessageServiceBlockingStub>() {
        @java.lang.Override
        public MessageServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MessageServiceBlockingStub(channel, callOptions);
        }
      };
    return MessageServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MessageServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MessageServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MessageServiceFutureStub>() {
        @java.lang.Override
        public MessageServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MessageServiceFutureStub(channel, callOptions);
        }
      };
    return MessageServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MessageServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 发送消息
     * </pre>
     */
    public void sendMsg(gaia.Message.SendMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendMsgMethod(), responseObserver);
    }

    /**
     * <pre>
     * 分页查询回话中的历史消息, 消息倒叙返回，仅返回指定参数中的最近20条
     * </pre>
     */
    public void pageQueryHistoryMsg(gaia.Message.QueryHistoryMsgReqDTO request,
        io.grpc.stub.StreamObserver<gaia.Message.PageQueryHistoryMsgResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPageQueryHistoryMsgMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据问诊单查询历史消息--患者角度
     * </pre>
     */
    public void queryMsgByConsultationOrderCode(gaia.Message.QueryMsgByOrderCodeReqDTO request,
        io.grpc.stub.StreamObserver<gaia.Message.QueryMsgByOrderCodeResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryMsgByConsultationOrderCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 标记消息操作
     * </pre>
     */
    public void markMsg(gaia.Message.MarkMsgDTO request,
        io.grpc.stub.StreamObserver<gaia.Message.MarkMsgResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMarkMsgMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询历史消息数量
     * </pre>
     */
    public void searchMessageCount(gaia.Message.QueryHistoryMsgReqDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Int64Value> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMessageCountMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSendMsgMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Message.SendMsgDTO,
                com.google.protobuf.Empty>(
                  this, METHODID_SEND_MSG)))
          .addMethod(
            getPageQueryHistoryMsgMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Message.QueryHistoryMsgReqDTO,
                gaia.Message.PageQueryHistoryMsgResponse>(
                  this, METHODID_PAGE_QUERY_HISTORY_MSG)))
          .addMethod(
            getQueryMsgByConsultationOrderCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Message.QueryMsgByOrderCodeReqDTO,
                gaia.Message.QueryMsgByOrderCodeResDTO>(
                  this, METHODID_QUERY_MSG_BY_CONSULTATION_ORDER_CODE)))
          .addMethod(
            getMarkMsgMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Message.MarkMsgDTO,
                gaia.Message.MarkMsgResDTO>(
                  this, METHODID_MARK_MSG)))
          .addMethod(
            getSearchMessageCountMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Message.QueryHistoryMsgReqDTO,
                com.google.protobuf.Int64Value>(
                  this, METHODID_SEARCH_MESSAGE_COUNT)))
          .build();
    }
  }

  /**
   */
  public static final class MessageServiceStub extends io.grpc.stub.AbstractAsyncStub<MessageServiceStub> {
    private MessageServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MessageServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MessageServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 发送消息
     * </pre>
     */
    public void sendMsg(gaia.Message.SendMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendMsgMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 分页查询回话中的历史消息, 消息倒叙返回，仅返回指定参数中的最近20条
     * </pre>
     */
    public void pageQueryHistoryMsg(gaia.Message.QueryHistoryMsgReqDTO request,
        io.grpc.stub.StreamObserver<gaia.Message.PageQueryHistoryMsgResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPageQueryHistoryMsgMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据问诊单查询历史消息--患者角度
     * </pre>
     */
    public void queryMsgByConsultationOrderCode(gaia.Message.QueryMsgByOrderCodeReqDTO request,
        io.grpc.stub.StreamObserver<gaia.Message.QueryMsgByOrderCodeResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryMsgByConsultationOrderCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 标记消息操作
     * </pre>
     */
    public void markMsg(gaia.Message.MarkMsgDTO request,
        io.grpc.stub.StreamObserver<gaia.Message.MarkMsgResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMarkMsgMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询历史消息数量
     * </pre>
     */
    public void searchMessageCount(gaia.Message.QueryHistoryMsgReqDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Int64Value> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMessageCountMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MessageServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MessageServiceBlockingStub> {
    private MessageServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MessageServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MessageServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 发送消息
     * </pre>
     */
    public com.google.protobuf.Empty sendMsg(gaia.Message.SendMsgDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendMsgMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 分页查询回话中的历史消息, 消息倒叙返回，仅返回指定参数中的最近20条
     * </pre>
     */
    public gaia.Message.PageQueryHistoryMsgResponse pageQueryHistoryMsg(gaia.Message.QueryHistoryMsgReqDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPageQueryHistoryMsgMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据问诊单查询历史消息--患者角度
     * </pre>
     */
    public gaia.Message.QueryMsgByOrderCodeResDTO queryMsgByConsultationOrderCode(gaia.Message.QueryMsgByOrderCodeReqDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryMsgByConsultationOrderCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 标记消息操作
     * </pre>
     */
    public gaia.Message.MarkMsgResDTO markMsg(gaia.Message.MarkMsgDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMarkMsgMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询历史消息数量
     * </pre>
     */
    public com.google.protobuf.Int64Value searchMessageCount(gaia.Message.QueryHistoryMsgReqDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMessageCountMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MessageServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MessageServiceFutureStub> {
    private MessageServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MessageServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MessageServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 发送消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> sendMsg(
        gaia.Message.SendMsgDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendMsgMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 分页查询回话中的历史消息, 消息倒叙返回，仅返回指定参数中的最近20条
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Message.PageQueryHistoryMsgResponse> pageQueryHistoryMsg(
        gaia.Message.QueryHistoryMsgReqDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPageQueryHistoryMsgMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据问诊单查询历史消息--患者角度
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Message.QueryMsgByOrderCodeResDTO> queryMsgByConsultationOrderCode(
        gaia.Message.QueryMsgByOrderCodeReqDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryMsgByConsultationOrderCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 标记消息操作
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Message.MarkMsgResDTO> markMsg(
        gaia.Message.MarkMsgDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMarkMsgMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询历史消息数量
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Int64Value> searchMessageCount(
        gaia.Message.QueryHistoryMsgReqDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMessageCountMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SEND_MSG = 0;
  private static final int METHODID_PAGE_QUERY_HISTORY_MSG = 1;
  private static final int METHODID_QUERY_MSG_BY_CONSULTATION_ORDER_CODE = 2;
  private static final int METHODID_MARK_MSG = 3;
  private static final int METHODID_SEARCH_MESSAGE_COUNT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MessageServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MessageServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SEND_MSG:
          serviceImpl.sendMsg((gaia.Message.SendMsgDTO) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_PAGE_QUERY_HISTORY_MSG:
          serviceImpl.pageQueryHistoryMsg((gaia.Message.QueryHistoryMsgReqDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Message.PageQueryHistoryMsgResponse>) responseObserver);
          break;
        case METHODID_QUERY_MSG_BY_CONSULTATION_ORDER_CODE:
          serviceImpl.queryMsgByConsultationOrderCode((gaia.Message.QueryMsgByOrderCodeReqDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Message.QueryMsgByOrderCodeResDTO>) responseObserver);
          break;
        case METHODID_MARK_MSG:
          serviceImpl.markMsg((gaia.Message.MarkMsgDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Message.MarkMsgResDTO>) responseObserver);
          break;
        case METHODID_SEARCH_MESSAGE_COUNT:
          serviceImpl.searchMessageCount((gaia.Message.QueryHistoryMsgReqDTO) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Int64Value>) responseObserver);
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

  private static abstract class MessageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MessageServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaia.Message.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MessageService");
    }
  }

  private static final class MessageServiceFileDescriptorSupplier
      extends MessageServiceBaseDescriptorSupplier {
    MessageServiceFileDescriptorSupplier() {}
  }

  private static final class MessageServiceMethodDescriptorSupplier
      extends MessageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MessageServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MessageServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MessageServiceFileDescriptorSupplier())
              .addMethod(getSendMsgMethod())
              .addMethod(getPageQueryHistoryMsgMethod())
              .addMethod(getQueryMsgByConsultationOrderCodeMethod())
              .addMethod(getMarkMsgMethod())
              .addMethod(getSearchMessageCountMethod())
              .build();
        }
      }
    }
    return result;
  }
}
