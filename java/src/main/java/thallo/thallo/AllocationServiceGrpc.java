package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/allocation/allocation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AllocationServiceGrpc {

  private AllocationServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.AllocationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloAllocation.CreatePlanAllocationRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = thallo.ThalloAllocation.CreatePlanAllocationRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloAllocation.CreatePlanAllocationRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloAllocation.CreatePlanAllocationRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = AllocationServiceGrpc.getCreateMethod) == null) {
      synchronized (AllocationServiceGrpc.class) {
        if ((getCreateMethod = AllocationServiceGrpc.getCreateMethod) == null) {
          AllocationServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloAllocation.CreatePlanAllocationRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloAllocation.CreatePlanAllocationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AllocationServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloAllocation.ListPlanAllocationRequest,
      thallo.ThalloAllocation.ListPlanAllocationResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = thallo.ThalloAllocation.ListPlanAllocationRequest.class,
      responseType = thallo.ThalloAllocation.ListPlanAllocationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloAllocation.ListPlanAllocationRequest,
      thallo.ThalloAllocation.ListPlanAllocationResponse> getListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloAllocation.ListPlanAllocationRequest, thallo.ThalloAllocation.ListPlanAllocationResponse> getListMethod;
    if ((getListMethod = AllocationServiceGrpc.getListMethod) == null) {
      synchronized (AllocationServiceGrpc.class) {
        if ((getListMethod = AllocationServiceGrpc.getListMethod) == null) {
          AllocationServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloAllocation.ListPlanAllocationRequest, thallo.ThalloAllocation.ListPlanAllocationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloAllocation.ListPlanAllocationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloAllocation.ListPlanAllocationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AllocationServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloAllocation.AllocationChangeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = thallo.ThalloAllocation.AllocationChangeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloAllocation.AllocationChangeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloAllocation.AllocationChangeStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = AllocationServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (AllocationServiceGrpc.class) {
        if ((getChangeStatusMethod = AllocationServiceGrpc.getChangeStatusMethod) == null) {
          AllocationServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloAllocation.AllocationChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloAllocation.AllocationChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AllocationServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloAllocation.AllocationBatchChangeStatusRequest,
      com.google.protobuf.Empty> getBatchChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BatchChangeStatus",
      requestType = thallo.ThalloAllocation.AllocationBatchChangeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloAllocation.AllocationBatchChangeStatusRequest,
      com.google.protobuf.Empty> getBatchChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloAllocation.AllocationBatchChangeStatusRequest, com.google.protobuf.Empty> getBatchChangeStatusMethod;
    if ((getBatchChangeStatusMethod = AllocationServiceGrpc.getBatchChangeStatusMethod) == null) {
      synchronized (AllocationServiceGrpc.class) {
        if ((getBatchChangeStatusMethod = AllocationServiceGrpc.getBatchChangeStatusMethod) == null) {
          AllocationServiceGrpc.getBatchChangeStatusMethod = getBatchChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloAllocation.AllocationBatchChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BatchChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloAllocation.AllocationBatchChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AllocationServiceMethodDescriptorSupplier("BatchChangeStatus"))
              .build();
        }
      }
    }
    return getBatchChangeStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AllocationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AllocationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AllocationServiceStub>() {
        @java.lang.Override
        public AllocationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AllocationServiceStub(channel, callOptions);
        }
      };
    return AllocationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AllocationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AllocationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AllocationServiceBlockingStub>() {
        @java.lang.Override
        public AllocationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AllocationServiceBlockingStub(channel, callOptions);
        }
      };
    return AllocationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AllocationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AllocationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AllocationServiceFutureStub>() {
        @java.lang.Override
        public AllocationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AllocationServiceFutureStub(channel, callOptions);
        }
      };
    return AllocationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AllocationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public void create(thallo.ThalloAllocation.CreatePlanAllocationRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(thallo.ThalloAllocation.ListPlanAllocationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloAllocation.ListPlanAllocationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloAllocation.AllocationChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 批量启用
     * </pre>
     */
    public void batchChangeStatus(thallo.ThalloAllocation.AllocationBatchChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBatchChangeStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloAllocation.CreatePlanAllocationRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloAllocation.ListPlanAllocationRequest,
                thallo.ThalloAllocation.ListPlanAllocationResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloAllocation.AllocationChangeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getBatchChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloAllocation.AllocationBatchChangeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_BATCH_CHANGE_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class AllocationServiceStub extends io.grpc.stub.AbstractAsyncStub<AllocationServiceStub> {
    private AllocationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AllocationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AllocationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public void create(thallo.ThalloAllocation.CreatePlanAllocationRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(thallo.ThalloAllocation.ListPlanAllocationRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloAllocation.ListPlanAllocationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloAllocation.AllocationChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 批量启用
     * </pre>
     */
    public void batchChangeStatus(thallo.ThalloAllocation.AllocationBatchChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBatchChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AllocationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AllocationServiceBlockingStub> {
    private AllocationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AllocationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AllocationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public com.google.protobuf.Empty create(thallo.ThalloAllocation.CreatePlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public thallo.ThalloAllocation.ListPlanAllocationResponse list(thallo.ThalloAllocation.ListPlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(thallo.ThalloAllocation.AllocationChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 批量启用
     * </pre>
     */
    public com.google.protobuf.Empty batchChangeStatus(thallo.ThalloAllocation.AllocationBatchChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBatchChangeStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AllocationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AllocationServiceFutureStub> {
    private AllocationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AllocationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AllocationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 授权外治方案
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        thallo.ThalloAllocation.CreatePlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloAllocation.ListPlanAllocationResponse> list(
        thallo.ThalloAllocation.ListPlanAllocationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        thallo.ThalloAllocation.AllocationChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 批量启用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> batchChangeStatus(
        thallo.ThalloAllocation.AllocationBatchChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBatchChangeStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;
  private static final int METHODID_LIST = 1;
  private static final int METHODID_CHANGE_STATUS = 2;
  private static final int METHODID_BATCH_CHANGE_STATUS = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AllocationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AllocationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((thallo.ThalloAllocation.CreatePlanAllocationRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST:
          serviceImpl.list((thallo.ThalloAllocation.ListPlanAllocationRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloAllocation.ListPlanAllocationResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((thallo.ThalloAllocation.AllocationChangeStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_BATCH_CHANGE_STATUS:
          serviceImpl.batchChangeStatus((thallo.ThalloAllocation.AllocationBatchChangeStatusRequest) request,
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

  private static abstract class AllocationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AllocationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloAllocation.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AllocationService");
    }
  }

  private static final class AllocationServiceFileDescriptorSupplier
      extends AllocationServiceBaseDescriptorSupplier {
    AllocationServiceFileDescriptorSupplier() {}
  }

  private static final class AllocationServiceMethodDescriptorSupplier
      extends AllocationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AllocationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AllocationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AllocationServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getBatchChangeStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
