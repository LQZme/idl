package hestia.message;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 消息管理
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hestia/message/message.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MessageServiceGrpc {

  private MessageServiceGrpc() {}

  public static final String SERVICE_NAME = "hestia.message.MessageService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.Message,
      hestia.message.MessageOuterClass.Message> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = hestia.message.MessageOuterClass.Message.class,
      responseType = hestia.message.MessageOuterClass.Message.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.Message,
      hestia.message.MessageOuterClass.Message> getCreateMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.Message, hestia.message.MessageOuterClass.Message> getCreateMethod;
    if ((getCreateMethod = MessageServiceGrpc.getCreateMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getCreateMethod = MessageServiceGrpc.getCreateMethod) == null) {
          MessageServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.Message, hestia.message.MessageOuterClass.Message>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.Message.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.Message.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.Message,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = hestia.message.MessageOuterClass.Message.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.Message,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.Message, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = MessageServiceGrpc.getUpdateMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getUpdateMethod = MessageServiceGrpc.getUpdateMethod) == null) {
          MessageServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.Message, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.Message.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.DeleteMessageRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = hestia.message.MessageOuterClass.DeleteMessageRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.DeleteMessageRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.DeleteMessageRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = MessageServiceGrpc.getDeleteMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getDeleteMethod = MessageServiceGrpc.getDeleteMethod) == null) {
          MessageServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.DeleteMessageRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.DeleteMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.ListMessageRequest,
      hestia.message.MessageOuterClass.ListMessageResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = hestia.message.MessageOuterClass.ListMessageRequest.class,
      responseType = hestia.message.MessageOuterClass.ListMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.ListMessageRequest,
      hestia.message.MessageOuterClass.ListMessageResponse> getListMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.ListMessageRequest, hestia.message.MessageOuterClass.ListMessageResponse> getListMethod;
    if ((getListMethod = MessageServiceGrpc.getListMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getListMethod = MessageServiceGrpc.getListMethod) == null) {
          MessageServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.ListMessageRequest, hestia.message.MessageOuterClass.ListMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.ListMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.ListMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MiniHomeRequest,
      hestia.message.MessageOuterClass.MiniHomeResponse> getMiniHomeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MiniHome",
      requestType = hestia.message.MessageOuterClass.MiniHomeRequest.class,
      responseType = hestia.message.MessageOuterClass.MiniHomeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MiniHomeRequest,
      hestia.message.MessageOuterClass.MiniHomeResponse> getMiniHomeMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MiniHomeRequest, hestia.message.MessageOuterClass.MiniHomeResponse> getMiniHomeMethod;
    if ((getMiniHomeMethod = MessageServiceGrpc.getMiniHomeMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getMiniHomeMethod = MessageServiceGrpc.getMiniHomeMethod) == null) {
          MessageServiceGrpc.getMiniHomeMethod = getMiniHomeMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.MiniHomeRequest, hestia.message.MessageOuterClass.MiniHomeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MiniHome"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.MiniHomeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.MiniHomeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("MiniHome"))
              .build();
        }
      }
    }
    return getMiniHomeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.GetMessageRequest,
      hestia.message.MessageOuterClass.Message> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = hestia.message.MessageOuterClass.GetMessageRequest.class,
      responseType = hestia.message.MessageOuterClass.Message.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.GetMessageRequest,
      hestia.message.MessageOuterClass.Message> getGetMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.GetMessageRequest, hestia.message.MessageOuterClass.Message> getGetMethod;
    if ((getGetMethod = MessageServiceGrpc.getGetMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getGetMethod = MessageServiceGrpc.getGetMethod) == null) {
          MessageServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.GetMessageRequest, hestia.message.MessageOuterClass.Message>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.GetMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.Message.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.CancelMessage,
      com.google.protobuf.Empty> getCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Cancel",
      requestType = hestia.message.MessageOuterClass.CancelMessage.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.CancelMessage,
      com.google.protobuf.Empty> getCancelMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.CancelMessage, com.google.protobuf.Empty> getCancelMethod;
    if ((getCancelMethod = MessageServiceGrpc.getCancelMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getCancelMethod = MessageServiceGrpc.getCancelMethod) == null) {
          MessageServiceGrpc.getCancelMethod = getCancelMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.CancelMessage, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Cancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.CancelMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("Cancel"))
              .build();
        }
      }
    }
    return getCancelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.IsCancelRequest,
      hestia.message.MessageOuterClass.IsCancelResponse> getIsCancelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsCancel",
      requestType = hestia.message.MessageOuterClass.IsCancelRequest.class,
      responseType = hestia.message.MessageOuterClass.IsCancelResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.IsCancelRequest,
      hestia.message.MessageOuterClass.IsCancelResponse> getIsCancelMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.IsCancelRequest, hestia.message.MessageOuterClass.IsCancelResponse> getIsCancelMethod;
    if ((getIsCancelMethod = MessageServiceGrpc.getIsCancelMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getIsCancelMethod = MessageServiceGrpc.getIsCancelMethod) == null) {
          MessageServiceGrpc.getIsCancelMethod = getIsCancelMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.IsCancelRequest, hestia.message.MessageOuterClass.IsCancelResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsCancel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.IsCancelRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.IsCancelResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("IsCancel"))
              .build();
        }
      }
    }
    return getIsCancelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MessageSms,
      com.google.protobuf.Empty> getCreateMessageSmsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateMessageSms",
      requestType = hestia.message.MessageOuterClass.MessageSms.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MessageSms,
      com.google.protobuf.Empty> getCreateMessageSmsMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MessageSms, com.google.protobuf.Empty> getCreateMessageSmsMethod;
    if ((getCreateMessageSmsMethod = MessageServiceGrpc.getCreateMessageSmsMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getCreateMessageSmsMethod = MessageServiceGrpc.getCreateMessageSmsMethod) == null) {
          MessageServiceGrpc.getCreateMessageSmsMethod = getCreateMessageSmsMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.MessageSms, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateMessageSms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.MessageSms.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("CreateMessageSms"))
              .build();
        }
      }
    }
    return getCreateMessageSmsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MessageSms,
      com.google.protobuf.Empty> getCancelMessageSmsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CancelMessageSms",
      requestType = hestia.message.MessageOuterClass.MessageSms.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MessageSms,
      com.google.protobuf.Empty> getCancelMessageSmsMethod() {
    io.grpc.MethodDescriptor<hestia.message.MessageOuterClass.MessageSms, com.google.protobuf.Empty> getCancelMessageSmsMethod;
    if ((getCancelMessageSmsMethod = MessageServiceGrpc.getCancelMessageSmsMethod) == null) {
      synchronized (MessageServiceGrpc.class) {
        if ((getCancelMessageSmsMethod = MessageServiceGrpc.getCancelMessageSmsMethod) == null) {
          MessageServiceGrpc.getCancelMessageSmsMethod = getCancelMessageSmsMethod =
              io.grpc.MethodDescriptor.<hestia.message.MessageOuterClass.MessageSms, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelMessageSms"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.message.MessageOuterClass.MessageSms.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MessageServiceMethodDescriptorSupplier("CancelMessageSms"))
              .build();
        }
      }
    }
    return getCancelMessageSmsMethod;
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
   * <pre>
   * 消息管理
   * </pre>
   */
  public static abstract class MessageServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建消息
     * </pre>
     */
    public void create(hestia.message.MessageOuterClass.Message request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.Message> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新消息
     * </pre>
     */
    public void update(hestia.message.MessageOuterClass.Message request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除消息
     * </pre>
     */
    public void delete(hestia.message.MessageOuterClass.DeleteMessageRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询多条消息
     * </pre>
     */
    public void list(hestia.message.MessageOuterClass.ListMessageRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.ListMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 小程序首页-消息部分
     * </pre>
     */
    public void miniHome(hestia.message.MessageOuterClass.MiniHomeRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.MiniHomeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMiniHomeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询消息
     * </pre>
     */
    public void get(hestia.message.MessageOuterClass.GetMessageRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.Message> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 取消消息
     * </pre>
     */
    public void cancel(hestia.message.MessageOuterClass.CancelMessage request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelMethod(), responseObserver);
    }

    /**
     * <pre>
     * 判断消息是否取消
     * </pre>
     */
    public void isCancel(hestia.message.MessageOuterClass.IsCancelRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.IsCancelResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsCancelMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建短信消息发送记录
     * </pre>
     */
    public void createMessageSms(hestia.message.MessageOuterClass.MessageSms request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMessageSmsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 取消延迟短信的发送
     * </pre>
     */
    public void cancelMessageSms(hestia.message.MessageOuterClass.MessageSms request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelMessageSmsMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.Message,
                hestia.message.MessageOuterClass.Message>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.Message,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.DeleteMessageRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.ListMessageRequest,
                hestia.message.MessageOuterClass.ListMessageResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getMiniHomeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.MiniHomeRequest,
                hestia.message.MessageOuterClass.MiniHomeResponse>(
                  this, METHODID_MINI_HOME)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.GetMessageRequest,
                hestia.message.MessageOuterClass.Message>(
                  this, METHODID_GET)))
          .addMethod(
            getCancelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.CancelMessage,
                com.google.protobuf.Empty>(
                  this, METHODID_CANCEL)))
          .addMethod(
            getIsCancelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.IsCancelRequest,
                hestia.message.MessageOuterClass.IsCancelResponse>(
                  this, METHODID_IS_CANCEL)))
          .addMethod(
            getCreateMessageSmsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.MessageSms,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_MESSAGE_SMS)))
          .addMethod(
            getCancelMessageSmsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.message.MessageOuterClass.MessageSms,
                com.google.protobuf.Empty>(
                  this, METHODID_CANCEL_MESSAGE_SMS)))
          .build();
    }
  }

  /**
   * <pre>
   * 消息管理
   * </pre>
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
     * 创建消息
     * </pre>
     */
    public void create(hestia.message.MessageOuterClass.Message request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.Message> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新消息
     * </pre>
     */
    public void update(hestia.message.MessageOuterClass.Message request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除消息
     * </pre>
     */
    public void delete(hestia.message.MessageOuterClass.DeleteMessageRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询多条消息
     * </pre>
     */
    public void list(hestia.message.MessageOuterClass.ListMessageRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.ListMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 小程序首页-消息部分
     * </pre>
     */
    public void miniHome(hestia.message.MessageOuterClass.MiniHomeRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.MiniHomeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMiniHomeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询消息
     * </pre>
     */
    public void get(hestia.message.MessageOuterClass.GetMessageRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.Message> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 取消消息
     * </pre>
     */
    public void cancel(hestia.message.MessageOuterClass.CancelMessage request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 判断消息是否取消
     * </pre>
     */
    public void isCancel(hestia.message.MessageOuterClass.IsCancelRequest request,
        io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.IsCancelResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsCancelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建短信消息发送记录
     * </pre>
     */
    public void createMessageSms(hestia.message.MessageOuterClass.MessageSms request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMessageSmsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 取消延迟短信的发送
     * </pre>
     */
    public void cancelMessageSms(hestia.message.MessageOuterClass.MessageSms request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCancelMessageSmsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 消息管理
   * </pre>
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
     * 创建消息
     * </pre>
     */
    public hestia.message.MessageOuterClass.Message create(hestia.message.MessageOuterClass.Message request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新消息
     * </pre>
     */
    public com.google.protobuf.Empty update(hestia.message.MessageOuterClass.Message request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除消息
     * </pre>
     */
    public com.google.protobuf.Empty delete(hestia.message.MessageOuterClass.DeleteMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询多条消息
     * </pre>
     */
    public hestia.message.MessageOuterClass.ListMessageResponse list(hestia.message.MessageOuterClass.ListMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 小程序首页-消息部分
     * </pre>
     */
    public hestia.message.MessageOuterClass.MiniHomeResponse miniHome(hestia.message.MessageOuterClass.MiniHomeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMiniHomeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询消息
     * </pre>
     */
    public hestia.message.MessageOuterClass.Message get(hestia.message.MessageOuterClass.GetMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 取消消息
     * </pre>
     */
    public com.google.protobuf.Empty cancel(hestia.message.MessageOuterClass.CancelMessage request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 判断消息是否取消
     * </pre>
     */
    public hestia.message.MessageOuterClass.IsCancelResponse isCancel(hestia.message.MessageOuterClass.IsCancelRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsCancelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建短信消息发送记录
     * </pre>
     */
    public com.google.protobuf.Empty createMessageSms(hestia.message.MessageOuterClass.MessageSms request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMessageSmsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 取消延迟短信的发送
     * </pre>
     */
    public com.google.protobuf.Empty cancelMessageSms(hestia.message.MessageOuterClass.MessageSms request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCancelMessageSmsMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 消息管理
   * </pre>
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
     * 创建消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.message.MessageOuterClass.Message> create(
        hestia.message.MessageOuterClass.Message request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        hestia.message.MessageOuterClass.Message request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        hestia.message.MessageOuterClass.DeleteMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询多条消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.message.MessageOuterClass.ListMessageResponse> list(
        hestia.message.MessageOuterClass.ListMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 小程序首页-消息部分
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.message.MessageOuterClass.MiniHomeResponse> miniHome(
        hestia.message.MessageOuterClass.MiniHomeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMiniHomeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.message.MessageOuterClass.Message> get(
        hestia.message.MessageOuterClass.GetMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 取消消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> cancel(
        hestia.message.MessageOuterClass.CancelMessage request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 判断消息是否取消
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.message.MessageOuterClass.IsCancelResponse> isCancel(
        hestia.message.MessageOuterClass.IsCancelRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsCancelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建短信消息发送记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createMessageSms(
        hestia.message.MessageOuterClass.MessageSms request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMessageSmsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 取消延迟短信的发送
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> cancelMessageSms(
        hestia.message.MessageOuterClass.MessageSms request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCancelMessageSmsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_UPDATE = 1;
  private static final int METHODID_DELETE = 2;
  private static final int METHODID_LIST = 3;
  private static final int METHODID_MINI_HOME = 4;
  private static final int METHODID_GET = 5;
  private static final int METHODID_CANCEL = 6;
  private static final int METHODID_IS_CANCEL = 7;
  private static final int METHODID_CREATE_MESSAGE_SMS = 8;
  private static final int METHODID_CANCEL_MESSAGE_SMS = 9;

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
        case METHODID_CREATE:
          serviceImpl.create((hestia.message.MessageOuterClass.Message) request,
              (io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.Message>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((hestia.message.MessageOuterClass.Message) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((hestia.message.MessageOuterClass.DeleteMessageRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((hestia.message.MessageOuterClass.ListMessageRequest) request,
              (io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.ListMessageResponse>) responseObserver);
          break;
        case METHODID_MINI_HOME:
          serviceImpl.miniHome((hestia.message.MessageOuterClass.MiniHomeRequest) request,
              (io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.MiniHomeResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((hestia.message.MessageOuterClass.GetMessageRequest) request,
              (io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.Message>) responseObserver);
          break;
        case METHODID_CANCEL:
          serviceImpl.cancel((hestia.message.MessageOuterClass.CancelMessage) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_IS_CANCEL:
          serviceImpl.isCancel((hestia.message.MessageOuterClass.IsCancelRequest) request,
              (io.grpc.stub.StreamObserver<hestia.message.MessageOuterClass.IsCancelResponse>) responseObserver);
          break;
        case METHODID_CREATE_MESSAGE_SMS:
          serviceImpl.createMessageSms((hestia.message.MessageOuterClass.MessageSms) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CANCEL_MESSAGE_SMS:
          serviceImpl.cancelMessageSms((hestia.message.MessageOuterClass.MessageSms) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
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
      return hestia.message.MessageOuterClass.getDescriptor();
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
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getListMethod())
              .addMethod(getMiniHomeMethod())
              .addMethod(getGetMethod())
              .addMethod(getCancelMethod())
              .addMethod(getIsCancelMethod())
              .addMethod(getCreateMessageSmsMethod())
              .addMethod(getCancelMessageSmsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
