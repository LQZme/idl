package apollo.tonguePulse;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/tongue_pulse/tongue_pulse.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TonguePulseServiceGrpc {

  private TonguePulseServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.tongue_pulse.TonguePulseService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.ListRequest,
      apollo.tonguePulse.TonguePulseOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.tonguePulse.TonguePulseOuterClass.ListRequest.class,
      responseType = apollo.tonguePulse.TonguePulseOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.ListRequest,
      apollo.tonguePulse.TonguePulseOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.ListRequest, apollo.tonguePulse.TonguePulseOuterClass.ListResponse> getListMethod;
    if ((getListMethod = TonguePulseServiceGrpc.getListMethod) == null) {
      synchronized (TonguePulseServiceGrpc.class) {
        if ((getListMethod = TonguePulseServiceGrpc.getListMethod) == null) {
          TonguePulseServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.tonguePulse.TonguePulseOuterClass.ListRequest, apollo.tonguePulse.TonguePulseOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TonguePulseServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse,
      apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.class,
      responseType = apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse,
      apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse, apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> getCreateMethod;
    if ((getCreateMethod = TonguePulseServiceGrpc.getCreateMethod) == null) {
      synchronized (TonguePulseServiceGrpc.class) {
        if ((getCreateMethod = TonguePulseServiceGrpc.getCreateMethod) == null) {
          TonguePulseServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse, apollo.tonguePulse.TonguePulseOuterClass.TonguePulse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.getDefaultInstance()))
              .setSchemaDescriptor(new TonguePulseServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse,
      apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.class,
      responseType = apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse,
      apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse, apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> getUpdateMethod;
    if ((getUpdateMethod = TonguePulseServiceGrpc.getUpdateMethod) == null) {
      synchronized (TonguePulseServiceGrpc.class) {
        if ((getUpdateMethod = TonguePulseServiceGrpc.getUpdateMethod) == null) {
          TonguePulseServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse, apollo.tonguePulse.TonguePulseOuterClass.TonguePulse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.TonguePulse.getDefaultInstance()))
              .setSchemaDescriptor(new TonguePulseServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = TonguePulseServiceGrpc.getDeleteMethod) == null) {
      synchronized (TonguePulseServiceGrpc.class) {
        if ((getDeleteMethod = TonguePulseServiceGrpc.getDeleteMethod) == null) {
          TonguePulseServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new TonguePulseServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest,
      apollo.tonguePulse.TonguePulseOuterClass.ListResponse> getGetAiTongueMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAiTongue",
      requestType = apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest.class,
      responseType = apollo.tonguePulse.TonguePulseOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest,
      apollo.tonguePulse.TonguePulseOuterClass.ListResponse> getGetAiTongueMethod() {
    io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest, apollo.tonguePulse.TonguePulseOuterClass.ListResponse> getGetAiTongueMethod;
    if ((getGetAiTongueMethod = TonguePulseServiceGrpc.getGetAiTongueMethod) == null) {
      synchronized (TonguePulseServiceGrpc.class) {
        if ((getGetAiTongueMethod = TonguePulseServiceGrpc.getGetAiTongueMethod) == null) {
          TonguePulseServiceGrpc.getGetAiTongueMethod = getGetAiTongueMethod =
              io.grpc.MethodDescriptor.<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest, apollo.tonguePulse.TonguePulseOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAiTongue"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TonguePulseServiceMethodDescriptorSupplier("GetAiTongue"))
              .build();
        }
      }
    }
    return getGetAiTongueMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest,
      apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse> getGetAiTonguePulseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAiTonguePulse",
      requestType = apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest.class,
      responseType = apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest,
      apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse> getGetAiTonguePulseMethod() {
    io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest, apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse> getGetAiTonguePulseMethod;
    if ((getGetAiTonguePulseMethod = TonguePulseServiceGrpc.getGetAiTonguePulseMethod) == null) {
      synchronized (TonguePulseServiceGrpc.class) {
        if ((getGetAiTonguePulseMethod = TonguePulseServiceGrpc.getGetAiTonguePulseMethod) == null) {
          TonguePulseServiceGrpc.getGetAiTonguePulseMethod = getGetAiTonguePulseMethod =
              io.grpc.MethodDescriptor.<apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest, apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAiTonguePulse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TonguePulseServiceMethodDescriptorSupplier("GetAiTonguePulse"))
              .build();
        }
      }
    }
    return getGetAiTonguePulseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest,
      apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse> getGetMutexMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetMutex",
      requestType = apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest.class,
      responseType = apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest,
      apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse> getGetMutexMethod() {
    io.grpc.MethodDescriptor<apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest, apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse> getGetMutexMethod;
    if ((getGetMutexMethod = TonguePulseServiceGrpc.getGetMutexMethod) == null) {
      synchronized (TonguePulseServiceGrpc.class) {
        if ((getGetMutexMethod = TonguePulseServiceGrpc.getGetMutexMethod) == null) {
          TonguePulseServiceGrpc.getGetMutexMethod = getGetMutexMethod =
              io.grpc.MethodDescriptor.<apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest, apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetMutex"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TonguePulseServiceMethodDescriptorSupplier("GetMutex"))
              .build();
        }
      }
    }
    return getGetMutexMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TonguePulseServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TonguePulseServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TonguePulseServiceStub>() {
        @java.lang.Override
        public TonguePulseServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TonguePulseServiceStub(channel, callOptions);
        }
      };
    return TonguePulseServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TonguePulseServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TonguePulseServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TonguePulseServiceBlockingStub>() {
        @java.lang.Override
        public TonguePulseServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TonguePulseServiceBlockingStub(channel, callOptions);
        }
      };
    return TonguePulseServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TonguePulseServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TonguePulseServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TonguePulseServiceFutureStub>() {
        @java.lang.Override
        public TonguePulseServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TonguePulseServiceFutureStub(channel, callOptions);
        }
      };
    return TonguePulseServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TonguePulseServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.tonguePulse.TonguePulseOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取AI舌诊
     * </pre>
     */
    public void getAiTongue(apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAiTongueMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取AI舌诊脉诊
     * </pre>
     */
    public void getAiTonguePulse(apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAiTonguePulseMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据多个舌、脉象code获取相斥的code
     * </pre>
     */
    public void getMutex(apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMutexMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tonguePulse.TonguePulseOuterClass.ListRequest,
                apollo.tonguePulse.TonguePulseOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tonguePulse.TonguePulseOuterClass.TonguePulse,
                apollo.tonguePulse.TonguePulseOuterClass.TonguePulse>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tonguePulse.TonguePulseOuterClass.TonguePulse,
                apollo.tonguePulse.TonguePulseOuterClass.TonguePulse>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getGetAiTongueMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest,
                apollo.tonguePulse.TonguePulseOuterClass.ListResponse>(
                  this, METHODID_GET_AI_TONGUE)))
          .addMethod(
            getGetAiTonguePulseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest,
                apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse>(
                  this, METHODID_GET_AI_TONGUE_PULSE)))
          .addMethod(
            getGetMutexMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest,
                apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse>(
                  this, METHODID_GET_MUTEX)))
          .build();
    }
  }

  /**
   */
  public static final class TonguePulseServiceStub extends io.grpc.stub.AbstractAsyncStub<TonguePulseServiceStub> {
    private TonguePulseServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TonguePulseServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TonguePulseServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.tonguePulse.TonguePulseOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取AI舌诊
     * </pre>
     */
    public void getAiTongue(apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAiTongueMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取AI舌诊脉诊
     * </pre>
     */
    public void getAiTonguePulse(apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAiTonguePulseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据多个舌、脉象code获取相斥的code
     * </pre>
     */
    public void getMutex(apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest request,
        io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMutexMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TonguePulseServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TonguePulseServiceBlockingStub> {
    private TonguePulseServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TonguePulseServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TonguePulseServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.tonguePulse.TonguePulseOuterClass.ListResponse list(apollo.tonguePulse.TonguePulseOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.tonguePulse.TonguePulseOuterClass.TonguePulse create(apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.tonguePulse.TonguePulseOuterClass.TonguePulse update(apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取AI舌诊
     * </pre>
     */
    public apollo.tonguePulse.TonguePulseOuterClass.ListResponse getAiTongue(apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAiTongueMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取AI舌诊脉诊
     * </pre>
     */
    public apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse getAiTonguePulse(apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAiTonguePulseMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据多个舌、脉象code获取相斥的code
     * </pre>
     */
    public apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse getMutex(apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMutexMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TonguePulseServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TonguePulseServiceFutureStub> {
    private TonguePulseServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TonguePulseServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TonguePulseServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tonguePulse.TonguePulseOuterClass.ListResponse> list(
        apollo.tonguePulse.TonguePulseOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> create(
        apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse> update(
        apollo.tonguePulse.TonguePulseOuterClass.TonguePulse request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取AI舌诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tonguePulse.TonguePulseOuterClass.ListResponse> getAiTongue(
        apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAiTongueMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取AI舌诊脉诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse> getAiTonguePulse(
        apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAiTonguePulseMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据多个舌、脉象code获取相斥的code
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse> getMutex(
        apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMutexMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_DELETE = 3;
  private static final int METHODID_GET_AI_TONGUE = 4;
  private static final int METHODID_GET_AI_TONGUE_PULSE = 5;
  private static final int METHODID_GET_MUTEX = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TonguePulseServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TonguePulseServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.tonguePulse.TonguePulseOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.tonguePulse.TonguePulseOuterClass.TonguePulse) request,
              (io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.tonguePulse.TonguePulseOuterClass.TonguePulse) request,
              (io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.TonguePulse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.tonguePulse.TonguePulseOuterClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_AI_TONGUE:
          serviceImpl.getAiTongue((apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest) request,
              (io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_GET_AI_TONGUE_PULSE:
          serviceImpl.getAiTonguePulse((apollo.tonguePulse.TonguePulseOuterClass.GetAiTongueRequest) request,
              (io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.GetAiTonguePulseResponse>) responseObserver);
          break;
        case METHODID_GET_MUTEX:
          serviceImpl.getMutex((apollo.tonguePulse.TonguePulseOuterClass.GetMutexRequest) request,
              (io.grpc.stub.StreamObserver<apollo.tonguePulse.TonguePulseOuterClass.GetMutexResponse>) responseObserver);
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

  private static abstract class TonguePulseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TonguePulseServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.tonguePulse.TonguePulseOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TonguePulseService");
    }
  }

  private static final class TonguePulseServiceFileDescriptorSupplier
      extends TonguePulseServiceBaseDescriptorSupplier {
    TonguePulseServiceFileDescriptorSupplier() {}
  }

  private static final class TonguePulseServiceMethodDescriptorSupplier
      extends TonguePulseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TonguePulseServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TonguePulseServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TonguePulseServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getGetAiTongueMethod())
              .addMethod(getGetAiTonguePulseMethod())
              .addMethod(getGetMutexMethod())
              .build();
        }
      }
    }
    return result;
  }
}
