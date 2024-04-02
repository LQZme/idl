package apollo.fried_oral_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/fried_oral_dict/fried_oral_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class FriedOralDictServiceGrpc {

  private FriedOralDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.fried_oral_dict.FriedOralDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest,
      apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict> getGetFriedMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFried",
      requestType = apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest.class,
      responseType = apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest,
      apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict> getGetFriedMethod() {
    io.grpc.MethodDescriptor<apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest, apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict> getGetFriedMethod;
    if ((getGetFriedMethod = FriedOralDictServiceGrpc.getGetFriedMethod) == null) {
      synchronized (FriedOralDictServiceGrpc.class) {
        if ((getGetFriedMethod = FriedOralDictServiceGrpc.getGetFriedMethod) == null) {
          FriedOralDictServiceGrpc.getGetFriedMethod = getGetFriedMethod =
              io.grpc.MethodDescriptor.<apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest, apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFried"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict.getDefaultInstance()))
              .setSchemaDescriptor(new FriedOralDictServiceMethodDescriptorSupplier("GetFried"))
              .build();
        }
      }
    }
    return getGetFriedMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest,
      apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict> getGetOralMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetOral",
      requestType = apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest.class,
      responseType = apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest,
      apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict> getGetOralMethod() {
    io.grpc.MethodDescriptor<apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest, apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict> getGetOralMethod;
    if ((getGetOralMethod = FriedOralDictServiceGrpc.getGetOralMethod) == null) {
      synchronized (FriedOralDictServiceGrpc.class) {
        if ((getGetOralMethod = FriedOralDictServiceGrpc.getGetOralMethod) == null) {
          FriedOralDictServiceGrpc.getGetOralMethod = getGetOralMethod =
              io.grpc.MethodDescriptor.<apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest, apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetOral"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict.getDefaultInstance()))
              .setSchemaDescriptor(new FriedOralDictServiceMethodDescriptorSupplier("GetOral"))
              .build();
        }
      }
    }
    return getGetOralMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static FriedOralDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FriedOralDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FriedOralDictServiceStub>() {
        @java.lang.Override
        public FriedOralDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FriedOralDictServiceStub(channel, callOptions);
        }
      };
    return FriedOralDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static FriedOralDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FriedOralDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FriedOralDictServiceBlockingStub>() {
        @java.lang.Override
        public FriedOralDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FriedOralDictServiceBlockingStub(channel, callOptions);
        }
      };
    return FriedOralDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static FriedOralDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<FriedOralDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<FriedOralDictServiceFutureStub>() {
        @java.lang.Override
        public FriedOralDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new FriedOralDictServiceFutureStub(channel, callOptions);
        }
      };
    return FriedOralDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class FriedOralDictServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getFried(apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest request,
        io.grpc.stub.StreamObserver<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFriedMethod(), responseObserver);
    }

    /**
     */
    public void getOral(apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest request,
        io.grpc.stub.StreamObserver<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetOralMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetFriedMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest,
                apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict>(
                  this, METHODID_GET_FRIED)))
          .addMethod(
            getGetOralMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest,
                apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict>(
                  this, METHODID_GET_ORAL)))
          .build();
    }
  }

  /**
   */
  public static final class FriedOralDictServiceStub extends io.grpc.stub.AbstractAsyncStub<FriedOralDictServiceStub> {
    private FriedOralDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FriedOralDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FriedOralDictServiceStub(channel, callOptions);
    }

    /**
     */
    public void getFried(apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest request,
        io.grpc.stub.StreamObserver<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFriedMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getOral(apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest request,
        io.grpc.stub.StreamObserver<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetOralMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class FriedOralDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<FriedOralDictServiceBlockingStub> {
    private FriedOralDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FriedOralDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FriedOralDictServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict getFried(apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFriedMethod(), getCallOptions(), request);
    }

    /**
     */
    public apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict getOral(apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetOralMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class FriedOralDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<FriedOralDictServiceFutureStub> {
    private FriedOralDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected FriedOralDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new FriedOralDictServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict> getFried(
        apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFriedMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict> getOral(
        apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetOralMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_FRIED = 0;
  private static final int METHODID_GET_ORAL = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final FriedOralDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(FriedOralDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_FRIED:
          serviceImpl.getFried((apollo.fried_oral_dict.FriedOralDictOuterClass.GetFriedRequest) request,
              (io.grpc.stub.StreamObserver<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineFriedDict>) responseObserver);
          break;
        case METHODID_GET_ORAL:
          serviceImpl.getOral((apollo.fried_oral_dict.FriedOralDictOuterClass.GetOralRequest) request,
              (io.grpc.stub.StreamObserver<apollo.fried_oral_dict.FriedOralDictOuterClass.MedicineOralDict>) responseObserver);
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

  private static abstract class FriedOralDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    FriedOralDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.fried_oral_dict.FriedOralDictOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("FriedOralDictService");
    }
  }

  private static final class FriedOralDictServiceFileDescriptorSupplier
      extends FriedOralDictServiceBaseDescriptorSupplier {
    FriedOralDictServiceFileDescriptorSupplier() {}
  }

  private static final class FriedOralDictServiceMethodDescriptorSupplier
      extends FriedOralDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    FriedOralDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (FriedOralDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new FriedOralDictServiceFileDescriptorSupplier())
              .addMethod(getGetFriedMethod())
              .addMethod(getGetOralMethod())
              .build();
        }
      }
    }
    return result;
  }
}
