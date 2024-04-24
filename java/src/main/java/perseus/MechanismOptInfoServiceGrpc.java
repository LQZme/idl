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
  private static volatile io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit,
      com.google.protobuf.Empty> getInitMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "init",
      requestType = perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit,
      com.google.protobuf.Empty> getInitMethod() {
    io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit, com.google.protobuf.Empty> getInitMethod;
    if ((getInitMethod = MechanismOptInfoServiceGrpc.getInitMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getInitMethod = MechanismOptInfoServiceGrpc.getInitMethod) == null) {
          MechanismOptInfoServiceGrpc.getInitMethod = getInitMethod =
              io.grpc.MethodDescriptor.<perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "init"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("init"))
              .build();
        }
      }
    }
    return getInitMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery,
      perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse> getMechanismMenuPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuPage",
      requestType = perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery.class,
      responseType = perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery,
      perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse> getMechanismMenuPageMethod() {
    io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery, perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse> getMechanismMenuPageMethod;
    if ((getMechanismMenuPageMethod = MechanismOptInfoServiceGrpc.getMechanismMenuPageMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuPageMethod = MechanismOptInfoServiceGrpc.getMechanismMenuPageMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuPageMethod = getMechanismMenuPageMethod =
              io.grpc.MethodDescriptor.<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery, perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuPage"))
              .build();
        }
      }
    }
    return getMechanismMenuPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody,
      com.google.protobuf.Empty> getMechanismMenuModifyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuModify",
      requestType = perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody,
      com.google.protobuf.Empty> getMechanismMenuModifyMethod() {
    io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody, com.google.protobuf.Empty> getMechanismMenuModifyMethod;
    if ((getMechanismMenuModifyMethod = MechanismOptInfoServiceGrpc.getMechanismMenuModifyMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuModifyMethod = MechanismOptInfoServiceGrpc.getMechanismMenuModifyMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuModifyMethod = getMechanismMenuModifyMethod =
              io.grpc.MethodDescriptor.<perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuModify"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuModify"))
              .build();
        }
      }
    }
    return getMechanismMenuModifyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery,
      perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse> getMechanismOptPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismOptPage",
      requestType = perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery.class,
      responseType = perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery,
      perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse> getMechanismOptPageMethod() {
    io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery, perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse> getMechanismOptPageMethod;
    if ((getMechanismOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismOptPageMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismOptPageMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismOptPageMethod = getMechanismOptPageMethod =
              io.grpc.MethodDescriptor.<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery, perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismOptPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismOptPage"))
              .build();
        }
      }
    }
    return getMechanismOptPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuList,
      perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse> getMechanismMenuListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuList",
      requestType = perseus.MechanismOptInfoServiceClass.MechanismMenuList.class,
      responseType = perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuList,
      perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse> getMechanismMenuListMethod() {
    io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuList, perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse> getMechanismMenuListMethod;
    if ((getMechanismMenuListMethod = MechanismOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuListMethod = MechanismOptInfoServiceGrpc.getMechanismMenuListMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuListMethod = getMechanismMenuListMethod =
              io.grpc.MethodDescriptor.<perseus.MechanismOptInfoServiceClass.MechanismMenuList, perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismMenuList.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuList"))
              .build();
        }
      }
    }
    return getMechanismMenuListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery,
      perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse> getMechanismMenuOptPageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuOptPage",
      requestType = perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery.class,
      responseType = perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery,
      perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse> getMechanismMenuOptPageMethod() {
    io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery, perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse> getMechanismMenuOptPageMethod;
    if ((getMechanismMenuOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptPageMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuOptPageMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptPageMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuOptPageMethod = getMechanismMenuOptPageMethod =
              io.grpc.MethodDescriptor.<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery, perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuOptPage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuOptPage"))
              .build();
        }
      }
    }
    return getMechanismMenuOptPageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody,
      com.google.protobuf.Empty> getMechanismMenuOptModifyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "mechanismMenuOptModify",
      requestType = perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody,
      com.google.protobuf.Empty> getMechanismMenuOptModifyMethod() {
    io.grpc.MethodDescriptor<perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody, com.google.protobuf.Empty> getMechanismMenuOptModifyMethod;
    if ((getMechanismMenuOptModifyMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptModifyMethod) == null) {
      synchronized (MechanismOptInfoServiceGrpc.class) {
        if ((getMechanismMenuOptModifyMethod = MechanismOptInfoServiceGrpc.getMechanismMenuOptModifyMethod) == null) {
          MechanismOptInfoServiceGrpc.getMechanismMenuOptModifyMethod = getMechanismMenuOptModifyMethod =
              io.grpc.MethodDescriptor.<perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "mechanismMenuOptModify"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MechanismOptInfoServiceMethodDescriptorSupplier("mechanismMenuOptModify"))
              .build();
        }
      }
    }
    return getMechanismMenuOptModifyMethod;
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
    public void init(perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInitMethod(), responseObserver);
    }

    /**
     * <pre>
     *机构菜单分页
     * </pre>
     */
    public void mechanismMenuPage(perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuPageMethod(), responseObserver);
    }

    /**
     * <pre>
     *机构菜单批量保存
     * </pre>
     */
    public void mechanismMenuModify(perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuModifyMethod(), responseObserver);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public void mechanismOptPage(perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismOptPageMethod(), responseObserver);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public void mechanismMenuList(perseus.MechanismOptInfoServiceClass.MechanismMenuList request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuListMethod(), responseObserver);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public void mechanismMenuOptPage(perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuOptPageMethod(), responseObserver);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public void mechanismMenuOptModify(perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMechanismMenuOptModifyMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getInitMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit,
                com.google.protobuf.Empty>(
                  this, METHODID_INIT)))
          .addMethod(
            getMechanismMenuPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery,
                perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse>(
                  this, METHODID_MECHANISM_MENU_PAGE)))
          .addMethod(
            getMechanismMenuModifyMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody,
                com.google.protobuf.Empty>(
                  this, METHODID_MECHANISM_MENU_MODIFY)))
          .addMethod(
            getMechanismOptPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery,
                perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse>(
                  this, METHODID_MECHANISM_OPT_PAGE)))
          .addMethod(
            getMechanismMenuListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MechanismOptInfoServiceClass.MechanismMenuList,
                perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse>(
                  this, METHODID_MECHANISM_MENU_LIST)))
          .addMethod(
            getMechanismMenuOptPageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery,
                perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse>(
                  this, METHODID_MECHANISM_MENU_OPT_PAGE)))
          .addMethod(
            getMechanismMenuOptModifyMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody,
                com.google.protobuf.Empty>(
                  this, METHODID_MECHANISM_MENU_OPT_MODIFY)))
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
    public void init(perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInitMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *机构菜单分页
     * </pre>
     */
    public void mechanismMenuPage(perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *机构菜单批量保存
     * </pre>
     */
    public void mechanismMenuModify(perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuModifyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public void mechanismOptPage(perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismOptPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public void mechanismMenuList(perseus.MechanismOptInfoServiceClass.MechanismMenuList request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public void mechanismMenuOptPage(perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery request,
        io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuOptPageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public void mechanismMenuOptModify(perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMechanismMenuOptModifyMethod(), getCallOptions()), request, responseObserver);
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
    public com.google.protobuf.Empty init(perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInitMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *机构菜单分页
     * </pre>
     */
    public perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse mechanismMenuPage(perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *机构菜单批量保存
     * </pre>
     */
    public com.google.protobuf.Empty mechanismMenuModify(perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuModifyMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse mechanismOptPage(perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismOptPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse mechanismMenuList(perseus.MechanismOptInfoServiceClass.MechanismMenuList request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse mechanismMenuOptPage(perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuOptPageMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public com.google.protobuf.Empty mechanismMenuOptModify(perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMechanismMenuOptModifyMethod(), getCallOptions(), request);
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
        perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInitMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *机构菜单分页
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse> mechanismMenuPage(
        perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *机构菜单批量保存
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> mechanismMenuModify(
        perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuModifyMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *机构模块分页
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse> mechanismOptPage(
        perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismOptPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *二级菜单下拉列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse> mechanismMenuList(
        perseus.MechanismOptInfoServiceClass.MechanismMenuList request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *模块配置-编辑详情-分页
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse> mechanismMenuOptPage(
        perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuOptPageMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 模块配置-编辑
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> mechanismMenuOptModify(
        perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMechanismMenuOptModifyMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_INIT = 0;
  private static final int METHODID_MECHANISM_MENU_PAGE = 1;
  private static final int METHODID_MECHANISM_MENU_MODIFY = 2;
  private static final int METHODID_MECHANISM_OPT_PAGE = 3;
  private static final int METHODID_MECHANISM_MENU_LIST = 4;
  private static final int METHODID_MECHANISM_MENU_OPT_PAGE = 5;
  private static final int METHODID_MECHANISM_MENU_OPT_MODIFY = 6;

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
          serviceImpl.init((perseus.MechanismOptInfoServiceClass.MechanismOptInfoInit) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_PAGE:
          serviceImpl.mechanismMenuPage((perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageQuery) request,
              (io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuInfoPageResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_MODIFY:
          serviceImpl.mechanismMenuModify((perseus.MechanismOptInfoServiceClass.mechanismMenuModifyBody) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MECHANISM_OPT_PAGE:
          serviceImpl.mechanismOptPage((perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageQuery) request,
              (io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismOptInfoPageResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_LIST:
          serviceImpl.mechanismMenuList((perseus.MechanismOptInfoServiceClass.MechanismMenuList) request,
              (io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuListResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_OPT_PAGE:
          serviceImpl.mechanismMenuOptPage((perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageQuery) request,
              (io.grpc.stub.StreamObserver<perseus.MechanismOptInfoServiceClass.MechanismMenuOptInfoPageResponse>) responseObserver);
          break;
        case METHODID_MECHANISM_MENU_OPT_MODIFY:
          serviceImpl.mechanismMenuOptModify((perseus.MechanismOptInfoServiceClass.mechanismMenuOptModifyBody) request,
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

  private static abstract class MechanismOptInfoServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MechanismOptInfoServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return perseus.MechanismOptInfoServiceClass.getDescriptor();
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
              .addMethod(getMechanismMenuPageMethod())
              .addMethod(getMechanismMenuModifyMethod())
              .addMethod(getMechanismOptPageMethod())
              .addMethod(getMechanismMenuListMethod())
              .addMethod(getMechanismMenuOptPageMethod())
              .addMethod(getMechanismMenuOptModifyMethod())
              .build();
        }
      }
    }
    return result;
  }
}
