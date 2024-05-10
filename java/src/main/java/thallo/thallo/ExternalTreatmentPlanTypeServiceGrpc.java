package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/plantype/plantype.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentPlanTypeServiceGrpc {

  private ExternalTreatmentPlanTypeServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.ExternalTreatmentPlanTypeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.PageRequest,
      thallo.ThalloExternalTreatmentPlanType.PageResponse> getPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "page",
      requestType = thallo.ThalloExternalTreatmentPlanType.PageRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.PageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.PageRequest,
      thallo.ThalloExternalTreatmentPlanType.PageResponse> getPageMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.PageRequest, thallo.ThalloExternalTreatmentPlanType.PageResponse> getPageMethod;
    if ((getPageMethod = ExternalTreatmentPlanTypeServiceGrpc.getPageMethod) == null) {
      synchronized (ExternalTreatmentPlanTypeServiceGrpc.class) {
        if ((getPageMethod = ExternalTreatmentPlanTypeServiceGrpc.getPageMethod) == null) {
          ExternalTreatmentPlanTypeServiceGrpc.getPageMethod = getPageMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.PageRequest, thallo.ThalloExternalTreatmentPlanType.PageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "page"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.PageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.PageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanTypeServiceMethodDescriptorSupplier("page"))
              .build();
        }
      }
    }
    return getPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ListResponse> getEnableListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableList",
      requestType = com.google.protobuf.Empty.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ListResponse> getEnableListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ListResponse> getEnableListMethod;
    if ((getEnableListMethod = ExternalTreatmentPlanTypeServiceGrpc.getEnableListMethod) == null) {
      synchronized (ExternalTreatmentPlanTypeServiceGrpc.class) {
        if ((getEnableListMethod = ExternalTreatmentPlanTypeServiceGrpc.getEnableListMethod) == null) {
          ExternalTreatmentPlanTypeServiceGrpc.getEnableListMethod = getEnableListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanTypeServiceMethodDescriptorSupplier("EnableList"))
              .build();
        }
      }
    }
    return getEnableListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = ExternalTreatmentPlanTypeServiceGrpc.getCreateMethod) == null) {
      synchronized (ExternalTreatmentPlanTypeServiceGrpc.class) {
        if ((getCreateMethod = ExternalTreatmentPlanTypeServiceGrpc.getCreateMethod) == null) {
          ExternalTreatmentPlanTypeServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanTypeServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = ExternalTreatmentPlanTypeServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (ExternalTreatmentPlanTypeServiceGrpc.class) {
        if ((getChangeStatusMethod = ExternalTreatmentPlanTypeServiceGrpc.getChangeStatusMethod) == null) {
          ExternalTreatmentPlanTypeServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentPlanTypeServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentPlanTypeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanTypeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanTypeServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanTypeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanTypeServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanTypeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentPlanTypeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanTypeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanTypeServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanTypeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanTypeServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanTypeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentPlanTypeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanTypeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentPlanTypeServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentPlanTypeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentPlanTypeServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentPlanTypeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentPlanTypeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public void page(thallo.ThalloExternalTreatmentPlanType.PageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.PageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public void enableList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.PageRequest,
                thallo.ThalloExternalTreatmentPlanType.PageResponse>(
                  this, METHODID_PAGE)))
          .addMethod(
            getEnableListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                thallo.ThalloExternalTreatmentPlanType.ListResponse>(
                  this, METHODID_ENABLE_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentPlanTypeServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentPlanTypeServiceStub> {
    private ExternalTreatmentPlanTypeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanTypeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanTypeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public void page(thallo.ThalloExternalTreatmentPlanType.PageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.PageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public void enableList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentPlanTypeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentPlanTypeServiceBlockingStub> {
    private ExternalTreatmentPlanTypeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanTypeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanTypeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.PageResponse page(thallo.ThalloExternalTreatmentPlanType.PageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.ListResponse enableList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.protobuf.Empty create(thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentPlanTypeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentPlanTypeServiceFutureStub> {
    private ExternalTreatmentPlanTypeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentPlanTypeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentPlanTypeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.PageResponse> page(
        thallo.ThalloExternalTreatmentPlanType.PageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.ListResponse> enableList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PAGE = 0;
  private static final int METHODID_ENABLE_LIST = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_CHANGE_STATUS = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentPlanTypeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentPlanTypeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PAGE:
          serviceImpl.page((thallo.ThalloExternalTreatmentPlanType.PageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.PageResponse>) responseObserver);
          break;
        case METHODID_ENABLE_LIST:
          serviceImpl.enableList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest) request,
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

  private static abstract class ExternalTreatmentPlanTypeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentPlanTypeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloExternalTreatmentPlanType.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentPlanTypeService");
    }
  }

  private static final class ExternalTreatmentPlanTypeServiceFileDescriptorSupplier
      extends ExternalTreatmentPlanTypeServiceBaseDescriptorSupplier {
    ExternalTreatmentPlanTypeServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentPlanTypeServiceMethodDescriptorSupplier
      extends ExternalTreatmentPlanTypeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentPlanTypeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentPlanTypeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentPlanTypeServiceFileDescriptorSupplier())
              .addMethod(getPageMethod())
              .addMethod(getEnableListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getChangeStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
