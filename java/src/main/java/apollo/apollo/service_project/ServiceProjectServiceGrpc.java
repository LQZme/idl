package apollo.service_project;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/service_project/service_project.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ServiceProjectServiceGrpc {

  private ServiceProjectServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.service_project.ServiceProjectService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectListRequest,
      apollo.service_project.ServiceProjectClass.ServiceProjectListResponse> getServiceProjectListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServiceProjectList",
      requestType = apollo.service_project.ServiceProjectClass.ServiceProjectListRequest.class,
      responseType = apollo.service_project.ServiceProjectClass.ServiceProjectListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectListRequest,
      apollo.service_project.ServiceProjectClass.ServiceProjectListResponse> getServiceProjectListMethod() {
    io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectListRequest, apollo.service_project.ServiceProjectClass.ServiceProjectListResponse> getServiceProjectListMethod;
    if ((getServiceProjectListMethod = ServiceProjectServiceGrpc.getServiceProjectListMethod) == null) {
      synchronized (ServiceProjectServiceGrpc.class) {
        if ((getServiceProjectListMethod = ServiceProjectServiceGrpc.getServiceProjectListMethod) == null) {
          ServiceProjectServiceGrpc.getServiceProjectListMethod = getServiceProjectListMethod =
              io.grpc.MethodDescriptor.<apollo.service_project.ServiceProjectClass.ServiceProjectListRequest, apollo.service_project.ServiceProjectClass.ServiceProjectListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServiceProjectList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceProjectServiceMethodDescriptorSupplier("ServiceProjectList"))
              .build();
        }
      }
    }
    return getServiceProjectListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest,
      com.google.protobuf.Empty> getServiceProjectChangeStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServiceProjectChangeStatus",
      requestType = apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest,
      com.google.protobuf.Empty> getServiceProjectChangeStatusMethod() {
    io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest, com.google.protobuf.Empty> getServiceProjectChangeStatusMethod;
    if ((getServiceProjectChangeStatusMethod = ServiceProjectServiceGrpc.getServiceProjectChangeStatusMethod) == null) {
      synchronized (ServiceProjectServiceGrpc.class) {
        if ((getServiceProjectChangeStatusMethod = ServiceProjectServiceGrpc.getServiceProjectChangeStatusMethod) == null) {
          ServiceProjectServiceGrpc.getServiceProjectChangeStatusMethod = getServiceProjectChangeStatusMethod =
              io.grpc.MethodDescriptor.<apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServiceProjectChangeStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceProjectServiceMethodDescriptorSupplier("ServiceProjectChangeStatus"))
              .build();
        }
      }
    }
    return getServiceProjectChangeStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest,
      com.google.protobuf.Empty> getServiceProjectAddMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServiceProjectAdd",
      requestType = apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest,
      com.google.protobuf.Empty> getServiceProjectAddMethod() {
    io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest, com.google.protobuf.Empty> getServiceProjectAddMethod;
    if ((getServiceProjectAddMethod = ServiceProjectServiceGrpc.getServiceProjectAddMethod) == null) {
      synchronized (ServiceProjectServiceGrpc.class) {
        if ((getServiceProjectAddMethod = ServiceProjectServiceGrpc.getServiceProjectAddMethod) == null) {
          ServiceProjectServiceGrpc.getServiceProjectAddMethod = getServiceProjectAddMethod =
              io.grpc.MethodDescriptor.<apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServiceProjectAdd"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceProjectServiceMethodDescriptorSupplier("ServiceProjectAdd"))
              .build();
        }
      }
    }
    return getServiceProjectAddMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest,
      com.google.protobuf.Empty> getServiceProjectUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServiceProjectUpdate",
      requestType = apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest,
      com.google.protobuf.Empty> getServiceProjectUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest, com.google.protobuf.Empty> getServiceProjectUpdateMethod;
    if ((getServiceProjectUpdateMethod = ServiceProjectServiceGrpc.getServiceProjectUpdateMethod) == null) {
      synchronized (ServiceProjectServiceGrpc.class) {
        if ((getServiceProjectUpdateMethod = ServiceProjectServiceGrpc.getServiceProjectUpdateMethod) == null) {
          ServiceProjectServiceGrpc.getServiceProjectUpdateMethod = getServiceProjectUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServiceProjectUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceProjectServiceMethodDescriptorSupplier("ServiceProjectUpdate"))
              .build();
        }
      }
    }
    return getServiceProjectUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest,
      com.google.protobuf.Empty> getServiceProjectDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServiceProjectDelete",
      requestType = apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest,
      com.google.protobuf.Empty> getServiceProjectDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest, com.google.protobuf.Empty> getServiceProjectDeleteMethod;
    if ((getServiceProjectDeleteMethod = ServiceProjectServiceGrpc.getServiceProjectDeleteMethod) == null) {
      synchronized (ServiceProjectServiceGrpc.class) {
        if ((getServiceProjectDeleteMethod = ServiceProjectServiceGrpc.getServiceProjectDeleteMethod) == null) {
          ServiceProjectServiceGrpc.getServiceProjectDeleteMethod = getServiceProjectDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServiceProjectDelete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceProjectServiceMethodDescriptorSupplier("ServiceProjectDelete"))
              .build();
        }
      }
    }
    return getServiceProjectDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest,
      apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> getServiceProjectDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServiceProjectDetail",
      requestType = apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest.class,
      responseType = apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest,
      apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> getServiceProjectDetailMethod() {
    io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest, apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> getServiceProjectDetailMethod;
    if ((getServiceProjectDetailMethod = ServiceProjectServiceGrpc.getServiceProjectDetailMethod) == null) {
      synchronized (ServiceProjectServiceGrpc.class) {
        if ((getServiceProjectDetailMethod = ServiceProjectServiceGrpc.getServiceProjectDetailMethod) == null) {
          ServiceProjectServiceGrpc.getServiceProjectDetailMethod = getServiceProjectDetailMethod =
              io.grpc.MethodDescriptor.<apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest, apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServiceProjectDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceProjectServiceMethodDescriptorSupplier("ServiceProjectDetail"))
              .build();
        }
      }
    }
    return getServiceProjectDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest,
      apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> getServiceProjectByCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServiceProjectByCode",
      requestType = apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest.class,
      responseType = apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest,
      apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> getServiceProjectByCodeMethod() {
    io.grpc.MethodDescriptor<apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest, apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> getServiceProjectByCodeMethod;
    if ((getServiceProjectByCodeMethod = ServiceProjectServiceGrpc.getServiceProjectByCodeMethod) == null) {
      synchronized (ServiceProjectServiceGrpc.class) {
        if ((getServiceProjectByCodeMethod = ServiceProjectServiceGrpc.getServiceProjectByCodeMethod) == null) {
          ServiceProjectServiceGrpc.getServiceProjectByCodeMethod = getServiceProjectByCodeMethod =
              io.grpc.MethodDescriptor.<apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest, apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServiceProjectByCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ServiceProjectServiceMethodDescriptorSupplier("ServiceProjectByCode"))
              .build();
        }
      }
    }
    return getServiceProjectByCodeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ServiceProjectServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceProjectServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceProjectServiceStub>() {
        @java.lang.Override
        public ServiceProjectServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceProjectServiceStub(channel, callOptions);
        }
      };
    return ServiceProjectServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ServiceProjectServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceProjectServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceProjectServiceBlockingStub>() {
        @java.lang.Override
        public ServiceProjectServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceProjectServiceBlockingStub(channel, callOptions);
        }
      };
    return ServiceProjectServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ServiceProjectServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ServiceProjectServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ServiceProjectServiceFutureStub>() {
        @java.lang.Override
        public ServiceProjectServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ServiceProjectServiceFutureStub(channel, callOptions);
        }
      };
    return ServiceProjectServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ServiceProjectServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取服务项目列表
     * </pre>
     */
    public void serviceProjectList(apollo.service_project.ServiceProjectClass.ServiceProjectListRequest request,
        io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServiceProjectListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 服务项目启用、停用
     * </pre>
     */
    public void serviceProjectChangeStatus(apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServiceProjectChangeStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 服务项目新增
     * </pre>
     */
    public void serviceProjectAdd(apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServiceProjectAddMethod(), responseObserver);
    }

    /**
     * <pre>
     * 服务项目修改
     * </pre>
     */
    public void serviceProjectUpdate(apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServiceProjectUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 服务项目删除
     * </pre>
     */
    public void serviceProjectDelete(apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServiceProjectDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 服务项目详情
     * </pre>
     */
    public void serviceProjectDetail(apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest request,
        io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServiceProjectDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     *机构code和检查code查询服务项目详情
     * </pre>
     */
    public void serviceProjectByCode(apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest request,
        io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServiceProjectByCodeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getServiceProjectListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.service_project.ServiceProjectClass.ServiceProjectListRequest,
                apollo.service_project.ServiceProjectClass.ServiceProjectListResponse>(
                  this, METHODID_SERVICE_PROJECT_LIST)))
          .addMethod(
            getServiceProjectChangeStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SERVICE_PROJECT_CHANGE_STATUS)))
          .addMethod(
            getServiceProjectAddMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SERVICE_PROJECT_ADD)))
          .addMethod(
            getServiceProjectUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SERVICE_PROJECT_UPDATE)))
          .addMethod(
            getServiceProjectDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SERVICE_PROJECT_DELETE)))
          .addMethod(
            getServiceProjectDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest,
                apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse>(
                  this, METHODID_SERVICE_PROJECT_DETAIL)))
          .addMethod(
            getServiceProjectByCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest,
                apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse>(
                  this, METHODID_SERVICE_PROJECT_BY_CODE)))
          .build();
    }
  }

  /**
   */
  public static final class ServiceProjectServiceStub extends io.grpc.stub.AbstractAsyncStub<ServiceProjectServiceStub> {
    private ServiceProjectServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceProjectServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceProjectServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取服务项目列表
     * </pre>
     */
    public void serviceProjectList(apollo.service_project.ServiceProjectClass.ServiceProjectListRequest request,
        io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServiceProjectListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 服务项目启用、停用
     * </pre>
     */
    public void serviceProjectChangeStatus(apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServiceProjectChangeStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 服务项目新增
     * </pre>
     */
    public void serviceProjectAdd(apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServiceProjectAddMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 服务项目修改
     * </pre>
     */
    public void serviceProjectUpdate(apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServiceProjectUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 服务项目删除
     * </pre>
     */
    public void serviceProjectDelete(apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServiceProjectDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 服务项目详情
     * </pre>
     */
    public void serviceProjectDetail(apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest request,
        io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServiceProjectDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *机构code和检查code查询服务项目详情
     * </pre>
     */
    public void serviceProjectByCode(apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest request,
        io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServiceProjectByCodeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ServiceProjectServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ServiceProjectServiceBlockingStub> {
    private ServiceProjectServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceProjectServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceProjectServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取服务项目列表
     * </pre>
     */
    public apollo.service_project.ServiceProjectClass.ServiceProjectListResponse serviceProjectList(apollo.service_project.ServiceProjectClass.ServiceProjectListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServiceProjectListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 服务项目启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty serviceProjectChangeStatus(apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServiceProjectChangeStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 服务项目新增
     * </pre>
     */
    public com.google.protobuf.Empty serviceProjectAdd(apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServiceProjectAddMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 服务项目修改
     * </pre>
     */
    public com.google.protobuf.Empty serviceProjectUpdate(apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServiceProjectUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 服务项目删除
     * </pre>
     */
    public com.google.protobuf.Empty serviceProjectDelete(apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServiceProjectDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 服务项目详情
     * </pre>
     */
    public apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse serviceProjectDetail(apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServiceProjectDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *机构code和检查code查询服务项目详情
     * </pre>
     */
    public apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse serviceProjectByCode(apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServiceProjectByCodeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ServiceProjectServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ServiceProjectServiceFutureStub> {
    private ServiceProjectServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ServiceProjectServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ServiceProjectServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取服务项目列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.service_project.ServiceProjectClass.ServiceProjectListResponse> serviceProjectList(
        apollo.service_project.ServiceProjectClass.ServiceProjectListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServiceProjectListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 服务项目启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> serviceProjectChangeStatus(
        apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServiceProjectChangeStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 服务项目新增
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> serviceProjectAdd(
        apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServiceProjectAddMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 服务项目修改
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> serviceProjectUpdate(
        apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServiceProjectUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 服务项目删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> serviceProjectDelete(
        apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServiceProjectDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 服务项目详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> serviceProjectDetail(
        apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServiceProjectDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *机构code和检查code查询服务项目详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse> serviceProjectByCode(
        apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServiceProjectByCodeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SERVICE_PROJECT_LIST = 0;
  private static final int METHODID_SERVICE_PROJECT_CHANGE_STATUS = 1;
  private static final int METHODID_SERVICE_PROJECT_ADD = 2;
  private static final int METHODID_SERVICE_PROJECT_UPDATE = 3;
  private static final int METHODID_SERVICE_PROJECT_DELETE = 4;
  private static final int METHODID_SERVICE_PROJECT_DETAIL = 5;
  private static final int METHODID_SERVICE_PROJECT_BY_CODE = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ServiceProjectServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ServiceProjectServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SERVICE_PROJECT_LIST:
          serviceImpl.serviceProjectList((apollo.service_project.ServiceProjectClass.ServiceProjectListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectListResponse>) responseObserver);
          break;
        case METHODID_SERVICE_PROJECT_CHANGE_STATUS:
          serviceImpl.serviceProjectChangeStatus((apollo.service_project.ServiceProjectClass.ServiceProjectChangeStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SERVICE_PROJECT_ADD:
          serviceImpl.serviceProjectAdd((apollo.service_project.ServiceProjectClass.ServiceProjectAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SERVICE_PROJECT_UPDATE:
          serviceImpl.serviceProjectUpdate((apollo.service_project.ServiceProjectClass.ServiceProjectUpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SERVICE_PROJECT_DELETE:
          serviceImpl.serviceProjectDelete((apollo.service_project.ServiceProjectClass.ServiceProjectDeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_SERVICE_PROJECT_DETAIL:
          serviceImpl.serviceProjectDetail((apollo.service_project.ServiceProjectClass.ServiceProjectDetailRequest) request,
              (io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse>) responseObserver);
          break;
        case METHODID_SERVICE_PROJECT_BY_CODE:
          serviceImpl.serviceProjectByCode((apollo.service_project.ServiceProjectClass.ServiceProjectByCodeRequest) request,
              (io.grpc.stub.StreamObserver<apollo.service_project.ServiceProjectClass.ServiceProjectDetailResponse>) responseObserver);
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

  private static abstract class ServiceProjectServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ServiceProjectServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.service_project.ServiceProjectClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ServiceProjectService");
    }
  }

  private static final class ServiceProjectServiceFileDescriptorSupplier
      extends ServiceProjectServiceBaseDescriptorSupplier {
    ServiceProjectServiceFileDescriptorSupplier() {}
  }

  private static final class ServiceProjectServiceMethodDescriptorSupplier
      extends ServiceProjectServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ServiceProjectServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ServiceProjectServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ServiceProjectServiceFileDescriptorSupplier())
              .addMethod(getServiceProjectListMethod())
              .addMethod(getServiceProjectChangeStatusMethod())
              .addMethod(getServiceProjectAddMethod())
              .addMethod(getServiceProjectUpdateMethod())
              .addMethod(getServiceProjectDeleteMethod())
              .addMethod(getServiceProjectDetailMethod())
              .addMethod(getServiceProjectByCodeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
