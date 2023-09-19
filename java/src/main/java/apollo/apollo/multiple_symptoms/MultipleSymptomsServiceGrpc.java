package apollo.multiple_symptoms;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/multiple_symptoms/multiple_symptoms.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MultipleSymptomsServiceGrpc {

  private MultipleSymptomsServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.multiple_symptoms.MultipleSymptomsService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease> getGetTopDiseaseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTopDisease",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease> getGetTopDiseaseMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease> getGetTopDiseaseMethod;
    if ((getGetTopDiseaseMethod = MultipleSymptomsServiceGrpc.getGetTopDiseaseMethod) == null) {
      synchronized (MultipleSymptomsServiceGrpc.class) {
        if ((getGetTopDiseaseMethod = MultipleSymptomsServiceGrpc.getGetTopDiseaseMethod) == null) {
          MultipleSymptomsServiceGrpc.getGetTopDiseaseMethod = getGetTopDiseaseMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTopDisease"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease.getDefaultInstance()))
              .setSchemaDescriptor(new MultipleSymptomsServiceMethodDescriptorSupplier("GetTopDisease"))
              .build();
        }
      }
    }
    return getGetTopDiseaseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam,
      apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getGetDiseaseTreeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDiseaseTree",
      requestType = apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam.class,
      responseType = apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam,
      apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getGetDiseaseTreeMethod() {
    io.grpc.MethodDescriptor<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam, apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getGetDiseaseTreeMethod;
    if ((getGetDiseaseTreeMethod = MultipleSymptomsServiceGrpc.getGetDiseaseTreeMethod) == null) {
      synchronized (MultipleSymptomsServiceGrpc.class) {
        if ((getGetDiseaseTreeMethod = MultipleSymptomsServiceGrpc.getGetDiseaseTreeMethod) == null) {
          MultipleSymptomsServiceGrpc.getGetDiseaseTreeMethod = getGetDiseaseTreeMethod =
              io.grpc.MethodDescriptor.<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam, apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDiseaseTree"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp.getDefaultInstance()))
              .setSchemaDescriptor(new MultipleSymptomsServiceMethodDescriptorSupplier("GetDiseaseTree"))
              .build();
        }
      }
    }
    return getGetDiseaseTreeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MultipleSymptomsServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MultipleSymptomsServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MultipleSymptomsServiceStub>() {
        @java.lang.Override
        public MultipleSymptomsServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MultipleSymptomsServiceStub(channel, callOptions);
        }
      };
    return MultipleSymptomsServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MultipleSymptomsServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MultipleSymptomsServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MultipleSymptomsServiceBlockingStub>() {
        @java.lang.Override
        public MultipleSymptomsServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MultipleSymptomsServiceBlockingStub(channel, callOptions);
        }
      };
    return MultipleSymptomsServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MultipleSymptomsServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MultipleSymptomsServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MultipleSymptomsServiceFutureStub>() {
        @java.lang.Override
        public MultipleSymptomsServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MultipleSymptomsServiceFutureStub(channel, callOptions);
        }
      };
    return MultipleSymptomsServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MultipleSymptomsServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取所有的一级病症
     * </pre>
     */
    public void getTopDisease(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTopDiseaseMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取当前一级病症下的所有病症
     * </pre>
     */
    public void getDiseaseTree(apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam request,
        io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDiseaseTreeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetTopDiseaseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease>(
                  this, METHODID_GET_TOP_DISEASE)))
          .addMethod(
            getGetDiseaseTreeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam,
                apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp>(
                  this, METHODID_GET_DISEASE_TREE)))
          .build();
    }
  }

  /**
   */
  public static final class MultipleSymptomsServiceStub extends io.grpc.stub.AbstractAsyncStub<MultipleSymptomsServiceStub> {
    private MultipleSymptomsServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MultipleSymptomsServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MultipleSymptomsServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取所有的一级病症
     * </pre>
     */
    public void getTopDisease(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTopDiseaseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取当前一级病症下的所有病症
     * </pre>
     */
    public void getDiseaseTree(apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam request,
        io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDiseaseTreeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MultipleSymptomsServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MultipleSymptomsServiceBlockingStub> {
    private MultipleSymptomsServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MultipleSymptomsServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MultipleSymptomsServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取所有的一级病症
     * </pre>
     */
    public apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease getTopDisease(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTopDiseaseMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取当前一级病症下的所有病症
     * </pre>
     */
    public apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp getDiseaseTree(apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDiseaseTreeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MultipleSymptomsServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MultipleSymptomsServiceFutureStub> {
    private MultipleSymptomsServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MultipleSymptomsServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MultipleSymptomsServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取所有的一级病症
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease> getTopDisease(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTopDiseaseMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取当前一级病症下的所有病症
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp> getDiseaseTree(
        apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDiseaseTreeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_TOP_DISEASE = 0;
  private static final int METHODID_GET_DISEASE_TREE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MultipleSymptomsServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MultipleSymptomsServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_TOP_DISEASE:
          serviceImpl.getTopDisease((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.WholeTopDisease>) responseObserver);
          break;
        case METHODID_GET_DISEASE_TREE:
          serviceImpl.getDiseaseTree((apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeParam) request,
              (io.grpc.stub.StreamObserver<apollo.multiple_symptoms.MultipleSymptomsOuterClass.DiseaseTreeResp>) responseObserver);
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

  private static abstract class MultipleSymptomsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MultipleSymptomsServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.multiple_symptoms.MultipleSymptomsOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MultipleSymptomsService");
    }
  }

  private static final class MultipleSymptomsServiceFileDescriptorSupplier
      extends MultipleSymptomsServiceBaseDescriptorSupplier {
    MultipleSymptomsServiceFileDescriptorSupplier() {}
  }

  private static final class MultipleSymptomsServiceMethodDescriptorSupplier
      extends MultipleSymptomsServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MultipleSymptomsServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MultipleSymptomsServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MultipleSymptomsServiceFileDescriptorSupplier())
              .addMethod(getGetTopDiseaseMethod())
              .addMethod(getGetDiseaseTreeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
