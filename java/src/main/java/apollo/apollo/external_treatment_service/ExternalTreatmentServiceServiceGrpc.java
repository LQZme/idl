package apollo.external_treatment_service;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/external_treatment_service/external_treatment_service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentServiceServiceGrpc {

  private ExternalTreatmentServiceServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.external_treatment_service.ExternalTreatmentServiceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest,
      apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest.class,
      responseType = apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest,
      apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest, apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = ExternalTreatmentServiceServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (ExternalTreatmentServiceServiceGrpc.class) {
        if ((getCreateUpdateMethod = ExternalTreatmentServiceServiceGrpc.getCreateUpdateMethod) == null) {
          ExternalTreatmentServiceServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest, apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentServiceServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest,
      apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest.class,
      responseType = apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest,
      apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest, apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse> getListMethod;
    if ((getListMethod = ExternalTreatmentServiceServiceGrpc.getListMethod) == null) {
      synchronized (ExternalTreatmentServiceServiceGrpc.class) {
        if ((getListMethod = ExternalTreatmentServiceServiceGrpc.getListMethod) == null) {
          ExternalTreatmentServiceServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest, apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentServiceServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest,
      apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest.class,
      responseType = apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest,
      apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest, apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> getGetMethod;
    if ((getGetMethod = ExternalTreatmentServiceServiceGrpc.getGetMethod) == null) {
      synchronized (ExternalTreatmentServiceServiceGrpc.class) {
        if ((getGetMethod = ExternalTreatmentServiceServiceGrpc.getGetMethod) == null) {
          ExternalTreatmentServiceServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest, apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentServiceServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentServiceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentServiceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentServiceServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentServiceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentServiceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentServiceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentServiceServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentServiceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentServiceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentServiceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentServiceServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentServiceServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentServiceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建更新外治服务
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest,
                apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest,
                apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest,
                apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService>(
                  this, METHODID_GET)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentServiceServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentServiceServiceStub> {
    private ExternalTreatmentServiceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentServiceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentServiceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建更新外治服务
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public void get(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentServiceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentServiceServiceBlockingStub> {
    private ExternalTreatmentServiceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentServiceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentServiceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建更新外治服务
     * </pre>
     */
    public apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService createUpdate(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse list(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService get(apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentServiceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentServiceServiceFutureStub> {
    private ExternalTreatmentServiceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentServiceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentServiceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建更新外治服务
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> createUpdate(
        apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse> list(
        apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService> get(
        apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;
  private static final int METHODID_LIST = 1;
  private static final int METHODID_GET = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentServiceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentServiceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.CreateUpdateRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.ExternalTreatmentService>) responseObserver);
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

  private static abstract class ExternalTreatmentServiceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentServiceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.external_treatment_service.ExternalTreatmentServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentServiceService");
    }
  }

  private static final class ExternalTreatmentServiceServiceFileDescriptorSupplier
      extends ExternalTreatmentServiceServiceBaseDescriptorSupplier {
    ExternalTreatmentServiceServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentServiceServiceMethodDescriptorSupplier
      extends ExternalTreatmentServiceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentServiceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentServiceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentServiceServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getListMethod())
              .addMethod(getGetMethod())
              .build();
        }
      }
    }
    return result;
  }
}
