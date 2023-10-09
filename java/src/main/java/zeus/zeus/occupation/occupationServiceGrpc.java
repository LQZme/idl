package zeus.occupation;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/occupation/occupation.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class occupationServiceGrpc {

  private occupationServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.occupation.occupationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.occupation.OccupationOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.occupation.OccupationOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.occupation.OccupationOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.occupation.OccupationOuterClass.ListResponse> getListMethod;
    if ((getListMethod = occupationServiceGrpc.getListMethod) == null) {
      synchronized (occupationServiceGrpc.class) {
        if ((getListMethod = occupationServiceGrpc.getListMethod) == null) {
          occupationServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.occupation.OccupationOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.occupation.OccupationOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new occupationServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.Occupation,
      apollo.occupation.OccupationOuterClass.Occupation> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.occupation.OccupationOuterClass.Occupation.class,
      responseType = apollo.occupation.OccupationOuterClass.Occupation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.Occupation,
      apollo.occupation.OccupationOuterClass.Occupation> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.Occupation, apollo.occupation.OccupationOuterClass.Occupation> getCreateMethod;
    if ((getCreateMethod = occupationServiceGrpc.getCreateMethod) == null) {
      synchronized (occupationServiceGrpc.class) {
        if ((getCreateMethod = occupationServiceGrpc.getCreateMethod) == null) {
          occupationServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.occupation.OccupationOuterClass.Occupation, apollo.occupation.OccupationOuterClass.Occupation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.occupation.OccupationOuterClass.Occupation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.occupation.OccupationOuterClass.Occupation.getDefaultInstance()))
              .setSchemaDescriptor(new occupationServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.Occupation,
      apollo.occupation.OccupationOuterClass.Occupation> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.occupation.OccupationOuterClass.Occupation.class,
      responseType = apollo.occupation.OccupationOuterClass.Occupation.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.Occupation,
      apollo.occupation.OccupationOuterClass.Occupation> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.Occupation, apollo.occupation.OccupationOuterClass.Occupation> getUpdateMethod;
    if ((getUpdateMethod = occupationServiceGrpc.getUpdateMethod) == null) {
      synchronized (occupationServiceGrpc.class) {
        if ((getUpdateMethod = occupationServiceGrpc.getUpdateMethod) == null) {
          occupationServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.occupation.OccupationOuterClass.Occupation, apollo.occupation.OccupationOuterClass.Occupation>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.occupation.OccupationOuterClass.Occupation.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.occupation.OccupationOuterClass.Occupation.getDefaultInstance()))
              .setSchemaDescriptor(new occupationServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.occupation.OccupationOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.occupation.OccupationOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = occupationServiceGrpc.getDeleteMethod) == null) {
      synchronized (occupationServiceGrpc.class) {
        if ((getDeleteMethod = occupationServiceGrpc.getDeleteMethod) == null) {
          occupationServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.occupation.OccupationOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.occupation.OccupationOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new occupationServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static occupationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<occupationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<occupationServiceStub>() {
        @java.lang.Override
        public occupationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new occupationServiceStub(channel, callOptions);
        }
      };
    return occupationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static occupationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<occupationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<occupationServiceBlockingStub>() {
        @java.lang.Override
        public occupationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new occupationServiceBlockingStub(channel, callOptions);
        }
      };
    return occupationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static occupationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<occupationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<occupationServiceFutureStub>() {
        @java.lang.Override
        public occupationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new occupationServiceFutureStub(channel, callOptions);
        }
      };
    return occupationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class occupationServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.occupation.OccupationOuterClass.Occupation request,
        io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.Occupation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.occupation.OccupationOuterClass.Occupation request,
        io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.Occupation> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.occupation.OccupationOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.occupation.OccupationOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.occupation.OccupationOuterClass.Occupation,
                apollo.occupation.OccupationOuterClass.Occupation>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.occupation.OccupationOuterClass.Occupation,
                apollo.occupation.OccupationOuterClass.Occupation>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.occupation.OccupationOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class occupationServiceStub extends io.grpc.stub.AbstractAsyncStub<occupationServiceStub> {
    private occupationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected occupationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new occupationServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.occupation.OccupationOuterClass.Occupation request,
        io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.Occupation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.occupation.OccupationOuterClass.Occupation request,
        io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.Occupation> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.occupation.OccupationOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class occupationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<occupationServiceBlockingStub> {
    private occupationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected occupationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new occupationServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.occupation.OccupationOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.occupation.OccupationOuterClass.Occupation create(apollo.occupation.OccupationOuterClass.Occupation request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.occupation.OccupationOuterClass.Occupation update(apollo.occupation.OccupationOuterClass.Occupation request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.occupation.OccupationOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class occupationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<occupationServiceFutureStub> {
    private occupationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected occupationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new occupationServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.occupation.OccupationOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.occupation.OccupationOuterClass.Occupation> create(
        apollo.occupation.OccupationOuterClass.Occupation request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.occupation.OccupationOuterClass.Occupation> update(
        apollo.occupation.OccupationOuterClass.Occupation request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.occupation.OccupationOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_CREATE = 1;
  private static final int METHODID_UPDATE = 2;
  private static final int METHODID_DELETE = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final occupationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(occupationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.occupation.OccupationOuterClass.Occupation) request,
              (io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.Occupation>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.occupation.OccupationOuterClass.Occupation) request,
              (io.grpc.stub.StreamObserver<apollo.occupation.OccupationOuterClass.Occupation>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.occupation.OccupationOuterClass.DeleteRequest) request,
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

  private static abstract class occupationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    occupationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.occupation.OccupationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("occupationService");
    }
  }

  private static final class occupationServiceFileDescriptorSupplier
      extends occupationServiceBaseDescriptorSupplier {
    occupationServiceFileDescriptorSupplier() {}
  }

  private static final class occupationServiceMethodDescriptorSupplier
      extends occupationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    occupationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (occupationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new occupationServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDeleteMethod())
              .build();
        }
      }
    }
    return result;
  }
}
