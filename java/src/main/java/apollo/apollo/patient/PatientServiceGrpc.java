package apollo.patient;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/patient/patient.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PatientServiceGrpc {

  private PatientServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.patient.PatientService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.Patient,
      apollo.patient.PatientOuterClass.Patient> getCreateUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdate",
      requestType = apollo.patient.PatientOuterClass.Patient.class,
      responseType = apollo.patient.PatientOuterClass.Patient.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.Patient,
      apollo.patient.PatientOuterClass.Patient> getCreateUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.Patient, apollo.patient.PatientOuterClass.Patient> getCreateUpdateMethod;
    if ((getCreateUpdateMethod = PatientServiceGrpc.getCreateUpdateMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getCreateUpdateMethod = PatientServiceGrpc.getCreateUpdateMethod) == null) {
          PatientServiceGrpc.getCreateUpdateMethod = getCreateUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.patient.PatientOuterClass.Patient, apollo.patient.PatientOuterClass.Patient>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.Patient.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.Patient.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("CreateUpdate"))
              .build();
        }
      }
    }
    return getCreateUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.ListRequest,
      apollo.patient.PatientOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.patient.PatientOuterClass.ListRequest.class,
      responseType = apollo.patient.PatientOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.ListRequest,
      apollo.patient.PatientOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.ListRequest, apollo.patient.PatientOuterClass.ListResponse> getListMethod;
    if ((getListMethod = PatientServiceGrpc.getListMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getListMethod = PatientServiceGrpc.getListMethod) == null) {
          PatientServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.patient.PatientOuterClass.ListRequest, apollo.patient.PatientOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.GetRequest,
      apollo.patient.PatientOuterClass.Patient> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.patient.PatientOuterClass.GetRequest.class,
      responseType = apollo.patient.PatientOuterClass.Patient.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.GetRequest,
      apollo.patient.PatientOuterClass.Patient> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.GetRequest, apollo.patient.PatientOuterClass.Patient> getGetMethod;
    if ((getGetMethod = PatientServiceGrpc.getGetMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getGetMethod = PatientServiceGrpc.getGetMethod) == null) {
          PatientServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.patient.PatientOuterClass.GetRequest, apollo.patient.PatientOuterClass.Patient>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.Patient.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest,
      apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> getCreateUpdatePatientArchivesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateUpdatePatientArchives",
      requestType = apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest.class,
      responseType = apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest,
      apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> getCreateUpdatePatientArchivesMethod() {
    io.grpc.MethodDescriptor<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest, apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> getCreateUpdatePatientArchivesMethod;
    if ((getCreateUpdatePatientArchivesMethod = PatientServiceGrpc.getCreateUpdatePatientArchivesMethod) == null) {
      synchronized (PatientServiceGrpc.class) {
        if ((getCreateUpdatePatientArchivesMethod = PatientServiceGrpc.getCreateUpdatePatientArchivesMethod) == null) {
          PatientServiceGrpc.getCreateUpdatePatientArchivesMethod = getCreateUpdatePatientArchivesMethod =
              io.grpc.MethodDescriptor.<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest, apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateUpdatePatientArchives"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientServiceMethodDescriptorSupplier("CreateUpdatePatientArchives"))
              .build();
        }
      }
    }
    return getCreateUpdatePatientArchivesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PatientServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientServiceStub>() {
        @java.lang.Override
        public PatientServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientServiceStub(channel, callOptions);
        }
      };
    return PatientServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PatientServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientServiceBlockingStub>() {
        @java.lang.Override
        public PatientServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientServiceBlockingStub(channel, callOptions);
        }
      };
    return PatientServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PatientServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientServiceFutureStub>() {
        @java.lang.Override
        public PatientServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientServiceFutureStub(channel, callOptions);
        }
      };
    return PatientServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PatientServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建/更新患者
     * </pre>
     */
    public void createUpdate(apollo.patient.PatientOuterClass.Patient request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.Patient> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 患者列表
     * </pre>
     */
    public void list(apollo.patient.PatientOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取患者详情
     * </pre>
     */
    public void get(apollo.patient.PatientOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.Patient> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建/更新患者档案
     * </pre>
     */
    public void createUpdatePatientArchives(apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateUpdatePatientArchivesMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.patient.PatientOuterClass.Patient,
                apollo.patient.PatientOuterClass.Patient>(
                  this, METHODID_CREATE_UPDATE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.patient.PatientOuterClass.ListRequest,
                apollo.patient.PatientOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.patient.PatientOuterClass.GetRequest,
                apollo.patient.PatientOuterClass.Patient>(
                  this, METHODID_GET)))
          .addMethod(
            getCreateUpdatePatientArchivesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest,
                apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse>(
                  this, METHODID_CREATE_UPDATE_PATIENT_ARCHIVES)))
          .build();
    }
  }

  /**
   */
  public static final class PatientServiceStub extends io.grpc.stub.AbstractAsyncStub<PatientServiceStub> {
    private PatientServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新患者
     * </pre>
     */
    public void createUpdate(apollo.patient.PatientOuterClass.Patient request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.Patient> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 患者列表
     * </pre>
     */
    public void list(apollo.patient.PatientOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取患者详情
     * </pre>
     */
    public void get(apollo.patient.PatientOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.Patient> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建/更新患者档案
     * </pre>
     */
    public void createUpdatePatientArchives(apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request,
        io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateUpdatePatientArchivesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PatientServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PatientServiceBlockingStub> {
    private PatientServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新患者
     * </pre>
     */
    public apollo.patient.PatientOuterClass.Patient createUpdate(apollo.patient.PatientOuterClass.Patient request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 患者列表
     * </pre>
     */
    public apollo.patient.PatientOuterClass.ListResponse list(apollo.patient.PatientOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取患者详情
     * </pre>
     */
    public apollo.patient.PatientOuterClass.Patient get(apollo.patient.PatientOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建/更新患者档案
     * </pre>
     */
    public apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse createUpdatePatientArchives(apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateUpdatePatientArchivesMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PatientServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PatientServiceFutureStub> {
    private PatientServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建/更新患者
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.patient.PatientOuterClass.Patient> createUpdate(
        apollo.patient.PatientOuterClass.Patient request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 患者列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.patient.PatientOuterClass.ListResponse> list(
        apollo.patient.PatientOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取患者详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.patient.PatientOuterClass.Patient> get(
        apollo.patient.PatientOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建/更新患者档案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse> createUpdatePatientArchives(
        apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateUpdatePatientArchivesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_UPDATE = 0;
  private static final int METHODID_LIST = 1;
  private static final int METHODID_GET = 2;
  private static final int METHODID_CREATE_UPDATE_PATIENT_ARCHIVES = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PatientServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PatientServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_UPDATE:
          serviceImpl.createUpdate((apollo.patient.PatientOuterClass.Patient) request,
              (io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.Patient>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((apollo.patient.PatientOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((apollo.patient.PatientOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.Patient>) responseObserver);
          break;
        case METHODID_CREATE_UPDATE_PATIENT_ARCHIVES:
          serviceImpl.createUpdatePatientArchives((apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesRequest) request,
              (io.grpc.stub.StreamObserver<apollo.patient.PatientOuterClass.CreateUpdatePatientArchivesResponse>) responseObserver);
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

  private static abstract class PatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PatientServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.patient.PatientOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PatientService");
    }
  }

  private static final class PatientServiceFileDescriptorSupplier
      extends PatientServiceBaseDescriptorSupplier {
    PatientServiceFileDescriptorSupplier() {}
  }

  private static final class PatientServiceMethodDescriptorSupplier
      extends PatientServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PatientServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PatientServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PatientServiceFileDescriptorSupplier())
              .addMethod(getCreateUpdateMethod())
              .addMethod(getListMethod())
              .addMethod(getGetMethod())
              .addMethod(getCreateUpdatePatientArchivesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
