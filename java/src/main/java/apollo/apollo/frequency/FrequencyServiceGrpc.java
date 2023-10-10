package apollo.frequency;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/frequency/frequency.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FrequencyServiceGrpc {

  private FrequencyServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.frequency.FrequencyService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.frequency.FrequencyOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.frequency.FrequencyOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.frequency.FrequencyOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.frequency.FrequencyOuterClass.ListResponse> getListMethod;
    if ((getListMethod = FrequencyServiceGrpc.getListMethod) == null) {
      synchronized (FrequencyServiceGrpc.class) {
        if ((getListMethod = FrequencyServiceGrpc.getListMethod) == null) {
          FrequencyServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.frequency.FrequencyOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.frequency.FrequencyOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new FrequencyServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.Frequency,
      apollo.frequency.FrequencyOuterClass.Frequency> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.frequency.FrequencyOuterClass.Frequency.class,
      responseType = apollo.frequency.FrequencyOuterClass.Frequency.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.Frequency,
      apollo.frequency.FrequencyOuterClass.Frequency> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.Frequency, apollo.frequency.FrequencyOuterClass.Frequency> getCreateMethod;
    if ((getCreateMethod = FrequencyServiceGrpc.getCreateMethod) == null) {
      synchronized (FrequencyServiceGrpc.class) {
        if ((getCreateMethod = FrequencyServiceGrpc.getCreateMethod) == null) {
          FrequencyServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.frequency.FrequencyOuterClass.Frequency, apollo.frequency.FrequencyOuterClass.Frequency>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.frequency.FrequencyOuterClass.Frequency.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.frequency.FrequencyOuterClass.Frequency.getDefaultInstance()))
              .setSchemaDescriptor(new FrequencyServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.Frequency,
      apollo.frequency.FrequencyOuterClass.Frequency> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.frequency.FrequencyOuterClass.Frequency.class,
      responseType = apollo.frequency.FrequencyOuterClass.Frequency.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.Frequency,
      apollo.frequency.FrequencyOuterClass.Frequency> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.Frequency, apollo.frequency.FrequencyOuterClass.Frequency> getUpdateMethod;
    if ((getUpdateMethod = FrequencyServiceGrpc.getUpdateMethod) == null) {
      synchronized (FrequencyServiceGrpc.class) {
        if ((getUpdateMethod = FrequencyServiceGrpc.getUpdateMethod) == null) {
          FrequencyServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.frequency.FrequencyOuterClass.Frequency, apollo.frequency.FrequencyOuterClass.Frequency>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.frequency.FrequencyOuterClass.Frequency.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.frequency.FrequencyOuterClass.Frequency.getDefaultInstance()))
              .setSchemaDescriptor(new FrequencyServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.frequency.FrequencyOuterClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.frequency.FrequencyOuterClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = FrequencyServiceGrpc.getDeleteMethod) == null) {
      synchronized (FrequencyServiceGrpc.class) {
        if ((getDeleteMethod = FrequencyServiceGrpc.getDeleteMethod) == null) {
          FrequencyServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.frequency.FrequencyOuterClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.frequency.FrequencyOuterClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new FrequencyServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FrequencyServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FrequencyServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FrequencyServiceStub>() {
        @java.lang.Override
        public FrequencyServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FrequencyServiceStub(channel, callOptions);
        }
      };
    return FrequencyServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FrequencyServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FrequencyServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FrequencyServiceBlockingStub>() {
        @java.lang.Override
        public FrequencyServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FrequencyServiceBlockingStub(channel, callOptions);
        }
      };
    return FrequencyServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FrequencyServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FrequencyServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FrequencyServiceFutureStub>() {
        @java.lang.Override
        public FrequencyServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FrequencyServiceFutureStub(channel, callOptions);
        }
      };
    return FrequencyServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class FrequencyServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.frequency.FrequencyOuterClass.Frequency request,
        io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.Frequency> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.frequency.FrequencyOuterClass.Frequency request,
        io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.Frequency> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.frequency.FrequencyOuterClass.DeleteRequest request,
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
                apollo.frequency.FrequencyOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.frequency.FrequencyOuterClass.Frequency,
                apollo.frequency.FrequencyOuterClass.Frequency>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.frequency.FrequencyOuterClass.Frequency,
                apollo.frequency.FrequencyOuterClass.Frequency>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.frequency.FrequencyOuterClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .build();
    }
  }

  /**
   */
  public static final class FrequencyServiceStub extends io.grpc.stub.AbstractAsyncStub<FrequencyServiceStub> {
    private FrequencyServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FrequencyServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FrequencyServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void list(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.frequency.FrequencyOuterClass.Frequency request,
        io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.Frequency> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(apollo.frequency.FrequencyOuterClass.Frequency request,
        io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.Frequency> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public void delete(apollo.frequency.FrequencyOuterClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class FrequencyServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<FrequencyServiceBlockingStub> {
    private FrequencyServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FrequencyServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FrequencyServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public apollo.frequency.FrequencyOuterClass.ListResponse list(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.frequency.FrequencyOuterClass.Frequency create(apollo.frequency.FrequencyOuterClass.Frequency request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public apollo.frequency.FrequencyOuterClass.Frequency update(apollo.frequency.FrequencyOuterClass.Frequency request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.frequency.FrequencyOuterClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class FrequencyServiceFutureStub extends io.grpc.stub.AbstractFutureStub<FrequencyServiceFutureStub> {
    private FrequencyServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FrequencyServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FrequencyServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.frequency.FrequencyOuterClass.ListResponse> list(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.frequency.FrequencyOuterClass.Frequency> create(
        apollo.frequency.FrequencyOuterClass.Frequency request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.frequency.FrequencyOuterClass.Frequency> update(
        apollo.frequency.FrequencyOuterClass.Frequency request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.frequency.FrequencyOuterClass.DeleteRequest request) {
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
    private final FrequencyServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(FrequencyServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.frequency.FrequencyOuterClass.Frequency) request,
              (io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.Frequency>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.frequency.FrequencyOuterClass.Frequency) request,
              (io.grpc.stub.StreamObserver<apollo.frequency.FrequencyOuterClass.Frequency>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.frequency.FrequencyOuterClass.DeleteRequest) request,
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

  private static abstract class FrequencyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FrequencyServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.frequency.FrequencyOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FrequencyService");
    }
  }

  private static final class FrequencyServiceFileDescriptorSupplier
      extends FrequencyServiceBaseDescriptorSupplier {
    FrequencyServiceFileDescriptorSupplier() {}
  }

  private static final class FrequencyServiceMethodDescriptorSupplier
      extends FrequencyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    FrequencyServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (FrequencyServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FrequencyServiceFileDescriptorSupplier())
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
