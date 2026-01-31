package gaia;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: gaia/group.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class GroupServiceGrpc {

  private GroupServiceGrpc() {}

  public static final String SERVICE_NAME = "gaia.GroupService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<gaia.Group.BanChatGroupDTO,
      com.google.protobuf.Empty> getBanChatGroupMembersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BanChatGroupMembers",
      requestType = gaia.Group.BanChatGroupDTO.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Group.BanChatGroupDTO,
      com.google.protobuf.Empty> getBanChatGroupMembersMethod() {
    io.grpc.MethodDescriptor<gaia.Group.BanChatGroupDTO, com.google.protobuf.Empty> getBanChatGroupMembersMethod;
    if ((getBanChatGroupMembersMethod = GroupServiceGrpc.getBanChatGroupMembersMethod) == null) {
      synchronized (GroupServiceGrpc.class) {
        if ((getBanChatGroupMembersMethod = GroupServiceGrpc.getBanChatGroupMembersMethod) == null) {
          GroupServiceGrpc.getBanChatGroupMembersMethod = getBanChatGroupMembersMethod =
              io.grpc.MethodDescriptor.<gaia.Group.BanChatGroupDTO, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BanChatGroupMembers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Group.BanChatGroupDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new GroupServiceMethodDescriptorSupplier("BanChatGroupMembers"))
              .build();
        }
      }
    }
    return getBanChatGroupMembersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Group.ListGroupMemberDTO,
      gaia.Group.ListGroupMemberResponse> getListGroupMemberMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListGroupMember",
      requestType = gaia.Group.ListGroupMemberDTO.class,
      responseType = gaia.Group.ListGroupMemberResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Group.ListGroupMemberDTO,
      gaia.Group.ListGroupMemberResponse> getListGroupMemberMethod() {
    io.grpc.MethodDescriptor<gaia.Group.ListGroupMemberDTO, gaia.Group.ListGroupMemberResponse> getListGroupMemberMethod;
    if ((getListGroupMemberMethod = GroupServiceGrpc.getListGroupMemberMethod) == null) {
      synchronized (GroupServiceGrpc.class) {
        if ((getListGroupMemberMethod = GroupServiceGrpc.getListGroupMemberMethod) == null) {
          GroupServiceGrpc.getListGroupMemberMethod = getListGroupMemberMethod =
              io.grpc.MethodDescriptor.<gaia.Group.ListGroupMemberDTO, gaia.Group.ListGroupMemberResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListGroupMember"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Group.ListGroupMemberDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Group.ListGroupMemberResponse.getDefaultInstance()))
              .setSchemaDescriptor(new GroupServiceMethodDescriptorSupplier("ListGroupMember"))
              .build();
        }
      }
    }
    return getListGroupMemberMethod;
  }

  private static volatile io.grpc.MethodDescriptor<gaia.Group.GroupInviteDTO,
      com.google.protobuf.Empty> getInviteGroupMembersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "InviteGroupMembers",
      requestType = gaia.Group.GroupInviteDTO.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<gaia.Group.GroupInviteDTO,
      com.google.protobuf.Empty> getInviteGroupMembersMethod() {
    io.grpc.MethodDescriptor<gaia.Group.GroupInviteDTO, com.google.protobuf.Empty> getInviteGroupMembersMethod;
    if ((getInviteGroupMembersMethod = GroupServiceGrpc.getInviteGroupMembersMethod) == null) {
      synchronized (GroupServiceGrpc.class) {
        if ((getInviteGroupMembersMethod = GroupServiceGrpc.getInviteGroupMembersMethod) == null) {
          GroupServiceGrpc.getInviteGroupMembersMethod = getInviteGroupMembersMethod =
              io.grpc.MethodDescriptor.<gaia.Group.GroupInviteDTO, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "InviteGroupMembers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  gaia.Group.GroupInviteDTO.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new GroupServiceMethodDescriptorSupplier("InviteGroupMembers"))
              .build();
        }
      }
    }
    return getInviteGroupMembersMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static GroupServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GroupServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GroupServiceStub>() {
        @java.lang.Override
        public GroupServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GroupServiceStub(channel, callOptions);
        }
      };
    return GroupServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static GroupServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GroupServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GroupServiceBlockingStub>() {
        @java.lang.Override
        public GroupServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GroupServiceBlockingStub(channel, callOptions);
        }
      };
    return GroupServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static GroupServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<GroupServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<GroupServiceFutureStub>() {
        @java.lang.Override
        public GroupServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new GroupServiceFutureStub(channel, callOptions);
        }
      };
    return GroupServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class GroupServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 禁言/解禁所有群组成员
     * </pre>
     */
    public void banChatGroupMembers(gaia.Group.BanChatGroupDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBanChatGroupMembersMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询群组成员
     * </pre>
     */
    public void listGroupMember(gaia.Group.ListGroupMemberDTO request,
        io.grpc.stub.StreamObserver<gaia.Group.ListGroupMemberResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListGroupMemberMethod(), responseObserver);
    }

    /**
     * <pre>
     * 邀请成员进入群组
     * </pre>
     */
    public void inviteGroupMembers(gaia.Group.GroupInviteDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInviteGroupMembersMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getBanChatGroupMembersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Group.BanChatGroupDTO,
                com.google.protobuf.Empty>(
                  this, METHODID_BAN_CHAT_GROUP_MEMBERS)))
          .addMethod(
            getListGroupMemberMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Group.ListGroupMemberDTO,
                gaia.Group.ListGroupMemberResponse>(
                  this, METHODID_LIST_GROUP_MEMBER)))
          .addMethod(
            getInviteGroupMembersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                gaia.Group.GroupInviteDTO,
                com.google.protobuf.Empty>(
                  this, METHODID_INVITE_GROUP_MEMBERS)))
          .build();
    }
  }

  /**
   */
  public static final class GroupServiceStub extends io.grpc.stub.AbstractAsyncStub<GroupServiceStub> {
    private GroupServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GroupServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GroupServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 禁言/解禁所有群组成员
     * </pre>
     */
    public void banChatGroupMembers(gaia.Group.BanChatGroupDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBanChatGroupMembersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询群组成员
     * </pre>
     */
    public void listGroupMember(gaia.Group.ListGroupMemberDTO request,
        io.grpc.stub.StreamObserver<gaia.Group.ListGroupMemberResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListGroupMemberMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 邀请成员进入群组
     * </pre>
     */
    public void inviteGroupMembers(gaia.Group.GroupInviteDTO request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInviteGroupMembersMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class GroupServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<GroupServiceBlockingStub> {
    private GroupServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GroupServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GroupServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 禁言/解禁所有群组成员
     * </pre>
     */
    public com.google.protobuf.Empty banChatGroupMembers(gaia.Group.BanChatGroupDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBanChatGroupMembersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询群组成员
     * </pre>
     */
    public gaia.Group.ListGroupMemberResponse listGroupMember(gaia.Group.ListGroupMemberDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListGroupMemberMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 邀请成员进入群组
     * </pre>
     */
    public com.google.protobuf.Empty inviteGroupMembers(gaia.Group.GroupInviteDTO request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInviteGroupMembersMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class GroupServiceFutureStub extends io.grpc.stub.AbstractFutureStub<GroupServiceFutureStub> {
    private GroupServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected GroupServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new GroupServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 禁言/解禁所有群组成员
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> banChatGroupMembers(
        gaia.Group.BanChatGroupDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBanChatGroupMembersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询群组成员
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<gaia.Group.ListGroupMemberResponse> listGroupMember(
        gaia.Group.ListGroupMemberDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListGroupMemberMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 邀请成员进入群组
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> inviteGroupMembers(
        gaia.Group.GroupInviteDTO request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInviteGroupMembersMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_BAN_CHAT_GROUP_MEMBERS = 0;
  private static final int METHODID_LIST_GROUP_MEMBER = 1;
  private static final int METHODID_INVITE_GROUP_MEMBERS = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final GroupServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(GroupServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_BAN_CHAT_GROUP_MEMBERS:
          serviceImpl.banChatGroupMembers((gaia.Group.BanChatGroupDTO) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST_GROUP_MEMBER:
          serviceImpl.listGroupMember((gaia.Group.ListGroupMemberDTO) request,
              (io.grpc.stub.StreamObserver<gaia.Group.ListGroupMemberResponse>) responseObserver);
          break;
        case METHODID_INVITE_GROUP_MEMBERS:
          serviceImpl.inviteGroupMembers((gaia.Group.GroupInviteDTO) request,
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

  private static abstract class GroupServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    GroupServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return gaia.Group.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("GroupService");
    }
  }

  private static final class GroupServiceFileDescriptorSupplier
      extends GroupServiceBaseDescriptorSupplier {
    GroupServiceFileDescriptorSupplier() {}
  }

  private static final class GroupServiceMethodDescriptorSupplier
      extends GroupServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    GroupServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (GroupServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new GroupServiceFileDescriptorSupplier())
              .addMethod(getBanChatGroupMembersMethod())
              .addMethod(getListGroupMemberMethod())
              .addMethod(getInviteGroupMembersMethod())
              .build();
        }
      }
    }
    return result;
  }
}
