package apollo.examination_medical_advice;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/examination_medical_advice/examination_medical_advice.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExaminationMedicalAdviceServiceGrpc {

  private ExaminationMedicalAdviceServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.examination_medical_advice.ExaminationMedicalAdviceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest.class,
      responseType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateMethod;
    if ((getCreateMethod = ExaminationMedicalAdviceServiceGrpc.getCreateMethod) == null) {
      synchronized (ExaminationMedicalAdviceServiceGrpc.class) {
        if ((getCreateMethod = ExaminationMedicalAdviceServiceGrpc.getCreateMethod) == null) {
          ExaminationMedicalAdviceServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExaminationMedicalAdviceServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest.class,
      responseType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse> getGetMethod;
    if ((getGetMethod = ExaminationMedicalAdviceServiceGrpc.getGetMethod) == null) {
      synchronized (ExaminationMedicalAdviceServiceGrpc.class) {
        if ((getGetMethod = ExaminationMedicalAdviceServiceGrpc.getGetMethod) == null) {
          ExaminationMedicalAdviceServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExaminationMedicalAdviceServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse> getGetSiteListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSiteList",
      requestType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest.class,
      responseType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse> getGetSiteListMethod() {
    io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse> getGetSiteListMethod;
    if ((getGetSiteListMethod = ExaminationMedicalAdviceServiceGrpc.getGetSiteListMethod) == null) {
      synchronized (ExaminationMedicalAdviceServiceGrpc.class) {
        if ((getGetSiteListMethod = ExaminationMedicalAdviceServiceGrpc.getGetSiteListMethod) == null) {
          ExaminationMedicalAdviceServiceGrpc.getGetSiteListMethod = getGetSiteListMethod =
              io.grpc.MethodDescriptor.<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSiteList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExaminationMedicalAdviceServiceMethodDescriptorSupplier("GetSiteList"))
              .build();
        }
      }
    }
    return getGetSiteListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest.class,
      responseType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = ExaminationMedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (ExaminationMedicalAdviceServiceGrpc.class) {
        if ((getCreateUpdateMethod = ExaminationMedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
          ExaminationMedicalAdviceServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExaminationMedicalAdviceServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExaminationMedicalAdviceServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalAdviceServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalAdviceServiceStub>() {
        @java.lang.Override
        public ExaminationMedicalAdviceServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExaminationMedicalAdviceServiceStub(channel, callOptions);
        }
      };
    return ExaminationMedicalAdviceServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExaminationMedicalAdviceServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalAdviceServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalAdviceServiceBlockingStub>() {
        @java.lang.Override
        public ExaminationMedicalAdviceServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExaminationMedicalAdviceServiceBlockingStub(channel, callOptions);
        }
      };
    return ExaminationMedicalAdviceServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExaminationMedicalAdviceServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalAdviceServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExaminationMedicalAdviceServiceFutureStub>() {
        @java.lang.Override
        public ExaminationMedicalAdviceServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExaminationMedicalAdviceServiceFutureStub(channel, callOptions);
        }
      };
    return ExaminationMedicalAdviceServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExaminationMedicalAdviceServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建检查项目
     * </pre>
     */
    public void create(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public void get(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取检查部位列表
     * </pre>
     */
    public void getSiteList(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSiteListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建更新检查项目
     * </pre>
     */
    public void createUpdate(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest,
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse>(
                  this, METHODID_CREATE)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest,
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse>(
                  this, METHODID_GET)))
          .addMethod(
            getGetSiteListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest,
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse>(
                  this, METHODID_GET_SITE_LIST)))
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest,
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse>(
                  this, METHODID_CREATE_UPDATE)))
          .build();
    }
  }

  /**
   */
  public static final class ExaminationMedicalAdviceServiceStub extends io.grpc.stub.AbstractAsyncStub<ExaminationMedicalAdviceServiceStub> {
    private ExaminationMedicalAdviceServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExaminationMedicalAdviceServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExaminationMedicalAdviceServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建检查项目
     * </pre>
     */
    public void create(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public void get(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取检查部位列表
     * </pre>
     */
    public void getSiteList(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSiteListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建更新检查项目
     * </pre>
     */
    public void createUpdate(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExaminationMedicalAdviceServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExaminationMedicalAdviceServiceBlockingStub> {
    private ExaminationMedicalAdviceServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExaminationMedicalAdviceServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExaminationMedicalAdviceServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建检查项目
     * </pre>
     */
    public apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse create(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse get(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取检查部位列表
     * </pre>
     */
    public apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse getSiteList(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSiteListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建更新检查项目
     * </pre>
     */
    public apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse createUpdate(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExaminationMedicalAdviceServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExaminationMedicalAdviceServiceFutureStub> {
    private ExaminationMedicalAdviceServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExaminationMedicalAdviceServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExaminationMedicalAdviceServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建检查项目
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> create(
        apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse> get(
        apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取检查部位列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse> getSiteList(
        apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSiteListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建更新检查项目
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> createUpdate(
        apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_GET = 1;
  private static final int METHODID_GET_SITE_LIST = 2;
  private static final int METHODID_CREATE_UPDATE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExaminationMedicalAdviceServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExaminationMedicalAdviceServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest) request,
              (io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetResponse>) responseObserver);
          break;
        case METHODID_GET_SITE_LIST:
          serviceImpl.getSiteList((apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.GetSiteListResponse>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateUpdateRequest) request,
              (io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse>) responseObserver);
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

  private static abstract class ExaminationMedicalAdviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExaminationMedicalAdviceServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExaminationMedicalAdviceService");
    }
  }

  private static final class ExaminationMedicalAdviceServiceFileDescriptorSupplier
      extends ExaminationMedicalAdviceServiceBaseDescriptorSupplier {
    ExaminationMedicalAdviceServiceFileDescriptorSupplier() {}
  }

  private static final class ExaminationMedicalAdviceServiceMethodDescriptorSupplier
      extends ExaminationMedicalAdviceServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExaminationMedicalAdviceServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExaminationMedicalAdviceServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExaminationMedicalAdviceServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getGetMethod())
              .addMethod(getGetSiteListMethod())
              .addMethod(getCreateUpdateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
