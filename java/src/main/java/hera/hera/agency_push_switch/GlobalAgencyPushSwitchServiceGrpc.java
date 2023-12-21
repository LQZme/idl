package hera.agency_push_switch;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hera/agency_push_switch/agency_push_switch.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class GlobalAgencyPushSwitchServiceGrpc {

  private GlobalAgencyPushSwitchServiceGrpc() {}

  public static final String SERVICE_NAME = "hera.agency_push_switch.GlobalAgencyPushSwitchService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest.class,
      responseType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse> getListMethod() {
    io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest, apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse> getListMethod;
    if ((getListMethod = GlobalAgencyPushSwitchServiceGrpc.getListMethod) == null) {
      synchronized (GlobalAgencyPushSwitchServiceGrpc.class) {
        if ((getListMethod = GlobalAgencyPushSwitchServiceGrpc.getListMethod) == null) {
          GlobalAgencyPushSwitchServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest, apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalAgencyPushSwitchServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = GlobalAgencyPushSwitchServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (GlobalAgencyPushSwitchServiceGrpc.class) {
        if ((getChangeStatusMethod = GlobalAgencyPushSwitchServiceGrpc.getChangeStatusMethod) == null) {
          GlobalAgencyPushSwitchServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalAgencyPushSwitchServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation.class,
      responseType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation, apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation> getCreateMethod;
    if ((getCreateMethod = GlobalAgencyPushSwitchServiceGrpc.getCreateMethod) == null) {
      synchronized (GlobalAgencyPushSwitchServiceGrpc.class) {
        if ((getCreateMethod = GlobalAgencyPushSwitchServiceGrpc.getCreateMethod) == null) {
          GlobalAgencyPushSwitchServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation, apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalAgencyPushSwitchServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = GlobalAgencyPushSwitchServiceGrpc.getDeleteMethod) == null) {
      synchronized (GlobalAgencyPushSwitchServiceGrpc.class) {
        if ((getDeleteMethod = GlobalAgencyPushSwitchServiceGrpc.getDeleteMethod) == null) {
          GlobalAgencyPushSwitchServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new GlobalAgencyPushSwitchServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GlobalAgencyPushSwitchServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalAgencyPushSwitchServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalAgencyPushSwitchServiceStub>() {
        @java.lang.Override
        public GlobalAgencyPushSwitchServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalAgencyPushSwitchServiceStub(channel, callOptions);
        }
      };
    return GlobalAgencyPushSwitchServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GlobalAgencyPushSwitchServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalAgencyPushSwitchServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalAgencyPushSwitchServiceBlockingStub>() {
        @java.lang.Override
        public GlobalAgencyPushSwitchServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalAgencyPushSwitchServiceBlockingStub(channel, callOptions);
        }
      };
    return GlobalAgencyPushSwitchServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GlobalAgencyPushSwitchServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalAgencyPushSwitchServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalAgencyPushSwitchServiceFutureStub>() {
        @java.lang.Override
        public GlobalAgencyPushSwitchServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalAgencyPushSwitchServiceFutureStub(channel, callOptions);
        }
      };
    return GlobalAgencyPushSwitchServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class GlobalAgencyPushSwitchServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest,
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation,
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation>(
                  this, METHODID_CREATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class GlobalAgencyPushSwitchServiceStub extends io.grpc.stub.AbstractAsyncStub<GlobalAgencyPushSwitchServiceStub> {
    private GlobalAgencyPushSwitchServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalAgencyPushSwitchServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalAgencyPushSwitchServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public void list(apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class GlobalAgencyPushSwitchServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<GlobalAgencyPushSwitchServiceBlockingStub> {
    private GlobalAgencyPushSwitchServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalAgencyPushSwitchServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalAgencyPushSwitchServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse list(apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation create(apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class GlobalAgencyPushSwitchServiceFutureStub extends io.grpc.stub.AbstractFutureStub<GlobalAgencyPushSwitchServiceFutureStub> {
    private GlobalAgencyPushSwitchServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalAgencyPushSwitchServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalAgencyPushSwitchServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取方案列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse> list(
        apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation> create(
        apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CHANGE_STATUS = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_DELETE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GlobalAgencyPushSwitchServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GlobalAgencyPushSwitchServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest) request,
              (io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation) request,
              (io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitchAllocation>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest) request,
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

  private static abstract class GlobalAgencyPushSwitchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GlobalAgencyPushSwitchServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hera.agency_push_switch.AgencyPushSwitchOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GlobalAgencyPushSwitchService");
    }
  }

  private static final class GlobalAgencyPushSwitchServiceFileDescriptorSupplier
      extends GlobalAgencyPushSwitchServiceBaseDescriptorSupplier {
    GlobalAgencyPushSwitchServiceFileDescriptorSupplier() {}
  }

  private static final class GlobalAgencyPushSwitchServiceMethodDescriptorSupplier
      extends GlobalAgencyPushSwitchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GlobalAgencyPushSwitchServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (GlobalAgencyPushSwitchServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GlobalAgencyPushSwitchServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getCreateMethod())
              .addMethod(getDeleteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
