package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *三方舌面仪算法结果数据
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TPatientImage.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PatientImageServiceGrpc {

  private PatientImageServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.PatientImageService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.PatientImage.GetTPatientImageRequest,
      data.medical.PatientImage.TPatientImage> getGetTPatientImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTPatientImage",
      requestType = data.medical.PatientImage.GetTPatientImageRequest.class,
      responseType = data.medical.PatientImage.TPatientImage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.PatientImage.GetTPatientImageRequest,
      data.medical.PatientImage.TPatientImage> getGetTPatientImageMethod() {
    io.grpc.MethodDescriptor<data.medical.PatientImage.GetTPatientImageRequest, data.medical.PatientImage.TPatientImage> getGetTPatientImageMethod;
    if ((getGetTPatientImageMethod = PatientImageServiceGrpc.getGetTPatientImageMethod) == null) {
      synchronized (PatientImageServiceGrpc.class) {
        if ((getGetTPatientImageMethod = PatientImageServiceGrpc.getGetTPatientImageMethod) == null) {
          PatientImageServiceGrpc.getGetTPatientImageMethod = getGetTPatientImageMethod =
              io.grpc.MethodDescriptor.<data.medical.PatientImage.GetTPatientImageRequest, data.medical.PatientImage.TPatientImage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTPatientImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.GetTPatientImageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.TPatientImage.getDefaultInstance()))
              .setSchemaDescriptor(new PatientImageServiceMethodDescriptorSupplier("GetTPatientImage"))
              .build();
        }
      }
    }
    return getGetTPatientImageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.PatientImage.TPatientImage,
      data.medical.PatientImage.CreateTPatientImageResponse> getCreateTPatientImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTPatientImage",
      requestType = data.medical.PatientImage.TPatientImage.class,
      responseType = data.medical.PatientImage.CreateTPatientImageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.PatientImage.TPatientImage,
      data.medical.PatientImage.CreateTPatientImageResponse> getCreateTPatientImageMethod() {
    io.grpc.MethodDescriptor<data.medical.PatientImage.TPatientImage, data.medical.PatientImage.CreateTPatientImageResponse> getCreateTPatientImageMethod;
    if ((getCreateTPatientImageMethod = PatientImageServiceGrpc.getCreateTPatientImageMethod) == null) {
      synchronized (PatientImageServiceGrpc.class) {
        if ((getCreateTPatientImageMethod = PatientImageServiceGrpc.getCreateTPatientImageMethod) == null) {
          PatientImageServiceGrpc.getCreateTPatientImageMethod = getCreateTPatientImageMethod =
              io.grpc.MethodDescriptor.<data.medical.PatientImage.TPatientImage, data.medical.PatientImage.CreateTPatientImageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTPatientImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.TPatientImage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.CreateTPatientImageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientImageServiceMethodDescriptorSupplier("CreateTPatientImage"))
              .build();
        }
      }
    }
    return getCreateTPatientImageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.PatientImage.QueryTPatientImageRequest,
      data.medical.PatientImage.ListPatientImageResponse> getQueryTPatientImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryTPatientImage",
      requestType = data.medical.PatientImage.QueryTPatientImageRequest.class,
      responseType = data.medical.PatientImage.ListPatientImageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.PatientImage.QueryTPatientImageRequest,
      data.medical.PatientImage.ListPatientImageResponse> getQueryTPatientImageMethod() {
    io.grpc.MethodDescriptor<data.medical.PatientImage.QueryTPatientImageRequest, data.medical.PatientImage.ListPatientImageResponse> getQueryTPatientImageMethod;
    if ((getQueryTPatientImageMethod = PatientImageServiceGrpc.getQueryTPatientImageMethod) == null) {
      synchronized (PatientImageServiceGrpc.class) {
        if ((getQueryTPatientImageMethod = PatientImageServiceGrpc.getQueryTPatientImageMethod) == null) {
          PatientImageServiceGrpc.getQueryTPatientImageMethod = getQueryTPatientImageMethod =
              io.grpc.MethodDescriptor.<data.medical.PatientImage.QueryTPatientImageRequest, data.medical.PatientImage.ListPatientImageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryTPatientImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.QueryTPatientImageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.ListPatientImageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientImageServiceMethodDescriptorSupplier("QueryTPatientImage"))
              .build();
        }
      }
    }
    return getQueryTPatientImageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.PatientImage.patientImageSubRequest,
      data.medical.PatientImage.patientImageSubResponse> getSubPatientImageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "subPatientImage",
      requestType = data.medical.PatientImage.patientImageSubRequest.class,
      responseType = data.medical.PatientImage.patientImageSubResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<data.medical.PatientImage.patientImageSubRequest,
      data.medical.PatientImage.patientImageSubResponse> getSubPatientImageMethod() {
    io.grpc.MethodDescriptor<data.medical.PatientImage.patientImageSubRequest, data.medical.PatientImage.patientImageSubResponse> getSubPatientImageMethod;
    if ((getSubPatientImageMethod = PatientImageServiceGrpc.getSubPatientImageMethod) == null) {
      synchronized (PatientImageServiceGrpc.class) {
        if ((getSubPatientImageMethod = PatientImageServiceGrpc.getSubPatientImageMethod) == null) {
          PatientImageServiceGrpc.getSubPatientImageMethod = getSubPatientImageMethod =
              io.grpc.MethodDescriptor.<data.medical.PatientImage.patientImageSubRequest, data.medical.PatientImage.patientImageSubResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "subPatientImage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.patientImageSubRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.PatientImage.patientImageSubResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientImageServiceMethodDescriptorSupplier("subPatientImage"))
              .build();
        }
      }
    }
    return getSubPatientImageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PatientImageServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientImageServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientImageServiceStub>() {
        @java.lang.Override
        public PatientImageServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientImageServiceStub(channel, callOptions);
        }
      };
    return PatientImageServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PatientImageServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientImageServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientImageServiceBlockingStub>() {
        @java.lang.Override
        public PatientImageServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientImageServiceBlockingStub(channel, callOptions);
        }
      };
    return PatientImageServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PatientImageServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientImageServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientImageServiceFutureStub>() {
        @java.lang.Override
        public PatientImageServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientImageServiceFutureStub(channel, callOptions);
        }
      };
    return PatientImageServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *三方舌面仪算法结果数据
   * </pre>
   */
  public static abstract class PatientImageServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *通过主键id三方舌面仪算法结果数据
     * </pre>
     */
    public void getTPatientImage(data.medical.PatientImage.GetTPatientImageRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.TPatientImage> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTPatientImageMethod(), responseObserver);
    }

    /**
     * <pre>
     *添加三方舌面仪算法结果数据
     * </pre>
     */
    public void createTPatientImage(data.medical.PatientImage.TPatientImage request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.CreateTPatientImageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTPatientImageMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询三方舌面仪算法结果数据
     * </pre>
     */
    public void queryTPatientImage(data.medical.PatientImage.QueryTPatientImageRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.ListPatientImageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryTPatientImageMethod(), responseObserver);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public void subPatientImage(data.medical.PatientImage.patientImageSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.patientImageSubResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubPatientImageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTPatientImageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.PatientImage.GetTPatientImageRequest,
                data.medical.PatientImage.TPatientImage>(
                  this, METHODID_GET_TPATIENT_IMAGE)))
          .addMethod(
            getCreateTPatientImageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.PatientImage.TPatientImage,
                data.medical.PatientImage.CreateTPatientImageResponse>(
                  this, METHODID_CREATE_TPATIENT_IMAGE)))
          .addMethod(
            getQueryTPatientImageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.PatientImage.QueryTPatientImageRequest,
                data.medical.PatientImage.ListPatientImageResponse>(
                  this, METHODID_QUERY_TPATIENT_IMAGE)))
          .addMethod(
            getSubPatientImageMethod(),
            io.grpc.stub.ServerCalls.asyncServerStreamingCall(
              new MethodHandlers<
                data.medical.PatientImage.patientImageSubRequest,
                data.medical.PatientImage.patientImageSubResponse>(
                  this, METHODID_SUB_PATIENT_IMAGE)))
          .build();
    }
  }

  /**
   * <pre>
   *三方舌面仪算法结果数据
   * </pre>
   */
  public static final class PatientImageServiceStub extends io.grpc.stub.AbstractAsyncStub<PatientImageServiceStub> {
    private PatientImageServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientImageServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientImageServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id三方舌面仪算法结果数据
     * </pre>
     */
    public void getTPatientImage(data.medical.PatientImage.GetTPatientImageRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.TPatientImage> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTPatientImageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *添加三方舌面仪算法结果数据
     * </pre>
     */
    public void createTPatientImage(data.medical.PatientImage.TPatientImage request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.CreateTPatientImageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTPatientImageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页时间维度查询三方舌面仪算法结果数据
     * </pre>
     */
    public void queryTPatientImage(data.medical.PatientImage.QueryTPatientImageRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.ListPatientImageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryTPatientImageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public void subPatientImage(data.medical.PatientImage.patientImageSubRequest request,
        io.grpc.stub.StreamObserver<data.medical.PatientImage.patientImageSubResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubPatientImageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *三方舌面仪算法结果数据
   * </pre>
   */
  public static final class PatientImageServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PatientImageServiceBlockingStub> {
    private PatientImageServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientImageServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientImageServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id三方舌面仪算法结果数据
     * </pre>
     */
    public data.medical.PatientImage.TPatientImage getTPatientImage(data.medical.PatientImage.GetTPatientImageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTPatientImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *添加三方舌面仪算法结果数据
     * </pre>
     */
    public data.medical.PatientImage.CreateTPatientImageResponse createTPatientImage(data.medical.PatientImage.TPatientImage request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTPatientImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页时间维度查询三方舌面仪算法结果数据
     * </pre>
     */
    public data.medical.PatientImage.ListPatientImageResponse queryTPatientImage(data.medical.PatientImage.QueryTPatientImageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryTPatientImageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *订阅三方数据服务
     * </pre>
     */
    public java.util.Iterator<data.medical.PatientImage.patientImageSubResponse> subPatientImage(
        data.medical.PatientImage.patientImageSubRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubPatientImageMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *三方舌面仪算法结果数据
   * </pre>
   */
  public static final class PatientImageServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PatientImageServiceFutureStub> {
    private PatientImageServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientImageServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientImageServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *通过主键id三方舌面仪算法结果数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.PatientImage.TPatientImage> getTPatientImage(
        data.medical.PatientImage.GetTPatientImageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTPatientImageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *添加三方舌面仪算法结果数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.PatientImage.CreateTPatientImageResponse> createTPatientImage(
        data.medical.PatientImage.TPatientImage request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTPatientImageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页时间维度查询三方舌面仪算法结果数据
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.PatientImage.ListPatientImageResponse> queryTPatientImage(
        data.medical.PatientImage.QueryTPatientImageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryTPatientImageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TPATIENT_IMAGE = 0;
  private static final int METHODID_CREATE_TPATIENT_IMAGE = 1;
  private static final int METHODID_QUERY_TPATIENT_IMAGE = 2;
  private static final int METHODID_SUB_PATIENT_IMAGE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PatientImageServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PatientImageServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TPATIENT_IMAGE:
          serviceImpl.getTPatientImage((data.medical.PatientImage.GetTPatientImageRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.PatientImage.TPatientImage>) responseObserver);
          break;
        case METHODID_CREATE_TPATIENT_IMAGE:
          serviceImpl.createTPatientImage((data.medical.PatientImage.TPatientImage) request,
              (io.grpc.stub.StreamObserver<data.medical.PatientImage.CreateTPatientImageResponse>) responseObserver);
          break;
        case METHODID_QUERY_TPATIENT_IMAGE:
          serviceImpl.queryTPatientImage((data.medical.PatientImage.QueryTPatientImageRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.PatientImage.ListPatientImageResponse>) responseObserver);
          break;
        case METHODID_SUB_PATIENT_IMAGE:
          serviceImpl.subPatientImage((data.medical.PatientImage.patientImageSubRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.PatientImage.patientImageSubResponse>) responseObserver);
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

  private static abstract class PatientImageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PatientImageServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.PatientImage.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PatientImageService");
    }
  }

  private static final class PatientImageServiceFileDescriptorSupplier
      extends PatientImageServiceBaseDescriptorSupplier {
    PatientImageServiceFileDescriptorSupplier() {}
  }

  private static final class PatientImageServiceMethodDescriptorSupplier
      extends PatientImageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PatientImageServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PatientImageServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PatientImageServiceFileDescriptorSupplier())
              .addMethod(getGetTPatientImageMethod())
              .addMethod(getCreateTPatientImageMethod())
              .addMethod(getQueryTPatientImageMethod())
              .addMethod(getSubPatientImageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
