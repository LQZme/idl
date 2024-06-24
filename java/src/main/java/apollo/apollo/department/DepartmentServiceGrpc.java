package apollo.department;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/department/department.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DepartmentServiceGrpc {

  private DepartmentServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.department.DepartmentService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentListRequest,
      apollo.department.DepartmentClass.DepartmentListResponse> getDepartmentListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentList",
      requestType = apollo.department.DepartmentClass.DepartmentListRequest.class,
      responseType = apollo.department.DepartmentClass.DepartmentListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentListRequest,
      apollo.department.DepartmentClass.DepartmentListResponse> getDepartmentListMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentListRequest, apollo.department.DepartmentClass.DepartmentListResponse> getDepartmentListMethod;
    if ((getDepartmentListMethod = DepartmentServiceGrpc.getDepartmentListMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentListMethod = DepartmentServiceGrpc.getDepartmentListMethod) == null) {
          DepartmentServiceGrpc.getDepartmentListMethod = getDepartmentListMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentListRequest, apollo.department.DepartmentClass.DepartmentListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentList"))
              .build();
        }
      }
    }
    return getDepartmentListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAddRequest,
      com.google.protobuf.Empty> getDepartmentAddMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentAdd",
      requestType = apollo.department.DepartmentClass.DepartmentAddRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAddRequest,
      com.google.protobuf.Empty> getDepartmentAddMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAddRequest, com.google.protobuf.Empty> getDepartmentAddMethod;
    if ((getDepartmentAddMethod = DepartmentServiceGrpc.getDepartmentAddMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentAddMethod = DepartmentServiceGrpc.getDepartmentAddMethod) == null) {
          DepartmentServiceGrpc.getDepartmentAddMethod = getDepartmentAddMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentAddRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentAdd"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentAddRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentAdd"))
              .build();
        }
      }
    }
    return getDepartmentAddMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentUpdateRequest,
      com.google.protobuf.Empty> getDepartmentUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentUpdate",
      requestType = apollo.department.DepartmentClass.DepartmentUpdateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentUpdateRequest,
      com.google.protobuf.Empty> getDepartmentUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentUpdateRequest, com.google.protobuf.Empty> getDepartmentUpdateMethod;
    if ((getDepartmentUpdateMethod = DepartmentServiceGrpc.getDepartmentUpdateMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentUpdateMethod = DepartmentServiceGrpc.getDepartmentUpdateMethod) == null) {
          DepartmentServiceGrpc.getDepartmentUpdateMethod = getDepartmentUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentUpdateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentUpdate"))
              .build();
        }
      }
    }
    return getDepartmentUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentDeleteRequest,
      com.google.protobuf.Empty> getDepartmentDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentDelete",
      requestType = apollo.department.DepartmentClass.DepartmentDeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentDeleteRequest,
      com.google.protobuf.Empty> getDepartmentDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentDeleteRequest, com.google.protobuf.Empty> getDepartmentDeleteMethod;
    if ((getDepartmentDeleteMethod = DepartmentServiceGrpc.getDepartmentDeleteMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentDeleteMethod = DepartmentServiceGrpc.getDepartmentDeleteMethod) == null) {
          DepartmentServiceGrpc.getDepartmentDeleteMethod = getDepartmentDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentDeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentDelete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentDeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentDelete"))
              .build();
        }
      }
    }
    return getDepartmentDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentDetailRequest,
      apollo.department.DepartmentClass.DepartmentItem> getDepartmentDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentDetail",
      requestType = apollo.department.DepartmentClass.DepartmentDetailRequest.class,
      responseType = apollo.department.DepartmentClass.DepartmentItem.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentDetailRequest,
      apollo.department.DepartmentClass.DepartmentItem> getDepartmentDetailMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentDetailRequest, apollo.department.DepartmentClass.DepartmentItem> getDepartmentDetailMethod;
    if ((getDepartmentDetailMethod = DepartmentServiceGrpc.getDepartmentDetailMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentDetailMethod = DepartmentServiceGrpc.getDepartmentDetailMethod) == null) {
          DepartmentServiceGrpc.getDepartmentDetailMethod = getDepartmentDetailMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentDetailRequest, apollo.department.DepartmentClass.DepartmentItem>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentItem.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentDetail"))
              .build();
        }
      }
    }
    return getDepartmentDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentStatusRequest,
      com.google.protobuf.Empty> getDepartmentStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentStatus",
      requestType = apollo.department.DepartmentClass.DepartmentStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentStatusRequest,
      com.google.protobuf.Empty> getDepartmentStatusMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentStatusRequest, com.google.protobuf.Empty> getDepartmentStatusMethod;
    if ((getDepartmentStatusMethod = DepartmentServiceGrpc.getDepartmentStatusMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentStatusMethod = DepartmentServiceGrpc.getDepartmentStatusMethod) == null) {
          DepartmentServiceGrpc.getDepartmentStatusMethod = getDepartmentStatusMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentStatus"))
              .build();
        }
      }
    }
    return getDepartmentStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.department.DepartmentClass.DepartmentAttributesListResponse> getDepartmentAttributesListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentAttributesList",
      requestType = com.google.protobuf.Empty.class,
      responseType = apollo.department.DepartmentClass.DepartmentAttributesListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.google.protobuf.Empty,
      apollo.department.DepartmentClass.DepartmentAttributesListResponse> getDepartmentAttributesListMethod() {
    io.grpc.MethodDescriptor<com.google.protobuf.Empty, apollo.department.DepartmentClass.DepartmentAttributesListResponse> getDepartmentAttributesListMethod;
    if ((getDepartmentAttributesListMethod = DepartmentServiceGrpc.getDepartmentAttributesListMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentAttributesListMethod = DepartmentServiceGrpc.getDepartmentAttributesListMethod) == null) {
          DepartmentServiceGrpc.getDepartmentAttributesListMethod = getDepartmentAttributesListMethod =
              io.grpc.MethodDescriptor.<com.google.protobuf.Empty, apollo.department.DepartmentClass.DepartmentAttributesListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentAttributesList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentAttributesListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentAttributesList"))
              .build();
        }
      }
    }
    return getDepartmentAttributesListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest,
      apollo.department.DepartmentClass.DepartmentListResponse> getDepartmentAttributesGetDepartmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DepartmentAttributesGetDepartment",
      requestType = apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest.class,
      responseType = apollo.department.DepartmentClass.DepartmentListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest,
      apollo.department.DepartmentClass.DepartmentListResponse> getDepartmentAttributesGetDepartmentMethod() {
    io.grpc.MethodDescriptor<apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest, apollo.department.DepartmentClass.DepartmentListResponse> getDepartmentAttributesGetDepartmentMethod;
    if ((getDepartmentAttributesGetDepartmentMethod = DepartmentServiceGrpc.getDepartmentAttributesGetDepartmentMethod) == null) {
      synchronized (DepartmentServiceGrpc.class) {
        if ((getDepartmentAttributesGetDepartmentMethod = DepartmentServiceGrpc.getDepartmentAttributesGetDepartmentMethod) == null) {
          DepartmentServiceGrpc.getDepartmentAttributesGetDepartmentMethod = getDepartmentAttributesGetDepartmentMethod =
              io.grpc.MethodDescriptor.<apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest, apollo.department.DepartmentClass.DepartmentListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DepartmentAttributesGetDepartment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.department.DepartmentClass.DepartmentListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DepartmentServiceMethodDescriptorSupplier("DepartmentAttributesGetDepartment"))
              .build();
        }
      }
    }
    return getDepartmentAttributesGetDepartmentMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DepartmentServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DepartmentServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DepartmentServiceStub>() {
        @java.lang.Override
        public DepartmentServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DepartmentServiceStub(channel, callOptions);
        }
      };
    return DepartmentServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DepartmentServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DepartmentServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DepartmentServiceBlockingStub>() {
        @java.lang.Override
        public DepartmentServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DepartmentServiceBlockingStub(channel, callOptions);
        }
      };
    return DepartmentServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DepartmentServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DepartmentServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DepartmentServiceFutureStub>() {
        @java.lang.Override
        public DepartmentServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DepartmentServiceFutureStub(channel, callOptions);
        }
      };
    return DepartmentServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class DepartmentServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 获取科室列表
     * </pre>
     */
    public void departmentList(apollo.department.DepartmentClass.DepartmentListRequest request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 科室新增
     * </pre>
     */
    public void departmentAdd(apollo.department.DepartmentClass.DepartmentAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentAddMethod(), responseObserver);
    }

    /**
     * <pre>
     * 科室修改
     * </pre>
     */
    public void departmentUpdate(apollo.department.DepartmentClass.DepartmentUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 科室删除
     * </pre>
     */
    public void departmentDelete(apollo.department.DepartmentClass.DepartmentDeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 科室详情
     * </pre>
     */
    public void departmentDetail(apollo.department.DepartmentClass.DepartmentDetailRequest request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentItem> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     * 科室启用、停用
     * </pre>
     */
    public void departmentStatus(apollo.department.DepartmentClass.DepartmentStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 科室属性列表
     * </pre>
     */
    public void departmentAttributesList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentAttributesListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentAttributesListMethod(), responseObserver);
    }

    /**
     * <pre>
     *科室属性获取科室
     * </pre>
     */
    public void departmentAttributesGetDepartment(apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDepartmentAttributesGetDepartmentMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getDepartmentListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentListRequest,
                apollo.department.DepartmentClass.DepartmentListResponse>(
                  this, METHODID_DEPARTMENT_LIST)))
          .addMethod(
            getDepartmentAddMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentAddRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DEPARTMENT_ADD)))
          .addMethod(
            getDepartmentUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentUpdateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DEPARTMENT_UPDATE)))
          .addMethod(
            getDepartmentDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentDeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DEPARTMENT_DELETE)))
          .addMethod(
            getDepartmentDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentDetailRequest,
                apollo.department.DepartmentClass.DepartmentItem>(
                  this, METHODID_DEPARTMENT_DETAIL)))
          .addMethod(
            getDepartmentStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DEPARTMENT_STATUS)))
          .addMethod(
            getDepartmentAttributesListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.google.protobuf.Empty,
                apollo.department.DepartmentClass.DepartmentAttributesListResponse>(
                  this, METHODID_DEPARTMENT_ATTRIBUTES_LIST)))
          .addMethod(
            getDepartmentAttributesGetDepartmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest,
                apollo.department.DepartmentClass.DepartmentListResponse>(
                  this, METHODID_DEPARTMENT_ATTRIBUTES_GET_DEPARTMENT)))
          .build();
    }
  }

  /**
   */
  public static final class DepartmentServiceStub extends io.grpc.stub.AbstractAsyncStub<DepartmentServiceStub> {
    private DepartmentServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DepartmentServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DepartmentServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取科室列表
     * </pre>
     */
    public void departmentList(apollo.department.DepartmentClass.DepartmentListRequest request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 科室新增
     * </pre>
     */
    public void departmentAdd(apollo.department.DepartmentClass.DepartmentAddRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentAddMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 科室修改
     * </pre>
     */
    public void departmentUpdate(apollo.department.DepartmentClass.DepartmentUpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 科室删除
     * </pre>
     */
    public void departmentDelete(apollo.department.DepartmentClass.DepartmentDeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 科室详情
     * </pre>
     */
    public void departmentDetail(apollo.department.DepartmentClass.DepartmentDetailRequest request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentItem> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 科室启用、停用
     * </pre>
     */
    public void departmentStatus(apollo.department.DepartmentClass.DepartmentStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 科室属性列表
     * </pre>
     */
    public void departmentAttributesList(com.google.protobuf.Empty request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentAttributesListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentAttributesListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *科室属性获取科室
     * </pre>
     */
    public void departmentAttributesGetDepartment(apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest request,
        io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDepartmentAttributesGetDepartmentMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DepartmentServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DepartmentServiceBlockingStub> {
    private DepartmentServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DepartmentServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DepartmentServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取科室列表
     * </pre>
     */
    public apollo.department.DepartmentClass.DepartmentListResponse departmentList(apollo.department.DepartmentClass.DepartmentListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 科室新增
     * </pre>
     */
    public com.google.protobuf.Empty departmentAdd(apollo.department.DepartmentClass.DepartmentAddRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentAddMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 科室修改
     * </pre>
     */
    public com.google.protobuf.Empty departmentUpdate(apollo.department.DepartmentClass.DepartmentUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 科室删除
     * </pre>
     */
    public com.google.protobuf.Empty departmentDelete(apollo.department.DepartmentClass.DepartmentDeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 科室详情
     * </pre>
     */
    public apollo.department.DepartmentClass.DepartmentItem departmentDetail(apollo.department.DepartmentClass.DepartmentDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 科室启用、停用
     * </pre>
     */
    public com.google.protobuf.Empty departmentStatus(apollo.department.DepartmentClass.DepartmentStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 科室属性列表
     * </pre>
     */
    public apollo.department.DepartmentClass.DepartmentAttributesListResponse departmentAttributesList(com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentAttributesListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *科室属性获取科室
     * </pre>
     */
    public apollo.department.DepartmentClass.DepartmentListResponse departmentAttributesGetDepartment(apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDepartmentAttributesGetDepartmentMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DepartmentServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DepartmentServiceFutureStub> {
    private DepartmentServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DepartmentServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DepartmentServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 获取科室列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.department.DepartmentClass.DepartmentListResponse> departmentList(
        apollo.department.DepartmentClass.DepartmentListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 科室新增
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> departmentAdd(
        apollo.department.DepartmentClass.DepartmentAddRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentAddMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 科室修改
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> departmentUpdate(
        apollo.department.DepartmentClass.DepartmentUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 科室删除
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> departmentDelete(
        apollo.department.DepartmentClass.DepartmentDeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 科室详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.department.DepartmentClass.DepartmentItem> departmentDetail(
        apollo.department.DepartmentClass.DepartmentDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 科室启用、停用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> departmentStatus(
        apollo.department.DepartmentClass.DepartmentStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 科室属性列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.department.DepartmentClass.DepartmentAttributesListResponse> departmentAttributesList(
        com.google.protobuf.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentAttributesListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *科室属性获取科室
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.department.DepartmentClass.DepartmentListResponse> departmentAttributesGetDepartment(
        apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDepartmentAttributesGetDepartmentMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DEPARTMENT_LIST = 0;
  private static final int METHODID_DEPARTMENT_ADD = 1;
  private static final int METHODID_DEPARTMENT_UPDATE = 2;
  private static final int METHODID_DEPARTMENT_DELETE = 3;
  private static final int METHODID_DEPARTMENT_DETAIL = 4;
  private static final int METHODID_DEPARTMENT_STATUS = 5;
  private static final int METHODID_DEPARTMENT_ATTRIBUTES_LIST = 6;
  private static final int METHODID_DEPARTMENT_ATTRIBUTES_GET_DEPARTMENT = 7;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DepartmentServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DepartmentServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DEPARTMENT_LIST:
          serviceImpl.departmentList((apollo.department.DepartmentClass.DepartmentListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentListResponse>) responseObserver);
          break;
        case METHODID_DEPARTMENT_ADD:
          serviceImpl.departmentAdd((apollo.department.DepartmentClass.DepartmentAddRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DEPARTMENT_UPDATE:
          serviceImpl.departmentUpdate((apollo.department.DepartmentClass.DepartmentUpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DEPARTMENT_DELETE:
          serviceImpl.departmentDelete((apollo.department.DepartmentClass.DepartmentDeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DEPARTMENT_DETAIL:
          serviceImpl.departmentDetail((apollo.department.DepartmentClass.DepartmentDetailRequest) request,
              (io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentItem>) responseObserver);
          break;
        case METHODID_DEPARTMENT_STATUS:
          serviceImpl.departmentStatus((apollo.department.DepartmentClass.DepartmentStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DEPARTMENT_ATTRIBUTES_LIST:
          serviceImpl.departmentAttributesList((com.google.protobuf.Empty) request,
              (io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentAttributesListResponse>) responseObserver);
          break;
        case METHODID_DEPARTMENT_ATTRIBUTES_GET_DEPARTMENT:
          serviceImpl.departmentAttributesGetDepartment((apollo.department.DepartmentClass.DepartmentAttributesGetDepartmentRequest) request,
              (io.grpc.stub.StreamObserver<apollo.department.DepartmentClass.DepartmentListResponse>) responseObserver);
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

  private static abstract class DepartmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DepartmentServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.department.DepartmentClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DepartmentService");
    }
  }

  private static final class DepartmentServiceFileDescriptorSupplier
      extends DepartmentServiceBaseDescriptorSupplier {
    DepartmentServiceFileDescriptorSupplier() {}
  }

  private static final class DepartmentServiceMethodDescriptorSupplier
      extends DepartmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DepartmentServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DepartmentServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DepartmentServiceFileDescriptorSupplier())
              .addMethod(getDepartmentListMethod())
              .addMethod(getDepartmentAddMethod())
              .addMethod(getDepartmentUpdateMethod())
              .addMethod(getDepartmentDeleteMethod())
              .addMethod(getDepartmentDetailMethod())
              .addMethod(getDepartmentStatusMethod())
              .addMethod(getDepartmentAttributesListMethod())
              .addMethod(getDepartmentAttributesGetDepartmentMethod())
              .build();
        }
      }
    }
    return result;
  }
}
