package apollo.check_patient_data_exist;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/check_patient_data_exist/check_patient_data_exist.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CheckPatientDataExistServiceGrpc {

  private CheckPatientDataExistServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.check_patient_data_exist.CheckPatientDataExistService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest,
      apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse> getCheckPatientDataExistMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CheckPatientDataExist",
      requestType = apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest.class,
      responseType = apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest,
      apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse> getCheckPatientDataExistMethod() {
    io.grpc.MethodDescriptor<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest, apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse> getCheckPatientDataExistMethod;
    if ((getCheckPatientDataExistMethod = CheckPatientDataExistServiceGrpc.getCheckPatientDataExistMethod) == null) {
      synchronized (CheckPatientDataExistServiceGrpc.class) {
        if ((getCheckPatientDataExistMethod = CheckPatientDataExistServiceGrpc.getCheckPatientDataExistMethod) == null) {
          CheckPatientDataExistServiceGrpc.getCheckPatientDataExistMethod = getCheckPatientDataExistMethod =
              io.grpc.MethodDescriptor.<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest, apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckPatientDataExist"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CheckPatientDataExistServiceMethodDescriptorSupplier("CheckPatientDataExist"))
              .build();
        }
      }
    }
    return getCheckPatientDataExistMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CheckPatientDataExistServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckPatientDataExistServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckPatientDataExistServiceStub>() {
        @java.lang.Override
        public CheckPatientDataExistServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckPatientDataExistServiceStub(channel, callOptions);
        }
      };
    return CheckPatientDataExistServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CheckPatientDataExistServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckPatientDataExistServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckPatientDataExistServiceBlockingStub>() {
        @java.lang.Override
        public CheckPatientDataExistServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckPatientDataExistServiceBlockingStub(channel, callOptions);
        }
      };
    return CheckPatientDataExistServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CheckPatientDataExistServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CheckPatientDataExistServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CheckPatientDataExistServiceFutureStub>() {
        @java.lang.Override
        public CheckPatientDataExistServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CheckPatientDataExistServiceFutureStub(channel, callOptions);
        }
      };
    return CheckPatientDataExistServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class CheckPatientDataExistServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 检查患者的ID、身份证号、门诊号、住院ID是否存在
     * </pre>
     */
    public void checkPatientDataExist(apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest request,
        io.grpc.stub.StreamObserver<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckPatientDataExistMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCheckPatientDataExistMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest,
                apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse>(
                  this, METHODID_CHECK_PATIENT_DATA_EXIST)))
          .build();
    }
  }

  /**
   */
  public static final class CheckPatientDataExistServiceStub extends io.grpc.stub.AbstractAsyncStub<CheckPatientDataExistServiceStub> {
    private CheckPatientDataExistServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckPatientDataExistServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckPatientDataExistServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 检查患者的ID、身份证号、门诊号、住院ID是否存在
     * </pre>
     */
    public void checkPatientDataExist(apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest request,
        io.grpc.stub.StreamObserver<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCheckPatientDataExistMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class CheckPatientDataExistServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CheckPatientDataExistServiceBlockingStub> {
    private CheckPatientDataExistServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckPatientDataExistServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckPatientDataExistServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 检查患者的ID、身份证号、门诊号、住院ID是否存在
     * </pre>
     */
    public apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse checkPatientDataExist(apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCheckPatientDataExistMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class CheckPatientDataExistServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CheckPatientDataExistServiceFutureStub> {
    private CheckPatientDataExistServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CheckPatientDataExistServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CheckPatientDataExistServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 检查患者的ID、身份证号、门诊号、住院ID是否存在
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse> checkPatientDataExist(
        apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCheckPatientDataExistMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CHECK_PATIENT_DATA_EXIST = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CheckPatientDataExistServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CheckPatientDataExistServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CHECK_PATIENT_DATA_EXIST:
          serviceImpl.checkPatientDataExist((apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistRequest) request,
              (io.grpc.stub.StreamObserver<apollo.check_patient_data_exist.CheckPatientDataExistClass.CheckPatientDataExistResponse>) responseObserver);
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

  private static abstract class CheckPatientDataExistServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CheckPatientDataExistServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.check_patient_data_exist.CheckPatientDataExistClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CheckPatientDataExistService");
    }
  }

  private static final class CheckPatientDataExistServiceFileDescriptorSupplier
      extends CheckPatientDataExistServiceBaseDescriptorSupplier {
    CheckPatientDataExistServiceFileDescriptorSupplier() {}
  }

  private static final class CheckPatientDataExistServiceMethodDescriptorSupplier
      extends CheckPatientDataExistServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CheckPatientDataExistServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (CheckPatientDataExistServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CheckPatientDataExistServiceFileDescriptorSupplier())
              .addMethod(getCheckPatientDataExistMethod())
              .build();
        }
      }
    }
    return result;
  }
}
