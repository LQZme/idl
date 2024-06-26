package apollo.member;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/member/member.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MemberServiceGrpc {

  private MemberServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.member.MemberService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberListByDepartmentRequest,
      apollo.member.MemberClass.MemberListByDepartmentResponse> getMemberListByDepartmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MemberListByDepartment",
      requestType = apollo.member.MemberClass.MemberListByDepartmentRequest.class,
      responseType = apollo.member.MemberClass.MemberListByDepartmentResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberListByDepartmentRequest,
      apollo.member.MemberClass.MemberListByDepartmentResponse> getMemberListByDepartmentMethod() {
    io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberListByDepartmentRequest, apollo.member.MemberClass.MemberListByDepartmentResponse> getMemberListByDepartmentMethod;
    if ((getMemberListByDepartmentMethod = MemberServiceGrpc.getMemberListByDepartmentMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getMemberListByDepartmentMethod = MemberServiceGrpc.getMemberListByDepartmentMethod) == null) {
          MemberServiceGrpc.getMemberListByDepartmentMethod = getMemberListByDepartmentMethod =
              io.grpc.MethodDescriptor.<apollo.member.MemberClass.MemberListByDepartmentRequest, apollo.member.MemberClass.MemberListByDepartmentResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MemberListByDepartment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberListByDepartmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberListByDepartmentResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("MemberListByDepartment"))
              .build();
        }
      }
    }
    return getMemberListByDepartmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberListByDepartmentAttributesRequest,
      apollo.member.MemberClass.ListResponse> getMemberListByDepartmentAttributesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MemberListByDepartmentAttributes",
      requestType = apollo.member.MemberClass.MemberListByDepartmentAttributesRequest.class,
      responseType = apollo.member.MemberClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberListByDepartmentAttributesRequest,
      apollo.member.MemberClass.ListResponse> getMemberListByDepartmentAttributesMethod() {
    io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberListByDepartmentAttributesRequest, apollo.member.MemberClass.ListResponse> getMemberListByDepartmentAttributesMethod;
    if ((getMemberListByDepartmentAttributesMethod = MemberServiceGrpc.getMemberListByDepartmentAttributesMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getMemberListByDepartmentAttributesMethod = MemberServiceGrpc.getMemberListByDepartmentAttributesMethod) == null) {
          MemberServiceGrpc.getMemberListByDepartmentAttributesMethod = getMemberListByDepartmentAttributesMethod =
              io.grpc.MethodDescriptor.<apollo.member.MemberClass.MemberListByDepartmentAttributesRequest, apollo.member.MemberClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MemberListByDepartmentAttributes"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberListByDepartmentAttributesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("MemberListByDepartmentAttributes"))
              .build();
        }
      }
    }
    return getMemberListByDepartmentAttributesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest,
      com.google.protobuf.Empty> getMemberBindDepartmentAndTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MemberBindDepartmentAndType",
      requestType = apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest,
      com.google.protobuf.Empty> getMemberBindDepartmentAndTypeMethod() {
    io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest, com.google.protobuf.Empty> getMemberBindDepartmentAndTypeMethod;
    if ((getMemberBindDepartmentAndTypeMethod = MemberServiceGrpc.getMemberBindDepartmentAndTypeMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getMemberBindDepartmentAndTypeMethod = MemberServiceGrpc.getMemberBindDepartmentAndTypeMethod) == null) {
          MemberServiceGrpc.getMemberBindDepartmentAndTypeMethod = getMemberBindDepartmentAndTypeMethod =
              io.grpc.MethodDescriptor.<apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MemberBindDepartmentAndType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("MemberBindDepartmentAndType"))
              .build();
        }
      }
    }
    return getMemberBindDepartmentAndTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.member.MemberClass.MemberTypeListResponse> getMemberTypeListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MemberTypeList",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.member.MemberClass.MemberTypeListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.member.MemberClass.MemberTypeListResponse> getMemberTypeListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.member.MemberClass.MemberTypeListResponse> getMemberTypeListMethod;
    if ((getMemberTypeListMethod = MemberServiceGrpc.getMemberTypeListMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getMemberTypeListMethod = MemberServiceGrpc.getMemberTypeListMethod) == null) {
          MemberServiceGrpc.getMemberTypeListMethod = getMemberTypeListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.member.MemberClass.MemberTypeListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MemberTypeList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberTypeListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("MemberTypeList"))
              .build();
        }
      }
    }
    return getMemberTypeListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.member.MemberClass.MemberPostListResponse> getMemberPostListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MemberPostList",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.member.MemberClass.MemberPostListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.member.MemberClass.MemberPostListResponse> getMemberPostListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.member.MemberClass.MemberPostListResponse> getMemberPostListMethod;
    if ((getMemberPostListMethod = MemberServiceGrpc.getMemberPostListMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getMemberPostListMethod = MemberServiceGrpc.getMemberPostListMethod) == null) {
          MemberServiceGrpc.getMemberPostListMethod = getMemberPostListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.member.MemberClass.MemberPostListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MemberPostList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberPostListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("MemberPostList"))
              .build();
        }
      }
    }
    return getMemberPostListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberDetailRequest,
      apollo.member.MemberClass.MemberData> getMemberDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "MemberDetail",
      requestType = apollo.member.MemberClass.MemberDetailRequest.class,
      responseType = apollo.member.MemberClass.MemberData.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberDetailRequest,
      apollo.member.MemberClass.MemberData> getMemberDetailMethod() {
    io.grpc.MethodDescriptor<apollo.member.MemberClass.MemberDetailRequest, apollo.member.MemberClass.MemberData> getMemberDetailMethod;
    if ((getMemberDetailMethod = MemberServiceGrpc.getMemberDetailMethod) == null) {
      synchronized (MemberServiceGrpc.class) {
        if ((getMemberDetailMethod = MemberServiceGrpc.getMemberDetailMethod) == null) {
          MemberServiceGrpc.getMemberDetailMethod = getMemberDetailMethod =
              io.grpc.MethodDescriptor.<apollo.member.MemberClass.MemberDetailRequest, apollo.member.MemberClass.MemberData>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "MemberDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.member.MemberClass.MemberData.getDefaultInstance()))
              .setSchemaDescriptor(new MemberServiceMethodDescriptorSupplier("MemberDetail"))
              .build();
        }
      }
    }
    return getMemberDetailMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MemberServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MemberServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MemberServiceStub>() {
        @java.lang.Override
        public MemberServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MemberServiceStub(channel, callOptions);
        }
      };
    return MemberServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MemberServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MemberServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MemberServiceBlockingStub>() {
        @java.lang.Override
        public MemberServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MemberServiceBlockingStub(channel, callOptions);
        }
      };
    return MemberServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MemberServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MemberServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MemberServiceFutureStub>() {
        @java.lang.Override
        public MemberServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MemberServiceFutureStub(channel, callOptions);
        }
      };
    return MemberServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class MemberServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取机构下所有用户列表
     * </pre>
     */
    public void memberListByDepartment(apollo.member.MemberClass.MemberListByDepartmentRequest request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberListByDepartmentResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMemberListByDepartmentMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取机构下科室属性用户列表
     * </pre>
     */
    public void memberListByDepartmentAttributes(apollo.member.MemberClass.MemberListByDepartmentAttributesRequest request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMemberListByDepartmentAttributesMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户绑定科室和类型
     * </pre>
     */
    public void memberBindDepartmentAndType(apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMemberBindDepartmentAndTypeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户类别列表
     * </pre>
     */
    public void memberTypeList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberTypeListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMemberTypeListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 用户职位列表
     * </pre>
     */
    public void memberPostList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberPostListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMemberPostListMethod(), responseObserver);
    }

    /**
     * <pre>
     *用户详情
     * </pre>
     */
    public void memberDetail(apollo.member.MemberClass.MemberDetailRequest request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberData> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMemberDetailMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getMemberListByDepartmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.member.MemberClass.MemberListByDepartmentRequest,
                apollo.member.MemberClass.MemberListByDepartmentResponse>(
                  this, METHODID_MEMBER_LIST_BY_DEPARTMENT)))
          .addMethod(
            getMemberListByDepartmentAttributesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.member.MemberClass.MemberListByDepartmentAttributesRequest,
                apollo.member.MemberClass.ListResponse>(
                  this, METHODID_MEMBER_LIST_BY_DEPARTMENT_ATTRIBUTES)))
          .addMethod(
            getMemberBindDepartmentAndTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_MEMBER_BIND_DEPARTMENT_AND_TYPE)))
          .addMethod(
            getMemberTypeListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.member.MemberClass.MemberTypeListResponse>(
                  this, METHODID_MEMBER_TYPE_LIST)))
          .addMethod(
            getMemberPostListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.member.MemberClass.MemberPostListResponse>(
                  this, METHODID_MEMBER_POST_LIST)))
          .addMethod(
            getMemberDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.member.MemberClass.MemberDetailRequest,
                apollo.member.MemberClass.MemberData>(
                  this, METHODID_MEMBER_DETAIL)))
          .build();
    }
  }

  /**
   */
  public static final class MemberServiceStub extends io.grpc.stub.AbstractAsyncStub<MemberServiceStub> {
    private MemberServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MemberServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MemberServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取机构下所有用户列表
     * </pre>
     */
    public void memberListByDepartment(apollo.member.MemberClass.MemberListByDepartmentRequest request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberListByDepartmentResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMemberListByDepartmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取机构下科室属性用户列表
     * </pre>
     */
    public void memberListByDepartmentAttributes(apollo.member.MemberClass.MemberListByDepartmentAttributesRequest request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMemberListByDepartmentAttributesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户绑定科室和类型
     * </pre>
     */
    public void memberBindDepartmentAndType(apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMemberBindDepartmentAndTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户类别列表
     * </pre>
     */
    public void memberTypeList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberTypeListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMemberTypeListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 用户职位列表
     * </pre>
     */
    public void memberPostList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberPostListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMemberPostListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *用户详情
     * </pre>
     */
    public void memberDetail(apollo.member.MemberClass.MemberDetailRequest request,
        io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberData> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMemberDetailMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class MemberServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<MemberServiceBlockingStub> {
    private MemberServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MemberServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MemberServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取机构下所有用户列表
     * </pre>
     */
    public apollo.member.MemberClass.MemberListByDepartmentResponse memberListByDepartment(apollo.member.MemberClass.MemberListByDepartmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMemberListByDepartmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取机构下科室属性用户列表
     * </pre>
     */
    public apollo.member.MemberClass.ListResponse memberListByDepartmentAttributes(apollo.member.MemberClass.MemberListByDepartmentAttributesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMemberListByDepartmentAttributesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户绑定科室和类型
     * </pre>
     */
    public com.google.protobuf.Empty memberBindDepartmentAndType(apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMemberBindDepartmentAndTypeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户类别列表
     * </pre>
     */
    public apollo.member.MemberClass.MemberTypeListResponse memberTypeList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMemberTypeListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 用户职位列表
     * </pre>
     */
    public apollo.member.MemberClass.MemberPostListResponse memberPostList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMemberPostListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *用户详情
     * </pre>
     */
    public apollo.member.MemberClass.MemberData memberDetail(apollo.member.MemberClass.MemberDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMemberDetailMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class MemberServiceFutureStub extends io.grpc.stub.AbstractFutureStub<MemberServiceFutureStub> {
    private MemberServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MemberServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MemberServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取机构下所有用户列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.member.MemberClass.MemberListByDepartmentResponse> memberListByDepartment(
        apollo.member.MemberClass.MemberListByDepartmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMemberListByDepartmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取机构下科室属性用户列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.member.MemberClass.ListResponse> memberListByDepartmentAttributes(
        apollo.member.MemberClass.MemberListByDepartmentAttributesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMemberListByDepartmentAttributesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户绑定科室和类型
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> memberBindDepartmentAndType(
        apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMemberBindDepartmentAndTypeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户类别列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.member.MemberClass.MemberTypeListResponse> memberTypeList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMemberTypeListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 用户职位列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.member.MemberClass.MemberPostListResponse> memberPostList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMemberPostListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *用户详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.member.MemberClass.MemberData> memberDetail(
        apollo.member.MemberClass.MemberDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMemberDetailMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_MEMBER_LIST_BY_DEPARTMENT = 0;
  private static final int METHODID_MEMBER_LIST_BY_DEPARTMENT_ATTRIBUTES = 1;
  private static final int METHODID_MEMBER_BIND_DEPARTMENT_AND_TYPE = 2;
  private static final int METHODID_MEMBER_TYPE_LIST = 3;
  private static final int METHODID_MEMBER_POST_LIST = 4;
  private static final int METHODID_MEMBER_DETAIL = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final MemberServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(MemberServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_MEMBER_LIST_BY_DEPARTMENT:
          serviceImpl.memberListByDepartment((apollo.member.MemberClass.MemberListByDepartmentRequest) request,
              (io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberListByDepartmentResponse>) responseObserver);
          break;
        case METHODID_MEMBER_LIST_BY_DEPARTMENT_ATTRIBUTES:
          serviceImpl.memberListByDepartmentAttributes((apollo.member.MemberClass.MemberListByDepartmentAttributesRequest) request,
              (io.grpc.stub.StreamObserver<apollo.member.MemberClass.ListResponse>) responseObserver);
          break;
        case METHODID_MEMBER_BIND_DEPARTMENT_AND_TYPE:
          serviceImpl.memberBindDepartmentAndType((apollo.member.MemberClass.MemberBindDepartmentAndTypeRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_MEMBER_TYPE_LIST:
          serviceImpl.memberTypeList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberTypeListResponse>) responseObserver);
          break;
        case METHODID_MEMBER_POST_LIST:
          serviceImpl.memberPostList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberPostListResponse>) responseObserver);
          break;
        case METHODID_MEMBER_DETAIL:
          serviceImpl.memberDetail((apollo.member.MemberClass.MemberDetailRequest) request,
              (io.grpc.stub.StreamObserver<apollo.member.MemberClass.MemberData>) responseObserver);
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

  private static abstract class MemberServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MemberServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.member.MemberClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MemberService");
    }
  }

  private static final class MemberServiceFileDescriptorSupplier
      extends MemberServiceBaseDescriptorSupplier {
    MemberServiceFileDescriptorSupplier() {}
  }

  private static final class MemberServiceMethodDescriptorSupplier
      extends MemberServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MemberServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (MemberServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MemberServiceFileDescriptorSupplier())
              .addMethod(getMemberListByDepartmentMethod())
              .addMethod(getMemberListByDepartmentAttributesMethod())
              .addMethod(getMemberBindDepartmentAndTypeMethod())
              .addMethod(getMemberTypeListMethod())
              .addMethod(getMemberPostListMethod())
              .addMethod(getMemberDetailMethod())
              .build();
        }
      }
    }
    return result;
  }
}
