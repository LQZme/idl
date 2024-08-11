package apollo.doctor_schedule;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/doctor_schedule/doctor_schedule.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DoctorScheduleServiceGrpc {

  private DoctorScheduleServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.doctor_schedule.DoctorScheduleService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse> getScheduleListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ScheduleList",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest.class,
      responseType = apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse> getScheduleListMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest, apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse> getScheduleListMethod;
    if ((getScheduleListMethod = DoctorScheduleServiceGrpc.getScheduleListMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getScheduleListMethod = DoctorScheduleServiceGrpc.getScheduleListMethod) == null) {
          DoctorScheduleServiceGrpc.getScheduleListMethod = getScheduleListMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest, apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ScheduleList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("ScheduleList"))
              .build();
        }
      }
    }
    return getScheduleListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse> getDoctorListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DoctorList",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest.class,
      responseType = apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse> getDoctorListMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest, apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse> getDoctorListMethod;
    if ((getDoctorListMethod = DoctorScheduleServiceGrpc.getDoctorListMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getDoctorListMethod = DoctorScheduleServiceGrpc.getDoctorListMethod) == null) {
          DoctorScheduleServiceGrpc.getDoctorListMethod = getDoctorListMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest, apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DoctorList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("DoctorList"))
              .build();
        }
      }
    }
    return getDoctorListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = DoctorScheduleServiceGrpc.getCreateMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getCreateMethod = DoctorScheduleServiceGrpc.getCreateMethod) == null) {
          DoctorScheduleServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest,
      com.google.protobuf.Empty> getUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Update",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest,
      com.google.protobuf.Empty> getUpdateMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest, com.google.protobuf.Empty> getUpdateMethod;
    if ((getUpdateMethod = DoctorScheduleServiceGrpc.getUpdateMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getUpdateMethod = DoctorScheduleServiceGrpc.getUpdateMethod) == null) {
          DoctorScheduleServiceGrpc.getUpdateMethod = getUpdateMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Update"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("Update"))
              .build();
        }
      }
    }
    return getUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest,
      com.google.protobuf.Empty> getDirectStopDiagnosisMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DirectStopDiagnosis",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest,
      com.google.protobuf.Empty> getDirectStopDiagnosisMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest, com.google.protobuf.Empty> getDirectStopDiagnosisMethod;
    if ((getDirectStopDiagnosisMethod = DoctorScheduleServiceGrpc.getDirectStopDiagnosisMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getDirectStopDiagnosisMethod = DoctorScheduleServiceGrpc.getDirectStopDiagnosisMethod) == null) {
          DoctorScheduleServiceGrpc.getDirectStopDiagnosisMethod = getDirectStopDiagnosisMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DirectStopDiagnosis"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("DirectStopDiagnosis"))
              .build();
        }
      }
    }
    return getDirectStopDiagnosisMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse> getDashboardListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DashboardList",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest.class,
      responseType = apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse> getDashboardListMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest, apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse> getDashboardListMethod;
    if ((getDashboardListMethod = DoctorScheduleServiceGrpc.getDashboardListMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getDashboardListMethod = DoctorScheduleServiceGrpc.getDashboardListMethod) == null) {
          DoctorScheduleServiceGrpc.getDashboardListMethod = getDashboardListMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest, apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DashboardList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("DashboardList"))
              .build();
        }
      }
    }
    return getDashboardListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse> getAppointmentListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AppointmentList",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest.class,
      responseType = apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse> getAppointmentListMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest, apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse> getAppointmentListMethod;
    if ((getAppointmentListMethod = DoctorScheduleServiceGrpc.getAppointmentListMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getAppointmentListMethod = DoctorScheduleServiceGrpc.getAppointmentListMethod) == null) {
          DoctorScheduleServiceGrpc.getAppointmentListMethod = getAppointmentListMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest, apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AppointmentList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("AppointmentList"))
              .build();
        }
      }
    }
    return getAppointmentListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse> getRangeAppointmentListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RangeAppointmentList",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest.class,
      responseType = apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse> getRangeAppointmentListMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest, apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse> getRangeAppointmentListMethod;
    if ((getRangeAppointmentListMethod = DoctorScheduleServiceGrpc.getRangeAppointmentListMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getRangeAppointmentListMethod = DoctorScheduleServiceGrpc.getRangeAppointmentListMethod) == null) {
          DoctorScheduleServiceGrpc.getRangeAppointmentListMethod = getRangeAppointmentListMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest, apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RangeAppointmentList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("RangeAppointmentList"))
              .build();
        }
      }
    }
    return getRangeAppointmentListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse> getRoomQuoteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RoomQuote",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest.class,
      responseType = apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse> getRoomQuoteMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest, apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse> getRoomQuoteMethod;
    if ((getRoomQuoteMethod = DoctorScheduleServiceGrpc.getRoomQuoteMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getRoomQuoteMethod = DoctorScheduleServiceGrpc.getRoomQuoteMethod) == null) {
          DoctorScheduleServiceGrpc.getRoomQuoteMethod = getRoomQuoteMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest, apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RoomQuote"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("RoomQuote"))
              .build();
        }
      }
    }
    return getRoomQuoteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Delete",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest,
      com.google.protobuf.Empty> getDeleteMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest, com.google.protobuf.Empty> getDeleteMethod;
    if ((getDeleteMethod = DoctorScheduleServiceGrpc.getDeleteMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getDeleteMethod = DoctorScheduleServiceGrpc.getDeleteMethod) == null) {
          DoctorScheduleServiceGrpc.getDeleteMethod = getDeleteMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Delete"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("Delete"))
              .build();
        }
      }
    }
    return getDeleteMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse> getClassUsageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ClassUsage",
      requestType = apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest.class,
      responseType = apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest,
      apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse> getClassUsageMethod() {
    io.grpc.MethodDescriptor<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest, apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse> getClassUsageMethod;
    if ((getClassUsageMethod = DoctorScheduleServiceGrpc.getClassUsageMethod) == null) {
      synchronized (DoctorScheduleServiceGrpc.class) {
        if ((getClassUsageMethod = DoctorScheduleServiceGrpc.getClassUsageMethod) == null) {
          DoctorScheduleServiceGrpc.getClassUsageMethod = getClassUsageMethod =
              io.grpc.MethodDescriptor.<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest, apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ClassUsage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DoctorScheduleServiceMethodDescriptorSupplier("ClassUsage"))
              .build();
        }
      }
    }
    return getClassUsageMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DoctorScheduleServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DoctorScheduleServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DoctorScheduleServiceStub>() {
        @java.lang.Override
        public DoctorScheduleServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DoctorScheduleServiceStub(channel, callOptions);
        }
      };
    return DoctorScheduleServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DoctorScheduleServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DoctorScheduleServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DoctorScheduleServiceBlockingStub>() {
        @java.lang.Override
        public DoctorScheduleServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DoctorScheduleServiceBlockingStub(channel, callOptions);
        }
      };
    return DoctorScheduleServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DoctorScheduleServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DoctorScheduleServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DoctorScheduleServiceFutureStub>() {
        @java.lang.Override
        public DoctorScheduleServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DoctorScheduleServiceFutureStub(channel, callOptions);
        }
      };
    return DoctorScheduleServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class DoctorScheduleServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public void scheduleList(apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getScheduleListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 医生列表
     * </pre>
     */
    public void doctorList(apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDoctorListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public void create(apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改排班
     * </pre>
     */
    public void update(apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 直接停诊
     * </pre>
     */
    public void directStopDiagnosis(apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDirectStopDiagnosisMethod(), responseObserver);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public void dashboardList(apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDashboardListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public void appointmentList(apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAppointmentListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 时间段预约排班信息
     * </pre>
     */
    public void rangeAppointmentList(apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRangeAppointmentListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 诊室是否被引用
     * </pre>
     */
    public void roomQuote(apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRoomQuoteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 删除排班
     * </pre>
     */
    public void delete(apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取班次使用情况(传了id则排除此排班的)
     * </pre>
     */
    public void classUsage(apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getClassUsageMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getScheduleListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest,
                apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse>(
                  this, METHODID_SCHEDULE_LIST)))
          .addMethod(
            getDoctorListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest,
                apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse>(
                  this, METHODID_DOCTOR_LIST)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE)))
          .addMethod(
            getDirectStopDiagnosisMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DIRECT_STOP_DIAGNOSIS)))
          .addMethod(
            getDashboardListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest,
                apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse>(
                  this, METHODID_DASHBOARD_LIST)))
          .addMethod(
            getAppointmentListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest,
                apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse>(
                  this, METHODID_APPOINTMENT_LIST)))
          .addMethod(
            getRangeAppointmentListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest,
                apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse>(
                  this, METHODID_RANGE_APPOINTMENT_LIST)))
          .addMethod(
            getRoomQuoteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest,
                apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse>(
                  this, METHODID_ROOM_QUOTE)))
          .addMethod(
            getDeleteMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE)))
          .addMethod(
            getClassUsageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest,
                apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse>(
                  this, METHODID_CLASS_USAGE)))
          .build();
    }
  }

  /**
   */
  public static final class DoctorScheduleServiceStub extends io.grpc.stub.AbstractAsyncStub<DoctorScheduleServiceStub> {
    private DoctorScheduleServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoctorScheduleServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DoctorScheduleServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public void scheduleList(apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getScheduleListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 医生列表
     * </pre>
     */
    public void doctorList(apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDoctorListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public void create(apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改排班
     * </pre>
     */
    public void update(apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 直接停诊
     * </pre>
     */
    public void directStopDiagnosis(apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDirectStopDiagnosisMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public void dashboardList(apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDashboardListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public void appointmentList(apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAppointmentListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 时间段预约排班信息
     * </pre>
     */
    public void rangeAppointmentList(apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRangeAppointmentListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 诊室是否被引用
     * </pre>
     */
    public void roomQuote(apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRoomQuoteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 删除排班
     * </pre>
     */
    public void delete(apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取班次使用情况(传了id则排除此排班的)
     * </pre>
     */
    public void classUsage(apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest request,
        io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getClassUsageMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class DoctorScheduleServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<DoctorScheduleServiceBlockingStub> {
    private DoctorScheduleServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoctorScheduleServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DoctorScheduleServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse scheduleList(apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getScheduleListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 医生列表
     * </pre>
     */
    public apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse doctorList(apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDoctorListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public com.google.protobuf.Empty create(apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改排班
     * </pre>
     */
    public com.google.protobuf.Empty update(apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 直接停诊
     * </pre>
     */
    public com.google.protobuf.Empty directStopDiagnosis(apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDirectStopDiagnosisMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse dashboardList(apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDashboardListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse appointmentList(apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAppointmentListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 时间段预约排班信息
     * </pre>
     */
    public apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse rangeAppointmentList(apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRangeAppointmentListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 诊室是否被引用
     * </pre>
     */
    public apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse roomQuote(apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRoomQuoteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 删除排班
     * </pre>
     */
    public com.google.protobuf.Empty delete(apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取班次使用情况(传了id则排除此排班的)
     * </pre>
     */
    public apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse classUsage(apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getClassUsageMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class DoctorScheduleServiceFutureStub extends io.grpc.stub.AbstractFutureStub<DoctorScheduleServiceFutureStub> {
    private DoctorScheduleServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DoctorScheduleServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DoctorScheduleServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 排班列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse> scheduleList(
        apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getScheduleListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 医生列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse> doctorList(
        apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDoctorListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 创建排班
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改排班
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> update(
        apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 直接停诊
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> directStopDiagnosis(
        apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDirectStopDiagnosisMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 看板列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse> dashboardList(
        apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDashboardListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 预约-排班信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse> appointmentList(
        apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAppointmentListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 时间段预约排班信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse> rangeAppointmentList(
        apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRangeAppointmentListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 诊室是否被引用
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse> roomQuote(
        apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRoomQuoteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 删除排班
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> delete(
        apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取班次使用情况(传了id则排除此排班的)
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse> classUsage(
        apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getClassUsageMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SCHEDULE_LIST = 0;
  private static final int METHODID_DOCTOR_LIST = 1;
  private static final int METHODID_CREATE = 2;
  private static final int METHODID_UPDATE = 3;
  private static final int METHODID_DIRECT_STOP_DIAGNOSIS = 4;
  private static final int METHODID_DASHBOARD_LIST = 5;
  private static final int METHODID_APPOINTMENT_LIST = 6;
  private static final int METHODID_RANGE_APPOINTMENT_LIST = 7;
  private static final int METHODID_ROOM_QUOTE = 8;
  private static final int METHODID_DELETE = 9;
  private static final int METHODID_CLASS_USAGE = 10;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final DoctorScheduleServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(DoctorScheduleServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SCHEDULE_LIST:
          serviceImpl.scheduleList((apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.ScheduleListResponse>) responseObserver);
          break;
        case METHODID_DOCTOR_LIST:
          serviceImpl.doctorList((apollo.doctor_schedule.DoctorSchedulingClass.DoctorListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.DoctorListResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((apollo.doctor_schedule.DoctorSchedulingClass.CreateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE:
          serviceImpl.update((apollo.doctor_schedule.DoctorSchedulingClass.UpdateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DIRECT_STOP_DIAGNOSIS:
          serviceImpl.directStopDiagnosis((apollo.doctor_schedule.DoctorSchedulingClass.DirectStopDiagnosisRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DASHBOARD_LIST:
          serviceImpl.dashboardList((apollo.doctor_schedule.DoctorSchedulingClass.DashboardListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.DashboardListResponse>) responseObserver);
          break;
        case METHODID_APPOINTMENT_LIST:
          serviceImpl.appointmentList((apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.AppointmentListResponse>) responseObserver);
          break;
        case METHODID_RANGE_APPOINTMENT_LIST:
          serviceImpl.rangeAppointmentList((apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.RangeAppointmentListResponse>) responseObserver);
          break;
        case METHODID_ROOM_QUOTE:
          serviceImpl.roomQuote((apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.RoomQuoteResponse>) responseObserver);
          break;
        case METHODID_DELETE:
          serviceImpl.delete((apollo.doctor_schedule.DoctorSchedulingClass.DeleteRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CLASS_USAGE:
          serviceImpl.classUsage((apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageRequest) request,
              (io.grpc.stub.StreamObserver<apollo.doctor_schedule.DoctorSchedulingClass.ClassUsageResponse>) responseObserver);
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

  private static abstract class DoctorScheduleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DoctorScheduleServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.doctor_schedule.DoctorSchedulingClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DoctorScheduleService");
    }
  }

  private static final class DoctorScheduleServiceFileDescriptorSupplier
      extends DoctorScheduleServiceBaseDescriptorSupplier {
    DoctorScheduleServiceFileDescriptorSupplier() {}
  }

  private static final class DoctorScheduleServiceMethodDescriptorSupplier
      extends DoctorScheduleServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    DoctorScheduleServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (DoctorScheduleServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DoctorScheduleServiceFileDescriptorSupplier())
              .addMethod(getScheduleListMethod())
              .addMethod(getDoctorListMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateMethod())
              .addMethod(getDirectStopDiagnosisMethod())
              .addMethod(getDashboardListMethod())
              .addMethod(getAppointmentListMethod())
              .addMethod(getRangeAppointmentListMethod())
              .addMethod(getRoomQuoteMethod())
              .addMethod(getDeleteMethod())
              .addMethod(getClassUsageMethod())
              .build();
        }
      }
    }
    return result;
  }
}
