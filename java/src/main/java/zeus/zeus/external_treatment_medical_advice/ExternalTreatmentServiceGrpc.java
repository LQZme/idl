package zeus.external_treatment_medical_advice;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/external_treatment_medical_advice/external_treatment_medical_advice.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalTreatmentServiceGrpc {

  private ExternalTreatmentServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.external_treatment_medical_advice.ExternalTreatmentService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.class,
      responseType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail,
      apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = ExternalTreatmentServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (ExternalTreatmentServiceGrpc.class) {
        if ((getCreateUpdateMethod = ExternalTreatmentServiceGrpc.getCreateUpdateMethod) == null) {
          ExternalTreatmentServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail, apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = ExternalTreatmentServiceGrpc.getDeleteMethod) == null) {
      synchronized (ExternalTreatmentServiceGrpc.class) {
        if ((getDeleteMethod = ExternalTreatmentServiceGrpc.getDeleteMethod) == null) {
          ExternalTreatmentServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalTreatmentServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalTreatmentServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceStub>() {
        @java.lang.Override
        public ExternalTreatmentServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentServiceStub(channel, callOptions);
        }
      };
    return ExternalTreatmentServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalTreatmentServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceBlockingStub>() {
        @java.lang.Override
        public ExternalTreatmentServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalTreatmentServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalTreatmentServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalTreatmentServiceFutureStub>() {
        @java.lang.Override
        public ExternalTreatmentServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalTreatmentServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalTreatmentServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalTreatmentServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void delete(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail,
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalTreatmentServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalTreatmentServiceStub> {
    private ExternalTreatmentServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public void createUpdate(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request,
        io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public void delete(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalTreatmentServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalTreatmentServiceBlockingStub> {
    private ExternalTreatmentServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail createUpdate(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalTreatmentServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalTreatmentServiceFutureStub> {
    private ExternalTreatmentServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalTreatmentServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalTreatmentServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail> createUpdate(
        apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;
  private static final int METHODID_DELETE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalTreatmentServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalTreatmentServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail) request,
              (io.grpc.stub.StreamObserver<apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.ExternalTreatmentMedicalAdviceDetail>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.DeleteRequest) request,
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

  private static abstract class ExternalTreatmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalTreatmentServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.external_treatment_medical_advice.ExternalTreatmentMedicalAdviceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalTreatmentService");
    }
  }

  private static final class ExternalTreatmentServiceFileDescriptorSupplier
      extends ExternalTreatmentServiceBaseDescriptorSupplier {
    ExternalTreatmentServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalTreatmentServiceMethodDescriptorSupplier
      extends ExternalTreatmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalTreatmentServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalTreatmentServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalTreatmentServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getDeleteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
