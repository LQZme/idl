package gaia;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaia/wechat_subscribe_msg.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class WeChatSubscribeMsgServiceGrpc {

  private WeChatSubscribeMsgServiceGrpc() {}

  public static final String SERVICE_NAME = "gaia.WeChatSubscribeMsgService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendMsgDTO,
      com.google.protobuf.BoolValue> getSendMsgMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendMsg",
      requestType = gaia.WeChatSubscribeMsg.WeChatSendMsgDTO.class,
      responseType = com.google.protobuf.BoolValue.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendMsgDTO,
      com.google.protobuf.BoolValue> getSendMsgMethod() {
    io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendMsgDTO, com.google.protobuf.BoolValue> getSendMsgMethod;
    if ((getSendMsgMethod = WeChatSubscribeMsgServiceGrpc.getSendMsgMethod) == null) {
      synchronized (WeChatSubscribeMsgServiceGrpc.class) {
        if ((getSendMsgMethod = WeChatSubscribeMsgServiceGrpc.getSendMsgMethod) == null) {
          WeChatSubscribeMsgServiceGrpc.getSendMsgMethod = getSendMsgMethod =
              io.grpc.MethodDescriptor.<gaia.WeChatSubscribeMsg.WeChatSendMsgDTO, com.google.protobuf.BoolValue>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendMsg"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.WeChatSubscribeMsg.WeChatSendMsgDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.BoolValue.getDefaultInstance()))
              .setSchemaDescriptor(new WeChatSubscribeMsgServiceMethodDescriptorSupplier("SendMsg"))
              .build();
        }
      }
    }
    return getSendMsgMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO,
      com.google.protobuf.BoolValue> getSendInquiryReminderMsgMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendInquiryReminderMsg",
      requestType = gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO.class,
      responseType = com.google.protobuf.BoolValue.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO,
      com.google.protobuf.BoolValue> getSendInquiryReminderMsgMethod() {
    io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO, com.google.protobuf.BoolValue> getSendInquiryReminderMsgMethod;
    if ((getSendInquiryReminderMsgMethod = WeChatSubscribeMsgServiceGrpc.getSendInquiryReminderMsgMethod) == null) {
      synchronized (WeChatSubscribeMsgServiceGrpc.class) {
        if ((getSendInquiryReminderMsgMethod = WeChatSubscribeMsgServiceGrpc.getSendInquiryReminderMsgMethod) == null) {
          WeChatSubscribeMsgServiceGrpc.getSendInquiryReminderMsgMethod = getSendInquiryReminderMsgMethod =
              io.grpc.MethodDescriptor.<gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO, com.google.protobuf.BoolValue>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendInquiryReminderMsg"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.BoolValue.getDefaultInstance()))
              .setSchemaDescriptor(new WeChatSubscribeMsgServiceMethodDescriptorSupplier("SendInquiryReminderMsg"))
              .build();
        }
      }
    }
    return getSendInquiryReminderMsgMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO,
      com.google.protobuf.BoolValue> getSendPrescriptionReminderMsgMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendPrescriptionReminderMsg",
      requestType = gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO.class,
      responseType = com.google.protobuf.BoolValue.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO,
      com.google.protobuf.BoolValue> getSendPrescriptionReminderMsgMethod() {
    io.grpc.MethodDescriptor<gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO, com.google.protobuf.BoolValue> getSendPrescriptionReminderMsgMethod;
    if ((getSendPrescriptionReminderMsgMethod = WeChatSubscribeMsgServiceGrpc.getSendPrescriptionReminderMsgMethod) == null) {
      synchronized (WeChatSubscribeMsgServiceGrpc.class) {
        if ((getSendPrescriptionReminderMsgMethod = WeChatSubscribeMsgServiceGrpc.getSendPrescriptionReminderMsgMethod) == null) {
          WeChatSubscribeMsgServiceGrpc.getSendPrescriptionReminderMsgMethod = getSendPrescriptionReminderMsgMethod =
              io.grpc.MethodDescriptor.<gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO, com.google.protobuf.BoolValue>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendPrescriptionReminderMsg"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.BoolValue.getDefaultInstance()))
              .setSchemaDescriptor(new WeChatSubscribeMsgServiceMethodDescriptorSupplier("SendPrescriptionReminderMsg"))
              .build();
        }
      }
    }
    return getSendPrescriptionReminderMsgMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static WeChatSubscribeMsgServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WeChatSubscribeMsgServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WeChatSubscribeMsgServiceStub>() {
        @java.lang.Override
        public WeChatSubscribeMsgServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WeChatSubscribeMsgServiceStub(channel, callOptions);
        }
      };
    return WeChatSubscribeMsgServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static WeChatSubscribeMsgServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WeChatSubscribeMsgServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WeChatSubscribeMsgServiceBlockingStub>() {
        @java.lang.Override
        public WeChatSubscribeMsgServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WeChatSubscribeMsgServiceBlockingStub(channel, callOptions);
        }
      };
    return WeChatSubscribeMsgServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static WeChatSubscribeMsgServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WeChatSubscribeMsgServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WeChatSubscribeMsgServiceFutureStub>() {
        @java.lang.Override
        public WeChatSubscribeMsgServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WeChatSubscribeMsgServiceFutureStub(channel, callOptions);
        }
      };
    return WeChatSubscribeMsgServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class WeChatSubscribeMsgServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 发送服务消息
     * </pre>
     */
    public void sendMsg(gaia.WeChatSubscribeMsg.WeChatSendMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendMsgMethod(), responseObserver);
    }

    /**
     * <pre>
     * 发送服务消息(问诊提醒)
     * </pre>
     */
    public void sendInquiryReminderMsg(gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendInquiryReminderMsgMethod(), responseObserver);
    }

    /**
     * <pre>
     * 发送服务消息(处方生成提醒)
     * </pre>
     */
    public void sendPrescriptionReminderMsg(gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendPrescriptionReminderMsgMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSendMsgMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.WeChatSubscribeMsg.WeChatSendMsgDTO,
                com.google.protobuf.BoolValue>(
                  this, METHODID_SEND_MSG)))
          .addMethod(
            getSendInquiryReminderMsgMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO,
                com.google.protobuf.BoolValue>(
                  this, METHODID_SEND_INQUIRY_REMINDER_MSG)))
          .addMethod(
            getSendPrescriptionReminderMsgMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO,
                com.google.protobuf.BoolValue>(
                  this, METHODID_SEND_PRESCRIPTION_REMINDER_MSG)))
          .build();
    }
  }

  /**
   */
  public static final class WeChatSubscribeMsgServiceStub extends io.grpc.stub.AbstractAsyncStub<WeChatSubscribeMsgServiceStub> {
    private WeChatSubscribeMsgServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WeChatSubscribeMsgServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WeChatSubscribeMsgServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 发送服务消息
     * </pre>
     */
    public void sendMsg(gaia.WeChatSubscribeMsg.WeChatSendMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendMsgMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 发送服务消息(问诊提醒)
     * </pre>
     */
    public void sendInquiryReminderMsg(gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendInquiryReminderMsgMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 发送服务消息(处方生成提醒)
     * </pre>
     */
    public void sendPrescriptionReminderMsg(gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendPrescriptionReminderMsgMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class WeChatSubscribeMsgServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<WeChatSubscribeMsgServiceBlockingStub> {
    private WeChatSubscribeMsgServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WeChatSubscribeMsgServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WeChatSubscribeMsgServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 发送服务消息
     * </pre>
     */
    public com.google.protobuf.BoolValue sendMsg(gaia.WeChatSubscribeMsg.WeChatSendMsgDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendMsgMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 发送服务消息(问诊提醒)
     * </pre>
     */
    public com.google.protobuf.BoolValue sendInquiryReminderMsg(gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendInquiryReminderMsgMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 发送服务消息(处方生成提醒)
     * </pre>
     */
    public com.google.protobuf.BoolValue sendPrescriptionReminderMsg(gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendPrescriptionReminderMsgMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class WeChatSubscribeMsgServiceFutureStub extends io.grpc.stub.AbstractFutureStub<WeChatSubscribeMsgServiceFutureStub> {
    private WeChatSubscribeMsgServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WeChatSubscribeMsgServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WeChatSubscribeMsgServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 发送服务消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.BoolValue> sendMsg(
        gaia.WeChatSubscribeMsg.WeChatSendMsgDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendMsgMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 发送服务消息(问诊提醒)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.BoolValue> sendInquiryReminderMsg(
        gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendInquiryReminderMsgMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 发送服务消息(处方生成提醒)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.BoolValue> sendPrescriptionReminderMsg(
        gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendPrescriptionReminderMsgMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SEND_MSG = 0;
  private static final int METHODID_SEND_INQUIRY_REMINDER_MSG = 1;
  private static final int METHODID_SEND_PRESCRIPTION_REMINDER_MSG = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final WeChatSubscribeMsgServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(WeChatSubscribeMsgServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SEND_MSG:
          serviceImpl.sendMsg((gaia.WeChatSubscribeMsg.WeChatSendMsgDTO) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue>) responseObserver);
          break;
        case METHODID_SEND_INQUIRY_REMINDER_MSG:
          serviceImpl.sendInquiryReminderMsg((gaia.WeChatSubscribeMsg.WeChatSendInquiryReminderMsgDTO) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue>) responseObserver);
          break;
        case METHODID_SEND_PRESCRIPTION_REMINDER_MSG:
          serviceImpl.sendPrescriptionReminderMsg((gaia.WeChatSubscribeMsg.WeChatSendPrescriptionReminderMsgDTO) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.BoolValue>) responseObserver);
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

  private static abstract class WeChatSubscribeMsgServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    WeChatSubscribeMsgServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaia.WeChatSubscribeMsg.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("WeChatSubscribeMsgService");
    }
  }

  private static final class WeChatSubscribeMsgServiceFileDescriptorSupplier
      extends WeChatSubscribeMsgServiceBaseDescriptorSupplier {
    WeChatSubscribeMsgServiceFileDescriptorSupplier() {}
  }

  private static final class WeChatSubscribeMsgServiceMethodDescriptorSupplier
      extends WeChatSubscribeMsgServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    WeChatSubscribeMsgServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (WeChatSubscribeMsgServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new WeChatSubscribeMsgServiceFileDescriptorSupplier())
              .addMethod(getSendMsgMethod())
              .addMethod(getSendInquiryReminderMsgMethod())
              .addMethod(getSendPrescriptionReminderMsgMethod())
              .build();
        }
      }
    }
    return result;
  }
}
