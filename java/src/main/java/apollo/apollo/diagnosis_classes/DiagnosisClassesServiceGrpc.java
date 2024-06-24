package apollo.diagnosis_classes;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/diagnosis_classes/diagnosis_classes.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DiagnosisClassesServiceGrpc {

  private DiagnosisClassesServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.diagnosis_classes.DiagnosisClassesService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest,
      apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest.class,
      responseType = apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest,
      apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest, apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse> getListMethod;
    if ((getListMethod = DiagnosisClassesServiceGrpc.getListMethod) == null) {
      synchronized (DiagnosisClassesServiceGrpc.class) {
        if ((getListMethod = DiagnosisClassesServiceGrpc.getListMethod) == null) {
          DiagnosisClassesServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest, apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DiagnosisClassesServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest,
      com.google.protobuf.Empty> getChangeClassesStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeClassesStatus",
      requestType = apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest,
      com.google.protobuf.Empty> getChangeClassesStatusMethod() {
    io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest, com.google.protobuf.Empty> getChangeClassesStatusMethod;
    if ((getChangeClassesStatusMethod = DiagnosisClassesServiceGrpc.getChangeClassesStatusMethod) == null) {
      synchronized (DiagnosisClassesServiceGrpc.class) {
        if ((getChangeClassesStatusMethod = DiagnosisClassesServiceGrpc.getChangeClassesStatusMethod) == null) {
          DiagnosisClassesServiceGrpc.getChangeClassesStatusMethod = getChangeClassesStatusMethod =
              io.grpc.MethodDescriptor.<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeClassesStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DiagnosisClassesServiceMethodDescriptorSupplier("ChangeClassesStatus"))
              .build();
        }
      }
    }
    return getChangeClassesStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest,
      com.google.protobuf.Empty> getBathChangeReferenceStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BathChangeReferenceStatus",
      requestType = apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest,
      com.google.protobuf.Empty> getBathChangeReferenceStatusMethod() {
    io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest, com.google.protobuf.Empty> getBathChangeReferenceStatusMethod;
    if ((getBathChangeReferenceStatusMethod = DiagnosisClassesServiceGrpc.getBathChangeReferenceStatusMethod) == null) {
      synchronized (DiagnosisClassesServiceGrpc.class) {
        if ((getBathChangeReferenceStatusMethod = DiagnosisClassesServiceGrpc.getBathChangeReferenceStatusMethod) == null) {
          DiagnosisClassesServiceGrpc.getBathChangeReferenceStatusMethod = getBathChangeReferenceStatusMethod =
              io.grpc.MethodDescriptor.<apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BathChangeReferenceStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DiagnosisClassesServiceMethodDescriptorSupplier("BathChangeReferenceStatus"))
              .build();
        }
      }
    }
    return getBathChangeReferenceStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = DiagnosisClassesServiceGrpc.getCreateMethod) == null) {
      synchronized (DiagnosisClassesServiceGrpc.class) {
        if ((getCreateMethod = DiagnosisClassesServiceGrpc.getCreateMethod) == null) {
          DiagnosisClassesServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DiagnosisClassesServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = DiagnosisClassesServiceGrpc.getUpdateMethod) == null) {
      synchronized (DiagnosisClassesServiceGrpc.class) {
        if ((getUpdateMethod = DiagnosisClassesServiceGrpc.getUpdateMethod) == null) {
          DiagnosisClassesServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DiagnosisClassesServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = DiagnosisClassesServiceGrpc.getDeleteMethod) == null) {
      synchronized (DiagnosisClassesServiceGrpc.class) {
        if ((getDeleteMethod = DiagnosisClassesServiceGrpc.getDeleteMethod) == null) {
          DiagnosisClassesServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DiagnosisClassesServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DiagnosisClassesServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DiagnosisClassesServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DiagnosisClassesServiceStub>() {
        @java.lang.Override
        public DiagnosisClassesServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DiagnosisClassesServiceStub(channel, callOptions);
        }
      };
    return DiagnosisClassesServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DiagnosisClassesServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DiagnosisClassesServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DiagnosisClassesServiceBlockingStub>() {
        @java.lang.Override
        public DiagnosisClassesServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DiagnosisClassesServiceBlockingStub(channel, callOptions);
        }
      };
    return DiagnosisClassesServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DiagnosisClassesServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DiagnosisClassesServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DiagnosisClassesServiceFutureStub>() {
        @java.lang.Override
        public DiagnosisClassesServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DiagnosisClassesServiceFutureStub(channel, callOptions);
        }
      };
    return DiagnosisClassesServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class DiagnosisClassesServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取班次列表
     * </pre>
     */
    public void list(apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest request,
        io.grpc.stub.StreamObserver<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 班次 启用、停用
     * </pre>
     */
    public void changeClassesStatus(apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeClassesStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 班次 引用状态批量修改
     * </pre>
     */
    public void bathChangeReferenceStatus(apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBathChangeReferenceStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建 班次
     * </pre>
     */
    public void create(apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新 班次
     * </pre>
     */
    public void update(apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除 班次
     * </pre>
     */
    public void delete(apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest,
                apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getChangeClassesStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_CLASSES_STATUS)))
          .addMethod(
            getBathChangeReferenceStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_BATH_CHANGE_REFERENCE_STATUS)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class DiagnosisClassesServiceStub extends io.grpc.stub.AbstractAsyncStub<DiagnosisClassesServiceStub> {
    private DiagnosisClassesServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DiagnosisClassesServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DiagnosisClassesServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取班次列表
     * </pre>
     */
    public void list(apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest request,
        io.grpc.stub.StreamObserver<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 班次 启用、停用
     * </pre>
     */
    public void changeClassesStatus(apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeClassesStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 班次 引用状态批量修改
     * </pre>
     */
    public void bathChangeReferenceStatus(apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBathChangeReferenceStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建 班次
     * </pre>
     */
    public void create(apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新 班次
     * </pre>
     */
    public void update(apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除 班次
     * </pre>
     */
    public void delete(apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DiagnosisClassesServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DiagnosisClassesServiceBlockingStub> {
    private DiagnosisClassesServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DiagnosisClassesServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DiagnosisClassesServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取班次列表
     * </pre>
     */
    public apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse list(apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 班次 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeClassesStatus(apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeClassesStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 班次 引用状态批量修改
     * </pre>
     */
    public com.google.protobuf.Empty bathChangeReferenceStatus(apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBathChangeReferenceStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建 班次
     * </pre>
     */
    public com.google.protobuf.Empty create(apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新 班次
     * </pre>
     */
    public com.google.protobuf.Empty update(apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除 班次
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DiagnosisClassesServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DiagnosisClassesServiceFutureStub> {
    private DiagnosisClassesServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DiagnosisClassesServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DiagnosisClassesServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取班次列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse> list(
        apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 班次 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeClassesStatus(
        apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeClassesStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 班次 引用状态批量修改
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> bathChangeReferenceStatus(
        apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBathChangeReferenceStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建 班次
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新 班次
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除 班次
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CHANGE_CLASSES_STATUS = 1;
  private static final int METHODID_BATH_CHANGE_REFERENCE_STATUS = 2;
  private static final int METHODID_CREATE = 3;
  private static final int METHODID_UPDATE = 4;
  private static final int METHODID_DELETE = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DiagnosisClassesServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DiagnosisClassesServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesRequest) request,
              (io.grpc.stub.StreamObserver<apollo.diagnosis_classes.DiagnosisClassesOuterClass.ListClassesResponse>) responseObserver);
          break;
        case METHODID_CHANGE_CLASSES_STATUS:
          serviceImpl.changeClassesStatus((apollo.diagnosis_classes.DiagnosisClassesOuterClass.ChangeClassesStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_BATH_CHANGE_REFERENCE_STATUS:
          serviceImpl.bathChangeReferenceStatus((apollo.diagnosis_classes.DiagnosisClassesOuterClass.batchChangeReferenceStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.diagnosis_classes.DiagnosisClassesOuterClass.CreateClassesRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.diagnosis_classes.DiagnosisClassesOuterClass.UpdateClassesRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.diagnosis_classes.DiagnosisClassesOuterClass.DeleteClassesRequest) request,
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

  private static abstract class DiagnosisClassesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DiagnosisClassesServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.diagnosis_classes.DiagnosisClassesOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DiagnosisClassesService");
    }
  }

  private static final class DiagnosisClassesServiceFileDescriptorSupplier
      extends DiagnosisClassesServiceBaseDescriptorSupplier {
    DiagnosisClassesServiceFileDescriptorSupplier() {}
  }

  private static final class DiagnosisClassesServiceMethodDescriptorSupplier
      extends DiagnosisClassesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DiagnosisClassesServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DiagnosisClassesServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DiagnosisClassesServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getChangeClassesStatusMethod())
              .addMethod(getBathChangeReferenceStatusMethod())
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
