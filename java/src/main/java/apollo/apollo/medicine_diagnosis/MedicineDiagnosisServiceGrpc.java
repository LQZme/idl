package apollo.medicine_diagnosis;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/medicine_diagnosis/medicine_diagnosis.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicineDiagnosisServiceGrpc {

  private MedicineDiagnosisServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.medicine_diagnosis.MedicineDiagnosisService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest.class,
      responseType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getListMethod;
    if ((getListMethod = MedicineDiagnosisServiceGrpc.getListMethod) == null) {
      synchronized (MedicineDiagnosisServiceGrpc.class) {
        if ((getListMethod = MedicineDiagnosisServiceGrpc.getListMethod) == null) {
          MedicineDiagnosisServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineDiagnosisServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getSearchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Search",
      requestType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest.class,
      responseType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getSearchMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> getSearchMethod;
    if ((getSearchMethod = MedicineDiagnosisServiceGrpc.getSearchMethod) == null) {
      synchronized (MedicineDiagnosisServiceGrpc.class) {
        if ((getSearchMethod = MedicineDiagnosisServiceGrpc.getSearchMethod) == null) {
          MedicineDiagnosisServiceGrpc.getSearchMethod = getSearchMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Search"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineDiagnosisServiceMethodDescriptorSupplier("Search"))
              .build();
        }
      }
    }
    return getSearchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.class,
      responseType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> getCreateMethod;
    if ((getCreateMethod = MedicineDiagnosisServiceGrpc.getCreateMethod) == null) {
      synchronized (MedicineDiagnosisServiceGrpc.class) {
        if ((getCreateMethod = MedicineDiagnosisServiceGrpc.getCreateMethod) == null) {
          MedicineDiagnosisServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineDiagnosisServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.class,
      responseType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis,
      apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> getUpdateMethod;
    if ((getUpdateMethod = MedicineDiagnosisServiceGrpc.getUpdateMethod) == null) {
      synchronized (MedicineDiagnosisServiceGrpc.class) {
        if ((getUpdateMethod = MedicineDiagnosisServiceGrpc.getUpdateMethod) == null) {
          MedicineDiagnosisServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis, apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineDiagnosisServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = MedicineDiagnosisServiceGrpc.getDeleteMethod) == null) {
      synchronized (MedicineDiagnosisServiceGrpc.class) {
        if ((getDeleteMethod = MedicineDiagnosisServiceGrpc.getDeleteMethod) == null) {
          MedicineDiagnosisServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MedicineDiagnosisServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicineDiagnosisServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineDiagnosisServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineDiagnosisServiceStub>() {
        @java.lang.Override
        public MedicineDiagnosisServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineDiagnosisServiceStub(channel, callOptions);
        }
      };
    return MedicineDiagnosisServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicineDiagnosisServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineDiagnosisServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineDiagnosisServiceBlockingStub>() {
        @java.lang.Override
        public MedicineDiagnosisServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineDiagnosisServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicineDiagnosisServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicineDiagnosisServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicineDiagnosisServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicineDiagnosisServiceFutureStub>() {
        @java.lang.Override
        public MedicineDiagnosisServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicineDiagnosisServiceFutureStub(channel, callOptions);
        }
      };
    return MedicineDiagnosisServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicineDiagnosisServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSearchMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest,
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getSearchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest,
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>(
                  this, METHODID_SEARCH)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis,
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis,
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicineDiagnosisServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicineDiagnosisServiceStub> {
    private MedicineDiagnosisServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineDiagnosisServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineDiagnosisServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public void search(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request,
        io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicineDiagnosisServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicineDiagnosisServiceBlockingStub> {
    private MedicineDiagnosisServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineDiagnosisServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineDiagnosisServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse list(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse search(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSearchMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis create(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis update(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicineDiagnosisServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicineDiagnosisServiceFutureStub> {
    private MedicineDiagnosisServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicineDiagnosisServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicineDiagnosisServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> list(
        apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 搜索
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse> search(
        apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSearchMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> create(
        apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis> update(
        apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_SEARCH = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_UPDATE = 3;
  private static final int METHODID_DELETE = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicineDiagnosisServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicineDiagnosisServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_SEARCH:
          serviceImpl.search((apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.SearchRequest) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis) request,
              (io.grpc.stub.StreamObserver<apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.MedicineDiagnosis>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.DeleteRequest) request,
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

  private static abstract class MedicineDiagnosisServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicineDiagnosisServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.medicine_diagnosis.MedicineDiagnosisOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicineDiagnosisService");
    }
  }

  private static final class MedicineDiagnosisServiceFileDescriptorSupplier
      extends MedicineDiagnosisServiceBaseDescriptorSupplier {
    MedicineDiagnosisServiceFileDescriptorSupplier() {}
  }

  private static final class MedicineDiagnosisServiceMethodDescriptorSupplier
      extends MedicineDiagnosisServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicineDiagnosisServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicineDiagnosisServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicineDiagnosisServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getSearchMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
