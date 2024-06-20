package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/bed/bed.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BedServiceGrpc {

  private BedServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.BedService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest,
      thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse> getQueryPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryPage",
      requestType = thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest.class,
      responseType = thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest,
      thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse> getQueryPageMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest, thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse> getQueryPageMethod;
    if ((getQueryPageMethod = BedServiceGrpc.getQueryPageMethod) == null) {
      synchronized (BedServiceGrpc.class) {
        if ((getQueryPageMethod = BedServiceGrpc.getQueryPageMethod) == null) {
          BedServiceGrpc.getQueryPageMethod = getQueryPageMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest, thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BedServiceMethodDescriptorSupplier("QueryPage"))
              .build();
        }
      }
    }
    return getQueryPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest,
      com.google.protobuf.Empty> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Save",
      requestType = thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest,
      com.google.protobuf.Empty> getSaveMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest, com.google.protobuf.Empty> getSaveMethod;
    if ((getSaveMethod = BedServiceGrpc.getSaveMethod) == null) {
      synchronized (BedServiceGrpc.class) {
        if ((getSaveMethod = BedServiceGrpc.getSaveMethod) == null) {
          BedServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new BedServiceMethodDescriptorSupplier("Save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = BedServiceGrpc.getUpdateMethod) == null) {
      synchronized (BedServiceGrpc.class) {
        if ((getUpdateMethod = BedServiceGrpc.getUpdateMethod) == null) {
          BedServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new BedServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = BedServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (BedServiceGrpc.class) {
        if ((getChangeStatusMethod = BedServiceGrpc.getChangeStatusMethod) == null) {
          BedServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new BedServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BedServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BedServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BedServiceStub>() {
        @java.lang.Override
        public BedServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BedServiceStub(channel, callOptions);
        }
      };
    return BedServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BedServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BedServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BedServiceBlockingStub>() {
        @java.lang.Override
        public BedServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BedServiceBlockingStub(channel, callOptions);
        }
      };
    return BedServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BedServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BedServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BedServiceFutureStub>() {
        @java.lang.Override
        public BedServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BedServiceFutureStub(channel, callOptions);
        }
      };
    return BedServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class BedServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public void queryPage(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     */
    public void changeStatus(thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getQueryPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest,
                thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse>(
                  this, METHODID_QUERY_PAGE)))
          .addMethod(
            getSaveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class BedServiceStub extends io.grpc.stub.AbstractAsyncStub<BedServiceStub> {
    private BedServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BedServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BedServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public void queryPage(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void changeStatus(thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class BedServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<BedServiceBlockingStub> {
    private BedServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BedServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BedServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse queryPage(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.protobuf.Empty save(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.protobuf.Empty update(thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.google.protobuf.Empty changeStatus(thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class BedServiceFutureStub extends io.grpc.stub.AbstractFutureStub<BedServiceFutureStub> {
    private BedServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BedServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BedServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse> queryPage(
        thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> save(
        thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_QUERY_PAGE = 0;
  private static final int METHODID_SAVE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_CHANGE_STATUS = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final BedServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(BedServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_QUERY_PAGE:
          serviceImpl.queryPage((thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedPageResponse>) responseObserver);
          break;
        case METHODID_SAVE:
          serviceImpl.save((thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((thallo.ThalloExternalTreatmentBed.ExternalTreatmentBedModifyRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((thallo.ThalloExternalTreatmentBed.ChangeBedStatusRequest) request,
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

  private static abstract class BedServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BedServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloExternalTreatmentBed.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BedService");
    }
  }

  private static final class BedServiceFileDescriptorSupplier
      extends BedServiceBaseDescriptorSupplier {
    BedServiceFileDescriptorSupplier() {}
  }

  private static final class BedServiceMethodDescriptorSupplier
      extends BedServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    BedServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (BedServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BedServiceFileDescriptorSupplier())
              .addMethod(getQueryPageMethod())
              .addMethod(getSaveMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getChangeStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
