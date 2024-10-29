package apollo.common_diseases;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/common_diseases/common_diseases.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CommonDiseasesServiceGrpc {

  private CommonDiseasesServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.common_diseases.CommonDiseasesService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse> getDiseasesSymptomListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DiseasesSymptomList",
      requestType = apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest.class,
      responseType = apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse> getDiseasesSymptomListMethod() {
    io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest, apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse> getDiseasesSymptomListMethod;
    if ((getDiseasesSymptomListMethod = CommonDiseasesServiceGrpc.getDiseasesSymptomListMethod) == null) {
      synchronized (CommonDiseasesServiceGrpc.class) {
        if ((getDiseasesSymptomListMethod = CommonDiseasesServiceGrpc.getDiseasesSymptomListMethod) == null) {
          CommonDiseasesServiceGrpc.getDiseasesSymptomListMethod = getDiseasesSymptomListMethod =
              io.grpc.MethodDescriptor.<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest, apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DiseasesSymptomList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CommonDiseasesServiceMethodDescriptorSupplier("DiseasesSymptomList"))
              .build();
        }
      }
    }
    return getDiseasesSymptomListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> getDiseasesRecommendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DiseasesRecommend",
      requestType = apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest.class,
      responseType = apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> getDiseasesRecommendMethod() {
    io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest, apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> getDiseasesRecommendMethod;
    if ((getDiseasesRecommendMethod = CommonDiseasesServiceGrpc.getDiseasesRecommendMethod) == null) {
      synchronized (CommonDiseasesServiceGrpc.class) {
        if ((getDiseasesRecommendMethod = CommonDiseasesServiceGrpc.getDiseasesRecommendMethod) == null) {
          CommonDiseasesServiceGrpc.getDiseasesRecommendMethod = getDiseasesRecommendMethod =
              io.grpc.MethodDescriptor.<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest, apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DiseasesRecommend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CommonDiseasesServiceMethodDescriptorSupplier("DiseasesRecommend"))
              .build();
        }
      }
    }
    return getDiseasesRecommendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> getSymptomRecommendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SymptomRecommend",
      requestType = apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest.class,
      responseType = apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> getSymptomRecommendMethod() {
    io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest, apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> getSymptomRecommendMethod;
    if ((getSymptomRecommendMethod = CommonDiseasesServiceGrpc.getSymptomRecommendMethod) == null) {
      synchronized (CommonDiseasesServiceGrpc.class) {
        if ((getSymptomRecommendMethod = CommonDiseasesServiceGrpc.getSymptomRecommendMethod) == null) {
          CommonDiseasesServiceGrpc.getSymptomRecommendMethod = getSymptomRecommendMethod =
              io.grpc.MethodDescriptor.<apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest, apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SymptomRecommend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CommonDiseasesServiceMethodDescriptorSupplier("SymptomRecommend"))
              .build();
        }
      }
    }
    return getSymptomRecommendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse> getPrescriptionRecommendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PrescriptionRecommend",
      requestType = apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest.class,
      responseType = apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest,
      apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse> getPrescriptionRecommendMethod() {
    io.grpc.MethodDescriptor<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest, apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse> getPrescriptionRecommendMethod;
    if ((getPrescriptionRecommendMethod = CommonDiseasesServiceGrpc.getPrescriptionRecommendMethod) == null) {
      synchronized (CommonDiseasesServiceGrpc.class) {
        if ((getPrescriptionRecommendMethod = CommonDiseasesServiceGrpc.getPrescriptionRecommendMethod) == null) {
          CommonDiseasesServiceGrpc.getPrescriptionRecommendMethod = getPrescriptionRecommendMethod =
              io.grpc.MethodDescriptor.<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest, apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PrescriptionRecommend"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CommonDiseasesServiceMethodDescriptorSupplier("PrescriptionRecommend"))
              .build();
        }
      }
    }
    return getPrescriptionRecommendMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CommonDiseasesServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CommonDiseasesServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CommonDiseasesServiceStub>() {
        @java.lang.Override
        public CommonDiseasesServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CommonDiseasesServiceStub(channel, callOptions);
        }
      };
    return CommonDiseasesServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CommonDiseasesServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CommonDiseasesServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CommonDiseasesServiceBlockingStub>() {
        @java.lang.Override
        public CommonDiseasesServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CommonDiseasesServiceBlockingStub(channel, callOptions);
        }
      };
    return CommonDiseasesServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CommonDiseasesServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CommonDiseasesServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CommonDiseasesServiceFutureStub>() {
        @java.lang.Override
        public CommonDiseasesServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CommonDiseasesServiceFutureStub(channel, callOptions);
        }
      };
    return CommonDiseasesServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class CommonDiseasesServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 中医疾病和症状列表
     * </pre>
     */
    public void diseasesSymptomList(apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDiseasesSymptomListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据症状推荐疾病
     * </pre>
     */
    public void diseasesRecommend(apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDiseasesRecommendMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据疾病推荐症候
     * </pre>
     */
    public void symptomRecommend(apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSymptomRecommendMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据证型推荐处方
     * </pre>
     */
    public void prescriptionRecommend(apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPrescriptionRecommendMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getDiseasesSymptomListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest,
                apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse>(
                  this, METHODID_DISEASES_SYMPTOM_LIST)))
          .addMethod(
            getDiseasesRecommendMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest,
                apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse>(
                  this, METHODID_DISEASES_RECOMMEND)))
          .addMethod(
            getSymptomRecommendMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest,
                apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse>(
                  this, METHODID_SYMPTOM_RECOMMEND)))
          .addMethod(
            getPrescriptionRecommendMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest,
                apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse>(
                  this, METHODID_PRESCRIPTION_RECOMMEND)))
          .build();
    }
  }

  /**
   */
  public static final class CommonDiseasesServiceStub extends io.grpc.stub.AbstractAsyncStub<CommonDiseasesServiceStub> {
    private CommonDiseasesServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CommonDiseasesServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CommonDiseasesServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 中医疾病和症状列表
     * </pre>
     */
    public void diseasesSymptomList(apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDiseasesSymptomListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据症状推荐疾病
     * </pre>
     */
    public void diseasesRecommend(apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDiseasesRecommendMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据疾病推荐症候
     * </pre>
     */
    public void symptomRecommend(apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSymptomRecommendMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据证型推荐处方
     * </pre>
     */
    public void prescriptionRecommend(apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest request,
        io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPrescriptionRecommendMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CommonDiseasesServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CommonDiseasesServiceBlockingStub> {
    private CommonDiseasesServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CommonDiseasesServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CommonDiseasesServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 中医疾病和症状列表
     * </pre>
     */
    public apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse diseasesSymptomList(apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDiseasesSymptomListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据症状推荐疾病
     * </pre>
     */
    public apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse diseasesRecommend(apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDiseasesRecommendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据疾病推荐症候
     * </pre>
     */
    public apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse symptomRecommend(apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSymptomRecommendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据证型推荐处方
     * </pre>
     */
    public apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse prescriptionRecommend(apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPrescriptionRecommendMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CommonDiseasesServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CommonDiseasesServiceFutureStub> {
    private CommonDiseasesServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CommonDiseasesServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CommonDiseasesServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 中医疾病和症状列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse> diseasesSymptomList(
        apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDiseasesSymptomListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据症状推荐疾病
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> diseasesRecommend(
        apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDiseasesRecommendMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据疾病推荐症候
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse> symptomRecommend(
        apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSymptomRecommendMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据证型推荐处方
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse> prescriptionRecommend(
        apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPrescriptionRecommendMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DISEASES_SYMPTOM_LIST = 0;
  private static final int METHODID_DISEASES_RECOMMEND = 1;
  private static final int METHODID_SYMPTOM_RECOMMEND = 2;
  private static final int METHODID_PRESCRIPTION_RECOMMEND = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CommonDiseasesServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CommonDiseasesServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DISEASES_SYMPTOM_LIST:
          serviceImpl.diseasesSymptomList((apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomListResponse>) responseObserver);
          break;
        case METHODID_DISEASES_RECOMMEND:
          serviceImpl.diseasesRecommend((apollo.common_diseases.CommonDiseasesOuterClass.DiseasesRecommendRequest) request,
              (io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse>) responseObserver);
          break;
        case METHODID_SYMPTOM_RECOMMEND:
          serviceImpl.symptomRecommend((apollo.common_diseases.CommonDiseasesOuterClass.SymptomRecommendRequest) request,
              (io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.DiseasesSymptomRecommendResponse>) responseObserver);
          break;
        case METHODID_PRESCRIPTION_RECOMMEND:
          serviceImpl.prescriptionRecommend((apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendRequest) request,
              (io.grpc.stub.StreamObserver<apollo.common_diseases.CommonDiseasesOuterClass.PrescriptionRecommendResponse>) responseObserver);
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

  private static abstract class CommonDiseasesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CommonDiseasesServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.common_diseases.CommonDiseasesOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CommonDiseasesService");
    }
  }

  private static final class CommonDiseasesServiceFileDescriptorSupplier
      extends CommonDiseasesServiceBaseDescriptorSupplier {
    CommonDiseasesServiceFileDescriptorSupplier() {}
  }

  private static final class CommonDiseasesServiceMethodDescriptorSupplier
      extends CommonDiseasesServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CommonDiseasesServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CommonDiseasesServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CommonDiseasesServiceFileDescriptorSupplier())
              .addMethod(getDiseasesSymptomListMethod())
              .addMethod(getDiseasesRecommendMethod())
              .addMethod(getSymptomRecommendMethod())
              .addMethod(getPrescriptionRecommendMethod())
              .build();
        }
      }
    }
    return result;
  }
}
