package perseus;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: perseus/MechanismOptInfo.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MechanismOptInfoServiceGrpc {

  private MechanismOptInfoServiceGrpc() {}

  public static final String SERVICE_NAME = "perseus.MechanismOptInfoService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoInit,
      com.google.protobuf.Empty> getInitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "init",
      requestType = perseus.Perseus.MechanismOptInfoInit.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoInit,
      com.google.protobuf.Empty> getInitMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoInit, com.google.protobuf.Empty> getInitMethod;
    if ((getInitMethod = MechanismOptInfoServiceGrpc.getInitMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getInitMethod = MechanismOptInfoServiceGrpc.getInitMethod) == null) {
          MechanismOptInfoServiceGrpc.getInitMethod = getInitMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.MechanismOptInfoInit, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "init"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismOptInfoInit.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("init"))
              .build();
        }
      }
    }
    return getInitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoPageQuery,
      perseus.Perseus.MechanismOptInfoPageResponse> getMechanismOptPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismOptPage",
      requestType = perseus.Perseus.MechanismOptInfoPageQuery.class,
      responseType = perseus.Perseus.MechanismOptInfoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoPageQuery,
      perseus.Perseus.MechanismOptInfoPageResponse> getMechanismOptPageMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.MechanismOptInfoPageQuery, perseus.Perseus.MechanismOptInfoPageResponse> getMechanismOptPageMethod;
    if ((getMechanismOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismOptPageMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismOptPageMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismOptPageMethod = getMechanismOptPageMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.MechanismOptInfoPageQuery, perseus.Perseus.MechanismOptInfoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismOptPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismOptInfoPageQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismOptInfoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismOptPage"))
              .build();
        }
      }
    }
    return getMechanismOptPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuList,
      perseus.Perseus.MechanismMenuListResponse> getMechanismMenuListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuList",
      requestType = perseus.Perseus.MechanismMenuList.class,
      responseType = perseus.Perseus.MechanismMenuListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuList,
      perseus.Perseus.MechanismMenuListResponse> getMechanismMenuListMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuList, perseus.Perseus.MechanismMenuListResponse> getMechanismMenuListMethod;
    if ((getMechanismMenuListMethod = MechanismOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuListMethod = MechanismOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuListMethod = getMechanismMenuListMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.MechanismMenuList, perseus.Perseus.MechanismMenuListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismMenuList.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismMenuListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuList"))
              .build();
        }
      }
    }
    return getMechanismMenuListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuOptInfoPageQuery,
      perseus.Perseus.MechanismMenuOptInfoPageResponse> getMechanismMenuOptPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuOptPage",
      requestType = perseus.Perseus.MechanismMenuOptInfoPageQuery.class,
      responseType = perseus.Perseus.MechanismMenuOptInfoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuOptInfoPageQuery,
      perseus.Perseus.MechanismMenuOptInfoPageResponse> getMechanismMenuOptPageMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.MechanismMenuOptInfoPageQuery, perseus.Perseus.MechanismMenuOptInfoPageResponse> getMechanismMenuOptPageMethod;
    if ((getMechanismMenuOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptPageMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptPageMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuOptPageMethod = getMechanismMenuOptPageMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.MechanismMenuOptInfoPageQuery, perseus.Perseus.MechanismMenuOptInfoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuOptPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismMenuOptInfoPageQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.MechanismMenuOptInfoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuOptPage"))
              .build();
        }
      }
    }
    return getMechanismMenuOptPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.mechanismMenuOptModifyBody,
      com.google.protobuf.Empty> getMechanismMenuOptModifyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuOptModify",
      requestType = perseus.Perseus.mechanismMenuOptModifyBody.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.mechanismMenuOptModifyBody,
      com.google.protobuf.Empty> getMechanismMenuOptModifyMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.mechanismMenuOptModifyBody, com.google.protobuf.Empty> getMechanismMenuOptModifyMethod;
    if ((getMechanismMenuOptModifyMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptModifyMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuOptModifyMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptModifyMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuOptModifyMethod = getMechanismMenuOptModifyMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.mechanismMenuOptModifyBody, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuOptModify"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.mechanismMenuOptModifyBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuOptModify"))
              .build();
        }
      }
    }
    return getMechanismMenuOptModifyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.menuOptListQuery,
      perseus.Perseus.menuOptListQueryResponse> getMenuOptListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "menuOptList",
      requestType = perseus.Perseus.menuOptListQuery.class,
      responseType = perseus.Perseus.menuOptListQueryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.menuOptListQuery,
      perseus.Perseus.menuOptListQueryResponse> getMenuOptListMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.menuOptListQuery, perseus.Perseus.menuOptListQueryResponse> getMenuOptListMethod;
    if ((getMenuOptListMethod = MechanismOptInfoServiceGrpc.getMenuOptListMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMenuOptListMethod = MechanismOptInfoServiceGrpc.getMenuOptListMethod) == null) {
          MechanismOptInfoServiceGrpc.getMenuOptListMethod = getMenuOptListMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.menuOptListQuery, perseus.Perseus.menuOptListQueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "menuOptList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.menuOptListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.menuOptListQueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("menuOptList"))
              .build();
        }
      }
    }
    return getMenuOptListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.Perseus.painLabelListQuery,
      perseus.Perseus.painLabelListQueryResponse> getPainLabelListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "painLabelList",
      requestType = perseus.Perseus.painLabelListQuery.class,
      responseType = perseus.Perseus.painLabelListQueryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.Perseus.painLabelListQuery,
      perseus.Perseus.painLabelListQueryResponse> getPainLabelListMethod() {
    io.grpc.MethodDescriptor<perseus.Perseus.painLabelListQuery, perseus.Perseus.painLabelListQueryResponse> getPainLabelListMethod;
    if ((getPainLabelListMethod = MechanismOptInfoServiceGrpc.getPainLabelListMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getPainLabelListMethod = MechanismOptInfoServiceGrpc.getPainLabelListMethod) == null) {
          MechanismOptInfoServiceGrpc.getPainLabelListMethod = getPainLabelListMethod =
              io.grpc.MethodDescriptor.<perseus.Perseus.painLabelListQuery, perseus.Perseus.painLabelListQueryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "painLabelList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.painLabelListQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.Perseus.painLabelListQueryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("painLabelList"))
              .build();
        }
      }
    }
    return getPainLabelListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MechanismOptInfoServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceStub>() {
        @java.lang.Override
        public MechanismOptInfoServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismOptInfoServiceStub(channel, callOptions);
        }
      };
    return MechanismOptInfoServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MechanismOptInfoServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceBlockingStub>() {
        @java.lang.Override
        public MechanismOptInfoServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismOptInfoServiceBlockingStub(channel, callOptions);
        }
      };
    return MechanismOptInfoServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MechanismOptInfoServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MechanismOptInfoServiceFutureStub>() {
        @java.lang.Override
        public MechanismOptInfoServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MechanismOptInfoServiceFutureStub(channel, callOptions);
        }
      };
    return MechanismOptInfoServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MechanismOptInfoServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public void init(perseus.Perseus.MechanismOptInfoInit request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitMethod(), responseObserver);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public void mechanismOptPage(perseus.Perseus.MechanismOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismOptPageMethod(), responseObserver);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public void mechanismMenuList(perseus.Perseus.MechanismMenuList request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismMenuListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuListMethod(), responseObserver);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public void mechanismMenuOptPage(perseus.Perseus.MechanismMenuOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismMenuOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuOptPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public void mechanismMenuOptModify(perseus.Perseus.mechanismMenuOptModifyBody request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuOptModifyMethod(), responseObserver);
    }

    /**
     * <pre>
     * 菜单下模块展示控制
     * </pre>
     */
    public void menuOptList(perseus.Perseus.menuOptListQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.menuOptListQueryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMenuOptListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public void painLabelList(perseus.Perseus.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.painLabelListQueryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPainLabelListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getInitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.MechanismOptInfoInit,
                com.google.protobuf.Empty>(
                  this, METHODID_INIT)))
          .addMethod(
            getMechanismOptPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.MechanismOptInfoPageQuery,
                perseus.Perseus.MechanismOptInfoPageResponse>(
                  this, METHODID_MECHANISM_OPT_PAGE)))
          .addMethod(
            getMechanismMenuListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.MechanismMenuList,
                perseus.Perseus.MechanismMenuListResponse>(
                  this, METHODID_MECHANISM_MENU_LIST)))
          .addMethod(
            getMechanismMenuOptPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.MechanismMenuOptInfoPageQuery,
                perseus.Perseus.MechanismMenuOptInfoPageResponse>(
                  this, METHODID_MECHANISM_MENU_OPT_PAGE)))
          .addMethod(
            getMechanismMenuOptModifyMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.mechanismMenuOptModifyBody,
                com.google.protobuf.Empty>(
                  this, METHODID_MECHANISM_MENU_OPT_MODIFY)))
          .addMethod(
            getMenuOptListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.menuOptListQuery,
                perseus.Perseus.menuOptListQueryResponse>(
                  this, METHODID_MENU_OPT_LIST)))
          .addMethod(
            getPainLabelListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.Perseus.painLabelListQuery,
                perseus.Perseus.painLabelListQueryResponse>(
                  this, METHODID_PAIN_LABEL_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class MechanismOptInfoServiceStub extends io.grpc.stub.AbstractAsyncStub<MechanismOptInfoServiceStub> {
    private MechanismOptInfoServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismOptInfoServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismOptInfoServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public void init(perseus.Perseus.MechanismOptInfoInit request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public void mechanismOptPage(perseus.Perseus.MechanismOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismOptPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public void mechanismMenuList(perseus.Perseus.MechanismMenuList request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismMenuListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public void mechanismMenuOptPage(perseus.Perseus.MechanismMenuOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.MechanismMenuOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuOptPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public void mechanismMenuOptModify(perseus.Perseus.mechanismMenuOptModifyBody request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuOptModifyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 菜单下模块展示控制
     * </pre>
     */
    public void menuOptList(perseus.Perseus.menuOptListQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.menuOptListQueryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMenuOptListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public void painLabelList(perseus.Perseus.painLabelListQuery request,
        io.grpc.stub.StreamObserver<perseus.Perseus.painLabelListQueryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPainLabelListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MechanismOptInfoServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MechanismOptInfoServiceBlockingStub> {
    private MechanismOptInfoServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismOptInfoServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismOptInfoServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public com.google.protobuf.Empty init(perseus.Perseus.MechanismOptInfoInit request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public perseus.Perseus.MechanismOptInfoPageResponse mechanismOptPage(perseus.Perseus.MechanismOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismOptPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public perseus.Perseus.MechanismMenuListResponse mechanismMenuList(perseus.Perseus.MechanismMenuList request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public perseus.Perseus.MechanismMenuOptInfoPageResponse mechanismMenuOptPage(perseus.Perseus.MechanismMenuOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuOptPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public com.google.protobuf.Empty mechanismMenuOptModify(perseus.Perseus.mechanismMenuOptModifyBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuOptModifyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 菜单下模块展示控制
     * </pre>
     */
    public perseus.Perseus.menuOptListQueryResponse menuOptList(perseus.Perseus.menuOptListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMenuOptListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public perseus.Perseus.painLabelListQueryResponse painLabelList(perseus.Perseus.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPainLabelListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MechanismOptInfoServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MechanismOptInfoServiceFutureStub> {
    private MechanismOptInfoServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MechanismOptInfoServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MechanismOptInfoServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *机构模块初始化
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> init(
        perseus.Perseus.MechanismOptInfoInit request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.Perseus.MechanismOptInfoPageResponse> mechanismOptPage(
        perseus.Perseus.MechanismOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismOptPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.Perseus.MechanismMenuListResponse> mechanismMenuList(
        perseus.Perseus.MechanismMenuList request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.Perseus.MechanismMenuOptInfoPageResponse> mechanismMenuOptPage(
        perseus.Perseus.MechanismMenuOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuOptPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> mechanismMenuOptModify(
        perseus.Perseus.mechanismMenuOptModifyBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuOptModifyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 菜单下模块展示控制
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.Perseus.menuOptListQueryResponse> menuOptList(
        perseus.Perseus.menuOptListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMenuOptListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 疼痛6标签使用情况
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.Perseus.painLabelListQueryResponse> painLabelList(
        perseus.Perseus.painLabelListQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPainLabelListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_INIT = 0;
  private static final int METHODID_MECHANISM_OPT_PAGE = 1;
  private static final int METHODID_MECHANISM_MENU_LIST = 2;
  private static final int METHODID_MECHANISM_MENU_OPT_PAGE = 3;
  private static final int METHODID_MECHANISM_MENU_OPT_MODIFY = 4;
  private static final int METHODID_MENU_OPT_LIST = 5;
  private static final int METHODID_PAIN_LABEL_LIST = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MechanismOptInfoServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MechanismOptInfoServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_INIT:
          serviceImpl.init((perseus.Perseus.MechanismOptInfoInit) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MECHANISM_OPT_PAGE:
          serviceImpl.mechanismOptPage((perseus.Perseus.MechanismOptInfoPageQuery) request,
              (io.grpc.stub.StreamObserver<perseus.Perseus.MechanismOptInfoPageResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_LIST:
          serviceImpl.mechanismMenuList((perseus.Perseus.MechanismMenuList) request,
              (io.grpc.stub.StreamObserver<perseus.Perseus.MechanismMenuListResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_OPT_PAGE:
          serviceImpl.mechanismMenuOptPage((perseus.Perseus.MechanismMenuOptInfoPageQuery) request,
              (io.grpc.stub.StreamObserver<perseus.Perseus.MechanismMenuOptInfoPageResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_OPT_MODIFY:
          serviceImpl.mechanismMenuOptModify((perseus.Perseus.mechanismMenuOptModifyBody) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MENU_OPT_LIST:
          serviceImpl.menuOptList((perseus.Perseus.menuOptListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.Perseus.menuOptListQueryResponse>) responseObserver);
          break;
        case METHODID_PAIN_LABEL_LIST:
          serviceImpl.painLabelList((perseus.Perseus.painLabelListQuery) request,
              (io.grpc.stub.StreamObserver<perseus.Perseus.painLabelListQueryResponse>) responseObserver);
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

  private static abstract class MechanismOptInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismOptInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return perseus.Perseus.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MechanismOptInfoService");
    }
  }

  private static final class MechanismOptInfoServiceFileDescriptorSupplier
      extends MechanismOptInfoServiceBaseDescriptorSupplier {
    MechanismOptInfoServiceFileDescriptorSupplier() {}
  }

  private static final class MechanismOptInfoServiceMethodDescriptorSupplier
      extends MechanismOptInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MechanismOptInfoServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MechanismOptInfoServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MechanismOptInfoServiceFileDescriptorSupplier())
              .addMethod(getInitMethod())
              .addMethod(getMechanismOptPageMethod())
              .addMethod(getMechanismMenuListMethod())
              .addMethod(getMechanismMenuOptPageMethod())
              .addMethod(getMechanismMenuOptModifyMethod())
              .addMethod(getMenuOptListMethod())
              .addMethod(getPainLabelListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
