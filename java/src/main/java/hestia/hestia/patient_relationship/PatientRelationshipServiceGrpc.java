package hestia.patient_relationship;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: hestia/patient_relationship/patient.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PatientRelationshipServiceGrpc {

  private PatientRelationshipServiceGrpc() {}

  public static final String SERVICE_NAME = "hestia.patient_relationship.PatientRelationshipService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest,
      com.google.protobuf.Empty> getCreatePatientRelationshipMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreatePatientRelationship",
      requestType = hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest,
      com.google.protobuf.Empty> getCreatePatientRelationshipMethod() {
    io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest, com.google.protobuf.Empty> getCreatePatientRelationshipMethod;
    if ((getCreatePatientRelationshipMethod = PatientRelationshipServiceGrpc.getCreatePatientRelationshipMethod) == null) {
      synchronized (PatientRelationshipServiceGrpc.class) {
        if ((getCreatePatientRelationshipMethod = PatientRelationshipServiceGrpc.getCreatePatientRelationshipMethod) == null) {
          PatientRelationshipServiceGrpc.getCreatePatientRelationshipMethod = getCreatePatientRelationshipMethod =
              io.grpc.MethodDescriptor.<hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreatePatientRelationship"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PatientRelationshipServiceMethodDescriptorSupplier("CreatePatientRelationship"))
              .build();
        }
      }
    }
    return getCreatePatientRelationshipMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest,
      com.google.protobuf.Empty> getUpdatePatientRelationshipMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdatePatientRelationship",
      requestType = hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest,
      com.google.protobuf.Empty> getUpdatePatientRelationshipMethod() {
    io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest, com.google.protobuf.Empty> getUpdatePatientRelationshipMethod;
    if ((getUpdatePatientRelationshipMethod = PatientRelationshipServiceGrpc.getUpdatePatientRelationshipMethod) == null) {
      synchronized (PatientRelationshipServiceGrpc.class) {
        if ((getUpdatePatientRelationshipMethod = PatientRelationshipServiceGrpc.getUpdatePatientRelationshipMethod) == null) {
          PatientRelationshipServiceGrpc.getUpdatePatientRelationshipMethod = getUpdatePatientRelationshipMethod =
              io.grpc.MethodDescriptor.<hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdatePatientRelationship"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PatientRelationshipServiceMethodDescriptorSupplier("UpdatePatientRelationship"))
              .build();
        }
      }
    }
    return getUpdatePatientRelationshipMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest,
      hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse> getListPatientRelationshipMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPatientRelationship",
      requestType = hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest.class,
      responseType = hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest,
      hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse> getListPatientRelationshipMethod() {
    io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest, hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse> getListPatientRelationshipMethod;
    if ((getListPatientRelationshipMethod = PatientRelationshipServiceGrpc.getListPatientRelationshipMethod) == null) {
      synchronized (PatientRelationshipServiceGrpc.class) {
        if ((getListPatientRelationshipMethod = PatientRelationshipServiceGrpc.getListPatientRelationshipMethod) == null) {
          PatientRelationshipServiceGrpc.getListPatientRelationshipMethod = getListPatientRelationshipMethod =
              io.grpc.MethodDescriptor.<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest, hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPatientRelationship"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientRelationshipServiceMethodDescriptorSupplier("ListPatientRelationship"))
              .build();
        }
      }
    }
    return getListPatientRelationshipMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest,
      hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse> getVerifyPhoneBindingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VerifyPhoneBinding",
      requestType = hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest.class,
      responseType = hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest,
      hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse> getVerifyPhoneBindingMethod() {
    io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest, hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse> getVerifyPhoneBindingMethod;
    if ((getVerifyPhoneBindingMethod = PatientRelationshipServiceGrpc.getVerifyPhoneBindingMethod) == null) {
      synchronized (PatientRelationshipServiceGrpc.class) {
        if ((getVerifyPhoneBindingMethod = PatientRelationshipServiceGrpc.getVerifyPhoneBindingMethod) == null) {
          PatientRelationshipServiceGrpc.getVerifyPhoneBindingMethod = getVerifyPhoneBindingMethod =
              io.grpc.MethodDescriptor.<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest, hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VerifyPhoneBinding"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientRelationshipServiceMethodDescriptorSupplier("VerifyPhoneBinding"))
              .build();
        }
      }
    }
    return getVerifyPhoneBindingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest,
      hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse> getVerifyPatientRelationshipMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "VerifyPatientRelationship",
      requestType = hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest.class,
      responseType = hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest,
      hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse> getVerifyPatientRelationshipMethod() {
    io.grpc.MethodDescriptor<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest, hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse> getVerifyPatientRelationshipMethod;
    if ((getVerifyPatientRelationshipMethod = PatientRelationshipServiceGrpc.getVerifyPatientRelationshipMethod) == null) {
      synchronized (PatientRelationshipServiceGrpc.class) {
        if ((getVerifyPatientRelationshipMethod = PatientRelationshipServiceGrpc.getVerifyPatientRelationshipMethod) == null) {
          PatientRelationshipServiceGrpc.getVerifyPatientRelationshipMethod = getVerifyPatientRelationshipMethod =
              io.grpc.MethodDescriptor.<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest, hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "VerifyPatientRelationship"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PatientRelationshipServiceMethodDescriptorSupplier("VerifyPatientRelationship"))
              .build();
        }
      }
    }
    return getVerifyPatientRelationshipMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PatientRelationshipServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientRelationshipServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientRelationshipServiceStub>() {
        @java.lang.Override
        public PatientRelationshipServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientRelationshipServiceStub(channel, callOptions);
        }
      };
    return PatientRelationshipServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PatientRelationshipServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientRelationshipServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientRelationshipServiceBlockingStub>() {
        @java.lang.Override
        public PatientRelationshipServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientRelationshipServiceBlockingStub(channel, callOptions);
        }
      };
    return PatientRelationshipServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PatientRelationshipServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PatientRelationshipServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PatientRelationshipServiceFutureStub>() {
        @java.lang.Override
        public PatientRelationshipServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PatientRelationshipServiceFutureStub(channel, callOptions);
        }
      };
    return PatientRelationshipServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PatientRelationshipServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *创建患者关系（小程序）
     * </pre>
     */
    public void createPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreatePatientRelationshipMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新患者关系（小程序）
     * </pre>
     */
    public void updatePatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdatePatientRelationshipMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取患者关系列表
     * </pre>
     */
    public void listPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest request,
        io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPatientRelationshipMethod(), responseObserver);
    }

    /**
     * <pre>
     * 校验患者手机号绑定
     * </pre>
     */
    public void verifyPhoneBinding(hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest request,
        io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVerifyPhoneBindingMethod(), responseObserver);
    }

    /**
     * <pre>
     * 校验就诊人是否已存在
     * </pre>
     */
    public void verifyPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest request,
        io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVerifyPatientRelationshipMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreatePatientRelationshipMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_PATIENT_RELATIONSHIP)))
          .addMethod(
            getUpdatePatientRelationshipMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_PATIENT_RELATIONSHIP)))
          .addMethod(
            getListPatientRelationshipMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest,
                hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse>(
                  this, METHODID_LIST_PATIENT_RELATIONSHIP)))
          .addMethod(
            getVerifyPhoneBindingMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest,
                hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse>(
                  this, METHODID_VERIFY_PHONE_BINDING)))
          .addMethod(
            getVerifyPatientRelationshipMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest,
                hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse>(
                  this, METHODID_VERIFY_PATIENT_RELATIONSHIP)))
          .build();
    }
  }

  /**
   */
  public static final class PatientRelationshipServiceStub extends io.grpc.stub.AbstractAsyncStub<PatientRelationshipServiceStub> {
    private PatientRelationshipServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientRelationshipServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientRelationshipServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *创建患者关系（小程序）
     * </pre>
     */
    public void createPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreatePatientRelationshipMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新患者关系（小程序）
     * </pre>
     */
    public void updatePatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdatePatientRelationshipMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取患者关系列表
     * </pre>
     */
    public void listPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest request,
        io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPatientRelationshipMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 校验患者手机号绑定
     * </pre>
     */
    public void verifyPhoneBinding(hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest request,
        io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVerifyPhoneBindingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 校验就诊人是否已存在
     * </pre>
     */
    public void verifyPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest request,
        io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVerifyPatientRelationshipMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PatientRelationshipServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PatientRelationshipServiceBlockingStub> {
    private PatientRelationshipServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientRelationshipServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientRelationshipServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *创建患者关系（小程序）
     * </pre>
     */
    public com.google.protobuf.Empty createPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreatePatientRelationshipMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新患者关系（小程序）
     * </pre>
     */
    public com.google.protobuf.Empty updatePatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdatePatientRelationshipMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取患者关系列表
     * </pre>
     */
    public hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse listPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPatientRelationshipMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 校验患者手机号绑定
     * </pre>
     */
    public hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse verifyPhoneBinding(hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVerifyPhoneBindingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 校验就诊人是否已存在
     * </pre>
     */
    public hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse verifyPatientRelationship(hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVerifyPatientRelationshipMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PatientRelationshipServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PatientRelationshipServiceFutureStub> {
    private PatientRelationshipServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PatientRelationshipServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PatientRelationshipServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *创建患者关系（小程序）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createPatientRelationship(
        hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreatePatientRelationshipMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新患者关系（小程序）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updatePatientRelationship(
        hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdatePatientRelationshipMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取患者关系列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse> listPatientRelationship(
        hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPatientRelationshipMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 校验患者手机号绑定
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse> verifyPhoneBinding(
        hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVerifyPhoneBindingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 校验就诊人是否已存在
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse> verifyPatientRelationship(
        hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVerifyPatientRelationshipMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_PATIENT_RELATIONSHIP = 0;
  private static final int METHODID_UPDATE_PATIENT_RELATIONSHIP = 1;
  private static final int METHODID_LIST_PATIENT_RELATIONSHIP = 2;
  private static final int METHODID_VERIFY_PHONE_BINDING = 3;
  private static final int METHODID_VERIFY_PATIENT_RELATIONSHIP = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PatientRelationshipServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PatientRelationshipServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_PATIENT_RELATIONSHIP:
          serviceImpl.createPatientRelationship((hestia.patient_relationship.PatientRelationshipOuterClass.CreateRelationshipRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_PATIENT_RELATIONSHIP:
          serviceImpl.updatePatientRelationship((hestia.patient_relationship.PatientRelationshipOuterClass.UpdateRelationshipRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST_PATIENT_RELATIONSHIP:
          serviceImpl.listPatientRelationship((hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipRequest) request,
              (io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.ListPatientRelationshipResponse>) responseObserver);
          break;
        case METHODID_VERIFY_PHONE_BINDING:
          serviceImpl.verifyPhoneBinding((hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingRequest) request,
              (io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPhoneBindingResponse>) responseObserver);
          break;
        case METHODID_VERIFY_PATIENT_RELATIONSHIP:
          serviceImpl.verifyPatientRelationship((hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipRequest) request,
              (io.grpc.stub.StreamObserver<hestia.patient_relationship.PatientRelationshipOuterClass.VerifyPatientRelationshipResponse>) responseObserver);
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

  private static abstract class PatientRelationshipServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PatientRelationshipServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return hestia.patient_relationship.PatientRelationshipOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PatientRelationshipService");
    }
  }

  private static final class PatientRelationshipServiceFileDescriptorSupplier
      extends PatientRelationshipServiceBaseDescriptorSupplier {
    PatientRelationshipServiceFileDescriptorSupplier() {}
  }

  private static final class PatientRelationshipServiceMethodDescriptorSupplier
      extends PatientRelationshipServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PatientRelationshipServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PatientRelationshipServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PatientRelationshipServiceFileDescriptorSupplier())
              .addMethod(getCreatePatientRelationshipMethod())
              .addMethod(getUpdatePatientRelationshipMethod())
              .addMethod(getListPatientRelationshipMethod())
              .addMethod(getVerifyPhoneBindingMethod())
              .addMethod(getVerifyPatientRelationshipMethod())
              .build();
        }
      }
    }
    return result;
  }
}
