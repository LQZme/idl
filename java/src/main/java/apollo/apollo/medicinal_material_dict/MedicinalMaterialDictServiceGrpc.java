package apollo.medicinal_material_dict;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/medicinal_material_dict/medicinal_material_dict.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MedicinalMaterialDictServiceGrpc {

  private MedicinalMaterialDictServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.medicinal_material_dict.MedicinalMaterialDictService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict,
      apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict.class,
      responseType = apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict,
      apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict, apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict> getCreateMethod;
    if ((getCreateMethod = MedicinalMaterialDictServiceGrpc.getCreateMethod) == null) {
      synchronized (MedicinalMaterialDictServiceGrpc.class) {
        if ((getCreateMethod = MedicinalMaterialDictServiceGrpc.getCreateMethod) == null) {
          MedicinalMaterialDictServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict, apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict.getDefaultInstance()))
              .setSchemaDescriptor(new MedicinalMaterialDictServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MedicinalMaterialDictServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialDictServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialDictServiceStub>() {
        @java.lang.Override
        public MedicinalMaterialDictServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicinalMaterialDictServiceStub(channel, callOptions);
        }
      };
    return MedicinalMaterialDictServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MedicinalMaterialDictServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialDictServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialDictServiceBlockingStub>() {
        @java.lang.Override
        public MedicinalMaterialDictServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicinalMaterialDictServiceBlockingStub(channel, callOptions);
        }
      };
    return MedicinalMaterialDictServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MedicinalMaterialDictServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialDictServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MedicinalMaterialDictServiceFutureStub>() {
        @java.lang.Override
        public MedicinalMaterialDictServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MedicinalMaterialDictServiceFutureStub(channel, callOptions);
        }
      };
    return MedicinalMaterialDictServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MedicinalMaterialDictServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict,
                apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict>(
                  this, METHODID_CREATE)))
          .build();
    }
  }

  /**
   */
  public static final class MedicinalMaterialDictServiceStub extends io.grpc.stub.AbstractAsyncStub<MedicinalMaterialDictServiceStub> {
    private MedicinalMaterialDictServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicinalMaterialDictServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicinalMaterialDictServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict request,
        io.grpc.stub.StreamObserver<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MedicinalMaterialDictServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MedicinalMaterialDictServiceBlockingStub> {
    private MedicinalMaterialDictServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicinalMaterialDictServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicinalMaterialDictServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict create(apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MedicinalMaterialDictServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MedicinalMaterialDictServiceFutureStub> {
    private MedicinalMaterialDictServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MedicinalMaterialDictServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MedicinalMaterialDictServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict> create(
        apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MedicinalMaterialDictServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MedicinalMaterialDictServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE:
          serviceImpl.create((apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict) request,
              (io.grpc.stub.StreamObserver<apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.MedicinalMaterialDict>) responseObserver);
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

  private static abstract class MedicinalMaterialDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MedicinalMaterialDictServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.medicinal_material_dict.MedicinalMaterialDictOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MedicinalMaterialDictService");
    }
  }

  private static final class MedicinalMaterialDictServiceFileDescriptorSupplier
      extends MedicinalMaterialDictServiceBaseDescriptorSupplier {
    MedicinalMaterialDictServiceFileDescriptorSupplier() {}
  }

  private static final class MedicinalMaterialDictServiceMethodDescriptorSupplier
      extends MedicinalMaterialDictServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MedicinalMaterialDictServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MedicinalMaterialDictServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MedicinalMaterialDictServiceFileDescriptorSupplier())
              .addMethod(getCreateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
