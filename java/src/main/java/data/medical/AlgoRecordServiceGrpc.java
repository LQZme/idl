package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * 算法记录
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TAlgoRecord.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AlgoRecordServiceGrpc {

  private AlgoRecordServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.AlgoRecordService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTAlgoRecord",
      requestType = data.medical.AlgoRecord.GetTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.TAlgoRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest,
      data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.GetTAlgoRecordRequest, data.medical.AlgoRecord.TAlgoRecord> getGetTAlgoRecordMethod;
    if ((getGetTAlgoRecordMethod = AlgoRecordServiceGrpc.getGetTAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getGetTAlgoRecordMethod = AlgoRecordServiceGrpc.getGetTAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getGetTAlgoRecordMethod = getGetTAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.GetTAlgoRecordRequest, data.medical.AlgoRecord.TAlgoRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.GetTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.TAlgoRecord.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("GetTAlgoRecord"))
              .build();
        }
      }
    }
    return getGetTAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.CreateTAlgoRecordRequest,
      data.medical.AlgoRecord.CreateTAlgoRecordResponse> getCreateTAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTAlgoRecord",
      requestType = data.medical.AlgoRecord.CreateTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.CreateTAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.CreateTAlgoRecordRequest,
      data.medical.AlgoRecord.CreateTAlgoRecordResponse> getCreateTAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.CreateTAlgoRecordRequest, data.medical.AlgoRecord.CreateTAlgoRecordResponse> getCreateTAlgoRecordMethod;
    if ((getCreateTAlgoRecordMethod = AlgoRecordServiceGrpc.getCreateTAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getCreateTAlgoRecordMethod = AlgoRecordServiceGrpc.getCreateTAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getCreateTAlgoRecordMethod = getCreateTAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.CreateTAlgoRecordRequest, data.medical.AlgoRecord.CreateTAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.CreateTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.CreateTAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("CreateTAlgoRecord"))
              .build();
        }
      }
    }
    return getCreateTAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.UpdateTAlgoRecordRequest,
      data.medical.AlgoRecord.UpdateTAlgoRecordResponse> getUpdateTAlgoRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateTAlgoRecord",
      requestType = data.medical.AlgoRecord.UpdateTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.UpdateTAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.UpdateTAlgoRecordRequest,
      data.medical.AlgoRecord.UpdateTAlgoRecordResponse> getUpdateTAlgoRecordMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.UpdateTAlgoRecordRequest, data.medical.AlgoRecord.UpdateTAlgoRecordResponse> getUpdateTAlgoRecordMethod;
    if ((getUpdateTAlgoRecordMethod = AlgoRecordServiceGrpc.getUpdateTAlgoRecordMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getUpdateTAlgoRecordMethod = AlgoRecordServiceGrpc.getUpdateTAlgoRecordMethod) == null) {
          AlgoRecordServiceGrpc.getUpdateTAlgoRecordMethod = getUpdateTAlgoRecordMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.UpdateTAlgoRecordRequest, data.medical.AlgoRecord.UpdateTAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateTAlgoRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.UpdateTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.UpdateTAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("UpdateTAlgoRecord"))
              .build();
        }
      }
    }
    return getUpdateTAlgoRecordMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.QueryTAlgoRecordRequest,
      data.medical.AlgoRecord.ListAlgoRecordResponse> getQueryTAlgoRecordInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTAlgoRecordInfo",
      requestType = data.medical.AlgoRecord.QueryTAlgoRecordRequest.class,
      responseType = data.medical.AlgoRecord.ListAlgoRecordResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.QueryTAlgoRecordRequest,
      data.medical.AlgoRecord.ListAlgoRecordResponse> getQueryTAlgoRecordInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.QueryTAlgoRecordRequest, data.medical.AlgoRecord.ListAlgoRecordResponse> getQueryTAlgoRecordInfoMethod;
    if ((getQueryTAlgoRecordInfoMethod = AlgoRecordServiceGrpc.getQueryTAlgoRecordInfoMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getQueryTAlgoRecordInfoMethod = AlgoRecordServiceGrpc.getQueryTAlgoRecordInfoMethod) == null) {
          AlgoRecordServiceGrpc.getQueryTAlgoRecordInfoMethod = getQueryTAlgoRecordInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.QueryTAlgoRecordRequest, data.medical.AlgoRecord.ListAlgoRecordResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTAlgoRecordInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.QueryTAlgoRecordRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.ListAlgoRecordResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("QueryTAlgoRecordInfo"))
              .build();
        }
      }
    }
    return getQueryTAlgoRecordInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.AlgoReceiveFinishRequest,
      data.medical.AlgoRecord.AlgoReceiveFinishResponse> getSubAlgoReceiveFinishMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "subAlgoReceiveFinish",
      requestType = data.medical.AlgoRecord.AlgoReceiveFinishRequest.class,
      responseType = data.medical.AlgoRecord.AlgoReceiveFinishResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.AlgoReceiveFinishRequest,
      data.medical.AlgoRecord.AlgoReceiveFinishResponse> getSubAlgoReceiveFinishMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.AlgoReceiveFinishRequest, data.medical.AlgoRecord.AlgoReceiveFinishResponse> getSubAlgoReceiveFinishMethod;
    if ((getSubAlgoReceiveFinishMethod = AlgoRecordServiceGrpc.getSubAlgoReceiveFinishMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getSubAlgoReceiveFinishMethod = AlgoRecordServiceGrpc.getSubAlgoReceiveFinishMethod) == null) {
          AlgoRecordServiceGrpc.getSubAlgoReceiveFinishMethod = getSubAlgoReceiveFinishMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.AlgoReceiveFinishRequest, data.medical.AlgoRecord.AlgoReceiveFinishResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "subAlgoReceiveFinish"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.AlgoReceiveFinishRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.AlgoReceiveFinishResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("subAlgoReceiveFinish"))
              .build();
        }
      }
    }
    return getSubAlgoReceiveFinishMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.CommitDZHCRequest,
      data.medical.AlgoRecord.CommitDZHCResponse> getCommitDZHCMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CommitDZHC",
      requestType = data.medical.AlgoRecord.CommitDZHCRequest.class,
      responseType = data.medical.AlgoRecord.CommitDZHCResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.CommitDZHCRequest,
      data.medical.AlgoRecord.CommitDZHCResponse> getCommitDZHCMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.CommitDZHCRequest, data.medical.AlgoRecord.CommitDZHCResponse> getCommitDZHCMethod;
    if ((getCommitDZHCMethod = AlgoRecordServiceGrpc.getCommitDZHCMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getCommitDZHCMethod = AlgoRecordServiceGrpc.getCommitDZHCMethod) == null) {
          AlgoRecordServiceGrpc.getCommitDZHCMethod = getCommitDZHCMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.CommitDZHCRequest, data.medical.AlgoRecord.CommitDZHCResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CommitDZHC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.CommitDZHCRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.CommitDZHCResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("CommitDZHC"))
              .build();
        }
      }
    }
    return getCommitDZHCMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.AlgoRecord.CommitDZHCRequest,
      data.medical.AlgoRecord.DZHCFinishResponse> getQueryDZHCMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDZHC",
      requestType = data.medical.AlgoRecord.CommitDZHCRequest.class,
      responseType = data.medical.AlgoRecord.DZHCFinishResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.AlgoRecord.CommitDZHCRequest,
      data.medical.AlgoRecord.DZHCFinishResponse> getQueryDZHCMethod() {
    io.grpc.MethodDescriptor<data.medical.AlgoRecord.CommitDZHCRequest, data.medical.AlgoRecord.DZHCFinishResponse> getQueryDZHCMethod;
    if ((getQueryDZHCMethod = AlgoRecordServiceGrpc.getQueryDZHCMethod) == null) {
      synchronized (AlgoRecordServiceGrpc.class) {
        if ((getQueryDZHCMethod = AlgoRecordServiceGrpc.getQueryDZHCMethod) == null) {
          AlgoRecordServiceGrpc.getQueryDZHCMethod = getQueryDZHCMethod =
              io.grpc.MethodDescriptor.<data.medical.AlgoRecord.CommitDZHCRequest, data.medical.AlgoRecord.DZHCFinishResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDZHC"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.CommitDZHCRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.AlgoRecord.DZHCFinishResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AlgoRecordServiceMethodDescriptorSupplier("QueryDZHC"))
              .build();
        }
      }
    }
    return getQueryDZHCMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AlgoRecordServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceStub>() {
        @java.lang.Override
        public AlgoRecordServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AlgoRecordServiceStub(channel, callOptions);
        }
      };
    return AlgoRecordServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AlgoRecordServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceBlockingStub>() {
        @java.lang.Override
        public AlgoRecordServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AlgoRecordServiceBlockingStub(channel, callOptions);
        }
      };
    return AlgoRecordServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AlgoRecordServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AlgoRecordServiceFutureStub>() {
        @java.lang.Override
        public AlgoRecordServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AlgoRecordServiceFutureStub(channel, callOptions);
        }
      };
    return AlgoRecordServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static abstract class AlgoRecordServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询算法记录
     * </pre>
     */
    public void getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 添加算法记录
     * </pre>
     */
    public void createTAlgoRecord(data.medical.AlgoRecord.CreateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CreateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新算法记录
     * </pre>
     */
    public void updateTAlgoRecord(data.medical.AlgoRecord.UpdateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.UpdateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateTAlgoRecordMethod(), responseObserver);
    }

    /**
     * <pre>
     * 分页查询算法记录
     * </pre>
     */
    public void queryTAlgoRecordInfo(data.medical.AlgoRecord.QueryTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ListAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTAlgoRecordInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 订阅算法请求完成
     * </pre>
     */
    public void subAlgoReceiveFinish(data.medical.AlgoRecord.AlgoReceiveFinishRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.AlgoReceiveFinishResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubAlgoReceiveFinishMethod(), responseObserver);
    }

    /**
     * <pre>
     * 请求多诊和参算法
     * </pre>
     */
    public void commitDZHC(data.medical.AlgoRecord.CommitDZHCRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CommitDZHCResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCommitDZHCMethod(), responseObserver);
    }

    /**
     * <pre>
     *查询多诊和参状态结果
     * </pre>
     */
    public void queryDZHC(data.medical.AlgoRecord.CommitDZHCRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.DZHCFinishResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDZHCMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.GetTAlgoRecordRequest,
                data.medical.AlgoRecord.TAlgoRecord>(
                  this, METHODID_GET_TALGO_RECORD)))
          .addMethod(
            getCreateTAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.CreateTAlgoRecordRequest,
                data.medical.AlgoRecord.CreateTAlgoRecordResponse>(
                  this, METHODID_CREATE_TALGO_RECORD)))
          .addMethod(
            getUpdateTAlgoRecordMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.UpdateTAlgoRecordRequest,
                data.medical.AlgoRecord.UpdateTAlgoRecordResponse>(
                  this, METHODID_UPDATE_TALGO_RECORD)))
          .addMethod(
            getQueryTAlgoRecordInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.QueryTAlgoRecordRequest,
                data.medical.AlgoRecord.ListAlgoRecordResponse>(
                  this, METHODID_QUERY_TALGO_RECORD_INFO)))
          .addMethod(
            getSubAlgoReceiveFinishMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                data.medical.AlgoRecord.AlgoReceiveFinishRequest,
                data.medical.AlgoRecord.AlgoReceiveFinishResponse>(
                  this, METHODID_SUB_ALGO_RECEIVE_FINISH)))
          .addMethod(
            getCommitDZHCMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.CommitDZHCRequest,
                data.medical.AlgoRecord.CommitDZHCResponse>(
                  this, METHODID_COMMIT_DZHC)))
          .addMethod(
            getQueryDZHCMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.AlgoRecord.CommitDZHCRequest,
                data.medical.AlgoRecord.DZHCFinishResponse>(
                  this, METHODID_QUERY_DZHC)))
          .build();
    }
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static final class AlgoRecordServiceStub extends io.grpc.stub.AbstractAsyncStub<AlgoRecordServiceStub> {
    private AlgoRecordServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AlgoRecordServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AlgoRecordServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询算法记录
     * </pre>
     */
    public void getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 添加算法记录
     * </pre>
     */
    public void createTAlgoRecord(data.medical.AlgoRecord.CreateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CreateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新算法记录
     * </pre>
     */
    public void updateTAlgoRecord(data.medical.AlgoRecord.UpdateTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.UpdateTAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateTAlgoRecordMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 分页查询算法记录
     * </pre>
     */
    public void queryTAlgoRecordInfo(data.medical.AlgoRecord.QueryTAlgoRecordRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ListAlgoRecordResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTAlgoRecordInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 订阅算法请求完成
     * </pre>
     */
    public void subAlgoReceiveFinish(data.medical.AlgoRecord.AlgoReceiveFinishRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.AlgoReceiveFinishResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubAlgoReceiveFinishMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 请求多诊和参算法
     * </pre>
     */
    public void commitDZHC(data.medical.AlgoRecord.CommitDZHCRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CommitDZHCResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCommitDZHCMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *查询多诊和参状态结果
     * </pre>
     */
    public void queryDZHC(data.medical.AlgoRecord.CommitDZHCRequest request,
        io.grpc.stub.StreamObserver<data.medical.AlgoRecord.DZHCFinishResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDZHCMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static final class AlgoRecordServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AlgoRecordServiceBlockingStub> {
    private AlgoRecordServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AlgoRecordServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AlgoRecordServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询算法记录
     * </pre>
     */
    public data.medical.AlgoRecord.TAlgoRecord getTAlgoRecord(data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 添加算法记录
     * </pre>
     */
    public data.medical.AlgoRecord.CreateTAlgoRecordResponse createTAlgoRecord(data.medical.AlgoRecord.CreateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新算法记录
     * </pre>
     */
    public data.medical.AlgoRecord.UpdateTAlgoRecordResponse updateTAlgoRecord(data.medical.AlgoRecord.UpdateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateTAlgoRecordMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 分页查询算法记录
     * </pre>
     */
    public data.medical.AlgoRecord.ListAlgoRecordResponse queryTAlgoRecordInfo(data.medical.AlgoRecord.QueryTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTAlgoRecordInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 订阅算法请求完成
     * </pre>
     */
    public java.util.Iterator<data.medical.AlgoRecord.AlgoReceiveFinishResponse> subAlgoReceiveFinish(
        data.medical.AlgoRecord.AlgoReceiveFinishRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubAlgoReceiveFinishMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 请求多诊和参算法
     * </pre>
     */
    public data.medical.AlgoRecord.CommitDZHCResponse commitDZHC(data.medical.AlgoRecord.CommitDZHCRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCommitDZHCMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *查询多诊和参状态结果
     * </pre>
     */
    public data.medical.AlgoRecord.DZHCFinishResponse queryDZHC(data.medical.AlgoRecord.CommitDZHCRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDZHCMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * 算法记录
   * </pre>
   */
  public static final class AlgoRecordServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AlgoRecordServiceFutureStub> {
    private AlgoRecordServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AlgoRecordServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AlgoRecordServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询算法记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.TAlgoRecord> getTAlgoRecord(
        data.medical.AlgoRecord.GetTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 添加算法记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.CreateTAlgoRecordResponse> createTAlgoRecord(
        data.medical.AlgoRecord.CreateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新算法记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.UpdateTAlgoRecordResponse> updateTAlgoRecord(
        data.medical.AlgoRecord.UpdateTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateTAlgoRecordMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 分页查询算法记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.ListAlgoRecordResponse> queryTAlgoRecordInfo(
        data.medical.AlgoRecord.QueryTAlgoRecordRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTAlgoRecordInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 请求多诊和参算法
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.CommitDZHCResponse> commitDZHC(
        data.medical.AlgoRecord.CommitDZHCRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCommitDZHCMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *查询多诊和参状态结果
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.AlgoRecord.DZHCFinishResponse> queryDZHC(
        data.medical.AlgoRecord.CommitDZHCRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDZHCMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TALGO_RECORD = 0;
  private static final int METHODID_CREATE_TALGO_RECORD = 1;
  private static final int METHODID_UPDATE_TALGO_RECORD = 2;
  private static final int METHODID_QUERY_TALGO_RECORD_INFO = 3;
  private static final int METHODID_SUB_ALGO_RECEIVE_FINISH = 4;
  private static final int METHODID_COMMIT_DZHC = 5;
  private static final int METHODID_QUERY_DZHC = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AlgoRecordServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AlgoRecordServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TALGO_RECORD:
          serviceImpl.getTAlgoRecord((data.medical.AlgoRecord.GetTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.TAlgoRecord>) responseObserver);
          break;
        case METHODID_CREATE_TALGO_RECORD:
          serviceImpl.createTAlgoRecord((data.medical.AlgoRecord.CreateTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CreateTAlgoRecordResponse>) responseObserver);
          break;
        case METHODID_UPDATE_TALGO_RECORD:
          serviceImpl.updateTAlgoRecord((data.medical.AlgoRecord.UpdateTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.UpdateTAlgoRecordResponse>) responseObserver);
          break;
        case METHODID_QUERY_TALGO_RECORD_INFO:
          serviceImpl.queryTAlgoRecordInfo((data.medical.AlgoRecord.QueryTAlgoRecordRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.ListAlgoRecordResponse>) responseObserver);
          break;
        case METHODID_SUB_ALGO_RECEIVE_FINISH:
          serviceImpl.subAlgoReceiveFinish((data.medical.AlgoRecord.AlgoReceiveFinishRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.AlgoReceiveFinishResponse>) responseObserver);
          break;
        case METHODID_COMMIT_DZHC:
          serviceImpl.commitDZHC((data.medical.AlgoRecord.CommitDZHCRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.CommitDZHCResponse>) responseObserver);
          break;
        case METHODID_QUERY_DZHC:
          serviceImpl.queryDZHC((data.medical.AlgoRecord.CommitDZHCRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.AlgoRecord.DZHCFinishResponse>) responseObserver);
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

  private static abstract class AlgoRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AlgoRecordServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.AlgoRecord.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AlgoRecordService");
    }
  }

  private static final class AlgoRecordServiceFileDescriptorSupplier
      extends AlgoRecordServiceBaseDescriptorSupplier {
    AlgoRecordServiceFileDescriptorSupplier() {}
  }

  private static final class AlgoRecordServiceMethodDescriptorSupplier
      extends AlgoRecordServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AlgoRecordServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AlgoRecordServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AlgoRecordServiceFileDescriptorSupplier())
              .addMethod(getGetTAlgoRecordMethod())
              .addMethod(getCreateTAlgoRecordMethod())
              .addMethod(getUpdateTAlgoRecordMethod())
              .addMethod(getQueryTAlgoRecordInfoMethod())
              .addMethod(getSubAlgoReceiveFinishMethod())
              .addMethod(getCommitDZHCMethod())
              .addMethod(getQueryDZHCMethod())
              .build();
        }
      }
    }
    return result;
  }
}
