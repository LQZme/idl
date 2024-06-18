package zeus.consultation_room;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *  // 创建
 *  rpc CreateUpdate(apollo.examination_medical_advice.CreateRequest) returns(apollo.examination_medical_advice.CreateResponse) {
 *    option (google.api.http) = {
 *      post: "/v1/examination_medical_advice"
 *      body: "*"
 *    };
 *  };
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: zeus/consultation_room/consultation_room.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class GlobalConsultationRoomServiceGrpc {

  private GlobalConsultationRoomServiceGrpc() {}

  public static final String SERVICE_NAME = "zeus.consultation_room.GlobalConsultationRoomService";

  // Static method descriptors that strictly reflect the proto.
  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GlobalConsultationRoomServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceStub>() {
        @java.lang.Override
        public GlobalConsultationRoomServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalConsultationRoomServiceStub(channel, callOptions);
        }
      };
    return GlobalConsultationRoomServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GlobalConsultationRoomServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceBlockingStub>() {
        @java.lang.Override
        public GlobalConsultationRoomServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalConsultationRoomServiceBlockingStub(channel, callOptions);
        }
      };
    return GlobalConsultationRoomServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GlobalConsultationRoomServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GlobalConsultationRoomServiceFutureStub>() {
        @java.lang.Override
        public GlobalConsultationRoomServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GlobalConsultationRoomServiceFutureStub(channel, callOptions);
        }
      };
    return GlobalConsultationRoomServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *  // 创建
   *  rpc CreateUpdate(apollo.examination_medical_advice.CreateRequest) returns(apollo.examination_medical_advice.CreateResponse) {
   *    option (google.api.http) = {
   *      post: "/v1/examination_medical_advice"
   *      body: "*"
   *    };
   *  };
   * </pre>
   */
  public static abstract class GlobalConsultationRoomServiceImplBase implements io.grpc.BindableService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .build();
    }
  }

  /**
   * <pre>
   *  // 创建
   *  rpc CreateUpdate(apollo.examination_medical_advice.CreateRequest) returns(apollo.examination_medical_advice.CreateResponse) {
   *    option (google.api.http) = {
   *      post: "/v1/examination_medical_advice"
   *      body: "*"
   *    };
   *  };
   * </pre>
   */
  public static final class GlobalConsultationRoomServiceStub extends io.grpc.stub.AbstractAsyncStub<GlobalConsultationRoomServiceStub> {
    private GlobalConsultationRoomServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalConsultationRoomServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalConsultationRoomServiceStub(channel, callOptions);
    }
  }

  /**
   * <pre>
   *  // 创建
   *  rpc CreateUpdate(apollo.examination_medical_advice.CreateRequest) returns(apollo.examination_medical_advice.CreateResponse) {
   *    option (google.api.http) = {
   *      post: "/v1/examination_medical_advice"
   *      body: "*"
   *    };
   *  };
   * </pre>
   */
  public static final class GlobalConsultationRoomServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<GlobalConsultationRoomServiceBlockingStub> {
    private GlobalConsultationRoomServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalConsultationRoomServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalConsultationRoomServiceBlockingStub(channel, callOptions);
    }
  }

  /**
   * <pre>
   *  // 创建
   *  rpc CreateUpdate(apollo.examination_medical_advice.CreateRequest) returns(apollo.examination_medical_advice.CreateResponse) {
   *    option (google.api.http) = {
   *      post: "/v1/examination_medical_advice"
   *      body: "*"
   *    };
   *  };
   * </pre>
   */
  public static final class GlobalConsultationRoomServiceFutureStub extends io.grpc.stub.AbstractFutureStub<GlobalConsultationRoomServiceFutureStub> {
    private GlobalConsultationRoomServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GlobalConsultationRoomServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GlobalConsultationRoomServiceFutureStub(channel, callOptions);
    }
  }


  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GlobalConsultationRoomServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GlobalConsultationRoomServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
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

  private static abstract class GlobalConsultationRoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GlobalConsultationRoomServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.consultation_room.ConsultationRoomOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GlobalConsultationRoomService");
    }
  }

  private static final class GlobalConsultationRoomServiceFileDescriptorSupplier
      extends GlobalConsultationRoomServiceBaseDescriptorSupplier {
    GlobalConsultationRoomServiceFileDescriptorSupplier() {}
  }

  private static final class GlobalConsultationRoomServiceMethodDescriptorSupplier
      extends GlobalConsultationRoomServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GlobalConsultationRoomServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (GlobalConsultationRoomServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GlobalConsultationRoomServiceFileDescriptorSupplier())
              .build();
        }
      }
    }
    return result;
  }
}
