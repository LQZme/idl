package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/plantype/plantype.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class PlanTypeServiceGrpc {

  private PlanTypeServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.PlanTypeService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.PageRequest,
      thallo.ThalloExternalTreatmentPlanType.PageResponse> getPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "page",
      requestType = thallo.ThalloExternalTreatmentPlanType.PageRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.PageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.PageRequest,
      thallo.ThalloExternalTreatmentPlanType.PageResponse> getPageMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.PageRequest, thallo.ThalloExternalTreatmentPlanType.PageResponse> getPageMethod;
    if ((getPageMethod = PlanTypeServiceGrpc.getPageMethod) == null) {
      synchronized (PlanTypeServiceGrpc.class) {
        if ((getPageMethod = PlanTypeServiceGrpc.getPageMethod) == null) {
          PlanTypeServiceGrpc.getPageMethod = getPageMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.PageRequest, thallo.ThalloExternalTreatmentPlanType.PageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "page"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.PageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.PageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanTypeServiceMethodDescriptorSupplier("page"))
              .build();
        }
      }
    }
    return getPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getGetTypeListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTypeList",
      requestType = com.google.protobuf.Empty.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getGetTypeListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getGetTypeListMethod;
    if ((getGetTypeListMethod = PlanTypeServiceGrpc.getGetTypeListMethod) == null) {
      synchronized (PlanTypeServiceGrpc.class) {
        if ((getGetTypeListMethod = PlanTypeServiceGrpc.getGetTypeListMethod) == null) {
          PlanTypeServiceGrpc.getGetTypeListMethod = getGetTypeListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTypeList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp.getDefaultInstance()))
              .setSchemaDescriptor(new PlanTypeServiceMethodDescriptorSupplier("GetTypeList"))
              .build();
        }
      }
    }
    return getGetTypeListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest,
      thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getGetAuthTypeListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAuthTypeList",
      requestType = thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest,
      thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getGetAuthTypeListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest, thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getGetAuthTypeListMethod;
    if ((getGetAuthTypeListMethod = PlanTypeServiceGrpc.getGetAuthTypeListMethod) == null) {
      synchronized (PlanTypeServiceGrpc.class) {
        if ((getGetAuthTypeListMethod = PlanTypeServiceGrpc.getGetAuthTypeListMethod) == null) {
          PlanTypeServiceGrpc.getGetAuthTypeListMethod = getGetAuthTypeListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest, thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAuthTypeList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanTypeServiceMethodDescriptorSupplier("GetAuthTypeList"))
              .build();
        }
      }
    }
    return getGetAuthTypeListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest,
      thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getGetAuthTypePriorityListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAuthTypePriorityList",
      requestType = thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest,
      thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getGetAuthTypePriorityListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest, thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getGetAuthTypePriorityListMethod;
    if ((getGetAuthTypePriorityListMethod = PlanTypeServiceGrpc.getGetAuthTypePriorityListMethod) == null) {
      synchronized (PlanTypeServiceGrpc.class) {
        if ((getGetAuthTypePriorityListMethod = PlanTypeServiceGrpc.getGetAuthTypePriorityListMethod) == null) {
          PlanTypeServiceGrpc.getGetAuthTypePriorityListMethod = getGetAuthTypePriorityListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest, thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAuthTypePriorityList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanTypeServiceMethodDescriptorSupplier("GetAuthTypePriorityList"))
              .build();
        }
      }
    }
    return getGetAuthTypePriorityListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ListResponse> getEnableListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableList",
      requestType = com.google.protobuf.Empty.class,
      responseType = thallo.ThalloExternalTreatmentPlanType.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalTreatmentPlanType.ListResponse> getEnableListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ListResponse> getEnableListMethod;
    if ((getEnableListMethod = PlanTypeServiceGrpc.getEnableListMethod) == null) {
      synchronized (PlanTypeServiceGrpc.class) {
        if ((getEnableListMethod = PlanTypeServiceGrpc.getEnableListMethod) == null) {
          PlanTypeServiceGrpc.getEnableListMethod = getEnableListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, thallo.ThalloExternalTreatmentPlanType.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PlanTypeServiceMethodDescriptorSupplier("EnableList"))
              .build();
        }
      }
    }
    return getEnableListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = PlanTypeServiceGrpc.getCreateMethod) == null) {
      synchronized (PlanTypeServiceGrpc.class) {
        if ((getCreateMethod = PlanTypeServiceGrpc.getCreateMethod) == null) {
          PlanTypeServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PlanTypeServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ChangeStatus",
      requestType = thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest,
      com.google.protobuf.Empty> getChangeStatusMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest, com.google.protobuf.Empty> getChangeStatusMethod;
    if ((getChangeStatusMethod = PlanTypeServiceGrpc.getChangeStatusMethod) == null) {
      synchronized (PlanTypeServiceGrpc.class) {
        if ((getChangeStatusMethod = PlanTypeServiceGrpc.getChangeStatusMethod) == null) {
          PlanTypeServiceGrpc.getChangeStatusMethod = getChangeStatusMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new PlanTypeServiceMethodDescriptorSupplier("ChangeStatus"))
              .build();
        }
      }
    }
    return getChangeStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PlanTypeServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlanTypeServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlanTypeServiceStub>() {
        @java.lang.Override
        public PlanTypeServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlanTypeServiceStub(channel, callOptions);
        }
      };
    return PlanTypeServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PlanTypeServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlanTypeServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlanTypeServiceBlockingStub>() {
        @java.lang.Override
        public PlanTypeServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlanTypeServiceBlockingStub(channel, callOptions);
        }
      };
    return PlanTypeServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PlanTypeServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PlanTypeServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PlanTypeServiceFutureStub>() {
        @java.lang.Override
        public PlanTypeServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PlanTypeServiceFutureStub(channel, callOptions);
        }
      };
    return PlanTypeServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class PlanTypeServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public void page(thallo.ThalloExternalTreatmentPlanType.PageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.PageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取全部外治方案类型
     * </pre>
     */
    public void getTypeList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTypeListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型
     * </pre>
     */
    public void getAuthTypeList(thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAuthTypeListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型(优先级排序)
     * </pre>
     */
    public void getAuthTypePriorityList(thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAuthTypePriorityListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public void enableList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.PageRequest,
                thallo.ThalloExternalTreatmentPlanType.PageResponse>(
                  this, METHODID_PAGE)))
          .addMethod(
            getGetTypeListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>(
                  this, METHODID_GET_TYPE_LIST)))
          .addMethod(
            getGetAuthTypeListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest,
                thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse>(
                  this, METHODID_GET_AUTH_TYPE_LIST)))
          .addMethod(
            getGetAuthTypePriorityListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest,
                thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse>(
                  this, METHODID_GET_AUTH_TYPE_PRIORITY_LIST)))
          .addMethod(
            getEnableListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                thallo.ThalloExternalTreatmentPlanType.ListResponse>(
                  this, METHODID_ENABLE_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CHANGE_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class PlanTypeServiceStub extends io.grpc.stub.AbstractAsyncStub<PlanTypeServiceStub> {
    private PlanTypeServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlanTypeServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlanTypeServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public void page(thallo.ThalloExternalTreatmentPlanType.PageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.PageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取全部外治方案类型
     * </pre>
     */
    public void getTypeList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTypeListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型
     * </pre>
     */
    public void getAuthTypeList(thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAuthTypeListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型(优先级排序)
     * </pre>
     */
    public void getAuthTypePriorityList(thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAuthTypePriorityListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public void enableList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void create(thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public void changeStatus(thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class PlanTypeServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<PlanTypeServiceBlockingStub> {
    private PlanTypeServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlanTypeServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlanTypeServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.PageResponse page(thallo.ThalloExternalTreatmentPlanType.PageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取全部外治方案类型
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp getTypeList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTypeListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse getAuthTypeList(thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAuthTypeListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型(优先级排序)
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse getAuthTypePriorityList(thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAuthTypePriorityListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public thallo.ThalloExternalTreatmentPlanType.ListResponse enableList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.protobuf.Empty create(thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty changeStatus(thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class PlanTypeServiceFutureStub extends io.grpc.stub.AbstractFutureStub<PlanTypeServiceFutureStub> {
    private PlanTypeServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PlanTypeServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PlanTypeServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 分页查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.PageResponse> page(
        thallo.ThalloExternalTreatmentPlanType.PageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取全部外治方案类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp> getTypeList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTypeListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getAuthTypeList(
        thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAuthTypeListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构下授权外治方案类型(优先级排序)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse> getAuthTypePriorityList(
        thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAuthTypePriorityListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取启用列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalTreatmentPlanType.ListResponse> enableList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> changeStatus(
        thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_PAGE = 0;
  private static final int METHODID_GET_TYPE_LIST = 1;
  private static final int METHODID_GET_AUTH_TYPE_LIST = 2;
  private static final int METHODID_GET_AUTH_TYPE_PRIORITY_LIST = 3;
  private static final int METHODID_ENABLE_LIST = 4;
  private static final int METHODID_CREATE = 5;
  private static final int METHODID_CHANGE_STATUS = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final PlanTypeServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(PlanTypeServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_PAGE:
          serviceImpl.page((thallo.ThalloExternalTreatmentPlanType.PageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.PageResponse>) responseObserver);
          break;
        case METHODID_GET_TYPE_LIST:
          serviceImpl.getTypeList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ExternalTreatmentPlanTypeResp>) responseObserver);
          break;
        case METHODID_GET_AUTH_TYPE_LIST:
          serviceImpl.getAuthTypeList((thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse>) responseObserver);
          break;
        case METHODID_GET_AUTH_TYPE_PRIORITY_LIST:
          serviceImpl.getAuthTypePriorityList((thallo.ThalloExternalTreatmentPlanType.GetAuthTypeRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.GetAuthTypeResponse>) responseObserver);
          break;
        case METHODID_ENABLE_LIST:
          serviceImpl.enableList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalTreatmentPlanType.ListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((thallo.ThalloExternalTreatmentPlanType.CreateExternalTreatmentPlanType) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CHANGE_STATUS:
          serviceImpl.changeStatus((thallo.ThalloExternalTreatmentPlanType.ChangeExternalTreatmentPlanTypeStatusRequest) request,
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

  private static abstract class PlanTypeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PlanTypeServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloExternalTreatmentPlanType.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PlanTypeService");
    }
  }

  private static final class PlanTypeServiceFileDescriptorSupplier
      extends PlanTypeServiceBaseDescriptorSupplier {
    PlanTypeServiceFileDescriptorSupplier() {}
  }

  private static final class PlanTypeServiceMethodDescriptorSupplier
      extends PlanTypeServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    PlanTypeServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (PlanTypeServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PlanTypeServiceFileDescriptorSupplier())
              .addMethod(getPageMethod())
              .addMethod(getGetTypeListMethod())
              .addMethod(getGetAuthTypeListMethod())
              .addMethod(getGetAuthTypePriorityListMethod())
              .addMethod(getEnableListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getChangeStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
