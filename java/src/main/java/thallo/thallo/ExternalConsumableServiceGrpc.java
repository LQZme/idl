package thallo;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: thallo/consumable/consumable.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExternalConsumableServiceGrpc {

  private ExternalConsumableServiceGrpc() {}

  public static final String SERVICE_NAME = "thallo.ExternalConsumableService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getGetListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetList",
      requestType = com.google.protobuf.Empty.class,
      responseType = thallo.ThalloExternalConsumable.ExternalConsumableListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getGetListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getGetListMethod;
    if ((getGetListMethod = ExternalConsumableServiceGrpc.getGetListMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getGetListMethod = ExternalConsumableServiceGrpc.getGetListMethod) == null) {
          ExternalConsumableServiceGrpc.getGetListMethod = getGetListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, thallo.ThalloExternalConsumable.ExternalConsumableListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ExternalConsumableListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("GetList"))
              .build();
        }
      }
    }
    return getGetListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumablePageRequest,
      thallo.ThalloExternalConsumable.ExternalConsumablePageResponse> getQueryPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryPage",
      requestType = thallo.ThalloExternalConsumable.ExternalConsumablePageRequest.class,
      responseType = thallo.ThalloExternalConsumable.ExternalConsumablePageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumablePageRequest,
      thallo.ThalloExternalConsumable.ExternalConsumablePageResponse> getQueryPageMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumablePageRequest, thallo.ThalloExternalConsumable.ExternalConsumablePageResponse> getQueryPageMethod;
    if ((getQueryPageMethod = ExternalConsumableServiceGrpc.getQueryPageMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getQueryPageMethod = ExternalConsumableServiceGrpc.getQueryPageMethod) == null) {
          ExternalConsumableServiceGrpc.getQueryPageMethod = getQueryPageMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.ExternalConsumablePageRequest, thallo.ThalloExternalConsumable.ExternalConsumablePageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ExternalConsumablePageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ExternalConsumablePageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("QueryPage"))
              .build();
        }
      }
    }
    return getQueryPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumableAddRequest,
      com.google.protobuf.Empty> getSaveMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Save",
      requestType = thallo.ThalloExternalConsumable.ExternalConsumableAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumableAddRequest,
      com.google.protobuf.Empty> getSaveMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumableAddRequest, com.google.protobuf.Empty> getSaveMethod;
    if ((getSaveMethod = ExternalConsumableServiceGrpc.getSaveMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getSaveMethod = ExternalConsumableServiceGrpc.getSaveMethod) == null) {
          ExternalConsumableServiceGrpc.getSaveMethod = getSaveMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.ExternalConsumableAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Save"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ExternalConsumableAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("Save"))
              .build();
        }
      }
    }
    return getSaveMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = ExternalConsumableServiceGrpc.getUpdateMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getUpdateMethod = ExternalConsumableServiceGrpc.getUpdateMethod) == null) {
          ExternalConsumableServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.IdRequest,
      thallo.ThalloExternalConsumable.ExternalConsumableVOResponse> getGetSingleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSingle",
      requestType = thallo.ThalloExternalConsumable.IdRequest.class,
      responseType = thallo.ThalloExternalConsumable.ExternalConsumableVOResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.IdRequest,
      thallo.ThalloExternalConsumable.ExternalConsumableVOResponse> getGetSingleMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.IdRequest, thallo.ThalloExternalConsumable.ExternalConsumableVOResponse> getGetSingleMethod;
    if ((getGetSingleMethod = ExternalConsumableServiceGrpc.getGetSingleMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getGetSingleMethod = ExternalConsumableServiceGrpc.getGetSingleMethod) == null) {
          ExternalConsumableServiceGrpc.getGetSingleMethod = getGetSingleMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.IdRequest, thallo.ThalloExternalConsumable.ExternalConsumableVOResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSingle"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.IdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ExternalConsumableVOResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("GetSingle"))
              .build();
        }
      }
    }
    return getGetSingleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ListByProjectRequest,
      thallo.ThalloExternalConsumable.LackConsumableAllResponse> getGetLackConsumableListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLackConsumableList",
      requestType = thallo.ThalloExternalConsumable.ListByProjectRequest.class,
      responseType = thallo.ThalloExternalConsumable.LackConsumableAllResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ListByProjectRequest,
      thallo.ThalloExternalConsumable.LackConsumableAllResponse> getGetLackConsumableListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ListByProjectRequest, thallo.ThalloExternalConsumable.LackConsumableAllResponse> getGetLackConsumableListMethod;
    if ((getGetLackConsumableListMethod = ExternalConsumableServiceGrpc.getGetLackConsumableListMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getGetLackConsumableListMethod = ExternalConsumableServiceGrpc.getGetLackConsumableListMethod) == null) {
          ExternalConsumableServiceGrpc.getGetLackConsumableListMethod = getGetLackConsumableListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.ListByProjectRequest, thallo.ThalloExternalConsumable.LackConsumableAllResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLackConsumableList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ListByProjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.LackConsumableAllResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("GetLackConsumableList"))
              .build();
        }
      }
    }
    return getGetLackConsumableListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ListByProjectRequest,
      thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getGetListByProjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetListByProject",
      requestType = thallo.ThalloExternalConsumable.ListByProjectRequest.class,
      responseType = thallo.ThalloExternalConsumable.ExternalConsumableListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ListByProjectRequest,
      thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getGetListByProjectMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.ListByProjectRequest, thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getGetListByProjectMethod;
    if ((getGetListByProjectMethod = ExternalConsumableServiceGrpc.getGetListByProjectMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getGetListByProjectMethod = ExternalConsumableServiceGrpc.getGetListByProjectMethod) == null) {
          ExternalConsumableServiceGrpc.getGetListByProjectMethod = getGetListByProjectMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.ListByProjectRequest, thallo.ThalloExternalConsumable.ExternalConsumableListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetListByProject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ListByProjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.ExternalConsumableListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("GetListByProject"))
              .build();
        }
      }
    }
    return getGetListByProjectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.GetAuthListRequest,
      thallo.ThalloExternalConsumable.GetAuthListResponse> getGetAuthListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAuthList",
      requestType = thallo.ThalloExternalConsumable.GetAuthListRequest.class,
      responseType = thallo.ThalloExternalConsumable.GetAuthListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.GetAuthListRequest,
      thallo.ThalloExternalConsumable.GetAuthListResponse> getGetAuthListMethod() {
    io.grpc.MethodDescriptor<thallo.ThalloExternalConsumable.GetAuthListRequest, thallo.ThalloExternalConsumable.GetAuthListResponse> getGetAuthListMethod;
    if ((getGetAuthListMethod = ExternalConsumableServiceGrpc.getGetAuthListMethod) == null) {
      synchronized (ExternalConsumableServiceGrpc.class) {
        if ((getGetAuthListMethod = ExternalConsumableServiceGrpc.getGetAuthListMethod) == null) {
          ExternalConsumableServiceGrpc.getGetAuthListMethod = getGetAuthListMethod =
              io.grpc.MethodDescriptor.<thallo.ThalloExternalConsumable.GetAuthListRequest, thallo.ThalloExternalConsumable.GetAuthListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAuthList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.GetAuthListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  thallo.ThalloExternalConsumable.GetAuthListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExternalConsumableServiceMethodDescriptorSupplier("GetAuthList"))
              .build();
        }
      }
    }
    return getGetAuthListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExternalConsumableServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceStub>() {
        @java.lang.Override
        public ExternalConsumableServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalConsumableServiceStub(channel, callOptions);
        }
      };
    return ExternalConsumableServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExternalConsumableServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceBlockingStub>() {
        @java.lang.Override
        public ExternalConsumableServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalConsumableServiceBlockingStub(channel, callOptions);
        }
      };
    return ExternalConsumableServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExternalConsumableServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExternalConsumableServiceFutureStub>() {
        @java.lang.Override
        public ExternalConsumableServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExternalConsumableServiceFutureStub(channel, callOptions);
        }
      };
    return ExternalConsumableServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class ExternalConsumableServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void getList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetListMethod(), responseObserver);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public void queryPage(thallo.ThalloExternalConsumable.ExternalConsumablePageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumablePageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(thallo.ThalloExternalConsumable.ExternalConsumableAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public void getSingle(thallo.ThalloExternalConsumable.IdRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableVOResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSingleMethod(), responseObserver);
    }

    /**
     * <pre>
     *处方引用缺失耗材弹窗标识和明细
     * </pre>
     */
    public void getLackConsumableList(thallo.ThalloExternalConsumable.ListByProjectRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.LackConsumableAllResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLackConsumableListMethod(), responseObserver);
    }

    /**
     * <pre>
     *开立外治根据方案计算耗材
     * </pre>
     */
    public void getListByProject(thallo.ThalloExternalConsumable.ListByProjectRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetListByProjectMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public void getAuthList(thallo.ThalloExternalConsumable.GetAuthListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.GetAuthListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAuthListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                thallo.ThalloExternalConsumable.ExternalConsumableListResponse>(
                  this, METHODID_GET_LIST)))
          .addMethod(
            getQueryPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.ExternalConsumablePageRequest,
                thallo.ThalloExternalConsumable.ExternalConsumablePageResponse>(
                  this, METHODID_QUERY_PAGE)))
          .addMethod(
            getSaveMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.ExternalConsumableAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_SAVE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getGetSingleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.IdRequest,
                thallo.ThalloExternalConsumable.ExternalConsumableVOResponse>(
                  this, METHODID_GET_SINGLE)))
          .addMethod(
            getGetLackConsumableListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.ListByProjectRequest,
                thallo.ThalloExternalConsumable.LackConsumableAllResponse>(
                  this, METHODID_GET_LACK_CONSUMABLE_LIST)))
          .addMethod(
            getGetListByProjectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.ListByProjectRequest,
                thallo.ThalloExternalConsumable.ExternalConsumableListResponse>(
                  this, METHODID_GET_LIST_BY_PROJECT)))
          .addMethod(
            getGetAuthListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                thallo.ThalloExternalConsumable.GetAuthListRequest,
                thallo.ThalloExternalConsumable.GetAuthListResponse>(
                  this, METHODID_GET_AUTH_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class ExternalConsumableServiceStub extends io.grpc.stub.AbstractAsyncStub<ExternalConsumableServiceStub> {
    private ExternalConsumableServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalConsumableServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalConsumableServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public void getList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public void queryPage(thallo.ThalloExternalConsumable.ExternalConsumablePageRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumablePageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public void save(thallo.ThalloExternalConsumable.ExternalConsumableAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public void update(thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public void getSingle(thallo.ThalloExternalConsumable.IdRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableVOResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSingleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *处方引用缺失耗材弹窗标识和明细
     * </pre>
     */
    public void getLackConsumableList(thallo.ThalloExternalConsumable.ListByProjectRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.LackConsumableAllResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLackConsumableListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *开立外治根据方案计算耗材
     * </pre>
     */
    public void getListByProject(thallo.ThalloExternalConsumable.ListByProjectRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetListByProjectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public void getAuthList(thallo.ThalloExternalConsumable.GetAuthListRequest request,
        io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.GetAuthListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAuthListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class ExternalConsumableServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<ExternalConsumableServiceBlockingStub> {
    private ExternalConsumableServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalConsumableServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalConsumableServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public thallo.ThalloExternalConsumable.ExternalConsumableListResponse getList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public thallo.ThalloExternalConsumable.ExternalConsumablePageResponse queryPage(thallo.ThalloExternalConsumable.ExternalConsumablePageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.protobuf.Empty save(thallo.ThalloExternalConsumable.ExternalConsumableAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSaveMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.protobuf.Empty update(thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public thallo.ThalloExternalConsumable.ExternalConsumableVOResponse getSingle(thallo.ThalloExternalConsumable.IdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSingleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *处方引用缺失耗材弹窗标识和明细
     * </pre>
     */
    public thallo.ThalloExternalConsumable.LackConsumableAllResponse getLackConsumableList(thallo.ThalloExternalConsumable.ListByProjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLackConsumableListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *开立外治根据方案计算耗材
     * </pre>
     */
    public thallo.ThalloExternalConsumable.ExternalConsumableListResponse getListByProject(thallo.ThalloExternalConsumable.ListByProjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetListByProjectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public thallo.ThalloExternalConsumable.GetAuthListResponse getAuthList(thallo.ThalloExternalConsumable.GetAuthListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAuthListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class ExternalConsumableServiceFutureStub extends io.grpc.stub.AbstractFutureStub<ExternalConsumableServiceFutureStub> {
    private ExternalConsumableServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExternalConsumableServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExternalConsumableServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *分页查询列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalConsumable.ExternalConsumablePageResponse> queryPage(
        thallo.ThalloExternalConsumable.ExternalConsumablePageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> save(
        thallo.ThalloExternalConsumable.ExternalConsumableAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSaveMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取单个记录
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalConsumable.ExternalConsumableVOResponse> getSingle(
        thallo.ThalloExternalConsumable.IdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSingleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *处方引用缺失耗材弹窗标识和明细
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalConsumable.LackConsumableAllResponse> getLackConsumableList(
        thallo.ThalloExternalConsumable.ListByProjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLackConsumableListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *开立外治根据方案计算耗材
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalConsumable.ExternalConsumableListResponse> getListByProject(
        thallo.ThalloExternalConsumable.ListByProjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetListByProjectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构下授权耗材列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<thallo.ThalloExternalConsumable.GetAuthListResponse> getAuthList(
        thallo.ThalloExternalConsumable.GetAuthListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAuthListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_LIST = 0;
  private static final int METHODID_QUERY_PAGE = 1;
  private static final int METHODID_SAVE = 2;
  private static final int METHODID_UPDATE = 3;
  private static final int METHODID_GET_SINGLE = 4;
  private static final int METHODID_GET_LACK_CONSUMABLE_LIST = 5;
  private static final int METHODID_GET_LIST_BY_PROJECT = 6;
  private static final int METHODID_GET_AUTH_LIST = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final ExternalConsumableServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(ExternalConsumableServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_LIST:
          serviceImpl.getList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableListResponse>) responseObserver);
          break;
        case METHODID_QUERY_PAGE:
          serviceImpl.queryPage((thallo.ThalloExternalConsumable.ExternalConsumablePageRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumablePageResponse>) responseObserver);
          break;
        case METHODID_SAVE:
          serviceImpl.save((thallo.ThalloExternalConsumable.ExternalConsumableAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((thallo.ThalloExternalConsumable.ExternalConsumableModifyRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_SINGLE:
          serviceImpl.getSingle((thallo.ThalloExternalConsumable.IdRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableVOResponse>) responseObserver);
          break;
        case METHODID_GET_LACK_CONSUMABLE_LIST:
          serviceImpl.getLackConsumableList((thallo.ThalloExternalConsumable.ListByProjectRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.LackConsumableAllResponse>) responseObserver);
          break;
        case METHODID_GET_LIST_BY_PROJECT:
          serviceImpl.getListByProject((thallo.ThalloExternalConsumable.ListByProjectRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.ExternalConsumableListResponse>) responseObserver);
          break;
        case METHODID_GET_AUTH_LIST:
          serviceImpl.getAuthList((thallo.ThalloExternalConsumable.GetAuthListRequest) request,
              (io.grpc.stub.StreamObserver<thallo.ThalloExternalConsumable.GetAuthListResponse>) responseObserver);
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

  private static abstract class ExternalConsumableServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExternalConsumableServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return thallo.ThalloExternalConsumable.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExternalConsumableService");
    }
  }

  private static final class ExternalConsumableServiceFileDescriptorSupplier
      extends ExternalConsumableServiceBaseDescriptorSupplier {
    ExternalConsumableServiceFileDescriptorSupplier() {}
  }

  private static final class ExternalConsumableServiceMethodDescriptorSupplier
      extends ExternalConsumableServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    ExternalConsumableServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (ExternalConsumableServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExternalConsumableServiceFileDescriptorSupplier())
              .addMethod(getGetListMethod())
              .addMethod(getQueryPageMethod())
              .addMethod(getSaveMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getGetSingleMethod())
              .addMethod(getGetLackConsumableListMethod())
              .addMethod(getGetListByProjectMethod())
              .addMethod(getGetAuthListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
