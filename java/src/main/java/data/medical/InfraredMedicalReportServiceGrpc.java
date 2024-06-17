package data.medical;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: data/TInfraredMedicalReport.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InfraredMedicalReportServiceGrpc {

  private InfraredMedicalReportServiceGrpc() {}

  public static final String SERVICE_NAME = "data.medical.InfraredMedicalReportService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetRequest,
      data.medical.InfraredMedicalReportClass.GetResponse> getGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Get",
      requestType = data.medical.InfraredMedicalReportClass.GetRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetRequest,
      data.medical.InfraredMedicalReportClass.GetResponse> getGetMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetRequest, data.medical.InfraredMedicalReportClass.GetResponse> getGetMethod;
    if ((getGetMethod = InfraredMedicalReportServiceGrpc.getGetMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getGetMethod = InfraredMedicalReportServiceGrpc.getGetMethod) == null) {
          InfraredMedicalReportServiceGrpc.getGetMethod = getGetMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetRequest, data.medical.InfraredMedicalReportClass.GetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Get"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("Get"))
              .build();
        }
      }
    }
    return getGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetOneRequest,
      data.medical.InfraredMedicalReportClass.GetOneResponse> getGetOneMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetOne",
      requestType = data.medical.InfraredMedicalReportClass.GetOneRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetOneResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetOneRequest,
      data.medical.InfraredMedicalReportClass.GetOneResponse> getGetOneMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetOneRequest, data.medical.InfraredMedicalReportClass.GetOneResponse> getGetOneMethod;
    if ((getGetOneMethod = InfraredMedicalReportServiceGrpc.getGetOneMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getGetOneMethod = InfraredMedicalReportServiceGrpc.getGetOneMethod) == null) {
          InfraredMedicalReportServiceGrpc.getGetOneMethod = getGetOneMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetOneRequest, data.medical.InfraredMedicalReportClass.GetOneResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetOne"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetOneRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetOneResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("GetOne"))
              .build();
        }
      }
    }
    return getGetOneMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest,
      data.medical.InfraredMedicalReportClass.GetListResponse> getGetListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetList",
      requestType = data.medical.InfraredMedicalReportClass.GetListRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest,
      data.medical.InfraredMedicalReportClass.GetListResponse> getGetListMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetListRequest, data.medical.InfraredMedicalReportClass.GetListResponse> getGetListMethod;
    if ((getGetListMethod = InfraredMedicalReportServiceGrpc.getGetListMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getGetListMethod = InfraredMedicalReportServiceGrpc.getGetListMethod) == null) {
          InfraredMedicalReportServiceGrpc.getGetListMethod = getGetListMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetListRequest, data.medical.InfraredMedicalReportClass.GetListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("GetList"))
              .build();
        }
      }
    }
    return getGetListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetSimpleListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetSimpleListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSimpleList",
      requestType = data.medical.InfraredMedicalReportClass.GetSimpleListRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetSimpleListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetSimpleListRequest,
      data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetSimpleListMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetSimpleListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getGetSimpleListMethod;
    if ((getGetSimpleListMethod = InfraredMedicalReportServiceGrpc.getGetSimpleListMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getGetSimpleListMethod = InfraredMedicalReportServiceGrpc.getGetSimpleListMethod) == null) {
          InfraredMedicalReportServiceGrpc.getGetSimpleListMethod = getGetSimpleListMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetSimpleListRequest, data.medical.InfraredMedicalReportClass.GetSimpleListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSimpleList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetSimpleListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetSimpleListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("GetSimpleList"))
              .build();
        }
      }
    }
    return getGetSimpleListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      data.medical.InfraredMedicalReportClass.GetDetailResponse> getGetDetailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDetail",
      requestType = data.medical.InfraredMedicalReportClass.GetDetailRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.GetDetailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest,
      data.medical.InfraredMedicalReportClass.GetDetailResponse> getGetDetailMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.GetDetailRequest, data.medical.InfraredMedicalReportClass.GetDetailResponse> getGetDetailMethod;
    if ((getGetDetailMethod = InfraredMedicalReportServiceGrpc.getGetDetailMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getGetDetailMethod = InfraredMedicalReportServiceGrpc.getGetDetailMethod) == null) {
          InfraredMedicalReportServiceGrpc.getGetDetailMethod = getGetDetailMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.GetDetailRequest, data.medical.InfraredMedicalReportClass.GetDetailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDetail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetDetailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.GetDetailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("GetDetail"))
              .build();
        }
      }
    }
    return getGetDetailMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      responseType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getCreateMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getCreateMethod;
    if ((getCreateMethod = InfraredMedicalReportServiceGrpc.getCreateMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getCreateMethod = InfraredMedicalReportServiceGrpc.getCreateMethod) == null) {
          InfraredMedicalReportServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      responseType = data.medical.InfraredMedicalReportClass.InfraredMedicalReport.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
      data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getUpdateMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport> getUpdateMethod;
    if ((getUpdateMethod = InfraredMedicalReportServiceGrpc.getUpdateMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getUpdateMethod = InfraredMedicalReportServiceGrpc.getUpdateMethod) == null) {
          InfraredMedicalReportServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.InfraredMedicalReport, data.medical.InfraredMedicalReportClass.InfraredMedicalReport>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.InfraredMedicalReport.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest,
      data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse> getUpdateReportStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateReportStatus",
      requestType = data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest,
      data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse> getUpdateReportStatusMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest, data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse> getUpdateReportStatusMethod;
    if ((getUpdateReportStatusMethod = InfraredMedicalReportServiceGrpc.getUpdateReportStatusMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getUpdateReportStatusMethod = InfraredMedicalReportServiceGrpc.getUpdateReportStatusMethod) == null) {
          InfraredMedicalReportServiceGrpc.getUpdateReportStatusMethod = getUpdateReportStatusMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest, data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateReportStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("UpdateReportStatus"))
              .build();
        }
      }
    }
    return getUpdateReportStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.DeleteReportRequest,
      data.medical.InfraredMedicalReportClass.DeleteReportResponse> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = data.medical.InfraredMedicalReportClass.DeleteReportRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.DeleteReportResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.DeleteReportRequest,
      data.medical.InfraredMedicalReportClass.DeleteReportResponse> getDeleteMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.DeleteReportRequest, data.medical.InfraredMedicalReportClass.DeleteReportResponse> getDeleteMethod;
    if ((getDeleteMethod = InfraredMedicalReportServiceGrpc.getDeleteMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getDeleteMethod = InfraredMedicalReportServiceGrpc.getDeleteMethod) == null) {
          InfraredMedicalReportServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.DeleteReportRequest, data.medical.InfraredMedicalReportClass.DeleteReportResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.DeleteReportRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.DeleteReportResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.UpdateReportFailRequest,
      data.medical.InfraredMedicalReportClass.UpdateReportFailResponse> getUpdateReportFailMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateReportFail",
      requestType = data.medical.InfraredMedicalReportClass.UpdateReportFailRequest.class,
      responseType = data.medical.InfraredMedicalReportClass.UpdateReportFailResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.UpdateReportFailRequest,
      data.medical.InfraredMedicalReportClass.UpdateReportFailResponse> getUpdateReportFailMethod() {
    io.grpc.MethodDescriptor<data.medical.InfraredMedicalReportClass.UpdateReportFailRequest, data.medical.InfraredMedicalReportClass.UpdateReportFailResponse> getUpdateReportFailMethod;
    if ((getUpdateReportFailMethod = InfraredMedicalReportServiceGrpc.getUpdateReportFailMethod) == null) {
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        if ((getUpdateReportFailMethod = InfraredMedicalReportServiceGrpc.getUpdateReportFailMethod) == null) {
          InfraredMedicalReportServiceGrpc.getUpdateReportFailMethod = getUpdateReportFailMethod =
              io.grpc.MethodDescriptor.<data.medical.InfraredMedicalReportClass.UpdateReportFailRequest, data.medical.InfraredMedicalReportClass.UpdateReportFailResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateReportFail"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.UpdateReportFailRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.InfraredMedicalReportClass.UpdateReportFailResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InfraredMedicalReportServiceMethodDescriptorSupplier("UpdateReportFail"))
              .build();
        }
      }
    }
    return getUpdateReportFailMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InfraredMedicalReportServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceStub>() {
        @java.lang.Override
        public InfraredMedicalReportServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredMedicalReportServiceStub(channel, callOptions);
        }
      };
    return InfraredMedicalReportServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InfraredMedicalReportServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceBlockingStub>() {
        @java.lang.Override
        public InfraredMedicalReportServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredMedicalReportServiceBlockingStub(channel, callOptions);
        }
      };
    return InfraredMedicalReportServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InfraredMedicalReportServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InfraredMedicalReportServiceFutureStub>() {
        @java.lang.Override
        public InfraredMedicalReportServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InfraredMedicalReportServiceFutureStub(channel, callOptions);
        }
      };
    return InfraredMedicalReportServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class InfraredMedicalReportServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public void get(data.medical.InfraredMedicalReportClass.GetRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据报告id及类型获取报告
     * </pre>
     */
    public void getOne(data.medical.InfraredMedicalReportClass.GetOneRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetOneResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetOneMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告
     * </pre>
     */
    public void getList(data.medical.InfraredMedicalReportClass.GetListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public void getSimpleList(data.medical.InfraredMedicalReportClass.GetSimpleListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSimpleListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public void getDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetDetailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDetailMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public void create(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public void update(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 更新报告状态，仅供脑卒中，乳腺报告使用，待评估状态值为：11
     * </pre>
     */
    public void updateReportStatus(data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateReportStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public void delete(data.medical.InfraredMedicalReportClass.DeleteReportRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.DeleteReportResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public void updateReportFail(data.medical.InfraredMedicalReportClass.UpdateReportFailRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.UpdateReportFailResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateReportFailMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetRequest,
                data.medical.InfraredMedicalReportClass.GetResponse>(
                  this, METHODID_GET)))
          .addMethod(
            getGetOneMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetOneRequest,
                data.medical.InfraredMedicalReportClass.GetOneResponse>(
                  this, METHODID_GET_ONE)))
          .addMethod(
            getGetListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetListRequest,
                data.medical.InfraredMedicalReportClass.GetListResponse>(
                  this, METHODID_GET_LIST)))
          .addMethod(
            getGetSimpleListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetSimpleListRequest,
                data.medical.InfraredMedicalReportClass.GetSimpleListResponse>(
                  this, METHODID_GET_SIMPLE_LIST)))
          .addMethod(
            getGetDetailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.GetDetailRequest,
                data.medical.InfraredMedicalReportClass.GetDetailResponse>(
                  this, METHODID_GET_DETAIL)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport,
                data.medical.InfraredMedicalReportClass.InfraredMedicalReport>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getUpdateReportStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest,
                data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse>(
                  this, METHODID_UPDATE_REPORT_STATUS)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.DeleteReportRequest,
                data.medical.InfraredMedicalReportClass.DeleteReportResponse>(
                  this, METHODID_DELETE)))
          .addMethod(
            getUpdateReportFailMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.InfraredMedicalReportClass.UpdateReportFailRequest,
                data.medical.InfraredMedicalReportClass.UpdateReportFailResponse>(
                  this, METHODID_UPDATE_REPORT_FAIL)))
          .build();
    }
  }

  /**
   */
  public static final class InfraredMedicalReportServiceStub extends io.grpc.stub.AbstractAsyncStub<InfraredMedicalReportServiceStub> {
    private InfraredMedicalReportServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredMedicalReportServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredMedicalReportServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public void get(data.medical.InfraredMedicalReportClass.GetRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据报告id及类型获取报告
     * </pre>
     */
    public void getOne(data.medical.InfraredMedicalReportClass.GetOneRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetOneResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetOneMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据报告id获取报告
     * </pre>
     */
    public void getList(data.medical.InfraredMedicalReportClass.GetListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public void getSimpleList(data.medical.InfraredMedicalReportClass.GetSimpleListRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSimpleListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public void getDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetDetailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDetailMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public void create(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public void update(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 更新报告状态，仅供脑卒中，乳腺报告使用，待评估状态值为：11
     * </pre>
     */
    public void updateReportStatus(data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateReportStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public void delete(data.medical.InfraredMedicalReportClass.DeleteReportRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.DeleteReportResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public void updateReportFail(data.medical.InfraredMedicalReportClass.UpdateReportFailRequest request,
        io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.UpdateReportFailResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateReportFailMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class InfraredMedicalReportServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InfraredMedicalReportServiceBlockingStub> {
    private InfraredMedicalReportServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredMedicalReportServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredMedicalReportServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetResponse get(data.medical.InfraredMedicalReportClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据报告id及类型获取报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetOneResponse getOne(data.medical.InfraredMedicalReportClass.GetOneRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetOneMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetListResponse getList(data.medical.InfraredMedicalReportClass.GetListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetSimpleListResponse getSimpleList(data.medical.InfraredMedicalReportClass.GetSimpleListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSimpleListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.GetDetailResponse getDetail(data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDetailMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.InfraredMedicalReport create(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.InfraredMedicalReport update(data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 更新报告状态，仅供脑卒中，乳腺报告使用，待评估状态值为：11
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse updateReportStatus(data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateReportStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.DeleteReportResponse delete(data.medical.InfraredMedicalReportClass.DeleteReportRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public data.medical.InfraredMedicalReportClass.UpdateReportFailResponse updateReportFail(data.medical.InfraredMedicalReportClass.UpdateReportFailRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateReportFailMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class InfraredMedicalReportServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InfraredMedicalReportServiceFutureStub> {
    private InfraredMedicalReportServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InfraredMedicalReportServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InfraredMedicalReportServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 根据check id获取红外医疗报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetResponse> get(
        data.medical.InfraredMedicalReportClass.GetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据报告id及类型获取报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetOneResponse> getOne(
        data.medical.InfraredMedicalReportClass.GetOneRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetOneMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据报告id获取报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetListResponse> getList(
        data.medical.InfraredMedicalReportClass.GetListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetSimpleListResponse> getSimpleList(
        data.medical.InfraredMedicalReportClass.GetSimpleListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSimpleListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据check_id获取报告摘要
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.GetDetailResponse> getDetail(
        data.medical.InfraredMedicalReportClass.GetDetailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDetailMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建红外医疗报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> create(
        data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新红外医疗报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.InfraredMedicalReport> update(
        data.medical.InfraredMedicalReportClass.InfraredMedicalReport request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 更新报告状态，仅供脑卒中，乳腺报告使用，待评估状态值为：11
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse> updateReportStatus(
        data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateReportStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.DeleteReportResponse> delete(
        data.medical.InfraredMedicalReportClass.DeleteReportRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除报告
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.InfraredMedicalReportClass.UpdateReportFailResponse> updateReportFail(
        data.medical.InfraredMedicalReportClass.UpdateReportFailRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateReportFailMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET = 0;
  private static final int METHODID_GET_ONE = 1;
  private static final int METHODID_GET_LIST = 2;
  private static final int METHODID_GET_SIMPLE_LIST = 3;
  private static final int METHODID_GET_DETAIL = 4;
  private static final int METHODID_CREATE = 5;
  private static final int METHODID_UPDATE = 6;
  private static final int METHODID_UPDATE_REPORT_STATUS = 7;
  private static final int METHODID_DELETE = 8;
  private static final int METHODID_UPDATE_REPORT_FAIL = 9;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InfraredMedicalReportServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InfraredMedicalReportServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET:
          serviceImpl.get((data.medical.InfraredMedicalReportClass.GetRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetResponse>) responseObserver);
          break;
        case METHODID_GET_ONE:
          serviceImpl.getOne((data.medical.InfraredMedicalReportClass.GetOneRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetOneResponse>) responseObserver);
          break;
        case METHODID_GET_LIST:
          serviceImpl.getList((data.medical.InfraredMedicalReportClass.GetListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetListResponse>) responseObserver);
          break;
        case METHODID_GET_SIMPLE_LIST:
          serviceImpl.getSimpleList((data.medical.InfraredMedicalReportClass.GetSimpleListRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetSimpleListResponse>) responseObserver);
          break;
        case METHODID_GET_DETAIL:
          serviceImpl.getDetail((data.medical.InfraredMedicalReportClass.GetDetailRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.GetDetailResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((data.medical.InfraredMedicalReportClass.InfraredMedicalReport) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((data.medical.InfraredMedicalReportClass.InfraredMedicalReport) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.InfraredMedicalReport>) responseObserver);
          break;
        case METHODID_UPDATE_REPORT_STATUS:
          serviceImpl.updateReportStatus((data.medical.InfraredMedicalReportClass.UpdateReportStatusRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.UpdateReportStatusResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((data.medical.InfraredMedicalReportClass.DeleteReportRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.DeleteReportResponse>) responseObserver);
          break;
        case METHODID_UPDATE_REPORT_FAIL:
          serviceImpl.updateReportFail((data.medical.InfraredMedicalReportClass.UpdateReportFailRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.InfraredMedicalReportClass.UpdateReportFailResponse>) responseObserver);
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

  private static abstract class InfraredMedicalReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InfraredMedicalReportServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return data.medical.InfraredMedicalReportClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InfraredMedicalReportService");
    }
  }

  private static final class InfraredMedicalReportServiceFileDescriptorSupplier
      extends InfraredMedicalReportServiceBaseDescriptorSupplier {
    InfraredMedicalReportServiceFileDescriptorSupplier() {}
  }

  private static final class InfraredMedicalReportServiceMethodDescriptorSupplier
      extends InfraredMedicalReportServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InfraredMedicalReportServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InfraredMedicalReportServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InfraredMedicalReportServiceFileDescriptorSupplier())
              .addMethod(getGetMethod())
              .addMethod(getGetOneMethod())
              .addMethod(getGetListMethod())
              .addMethod(getGetSimpleListMethod())
              .addMethod(getGetDetailMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getUpdateReportStatusMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getUpdateReportFailMethod())
              .build();
        }
      }
    }
    return result;
  }
}
