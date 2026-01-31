package gaia;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaia/user_relationship.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class UserRelationshipServiceGrpc {

  private UserRelationshipServiceGrpc() {}

  public static final String SERVICE_NAME = "gaia.UserRelationshipService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaia.UserRelationship.UserRelationshipDTO,
      gaia.UserRelationship.UserRelationshipResDTO> getSyncUserRelationshipMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SyncUserRelationship",
      requestType = gaia.UserRelationship.UserRelationshipDTO.class,
      responseType = gaia.UserRelationship.UserRelationshipResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserRelationship.UserRelationshipDTO,
      gaia.UserRelationship.UserRelationshipResDTO> getSyncUserRelationshipMethod() {
    io.grpc.MethodDescriptor<gaia.UserRelationship.UserRelationshipDTO, gaia.UserRelationship.UserRelationshipResDTO> getSyncUserRelationshipMethod;
    if ((getSyncUserRelationshipMethod = UserRelationshipServiceGrpc.getSyncUserRelationshipMethod) == null) {
      synchronized (UserRelationshipServiceGrpc.class) {
        if ((getSyncUserRelationshipMethod = UserRelationshipServiceGrpc.getSyncUserRelationshipMethod) == null) {
          UserRelationshipServiceGrpc.getSyncUserRelationshipMethod = getSyncUserRelationshipMethod =
              io.grpc.MethodDescriptor.<gaia.UserRelationship.UserRelationshipDTO, gaia.UserRelationship.UserRelationshipResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SyncUserRelationship"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.UserRelationshipDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.UserRelationshipResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new UserRelationshipServiceMethodDescriptorSupplier("SyncUserRelationship"))
              .build();
        }
      }
    }
    return getSyncUserRelationshipMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.UserRelationship.RelationshipQueryDTO,
      gaia.UserRelationship.RelationshipInfoResDTO> getQueryRelationshipInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryRelationshipInfo",
      requestType = gaia.UserRelationship.RelationshipQueryDTO.class,
      responseType = gaia.UserRelationship.RelationshipInfoResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserRelationship.RelationshipQueryDTO,
      gaia.UserRelationship.RelationshipInfoResDTO> getQueryRelationshipInfoMethod() {
    io.grpc.MethodDescriptor<gaia.UserRelationship.RelationshipQueryDTO, gaia.UserRelationship.RelationshipInfoResDTO> getQueryRelationshipInfoMethod;
    if ((getQueryRelationshipInfoMethod = UserRelationshipServiceGrpc.getQueryRelationshipInfoMethod) == null) {
      synchronized (UserRelationshipServiceGrpc.class) {
        if ((getQueryRelationshipInfoMethod = UserRelationshipServiceGrpc.getQueryRelationshipInfoMethod) == null) {
          UserRelationshipServiceGrpc.getQueryRelationshipInfoMethod = getQueryRelationshipInfoMethod =
              io.grpc.MethodDescriptor.<gaia.UserRelationship.RelationshipQueryDTO, gaia.UserRelationship.RelationshipInfoResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryRelationshipInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.RelationshipQueryDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.RelationshipInfoResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new UserRelationshipServiceMethodDescriptorSupplier("QueryRelationshipInfo"))
              .build();
        }
      }
    }
    return getQueryRelationshipInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.UserRelationship.QuerySessionDTO,
      gaia.UserRelationship.SessionResDTO> getQuerySessionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QuerySessionInfo",
      requestType = gaia.UserRelationship.QuerySessionDTO.class,
      responseType = gaia.UserRelationship.SessionResDTO.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserRelationship.QuerySessionDTO,
      gaia.UserRelationship.SessionResDTO> getQuerySessionInfoMethod() {
    io.grpc.MethodDescriptor<gaia.UserRelationship.QuerySessionDTO, gaia.UserRelationship.SessionResDTO> getQuerySessionInfoMethod;
    if ((getQuerySessionInfoMethod = UserRelationshipServiceGrpc.getQuerySessionInfoMethod) == null) {
      synchronized (UserRelationshipServiceGrpc.class) {
        if ((getQuerySessionInfoMethod = UserRelationshipServiceGrpc.getQuerySessionInfoMethod) == null) {
          UserRelationshipServiceGrpc.getQuerySessionInfoMethod = getQuerySessionInfoMethod =
              io.grpc.MethodDescriptor.<gaia.UserRelationship.QuerySessionDTO, gaia.UserRelationship.SessionResDTO>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QuerySessionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.QuerySessionDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.SessionResDTO.getDefaultInstance()))
              .setSchemaDescriptor(new UserRelationshipServiceMethodDescriptorSupplier("QuerySessionInfo"))
              .build();
        }
      }
    }
    return getQuerySessionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.UserRelationship.SessionOrderCodeDTO,
      gaia.UserRelationship.QuerySessionListByOrderCodeResponse> getQuerySessionListByOrderCodeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QuerySessionListByOrderCode",
      requestType = gaia.UserRelationship.SessionOrderCodeDTO.class,
      responseType = gaia.UserRelationship.QuerySessionListByOrderCodeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserRelationship.SessionOrderCodeDTO,
      gaia.UserRelationship.QuerySessionListByOrderCodeResponse> getQuerySessionListByOrderCodeMethod() {
    io.grpc.MethodDescriptor<gaia.UserRelationship.SessionOrderCodeDTO, gaia.UserRelationship.QuerySessionListByOrderCodeResponse> getQuerySessionListByOrderCodeMethod;
    if ((getQuerySessionListByOrderCodeMethod = UserRelationshipServiceGrpc.getQuerySessionListByOrderCodeMethod) == null) {
      synchronized (UserRelationshipServiceGrpc.class) {
        if ((getQuerySessionListByOrderCodeMethod = UserRelationshipServiceGrpc.getQuerySessionListByOrderCodeMethod) == null) {
          UserRelationshipServiceGrpc.getQuerySessionListByOrderCodeMethod = getQuerySessionListByOrderCodeMethod =
              io.grpc.MethodDescriptor.<gaia.UserRelationship.SessionOrderCodeDTO, gaia.UserRelationship.QuerySessionListByOrderCodeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QuerySessionListByOrderCode"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.SessionOrderCodeDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.QuerySessionListByOrderCodeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UserRelationshipServiceMethodDescriptorSupplier("QuerySessionListByOrderCode"))
              .build();
        }
      }
    }
    return getQuerySessionListByOrderCodeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.UserRelationship.QueryDoctorAddressListRequest,
      gaia.UserRelationship.QueryDoctorAddressListResponse> getQueryDoctorAddressListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QueryDoctorAddressList",
      requestType = gaia.UserRelationship.QueryDoctorAddressListRequest.class,
      responseType = gaia.UserRelationship.QueryDoctorAddressListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserRelationship.QueryDoctorAddressListRequest,
      gaia.UserRelationship.QueryDoctorAddressListResponse> getQueryDoctorAddressListMethod() {
    io.grpc.MethodDescriptor<gaia.UserRelationship.QueryDoctorAddressListRequest, gaia.UserRelationship.QueryDoctorAddressListResponse> getQueryDoctorAddressListMethod;
    if ((getQueryDoctorAddressListMethod = UserRelationshipServiceGrpc.getQueryDoctorAddressListMethod) == null) {
      synchronized (UserRelationshipServiceGrpc.class) {
        if ((getQueryDoctorAddressListMethod = UserRelationshipServiceGrpc.getQueryDoctorAddressListMethod) == null) {
          UserRelationshipServiceGrpc.getQueryDoctorAddressListMethod = getQueryDoctorAddressListMethod =
              io.grpc.MethodDescriptor.<gaia.UserRelationship.QueryDoctorAddressListRequest, gaia.UserRelationship.QueryDoctorAddressListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QueryDoctorAddressList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.QueryDoctorAddressListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.QueryDoctorAddressListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UserRelationshipServiceMethodDescriptorSupplier("QueryDoctorAddressList"))
              .build();
        }
      }
    }
    return getQueryDoctorAddressListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.UserRelationship.CountDoctorAddressRequest,
      com.google.protobuf.Int64Value> getCountDoctorAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CountDoctorAddress",
      requestType = gaia.UserRelationship.CountDoctorAddressRequest.class,
      responseType = com.google.protobuf.Int64Value.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserRelationship.CountDoctorAddressRequest,
      com.google.protobuf.Int64Value> getCountDoctorAddressMethod() {
    io.grpc.MethodDescriptor<gaia.UserRelationship.CountDoctorAddressRequest, com.google.protobuf.Int64Value> getCountDoctorAddressMethod;
    if ((getCountDoctorAddressMethod = UserRelationshipServiceGrpc.getCountDoctorAddressMethod) == null) {
      synchronized (UserRelationshipServiceGrpc.class) {
        if ((getCountDoctorAddressMethod = UserRelationshipServiceGrpc.getCountDoctorAddressMethod) == null) {
          UserRelationshipServiceGrpc.getCountDoctorAddressMethod = getCountDoctorAddressMethod =
              io.grpc.MethodDescriptor.<gaia.UserRelationship.CountDoctorAddressRequest, com.google.protobuf.Int64Value>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CountDoctorAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.CountDoctorAddressRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Int64Value.getDefaultInstance()))
              .setSchemaDescriptor(new UserRelationshipServiceMethodDescriptorSupplier("CountDoctorAddress"))
              .build();
        }
      }
    }
    return getCountDoctorAddressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest,
      gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse> getQuerySessionInfoByOrderCodesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "QuerySessionInfoByOrderCodes",
      requestType = gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest.class,
      responseType = gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest,
      gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse> getQuerySessionInfoByOrderCodesMethod() {
    io.grpc.MethodDescriptor<gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest, gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse> getQuerySessionInfoByOrderCodesMethod;
    if ((getQuerySessionInfoByOrderCodesMethod = UserRelationshipServiceGrpc.getQuerySessionInfoByOrderCodesMethod) == null) {
      synchronized (UserRelationshipServiceGrpc.class) {
        if ((getQuerySessionInfoByOrderCodesMethod = UserRelationshipServiceGrpc.getQuerySessionInfoByOrderCodesMethod) == null) {
          UserRelationshipServiceGrpc.getQuerySessionInfoByOrderCodesMethod = getQuerySessionInfoByOrderCodesMethod =
              io.grpc.MethodDescriptor.<gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest, gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "QuerySessionInfoByOrderCodes"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new UserRelationshipServiceMethodDescriptorSupplier("QuerySessionInfoByOrderCodes"))
              .build();
        }
      }
    }
    return getQuerySessionInfoByOrderCodesMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static UserRelationshipServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserRelationshipServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserRelationshipServiceStub>() {
        @java.lang.Override
        public UserRelationshipServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserRelationshipServiceStub(channel, callOptions);
        }
      };
    return UserRelationshipServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static UserRelationshipServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserRelationshipServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserRelationshipServiceBlockingStub>() {
        @java.lang.Override
        public UserRelationshipServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserRelationshipServiceBlockingStub(channel, callOptions);
        }
      };
    return UserRelationshipServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static UserRelationshipServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<UserRelationshipServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<UserRelationshipServiceFutureStub>() {
        @java.lang.Override
        public UserRelationshipServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new UserRelationshipServiceFutureStub(channel, callOptions);
        }
      };
    return UserRelationshipServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class UserRelationshipServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 同步医患关系
     * </pre>
     */
    public void syncUserRelationship(gaia.UserRelationship.UserRelationshipDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.UserRelationshipResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSyncUserRelationshipMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据 relationshipCode 或者 医患code  查询 医患关系、groupCode
     * </pre>
     */
    public void queryRelationshipInfo(gaia.UserRelationship.RelationshipQueryDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.RelationshipInfoResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryRelationshipInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据 群组人员信息 查询会话信息
     * </pre>
     */
    public void querySessionInfo(gaia.UserRelationship.QuerySessionDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.SessionResDTO> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQuerySessionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据 用户和订单 查询会话信息
     * </pre>
     */
    public void querySessionListByOrderCode(gaia.UserRelationship.SessionOrderCodeDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.QuerySessionListByOrderCodeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQuerySessionListByOrderCodeMethod(), responseObserver);
    }

    /**
     * <pre>
     * 医生通讯录列表查询
     * </pre>
     */
    public void queryDoctorAddressList(gaia.UserRelationship.QueryDoctorAddressListRequest request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.QueryDoctorAddressListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQueryDoctorAddressListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 医生通讯录总数查询
     * </pre>
     */
    public void countDoctorAddress(gaia.UserRelationship.CountDoctorAddressRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Int64Value> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCountDoctorAddressMethod(), responseObserver);
    }

    /**
     * <pre>
     * 舌像嫉妒根据订单 查询会话信息
     * </pre>
     */
    public void querySessionInfoByOrderCodes(gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getQuerySessionInfoByOrderCodesMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getSyncUserRelationshipMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserRelationship.UserRelationshipDTO,
                gaia.UserRelationship.UserRelationshipResDTO>(
                  this, METHODID_SYNC_USER_RELATIONSHIP)))
          .addMethod(
            getQueryRelationshipInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserRelationship.RelationshipQueryDTO,
                gaia.UserRelationship.RelationshipInfoResDTO>(
                  this, METHODID_QUERY_RELATIONSHIP_INFO)))
          .addMethod(
            getQuerySessionInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserRelationship.QuerySessionDTO,
                gaia.UserRelationship.SessionResDTO>(
                  this, METHODID_QUERY_SESSION_INFO)))
          .addMethod(
            getQuerySessionListByOrderCodeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserRelationship.SessionOrderCodeDTO,
                gaia.UserRelationship.QuerySessionListByOrderCodeResponse>(
                  this, METHODID_QUERY_SESSION_LIST_BY_ORDER_CODE)))
          .addMethod(
            getQueryDoctorAddressListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserRelationship.QueryDoctorAddressListRequest,
                gaia.UserRelationship.QueryDoctorAddressListResponse>(
                  this, METHODID_QUERY_DOCTOR_ADDRESS_LIST)))
          .addMethod(
            getCountDoctorAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserRelationship.CountDoctorAddressRequest,
                com.google.protobuf.Int64Value>(
                  this, METHODID_COUNT_DOCTOR_ADDRESS)))
          .addMethod(
            getQuerySessionInfoByOrderCodesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest,
                gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse>(
                  this, METHODID_QUERY_SESSION_INFO_BY_ORDER_CODES)))
          .build();
    }
  }

  /**
   */
  public static final class UserRelationshipServiceStub extends io.grpc.stub.AbstractAsyncStub<UserRelationshipServiceStub> {
    private UserRelationshipServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserRelationshipServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserRelationshipServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 同步医患关系
     * </pre>
     */
    public void syncUserRelationship(gaia.UserRelationship.UserRelationshipDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.UserRelationshipResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSyncUserRelationshipMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据 relationshipCode 或者 医患code  查询 医患关系、groupCode
     * </pre>
     */
    public void queryRelationshipInfo(gaia.UserRelationship.RelationshipQueryDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.RelationshipInfoResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryRelationshipInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据 群组人员信息 查询会话信息
     * </pre>
     */
    public void querySessionInfo(gaia.UserRelationship.QuerySessionDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.SessionResDTO> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQuerySessionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据 用户和订单 查询会话信息
     * </pre>
     */
    public void querySessionListByOrderCode(gaia.UserRelationship.SessionOrderCodeDTO request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.QuerySessionListByOrderCodeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQuerySessionListByOrderCodeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 医生通讯录列表查询
     * </pre>
     */
    public void queryDoctorAddressList(gaia.UserRelationship.QueryDoctorAddressListRequest request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.QueryDoctorAddressListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQueryDoctorAddressListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 医生通讯录总数查询
     * </pre>
     */
    public void countDoctorAddress(gaia.UserRelationship.CountDoctorAddressRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Int64Value> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCountDoctorAddressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 舌像嫉妒根据订单 查询会话信息
     * </pre>
     */
    public void querySessionInfoByOrderCodes(gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest request,
        io.grpc.stub.StreamObserver<gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getQuerySessionInfoByOrderCodesMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class UserRelationshipServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<UserRelationshipServiceBlockingStub> {
    private UserRelationshipServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserRelationshipServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserRelationshipServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 同步医患关系
     * </pre>
     */
    public gaia.UserRelationship.UserRelationshipResDTO syncUserRelationship(gaia.UserRelationship.UserRelationshipDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSyncUserRelationshipMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据 relationshipCode 或者 医患code  查询 医患关系、groupCode
     * </pre>
     */
    public gaia.UserRelationship.RelationshipInfoResDTO queryRelationshipInfo(gaia.UserRelationship.RelationshipQueryDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryRelationshipInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据 群组人员信息 查询会话信息
     * </pre>
     */
    public gaia.UserRelationship.SessionResDTO querySessionInfo(gaia.UserRelationship.QuerySessionDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQuerySessionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据 用户和订单 查询会话信息
     * </pre>
     */
    public gaia.UserRelationship.QuerySessionListByOrderCodeResponse querySessionListByOrderCode(gaia.UserRelationship.SessionOrderCodeDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQuerySessionListByOrderCodeMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 医生通讯录列表查询
     * </pre>
     */
    public gaia.UserRelationship.QueryDoctorAddressListResponse queryDoctorAddressList(gaia.UserRelationship.QueryDoctorAddressListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQueryDoctorAddressListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 医生通讯录总数查询
     * </pre>
     */
    public com.google.protobuf.Int64Value countDoctorAddress(gaia.UserRelationship.CountDoctorAddressRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCountDoctorAddressMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 舌像嫉妒根据订单 查询会话信息
     * </pre>
     */
    public gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse querySessionInfoByOrderCodes(gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getQuerySessionInfoByOrderCodesMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class UserRelationshipServiceFutureStub extends io.grpc.stub.AbstractFutureStub<UserRelationshipServiceFutureStub> {
    private UserRelationshipServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected UserRelationshipServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new UserRelationshipServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 同步医患关系
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.UserRelationship.UserRelationshipResDTO> syncUserRelationship(
        gaia.UserRelationship.UserRelationshipDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSyncUserRelationshipMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据 relationshipCode 或者 医患code  查询 医患关系、groupCode
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.UserRelationship.RelationshipInfoResDTO> queryRelationshipInfo(
        gaia.UserRelationship.RelationshipQueryDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryRelationshipInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据 群组人员信息 查询会话信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.UserRelationship.SessionResDTO> querySessionInfo(
        gaia.UserRelationship.QuerySessionDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQuerySessionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据 用户和订单 查询会话信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.UserRelationship.QuerySessionListByOrderCodeResponse> querySessionListByOrderCode(
        gaia.UserRelationship.SessionOrderCodeDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQuerySessionListByOrderCodeMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 医生通讯录列表查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.UserRelationship.QueryDoctorAddressListResponse> queryDoctorAddressList(
        gaia.UserRelationship.QueryDoctorAddressListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQueryDoctorAddressListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 医生通讯录总数查询
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Int64Value> countDoctorAddress(
        gaia.UserRelationship.CountDoctorAddressRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCountDoctorAddressMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 舌像嫉妒根据订单 查询会话信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse> querySessionInfoByOrderCodes(
        gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getQuerySessionInfoByOrderCodesMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SYNC_USER_RELATIONSHIP = 0;
  private static final int METHODID_QUERY_RELATIONSHIP_INFO = 1;
  private static final int METHODID_QUERY_SESSION_INFO = 2;
  private static final int METHODID_QUERY_SESSION_LIST_BY_ORDER_CODE = 3;
  private static final int METHODID_QUERY_DOCTOR_ADDRESS_LIST = 4;
  private static final int METHODID_COUNT_DOCTOR_ADDRESS = 5;
  private static final int METHODID_QUERY_SESSION_INFO_BY_ORDER_CODES = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final UserRelationshipServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(UserRelationshipServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SYNC_USER_RELATIONSHIP:
          serviceImpl.syncUserRelationship((gaia.UserRelationship.UserRelationshipDTO) request,
              (io.grpc.stub.StreamObserver<gaia.UserRelationship.UserRelationshipResDTO>) responseObserver);
          break;
        case METHODID_QUERY_RELATIONSHIP_INFO:
          serviceImpl.queryRelationshipInfo((gaia.UserRelationship.RelationshipQueryDTO) request,
              (io.grpc.stub.StreamObserver<gaia.UserRelationship.RelationshipInfoResDTO>) responseObserver);
          break;
        case METHODID_QUERY_SESSION_INFO:
          serviceImpl.querySessionInfo((gaia.UserRelationship.QuerySessionDTO) request,
              (io.grpc.stub.StreamObserver<gaia.UserRelationship.SessionResDTO>) responseObserver);
          break;
        case METHODID_QUERY_SESSION_LIST_BY_ORDER_CODE:
          serviceImpl.querySessionListByOrderCode((gaia.UserRelationship.SessionOrderCodeDTO) request,
              (io.grpc.stub.StreamObserver<gaia.UserRelationship.QuerySessionListByOrderCodeResponse>) responseObserver);
          break;
        case METHODID_QUERY_DOCTOR_ADDRESS_LIST:
          serviceImpl.queryDoctorAddressList((gaia.UserRelationship.QueryDoctorAddressListRequest) request,
              (io.grpc.stub.StreamObserver<gaia.UserRelationship.QueryDoctorAddressListResponse>) responseObserver);
          break;
        case METHODID_COUNT_DOCTOR_ADDRESS:
          serviceImpl.countDoctorAddress((gaia.UserRelationship.CountDoctorAddressRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Int64Value>) responseObserver);
          break;
        case METHODID_QUERY_SESSION_INFO_BY_ORDER_CODES:
          serviceImpl.querySessionInfoByOrderCodes((gaia.UserRelationship.QuerySessionInfoByOrderCodesRequest) request,
              (io.grpc.stub.StreamObserver<gaia.UserRelationship.QuerySessionInfoByOrderCodesResponse>) responseObserver);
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

  private static abstract class UserRelationshipServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    UserRelationshipServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaia.UserRelationship.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("UserRelationshipService");
    }
  }

  private static final class UserRelationshipServiceFileDescriptorSupplier
      extends UserRelationshipServiceBaseDescriptorSupplier {
    UserRelationshipServiceFileDescriptorSupplier() {}
  }

  private static final class UserRelationshipServiceMethodDescriptorSupplier
      extends UserRelationshipServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    UserRelationshipServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (UserRelationshipServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new UserRelationshipServiceFileDescriptorSupplier())
              .addMethod(getSyncUserRelationshipMethod())
              .addMethod(getQueryRelationshipInfoMethod())
              .addMethod(getQuerySessionInfoMethod())
              .addMethod(getQuerySessionListByOrderCodeMethod())
              .addMethod(getQueryDoctorAddressListMethod())
              .addMethod(getCountDoctorAddressMethod())
              .addMethod(getQuerySessionInfoByOrderCodesMethod())
              .build();
        }
      }
    }
    return result;
  }
}
