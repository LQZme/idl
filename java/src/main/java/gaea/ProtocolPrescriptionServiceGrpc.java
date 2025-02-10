package gaea;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaea/protocol_prescription.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ProtocolPrescriptionServiceGrpc {

  private ProtocolPrescriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "gaea.ProtocolPrescriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest,
      gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse> getQueryPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryPage",
      requestType = gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest.class,
      responseType = gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest,
      gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse> getQueryPageMethod() {
    io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest, gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse> getQueryPageMethod;
    if ((getQueryPageMethod = ProtocolPrescriptionServiceGrpc.getQueryPageMethod) == null) {
      synchronized (ProtocolPrescriptionServiceGrpc.class) {
        if ((getQueryPageMethod = ProtocolPrescriptionServiceGrpc.getQueryPageMethod) == null) {
          ProtocolPrescriptionServiceGrpc.getQueryPageMethod = getQueryPageMethod =
              io.grpc.MethodDescriptor.<gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest, gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProtocolPrescriptionServiceMethodDescriptorSupplier("QueryPage"))
              .build();
        }
      }
    }
    return getQueryPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest,
      gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse> getGetSingleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSingle",
      requestType = gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest.class,
      responseType = gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest,
      gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse> getGetSingleMethod() {
    io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest, gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse> getGetSingleMethod;
    if ((getGetSingleMethod = ProtocolPrescriptionServiceGrpc.getGetSingleMethod) == null) {
      synchronized (ProtocolPrescriptionServiceGrpc.class) {
        if ((getGetSingleMethod = ProtocolPrescriptionServiceGrpc.getGetSingleMethod) == null) {
          ProtocolPrescriptionServiceGrpc.getGetSingleMethod = getGetSingleMethod =
              io.grpc.MethodDescriptor.<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest, gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSingle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProtocolPrescriptionServiceMethodDescriptorSupplier("GetSingle"))
              .build();
        }
      }
    }
    return getGetSingleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest,
      com.google.protobuf.Empty> getDeleteProtocolPrescriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteProtocolPrescription",
      requestType = gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest,
      com.google.protobuf.Empty> getDeleteProtocolPrescriptionMethod() {
    io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest, com.google.protobuf.Empty> getDeleteProtocolPrescriptionMethod;
    if ((getDeleteProtocolPrescriptionMethod = ProtocolPrescriptionServiceGrpc.getDeleteProtocolPrescriptionMethod) == null) {
      synchronized (ProtocolPrescriptionServiceGrpc.class) {
        if ((getDeleteProtocolPrescriptionMethod = ProtocolPrescriptionServiceGrpc.getDeleteProtocolPrescriptionMethod) == null) {
          ProtocolPrescriptionServiceGrpc.getDeleteProtocolPrescriptionMethod = getDeleteProtocolPrescriptionMethod =
              io.grpc.MethodDescriptor.<gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteProtocolPrescription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ProtocolPrescriptionServiceMethodDescriptorSupplier("DeleteProtocolPrescription"))
              .build();
        }
      }
    }
    return getDeleteProtocolPrescriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest,
      com.google.protobuf.Empty> getSaveDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SaveData",
      requestType = gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest,
      com.google.protobuf.Empty> getSaveDataMethod() {
    io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest, com.google.protobuf.Empty> getSaveDataMethod;
    if ((getSaveDataMethod = ProtocolPrescriptionServiceGrpc.getSaveDataMethod) == null) {
      synchronized (ProtocolPrescriptionServiceGrpc.class) {
        if ((getSaveDataMethod = ProtocolPrescriptionServiceGrpc.getSaveDataMethod) == null) {
          ProtocolPrescriptionServiceGrpc.getSaveDataMethod = getSaveDataMethod =
              io.grpc.MethodDescriptor.<gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ProtocolPrescriptionServiceMethodDescriptorSupplier("SaveData"))
              .build();
        }
      }
    }
    return getSaveDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest,
      com.google.protobuf.Empty> getUpdateDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateData",
      requestType = gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest,
      com.google.protobuf.Empty> getUpdateDataMethod() {
    io.grpc.MethodDescriptor<gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest, com.google.protobuf.Empty> getUpdateDataMethod;
    if ((getUpdateDataMethod = ProtocolPrescriptionServiceGrpc.getUpdateDataMethod) == null) {
      synchronized (ProtocolPrescriptionServiceGrpc.class) {
        if ((getUpdateDataMethod = ProtocolPrescriptionServiceGrpc.getUpdateDataMethod) == null) {
          ProtocolPrescriptionServiceGrpc.getUpdateDataMethod = getUpdateDataMethod =
              io.grpc.MethodDescriptor.<gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ProtocolPrescriptionServiceMethodDescriptorSupplier("UpdateData"))
              .build();
        }
      }
    }
    return getUpdateDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      gaea.ProtocolPrescription.FrequencyListResponse> getGetFrequencyListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFrequencyList",
      requestType = com.google.protobuf.Empty.class,
      responseType = gaea.ProtocolPrescription.FrequencyListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      gaea.ProtocolPrescription.FrequencyListResponse> getGetFrequencyListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, gaea.ProtocolPrescription.FrequencyListResponse> getGetFrequencyListMethod;
    if ((getGetFrequencyListMethod = ProtocolPrescriptionServiceGrpc.getGetFrequencyListMethod) == null) {
      synchronized (ProtocolPrescriptionServiceGrpc.class) {
        if ((getGetFrequencyListMethod = ProtocolPrescriptionServiceGrpc.getGetFrequencyListMethod) == null) {
          ProtocolPrescriptionServiceGrpc.getGetFrequencyListMethod = getGetFrequencyListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, gaea.ProtocolPrescription.FrequencyListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFrequencyList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaea.ProtocolPrescription.FrequencyListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ProtocolPrescriptionServiceMethodDescriptorSupplier("GetFrequencyList"))
              .build();
        }
      }
    }
    return getGetFrequencyListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ProtocolPrescriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProtocolPrescriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProtocolPrescriptionServiceStub>() {
        @java.lang.Override
        public ProtocolPrescriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProtocolPrescriptionServiceStub(channel, callOptions);
        }
      };
    return ProtocolPrescriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ProtocolPrescriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProtocolPrescriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProtocolPrescriptionServiceBlockingStub>() {
        @java.lang.Override
        public ProtocolPrescriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProtocolPrescriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return ProtocolPrescriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ProtocolPrescriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ProtocolPrescriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ProtocolPrescriptionServiceFutureStub>() {
        @java.lang.Override
        public ProtocolPrescriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ProtocolPrescriptionServiceFutureStub(channel, callOptions);
        }
      };
    return ProtocolPrescriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ProtocolPrescriptionServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public void queryPage(gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest request,
        io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public void getSingle(gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request,
        io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSingleMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除协定方
     * </pre>
     */
    public void deleteProtocolPrescription(gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteProtocolPrescriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加协定方
     * </pre>
     */
    public void saveData(gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新协定方
     * </pre>
     */
    public void updateData(gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateDataMethod(), responseObserver);
    }

    /**
     * <pre>
     * 频次查询接口
     * </pre>
     */
    public void getFrequencyList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.FrequencyListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFrequencyListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest,
                gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse>(
                  this, METHODID_QUERY_PAGE)))
          .addMethod(
            getGetSingleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest,
                gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse>(
                  this, METHODID_GET_SINGLE)))
          .addMethod(
            getDeleteProtocolPrescriptionMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_PROTOCOL_PRESCRIPTION)))
          .addMethod(
            getSaveDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE_DATA)))
          .addMethod(
            getUpdateDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_DATA)))
          .addMethod(
            getGetFrequencyListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                gaea.ProtocolPrescription.FrequencyListResponse>(
                  this, METHODID_GET_FREQUENCY_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class ProtocolPrescriptionServiceStub extends io.grpc.stub.AbstractAsyncStub<ProtocolPrescriptionServiceStub> {
    private ProtocolPrescriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProtocolPrescriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProtocolPrescriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public void queryPage(gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest request,
        io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public void getSingle(gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request,
        io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSingleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除协定方
     * </pre>
     */
    public void deleteProtocolPrescription(gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteProtocolPrescriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加协定方
     * </pre>
     */
    public void saveData(gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新协定方
     * </pre>
     */
    public void updateData(gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 频次查询接口
     * </pre>
     */
    public void getFrequencyList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.FrequencyListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFrequencyListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ProtocolPrescriptionServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ProtocolPrescriptionServiceBlockingStub> {
    private ProtocolPrescriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProtocolPrescriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProtocolPrescriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse queryPage(gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse getSingle(gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSingleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除协定方
     * </pre>
     */
    public com.google.protobuf.Empty deleteProtocolPrescription(gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteProtocolPrescriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加协定方
     * </pre>
     */
    public com.google.protobuf.Empty saveData(gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新协定方
     * </pre>
     */
    public com.google.protobuf.Empty updateData(gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateDataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 频次查询接口
     * </pre>
     */
    public gaea.ProtocolPrescription.FrequencyListResponse getFrequencyList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFrequencyListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ProtocolPrescriptionServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ProtocolPrescriptionServiceFutureStub> {
    private ProtocolPrescriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ProtocolPrescriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ProtocolPrescriptionServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *出库列表单分页查询接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse> queryPage(
        gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse> getSingle(
        gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSingleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除协定方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteProtocolPrescription(
        gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteProtocolPrescriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加协定方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> saveData(
        gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新协定方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateData(
        gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateDataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 频次查询接口
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaea.ProtocolPrescription.FrequencyListResponse> getFrequencyList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFrequencyListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_PAGE = 0;
  private static final int METHODID_GET_SINGLE = 1;
  private static final int METHODID_DELETE_PROTOCOL_PRESCRIPTION = 2;
  private static final int METHODID_SAVE_DATA = 3;
  private static final int METHODID_UPDATE_DATA = 4;
  private static final int METHODID_GET_FREQUENCY_LIST = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ProtocolPrescriptionServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ProtocolPrescriptionServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_PAGE:
          serviceImpl.queryPage((gaea.ProtocolPrescription.ProtocolPrescriptionPageRequest) request,
              (io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.ProtocolPrescriptionPageResponse>) responseObserver);
          break;
        case METHODID_GET_SINGLE:
          serviceImpl.getSingle((gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest) request,
              (io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.ProtocolPrescriptionVOResponse>) responseObserver);
          break;
        case METHODID_DELETE_PROTOCOL_PRESCRIPTION:
          serviceImpl.deleteProtocolPrescription((gaea.ProtocolPrescription.ProtocolPrescriptionIdRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SAVE_DATA:
          serviceImpl.saveData((gaea.ProtocolPrescription.ProtocolPrescriptionAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_DATA:
          serviceImpl.updateData((gaea.ProtocolPrescription.ProtocolPrescriptionModifyRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_FREQUENCY_LIST:
          serviceImpl.getFrequencyList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<gaea.ProtocolPrescription.FrequencyListResponse>) responseObserver);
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

  private static abstract class ProtocolPrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ProtocolPrescriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaea.ProtocolPrescription.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ProtocolPrescriptionService");
    }
  }

  private static final class ProtocolPrescriptionServiceFileDescriptorSupplier
      extends ProtocolPrescriptionServiceBaseDescriptorSupplier {
    ProtocolPrescriptionServiceFileDescriptorSupplier() {}
  }

  private static final class ProtocolPrescriptionServiceMethodDescriptorSupplier
      extends ProtocolPrescriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ProtocolPrescriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ProtocolPrescriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ProtocolPrescriptionServiceFileDescriptorSupplier())
              .addMethod(getQueryPageMethod())
              .addMethod(getGetSingleMethod())
              .addMethod(getDeleteProtocolPrescriptionMethod())
              .addMethod(getSaveDataMethod())
              .addMethod(getUpdateDataMethod())
              .addMethod(getGetFrequencyListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
