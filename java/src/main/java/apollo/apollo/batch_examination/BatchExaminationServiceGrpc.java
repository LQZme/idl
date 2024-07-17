package apollo.batch_examination;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/batch_examination/batch_examination.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BatchExaminationServiceGrpc {

  private BatchExaminationServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.batch_examination.BatchExaminationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest,
      apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse> getCheckPatientInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckPatientInfo",
      requestType = apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest.class,
      responseType = apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest,
      apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse> getCheckPatientInfoMethod() {
    io.grpc.MethodDescriptor<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest, apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse> getCheckPatientInfoMethod;
    if ((getCheckPatientInfoMethod = BatchExaminationServiceGrpc.getCheckPatientInfoMethod) == null) {
      synchronized (BatchExaminationServiceGrpc.class) {
        if ((getCheckPatientInfoMethod = BatchExaminationServiceGrpc.getCheckPatientInfoMethod) == null) {
          BatchExaminationServiceGrpc.getCheckPatientInfoMethod = getCheckPatientInfoMethod =
              io.grpc.MethodDescriptor.<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest, apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckPatientInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BatchExaminationServiceMethodDescriptorSupplier("CheckPatientInfo"))
              .build();
        }
      }
    }
    return getCheckPatientInfoMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BatchExaminationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BatchExaminationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BatchExaminationServiceStub>() {
        @java.lang.Override
        public BatchExaminationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BatchExaminationServiceStub(channel, callOptions);
        }
      };
    return BatchExaminationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BatchExaminationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BatchExaminationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BatchExaminationServiceBlockingStub>() {
        @java.lang.Override
        public BatchExaminationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BatchExaminationServiceBlockingStub(channel, callOptions);
        }
      };
    return BatchExaminationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BatchExaminationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BatchExaminationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BatchExaminationServiceFutureStub>() {
        @java.lang.Override
        public BatchExaminationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BatchExaminationServiceFutureStub(channel, callOptions);
        }
      };
    return BatchExaminationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class BatchExaminationServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void checkPatientInfo(apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckPatientInfoMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCheckPatientInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest,
                apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse>(
                  this, METHODID_CHECK_PATIENT_INFO)))
          .build();
    }
  }

  /**
   */
  public static final class BatchExaminationServiceStub extends io.grpc.stub.AbstractAsyncStub<BatchExaminationServiceStub> {
    private BatchExaminationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BatchExaminationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BatchExaminationServiceStub(channel, callOptions);
    }

    /**
     */
    public void checkPatientInfo(apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest request,
        io.grpc.stub.StreamObserver<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckPatientInfoMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class BatchExaminationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<BatchExaminationServiceBlockingStub> {
    private BatchExaminationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BatchExaminationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BatchExaminationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse checkPatientInfo(apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckPatientInfoMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BatchExaminationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<BatchExaminationServiceFutureStub> {
    private BatchExaminationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BatchExaminationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BatchExaminationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse> checkPatientInfo(
        apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckPatientInfoMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CHECK_PATIENT_INFO = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BatchExaminationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BatchExaminationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CHECK_PATIENT_INFO:
          serviceImpl.checkPatientInfo((apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoRequest) request,
              (io.grpc.stub.StreamObserver<apollo.batch_examination.BatchExaminationOuterClass.CheckPatientInfoResponse>) responseObserver);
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

  private static abstract class BatchExaminationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BatchExaminationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.batch_examination.BatchExaminationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BatchExaminationService");
    }
  }

  private static final class BatchExaminationServiceFileDescriptorSupplier
      extends BatchExaminationServiceBaseDescriptorSupplier {
    BatchExaminationServiceFileDescriptorSupplier() {}
  }

  private static final class BatchExaminationServiceMethodDescriptorSupplier
      extends BatchExaminationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BatchExaminationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (BatchExaminationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BatchExaminationServiceFileDescriptorSupplier())
              .addMethod(getCheckPatientInfoMethod())
              .build();
        }
      }
    }
    return result;
  }
}
