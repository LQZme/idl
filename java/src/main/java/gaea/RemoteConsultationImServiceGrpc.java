package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/remote_consultation_im.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class RemoteConsultationImServiceGrpc {

  private RemoteConsultationImServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.RemoteConsultationImService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetImSignRequest,
      gaea.RemoteConsultationIm.GetImSignResponse> getGetImSignMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetImSign",
      requestType = gaea.RemoteConsultationIm.GetImSignRequest.class,
      responseType = gaea.RemoteConsultationIm.GetImSignResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetImSignRequest,
      gaea.RemoteConsultationIm.GetImSignResponse> getGetImSignMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetImSignRequest, gaea.RemoteConsultationIm.GetImSignResponse> getGetImSignMethod;
    if ((getGetImSignMethod = RemoteConsultationImServiceGrpc.getGetImSignMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getGetImSignMethod = RemoteConsultationImServiceGrpc.getGetImSignMethod) == null) {
          RemoteConsultationImServiceGrpc.getGetImSignMethod = getGetImSignMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.GetImSignRequest, gaea.RemoteConsultationIm.GetImSignResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetImSign"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetImSignRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetImSignResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("GetImSign"))
              .build();
        }
      }
    }
    return getGetImSignMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.StartConsultationRequest,
      gaea.RemoteConsultationIm.StartConsultationResponse> getStartConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartConsultation",
      requestType = gaea.RemoteConsultationIm.StartConsultationRequest.class,
      responseType = gaea.RemoteConsultationIm.StartConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.StartConsultationRequest,
      gaea.RemoteConsultationIm.StartConsultationResponse> getStartConsultationMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.StartConsultationRequest, gaea.RemoteConsultationIm.StartConsultationResponse> getStartConsultationMethod;
    if ((getStartConsultationMethod = RemoteConsultationImServiceGrpc.getStartConsultationMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getStartConsultationMethod = RemoteConsultationImServiceGrpc.getStartConsultationMethod) == null) {
          RemoteConsultationImServiceGrpc.getStartConsultationMethod = getStartConsultationMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.StartConsultationRequest, gaea.RemoteConsultationIm.StartConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.StartConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.StartConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("StartConsultation"))
              .build();
        }
      }
    }
    return getStartConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.JoinConsultationRequest,
      gaea.RemoteConsultationIm.JoinConsultationResponse> getJoinConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "JoinConsultation",
      requestType = gaea.RemoteConsultationIm.JoinConsultationRequest.class,
      responseType = gaea.RemoteConsultationIm.JoinConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.JoinConsultationRequest,
      gaea.RemoteConsultationIm.JoinConsultationResponse> getJoinConsultationMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.JoinConsultationRequest, gaea.RemoteConsultationIm.JoinConsultationResponse> getJoinConsultationMethod;
    if ((getJoinConsultationMethod = RemoteConsultationImServiceGrpc.getJoinConsultationMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getJoinConsultationMethod = RemoteConsultationImServiceGrpc.getJoinConsultationMethod) == null) {
          RemoteConsultationImServiceGrpc.getJoinConsultationMethod = getJoinConsultationMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.JoinConsultationRequest, gaea.RemoteConsultationIm.JoinConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "JoinConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.JoinConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.JoinConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("JoinConsultation"))
              .build();
        }
      }
    }
    return getJoinConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.EndConsultationRequest,
      gaea.RemoteConsultationIm.EndConsultationResponse> getEndConsultationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EndConsultation",
      requestType = gaea.RemoteConsultationIm.EndConsultationRequest.class,
      responseType = gaea.RemoteConsultationIm.EndConsultationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.EndConsultationRequest,
      gaea.RemoteConsultationIm.EndConsultationResponse> getEndConsultationMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.EndConsultationRequest, gaea.RemoteConsultationIm.EndConsultationResponse> getEndConsultationMethod;
    if ((getEndConsultationMethod = RemoteConsultationImServiceGrpc.getEndConsultationMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getEndConsultationMethod = RemoteConsultationImServiceGrpc.getEndConsultationMethod) == null) {
          RemoteConsultationImServiceGrpc.getEndConsultationMethod = getEndConsultationMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.EndConsultationRequest, gaea.RemoteConsultationIm.EndConsultationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EndConsultation"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.EndConsultationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.EndConsultationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("EndConsultation"))
              .build();
        }
      }
    }
    return getEndConsultationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest,
      gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse> getGetSummaryConfirmStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSummaryConfirmStatus",
      requestType = gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest.class,
      responseType = gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest,
      gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse> getGetSummaryConfirmStatusMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest, gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse> getGetSummaryConfirmStatusMethod;
    if ((getGetSummaryConfirmStatusMethod = RemoteConsultationImServiceGrpc.getGetSummaryConfirmStatusMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getGetSummaryConfirmStatusMethod = RemoteConsultationImServiceGrpc.getGetSummaryConfirmStatusMethod) == null) {
          RemoteConsultationImServiceGrpc.getGetSummaryConfirmStatusMethod = getGetSummaryConfirmStatusMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest, gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSummaryConfirmStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("GetSummaryConfirmStatus"))
              .build();
        }
      }
    }
    return getGetSummaryConfirmStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest,
      gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse> getGetConsultationSummaryInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationSummaryInfo",
      requestType = gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest.class,
      responseType = gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest,
      gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse> getGetConsultationSummaryInfoMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest, gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse> getGetConsultationSummaryInfoMethod;
    if ((getGetConsultationSummaryInfoMethod = RemoteConsultationImServiceGrpc.getGetConsultationSummaryInfoMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getGetConsultationSummaryInfoMethod = RemoteConsultationImServiceGrpc.getGetConsultationSummaryInfoMethod) == null) {
          RemoteConsultationImServiceGrpc.getGetConsultationSummaryInfoMethod = getGetConsultationSummaryInfoMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest, gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationSummaryInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("GetConsultationSummaryInfo"))
              .build();
        }
      }
    }
    return getGetConsultationSummaryInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.SendConsultationSummaryRequest,
      gaea.RemoteConsultationIm.SendConsultationSummaryResponse> getSendConsultationSummaryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SendConsultationSummary",
      requestType = gaea.RemoteConsultationIm.SendConsultationSummaryRequest.class,
      responseType = gaea.RemoteConsultationIm.SendConsultationSummaryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.SendConsultationSummaryRequest,
      gaea.RemoteConsultationIm.SendConsultationSummaryResponse> getSendConsultationSummaryMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.SendConsultationSummaryRequest, gaea.RemoteConsultationIm.SendConsultationSummaryResponse> getSendConsultationSummaryMethod;
    if ((getSendConsultationSummaryMethod = RemoteConsultationImServiceGrpc.getSendConsultationSummaryMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getSendConsultationSummaryMethod = RemoteConsultationImServiceGrpc.getSendConsultationSummaryMethod) == null) {
          RemoteConsultationImServiceGrpc.getSendConsultationSummaryMethod = getSendConsultationSummaryMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.SendConsultationSummaryRequest, gaea.RemoteConsultationIm.SendConsultationSummaryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SendConsultationSummary"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.SendConsultationSummaryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.SendConsultationSummaryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("SendConsultationSummary"))
              .build();
        }
      }
    }
    return getSendConsultationSummaryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest,
      gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse> getConfirmConsultationSummaryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ConfirmConsultationSummary",
      requestType = gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest.class,
      responseType = gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest,
      gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse> getConfirmConsultationSummaryMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest, gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse> getConfirmConsultationSummaryMethod;
    if ((getConfirmConsultationSummaryMethod = RemoteConsultationImServiceGrpc.getConfirmConsultationSummaryMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getConfirmConsultationSummaryMethod = RemoteConsultationImServiceGrpc.getConfirmConsultationSummaryMethod) == null) {
          RemoteConsultationImServiceGrpc.getConfirmConsultationSummaryMethod = getConfirmConsultationSummaryMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest, gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ConfirmConsultationSummary"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("ConfirmConsultationSummary"))
              .build();
        }
      }
    }
    return getConfirmConsultationSummaryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest,
      gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse> getGetConsultationHistoryMessageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetConsultationHistoryMessage",
      requestType = gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest.class,
      responseType = gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest,
      gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse> getGetConsultationHistoryMessageMethod() {
    io.grpc.MethodDescriptor<gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest, gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse> getGetConsultationHistoryMessageMethod;
    if ((getGetConsultationHistoryMessageMethod = RemoteConsultationImServiceGrpc.getGetConsultationHistoryMessageMethod) == null) {
      synchronized (RemoteConsultationImServiceGrpc.class) {
        if ((getGetConsultationHistoryMessageMethod = RemoteConsultationImServiceGrpc.getGetConsultationHistoryMessageMethod) == null) {
          RemoteConsultationImServiceGrpc.getGetConsultationHistoryMessageMethod = getGetConsultationHistoryMessageMethod =
              io.grpc.MethodDescriptor.<gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest, gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetConsultationHistoryMessage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new RemoteConsultationImServiceMethodDescriptorSupplier("GetConsultationHistoryMessage"))
              .build();
        }
      }
    }
    return getGetConsultationHistoryMessageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static RemoteConsultationImServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationImServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationImServiceStub>() {
        @java.lang.Override
        public RemoteConsultationImServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RemoteConsultationImServiceStub(channel, callOptions);
        }
      };
    return RemoteConsultationImServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static RemoteConsultationImServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationImServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationImServiceBlockingStub>() {
        @java.lang.Override
        public RemoteConsultationImServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RemoteConsultationImServiceBlockingStub(channel, callOptions);
        }
      };
    return RemoteConsultationImServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static RemoteConsultationImServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationImServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<RemoteConsultationImServiceFutureStub>() {
        @java.lang.Override
        public RemoteConsultationImServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new RemoteConsultationImServiceFutureStub(channel, callOptions);
        }
      };
    return RemoteConsultationImServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class RemoteConsultationImServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取IM签名
     * </pre>
     */
    public void getImSign(gaea.RemoteConsultationIm.GetImSignRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetImSignResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetImSignMethod(), responseObserver);
    }

    /**
     * <pre>
     * 开始会诊
     * </pre>
     */
    public void startConsultation(gaea.RemoteConsultationIm.StartConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.StartConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 加入会诊
     * </pre>
     */
    public void joinConsultation(gaea.RemoteConsultationIm.JoinConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.JoinConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getJoinConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 结束会诊
     * </pre>
     */
    public void endConsultation(gaea.RemoteConsultationIm.EndConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.EndConsultationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEndConsultationMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取会诊小结确认状态
     * </pre>
     */
    public void getSummaryConfirmStatus(gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSummaryConfirmStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取会诊小结相关信息
     * </pre>
     */
    public void getConsultationSummaryInfo(gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationSummaryInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 发送会诊小结
     * </pre>
     */
    public void sendConsultationSummary(gaea.RemoteConsultationIm.SendConsultationSummaryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.SendConsultationSummaryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendConsultationSummaryMethod(), responseObserver);
    }

    /**
     * <pre>
     * 确认会诊小结
     * </pre>
     */
    public void confirmConsultationSummary(gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getConfirmConsultationSummaryMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询会诊历史消息
     * </pre>
     */
    public void getConsultationHistoryMessage(gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetConsultationHistoryMessageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetImSignMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.GetImSignRequest,
                gaea.RemoteConsultationIm.GetImSignResponse>(
                  this, METHODID_GET_IM_SIGN)))
          .addMethod(
            getStartConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.StartConsultationRequest,
                gaea.RemoteConsultationIm.StartConsultationResponse>(
                  this, METHODID_START_CONSULTATION)))
          .addMethod(
            getJoinConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.JoinConsultationRequest,
                gaea.RemoteConsultationIm.JoinConsultationResponse>(
                  this, METHODID_JOIN_CONSULTATION)))
          .addMethod(
            getEndConsultationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.EndConsultationRequest,
                gaea.RemoteConsultationIm.EndConsultationResponse>(
                  this, METHODID_END_CONSULTATION)))
          .addMethod(
            getGetSummaryConfirmStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest,
                gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse>(
                  this, METHODID_GET_SUMMARY_CONFIRM_STATUS)))
          .addMethod(
            getGetConsultationSummaryInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest,
                gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse>(
                  this, METHODID_GET_CONSULTATION_SUMMARY_INFO)))
          .addMethod(
            getSendConsultationSummaryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.SendConsultationSummaryRequest,
                gaea.RemoteConsultationIm.SendConsultationSummaryResponse>(
                  this, METHODID_SEND_CONSULTATION_SUMMARY)))
          .addMethod(
            getConfirmConsultationSummaryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest,
                gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse>(
                  this, METHODID_CONFIRM_CONSULTATION_SUMMARY)))
          .addMethod(
            getGetConsultationHistoryMessageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest,
                gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse>(
                  this, METHODID_GET_CONSULTATION_HISTORY_MESSAGE)))
          .build();
    }
  }

  /**
   */
  public static final class RemoteConsultationImServiceStub extends io.grpc.stub.AbstractAsyncStub<RemoteConsultationImServiceStub> {
    private RemoteConsultationImServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RemoteConsultationImServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RemoteConsultationImServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取IM签名
     * </pre>
     */
    public void getImSign(gaea.RemoteConsultationIm.GetImSignRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetImSignResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetImSignMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 开始会诊
     * </pre>
     */
    public void startConsultation(gaea.RemoteConsultationIm.StartConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.StartConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 加入会诊
     * </pre>
     */
    public void joinConsultation(gaea.RemoteConsultationIm.JoinConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.JoinConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getJoinConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 结束会诊
     * </pre>
     */
    public void endConsultation(gaea.RemoteConsultationIm.EndConsultationRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.EndConsultationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEndConsultationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取会诊小结确认状态
     * </pre>
     */
    public void getSummaryConfirmStatus(gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSummaryConfirmStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取会诊小结相关信息
     * </pre>
     */
    public void getConsultationSummaryInfo(gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationSummaryInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 发送会诊小结
     * </pre>
     */
    public void sendConsultationSummary(gaea.RemoteConsultationIm.SendConsultationSummaryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.SendConsultationSummaryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendConsultationSummaryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 确认会诊小结
     * </pre>
     */
    public void confirmConsultationSummary(gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getConfirmConsultationSummaryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询会诊历史消息
     * </pre>
     */
    public void getConsultationHistoryMessage(gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest request,
        io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetConsultationHistoryMessageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class RemoteConsultationImServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<RemoteConsultationImServiceBlockingStub> {
    private RemoteConsultationImServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RemoteConsultationImServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RemoteConsultationImServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取IM签名
     * </pre>
     */
    public gaea.RemoteConsultationIm.GetImSignResponse getImSign(gaea.RemoteConsultationIm.GetImSignRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetImSignMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 开始会诊
     * </pre>
     */
    public gaea.RemoteConsultationIm.StartConsultationResponse startConsultation(gaea.RemoteConsultationIm.StartConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 加入会诊
     * </pre>
     */
    public gaea.RemoteConsultationIm.JoinConsultationResponse joinConsultation(gaea.RemoteConsultationIm.JoinConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getJoinConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 结束会诊
     * </pre>
     */
    public gaea.RemoteConsultationIm.EndConsultationResponse endConsultation(gaea.RemoteConsultationIm.EndConsultationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEndConsultationMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取会诊小结确认状态
     * </pre>
     */
    public gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse getSummaryConfirmStatus(gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSummaryConfirmStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取会诊小结相关信息
     * </pre>
     */
    public gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse getConsultationSummaryInfo(gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationSummaryInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 发送会诊小结
     * </pre>
     */
    public gaea.RemoteConsultationIm.SendConsultationSummaryResponse sendConsultationSummary(gaea.RemoteConsultationIm.SendConsultationSummaryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendConsultationSummaryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 确认会诊小结
     * </pre>
     */
    public gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse confirmConsultationSummary(gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getConfirmConsultationSummaryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询会诊历史消息
     * </pre>
     */
    public gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse getConsultationHistoryMessage(gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetConsultationHistoryMessageMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class RemoteConsultationImServiceFutureStub extends io.grpc.stub.AbstractFutureStub<RemoteConsultationImServiceFutureStub> {
    private RemoteConsultationImServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected RemoteConsultationImServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new RemoteConsultationImServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取IM签名
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.GetImSignResponse> getImSign(
        gaea.RemoteConsultationIm.GetImSignRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetImSignMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 开始会诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.StartConsultationResponse> startConsultation(
        gaea.RemoteConsultationIm.StartConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 加入会诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.JoinConsultationResponse> joinConsultation(
        gaea.RemoteConsultationIm.JoinConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getJoinConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 结束会诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.EndConsultationResponse> endConsultation(
        gaea.RemoteConsultationIm.EndConsultationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEndConsultationMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取会诊小结确认状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse> getSummaryConfirmStatus(
        gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSummaryConfirmStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取会诊小结相关信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse> getConsultationSummaryInfo(
        gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationSummaryInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 发送会诊小结
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.SendConsultationSummaryResponse> sendConsultationSummary(
        gaea.RemoteConsultationIm.SendConsultationSummaryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendConsultationSummaryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 确认会诊小结
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse> confirmConsultationSummary(
        gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getConfirmConsultationSummaryMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询会诊历史消息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse> getConsultationHistoryMessage(
        gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetConsultationHistoryMessageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_IM_SIGN = 0;
  private static final int METHODID_START_CONSULTATION = 1;
  private static final int METHODID_JOIN_CONSULTATION = 2;
  private static final int METHODID_END_CONSULTATION = 3;
  private static final int METHODID_GET_SUMMARY_CONFIRM_STATUS = 4;
  private static final int METHODID_GET_CONSULTATION_SUMMARY_INFO = 5;
  private static final int METHODID_SEND_CONSULTATION_SUMMARY = 6;
  private static final int METHODID_CONFIRM_CONSULTATION_SUMMARY = 7;
  private static final int METHODID_GET_CONSULTATION_HISTORY_MESSAGE = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final RemoteConsultationImServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(RemoteConsultationImServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_IM_SIGN:
          serviceImpl.getImSign((gaea.RemoteConsultationIm.GetImSignRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetImSignResponse>) responseObserver);
          break;
        case METHODID_START_CONSULTATION:
          serviceImpl.startConsultation((gaea.RemoteConsultationIm.StartConsultationRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.StartConsultationResponse>) responseObserver);
          break;
        case METHODID_JOIN_CONSULTATION:
          serviceImpl.joinConsultation((gaea.RemoteConsultationIm.JoinConsultationRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.JoinConsultationResponse>) responseObserver);
          break;
        case METHODID_END_CONSULTATION:
          serviceImpl.endConsultation((gaea.RemoteConsultationIm.EndConsultationRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.EndConsultationResponse>) responseObserver);
          break;
        case METHODID_GET_SUMMARY_CONFIRM_STATUS:
          serviceImpl.getSummaryConfirmStatus((gaea.RemoteConsultationIm.GetSummaryConfirmStatusRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetSummaryConfirmStatusResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_SUMMARY_INFO:
          serviceImpl.getConsultationSummaryInfo((gaea.RemoteConsultationIm.GetConsultationSummaryInfoRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetConsultationSummaryInfoResponse>) responseObserver);
          break;
        case METHODID_SEND_CONSULTATION_SUMMARY:
          serviceImpl.sendConsultationSummary((gaea.RemoteConsultationIm.SendConsultationSummaryRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.SendConsultationSummaryResponse>) responseObserver);
          break;
        case METHODID_CONFIRM_CONSULTATION_SUMMARY:
          serviceImpl.confirmConsultationSummary((gaea.RemoteConsultationIm.ConfirmConsultationSummaryRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.ConfirmConsultationSummaryResponse>) responseObserver);
          break;
        case METHODID_GET_CONSULTATION_HISTORY_MESSAGE:
          serviceImpl.getConsultationHistoryMessage((gaea.RemoteConsultationIm.GetConsultationHistoryMessageRequest) request,
              (io.grpc.stub.StreamObserver<gaea.RemoteConsultationIm.GetConsultationHistoryMessageResponse>) responseObserver);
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

  private static abstract class RemoteConsultationImServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    RemoteConsultationImServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.RemoteConsultationIm.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("RemoteConsultationImService");
    }
  }

  private static final class RemoteConsultationImServiceFileDescriptorSupplier
      extends RemoteConsultationImServiceBaseDescriptorSupplier {
    RemoteConsultationImServiceFileDescriptorSupplier() {}
  }

  private static final class RemoteConsultationImServiceMethodDescriptorSupplier
      extends RemoteConsultationImServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    RemoteConsultationImServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (RemoteConsultationImServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new RemoteConsultationImServiceFileDescriptorSupplier())
              .addMethod(getGetImSignMethod())
              .addMethod(getStartConsultationMethod())
              .addMethod(getJoinConsultationMethod())
              .addMethod(getEndConsultationMethod())
              .addMethod(getGetSummaryConfirmStatusMethod())
              .addMethod(getGetConsultationSummaryInfoMethod())
              .addMethod(getSendConsultationSummaryMethod())
              .addMethod(getConfirmConsultationSummaryMethod())
              .addMethod(getGetConsultationHistoryMessageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
