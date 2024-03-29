package apollo.agency_push_switch;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/agency_push_switch/agency_push_switch.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AgencyPushSwitchServiceGrpc {

  private AgencyPushSwitchServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.agency_push_switch.AgencyPushSwitchService";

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
    if ((getListMethod = AgencyPushSwitchServiceGrpc.getListMethod) == null) {
      synchronized (AgencyPushSwitchServiceGrpc.class) {
        if ((getListMethod = AgencyPushSwitchServiceGrpc.getListMethod) == null) {
          AgencyPushSwitchServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest, apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.ListAgencyResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AgencyPushSwitchServiceMethodDescriptorSupplier("List"))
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
    if ((getChangeStatusMethod = AgencyPushSwitchServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (AgencyPushSwitchServiceGrpc.class) {
        if ((getChangeStatusMethod = AgencyPushSwitchServiceGrpc.getChangeStatusMethod) == null) {
          AgencyPushSwitchServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.ChangeAgencyStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AgencyPushSwitchServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch.class,
      responseType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch, apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> getCreateMethod;
    if ((getCreateMethod = AgencyPushSwitchServiceGrpc.getCreateMethod) == null) {
      synchronized (AgencyPushSwitchServiceGrpc.class) {
        if ((getCreateMethod = AgencyPushSwitchServiceGrpc.getCreateMethod) == null) {
          AgencyPushSwitchServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch, apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch.getDefaultInstance()))
              .setSchemaDescriptor(new AgencyPushSwitchServiceMethodDescriptorSupplier("Create"))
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
    if ((getDeleteMethod = AgencyPushSwitchServiceGrpc.getDeleteMethod) == null) {
      synchronized (AgencyPushSwitchServiceGrpc.class) {
        if ((getDeleteMethod = AgencyPushSwitchServiceGrpc.getDeleteMethod) == null) {
          AgencyPushSwitchServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AgencyPushSwitchServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest.class,
      responseType = apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest,
      apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> getGetMethod() {
    io.grpc.MethodDescriptor<apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest, apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> getGetMethod;
    if ((getGetMethod = AgencyPushSwitchServiceGrpc.getGetMethod) == null) {
      synchronized (AgencyPushSwitchServiceGrpc.class) {
        if ((getGetMethod = AgencyPushSwitchServiceGrpc.getGetMethod) == null) {
          AgencyPushSwitchServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest, apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch.getDefaultInstance()))
              .setSchemaDescriptor(new AgencyPushSwitchServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AgencyPushSwitchServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AgencyPushSwitchServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AgencyPushSwitchServiceStub>() {
        @java.lang.Override
        public AgencyPushSwitchServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AgencyPushSwitchServiceStub(channel, callOptions);
        }
      };
    return AgencyPushSwitchServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AgencyPushSwitchServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AgencyPushSwitchServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AgencyPushSwitchServiceBlockingStub>() {
        @java.lang.Override
        public AgencyPushSwitchServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AgencyPushSwitchServiceBlockingStub(channel, callOptions);
        }
      };
    return AgencyPushSwitchServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AgencyPushSwitchServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AgencyPushSwitchServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AgencyPushSwitchServiceFutureStub>() {
        @java.lang.Override
        public AgencyPushSwitchServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AgencyPushSwitchServiceFutureStub(channel, callOptions);
        }
      };
    return AgencyPushSwitchServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AgencyPushSwitchServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取配置列表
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
    public void create(apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> responseObserver) {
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

    /**
     * <pre>
     * 根据部门code获取配置
     * </pre>
     */
    public void get(apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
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
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch,
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch>(
                  this, METHODID_CREATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest,
                apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch>(
                  this, METHODID_GET)))
          .build();
    }
  }

  /**
   */
  public static final class AgencyPushSwitchServiceStub extends io.grpc.stub.AbstractAsyncStub<AgencyPushSwitchServiceStub> {
    private AgencyPushSwitchServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AgencyPushSwitchServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AgencyPushSwitchServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置列表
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
    public void create(apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> responseObserver) {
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

    /**
     * <pre>
     * 根据部门code获取配置
     * </pre>
     */
    public void get(apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest request,
        io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AgencyPushSwitchServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AgencyPushSwitchServiceBlockingStub> {
    private AgencyPushSwitchServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AgencyPushSwitchServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AgencyPushSwitchServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置列表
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
    public apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch create(apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch request) {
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

    /**
     * <pre>
     * 根据部门code获取配置
     * </pre>
     */
    public apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch get(apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AgencyPushSwitchServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AgencyPushSwitchServiceFutureStub> {
    private AgencyPushSwitchServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AgencyPushSwitchServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AgencyPushSwitchServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取配置列表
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
    public com.google.common.util.concurrent.ListenableFuture<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> create(
        apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch request) {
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

    /**
     * <pre>
     * 根据部门code获取配置
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch> get(
        apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CHANGE_STATUS = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_DELETE = 3;
  private static final int METHODID_GET = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AgencyPushSwitchServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AgencyPushSwitchServiceImplBase serviceImpl, int methodId) {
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
          serviceImpl.create((apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch) request,
              (io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.agency_push_switch.AgencyPushSwitchOuterClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET:
          serviceImpl.get((apollo.agency_push_switch.AgencyPushSwitchOuterClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<apollo.agency_push_switch.AgencyPushSwitchOuterClass.AgencyPushSwitch>) responseObserver);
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

  private static abstract class AgencyPushSwitchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AgencyPushSwitchServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.agency_push_switch.AgencyPushSwitchOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AgencyPushSwitchService");
    }
  }

  private static final class AgencyPushSwitchServiceFileDescriptorSupplier
      extends AgencyPushSwitchServiceBaseDescriptorSupplier {
    AgencyPushSwitchServiceFileDescriptorSupplier() {}
  }

  private static final class AgencyPushSwitchServiceMethodDescriptorSupplier
      extends AgencyPushSwitchServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AgencyPushSwitchServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AgencyPushSwitchServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AgencyPushSwitchServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getChangeStatusMethod())
              .addMethod(getCreateMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getGetMethod())
              .build();
        }
      }
    }
    return result;
  }
}
