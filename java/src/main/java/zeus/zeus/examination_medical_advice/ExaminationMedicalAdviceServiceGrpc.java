package zeus.examination_medical_advice;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/examination_medical_advice/examination_medical_advice.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExaminationMedicalAdviceServiceGrpc {

  private ExaminationMedicalAdviceServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.examination_medical_advice.ExaminationMedicalAdviceService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest.class,
      responseType = apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest,
      apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = ExaminationMedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (ExaminationMedicalAdviceServiceGrpc.class) {
        if ((getCreateUpdateMethod = ExaminationMedicalAdviceServiceGrpc.getCreateUpdateMethod) == null) {
          ExaminationMedicalAdviceServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest, apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest.getDefaultInstance()))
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
     * 创建/更新
     * </pre>
     */
    public void createUpdate(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest,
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
     * 创建/更新
     * </pre>
     */
    public void createUpdate(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request,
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
     * 创建/更新
     * </pre>
     */
    public apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse createUpdate(apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request) {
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
     * 创建/更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateResponse> createUpdate(
        apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;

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
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.examination_medical_advice.ExaminationMedicalAdviceOuterClass.CreateRequest) request,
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
      return zeus.examination_medical_advice.ExaminationMedicalAdviceOuterClass.getDescriptor();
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
              .addMethod(getCreateUpdateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
