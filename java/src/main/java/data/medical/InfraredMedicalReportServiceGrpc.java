package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TInfraredMedicalReport.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InfraredMedicalReportServiceGrpc {

  private InfraredMedicalReportServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.InfraredMedicalReportService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetRequest,
      data.medical.InfraredMedicalReportClass.GetResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = data.medical.InfraredMedicalReportClass.GetRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetRequest,
      data.medical.InfraredMedicalReportClass.GetResponse> getGetMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetRequest, data.medical.InfraredMedicalReportClass.GetResponse> getGetMethod;
    if ((getGetMethod = InfraredMedicalReportServiceGrpc.getGetMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getGetMethod = InfraredMedicalReportServiceGrpc.getGetMethod) == null) {
          InfraredMedicalReportServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetRequest, data.medical.InfraredMedicalReportClass.GetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      responseType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getCreateMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getCreateMethod;
    if ((getCreateMethod = InfraredMedicalReportServiceGrpc.getCreateMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getCreateMethod = InfraredMedicalReportServiceGrpc.getCreateMethod) == null) {
          InfraredMedicalReportServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      responseType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getUpdateMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getUpdateMethod;
    if ((getUpdateMethod = InfraredMedicalReportServiceGrpc.getUpdateMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getUpdateMethod = InfraredMedicalReportServiceGrpc.getUpdateMethod) == null) {
          InfraredMedicalReportServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InfraredMedicalReportServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceStub>() {
        @java.lang.Override
        public InfraredMedicalReportServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredMedicalReportServiceStub(channel, callOptions);
        }
      };
    return InfraredMedicalReportServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InfraredMedicalReportServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceBlockingStub>() {
        @java.lang.Override
        public InfraredMedicalReportServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredMedicalReportServiceBlockingStub(channel, callOptions);
        }
      };
    return InfraredMedicalReportServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InfraredMedicalReportServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceFutureStub>() {
        @java.lang.Override
        public InfraredMedicalReportServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredMedicalReportServiceFutureStub(channel, callOptions);
        }
      };
    return InfraredMedicalReportServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InfraredMedicalReportServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public void get(data.medical.InfraredMedicalReportClass.GetRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public void create(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public void update(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetRequest,
                data.medical.InfraredMedicalReportClass.GetResponse>(
                  this, METHODID_GET)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport>(
                  this, METHODID_UPDATE)))
          .build();
    }
  }

  /**
   */
  public static final class InfraredMedicalReportServiceStub extends io.grpc.stub.AbstractAsyncStub<InfraredMedicalReportServiceStub> {
    private InfraredMedicalReportServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredMedicalReportServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredMedicalReportServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public void get(data.medical.InfraredMedicalReportClass.GetRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public void create(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public void update(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InfraredMedicalReportServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InfraredMedicalReportServiceBlockingStub> {
    private InfraredMedicalReportServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredMedicalReportServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredMedicalReportServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetResponse get(data.medical.InfraredMedicalReportClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.InfraredMedicalReport create(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.InfraredMedicalReport update(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InfraredMedicalReportServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InfraredMedicalReportServiceFutureStub> {
    private InfraredMedicalReportServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredMedicalReportServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredMedicalReportServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetResponse> get(
        data.medical.InfraredMedicalReportClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> create(
        data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> update(
        data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_UPDATE = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InfraredMedicalReportServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InfraredMedicalReportServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET:
          serviceImpl.get((data.medical.InfraredMedicalReportClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((data.medical.InfraredMedicalReportClass.InfraredMedicalReport) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((data.medical.InfraredMedicalReportClass.InfraredMedicalReport) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport>) responseObserver);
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

  private static abstract class InfraredMedicalReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InfraredMedicalReportServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.InfraredMedicalReportClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InfraredMedicalReportService");
    }
  }

  private static final class InfraredMedicalReportServiceFileDescriptorSupplier
      extends InfraredMedicalReportServiceBaseDescriptorSupplier {
    InfraredMedicalReportServiceFileDescriptorSupplier() {}
  }

  private static final class InfraredMedicalReportServiceMethodDescriptorSupplier
      extends InfraredMedicalReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InfraredMedicalReportServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InfraredMedicalReportServiceFileDescriptorSupplier())
              .addMethod(getGetMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
