package zeus.appointment_check_in;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/appointment_check_in/appointment_check_in.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AppointmentCheckInServiceGrpc {

  private AppointmentCheckInServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.appointment_check_in.AppointmentCheckInService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "List",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListMethod;
    if ((getListMethod = AppointmentCheckInServiceGrpc.getListMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getListMethod = AppointmentCheckInServiceGrpc.getListMethod) == null) {
          AppointmentCheckInServiceGrpc.getListMethod = getListMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "List"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("List"))
              .build();
        }
      }
    }
    return getListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListOwnMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListOwn",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListOwnMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getListOwnMethod;
    if ((getListOwnMethod = AppointmentCheckInServiceGrpc.getListOwnMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getListOwnMethod = AppointmentCheckInServiceGrpc.getListOwnMethod) == null) {
          AppointmentCheckInServiceGrpc.getListOwnMethod = getListOwnMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListOwn"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("ListOwn"))
              .build();
        }
      }
    }
    return getListOwnMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentDirectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsAppointmentDirect",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentDirectMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentDirectMethod;
    if ((getIsAppointmentDirectMethod = AppointmentCheckInServiceGrpc.getIsAppointmentDirectMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getIsAppointmentDirectMethod = AppointmentCheckInServiceGrpc.getIsAppointmentDirectMethod) == null) {
          AppointmentCheckInServiceGrpc.getIsAppointmentDirectMethod = getIsAppointmentDirectMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsAppointmentDirect"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("IsAppointmentDirect"))
              .build();
        }
      }
    }
    return getIsAppointmentDirectMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentSchedulingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IsAppointmentScheduling",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentSchedulingMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getIsAppointmentSchedulingMethod;
    if ((getIsAppointmentSchedulingMethod = AppointmentCheckInServiceGrpc.getIsAppointmentSchedulingMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getIsAppointmentSchedulingMethod = AppointmentCheckInServiceGrpc.getIsAppointmentSchedulingMethod) == null) {
          AppointmentCheckInServiceGrpc.getIsAppointmentSchedulingMethod = getIsAppointmentSchedulingMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IsAppointmentScheduling"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("IsAppointmentScheduling"))
              .build();
        }
      }
    }
    return getIsAppointmentSchedulingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> getRemainingTicketsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RemainingTickets",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> getRemainingTicketsMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> getRemainingTicketsMethod;
    if ((getRemainingTicketsMethod = AppointmentCheckInServiceGrpc.getRemainingTicketsMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getRemainingTicketsMethod = AppointmentCheckInServiceGrpc.getRemainingTicketsMethod) == null) {
          AppointmentCheckInServiceGrpc.getRemainingTicketsMethod = getRemainingTicketsMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemainingTickets"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("RemainingTickets"))
              .build();
        }
      }
    }
    return getRemainingTicketsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getGetByDoctorMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetByDoctor",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getGetByDoctorMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getGetByDoctorMethod;
    if ((getGetByDoctorMethod = AppointmentCheckInServiceGrpc.getGetByDoctorMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getGetByDoctorMethod = AppointmentCheckInServiceGrpc.getGetByDoctorMethod) == null) {
          AppointmentCheckInServiceGrpc.getGetByDoctorMethod = getGetByDoctorMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetByDoctor"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("GetByDoctor"))
              .build();
        }
      }
    }
    return getGetByDoctorMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse> getGetTicketByRangeDateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetTicketByRangeDate",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse> getGetTicketByRangeDateMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse> getGetTicketByRangeDateMethod;
    if ((getGetTicketByRangeDateMethod = AppointmentCheckInServiceGrpc.getGetTicketByRangeDateMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getGetTicketByRangeDateMethod = AppointmentCheckInServiceGrpc.getGetTicketByRangeDateMethod) == null) {
          AppointmentCheckInServiceGrpc.getGetTicketByRangeDateMethod = getGetTicketByRangeDateMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTicketByRangeDate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("GetTicketByRangeDate"))
              .build();
        }
      }
    }
    return getGetTicketByRangeDateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse> getGetPatientInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPatientInfo",
      requestType = data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse> getGetPatientInfoMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse> getGetPatientInfoMethod;
    if ((getGetPatientInfoMethod = AppointmentCheckInServiceGrpc.getGetPatientInfoMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getGetPatientInfoMethod = AppointmentCheckInServiceGrpc.getGetPatientInfoMethod) == null) {
          AppointmentCheckInServiceGrpc.getGetPatientInfoMethod = getGetPatientInfoMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPatientInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("GetPatientInfo"))
              .build();
        }
      }
    }
    return getGetPatientInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Create",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest,
      com.google.protobuf.Empty> getCreateMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest, com.google.protobuf.Empty> getCreateMethod;
    if ((getCreateMethod = AppointmentCheckInServiceGrpc.getCreateMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getCreateMethod = AppointmentCheckInServiceGrpc.getCreateMethod) == null) {
          AppointmentCheckInServiceGrpc.getCreateMethod = getCreateMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Create"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("Create"))
              .build();
        }
      }
    }
    return getCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getUpdateStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateStatus",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest.class,
      responseType = zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest,
      zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getUpdateStatusMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getUpdateStatusMethod;
    if ((getUpdateStatusMethod = AppointmentCheckInServiceGrpc.getUpdateStatusMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getUpdateStatusMethod = AppointmentCheckInServiceGrpc.getUpdateStatusMethod) == null) {
          AppointmentCheckInServiceGrpc.getUpdateStatusMethod = getUpdateStatusMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest, zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("UpdateStatus"))
              .build();
        }
      }
    }
    return getUpdateStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest,
      com.google.protobuf.Empty> getUpdateRoomOrStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRoomOrStatus",
      requestType = zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest,
      com.google.protobuf.Empty> getUpdateRoomOrStatusMethod() {
    io.grpc.MethodDescriptor<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest, com.google.protobuf.Empty> getUpdateRoomOrStatusMethod;
    if ((getUpdateRoomOrStatusMethod = AppointmentCheckInServiceGrpc.getUpdateRoomOrStatusMethod) == null) {
      synchronized (AppointmentCheckInServiceGrpc.class) {
        if ((getUpdateRoomOrStatusMethod = AppointmentCheckInServiceGrpc.getUpdateRoomOrStatusMethod) == null) {
          AppointmentCheckInServiceGrpc.getUpdateRoomOrStatusMethod = getUpdateRoomOrStatusMethod =
              io.grpc.MethodDescriptor.<zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRoomOrStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new AppointmentCheckInServiceMethodDescriptorSupplier("UpdateRoomOrStatus"))
              .build();
        }
      }
    }
    return getUpdateRoomOrStatusMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AppointmentCheckInServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceStub>() {
        @java.lang.Override
        public AppointmentCheckInServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AppointmentCheckInServiceStub(channel, callOptions);
        }
      };
    return AppointmentCheckInServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AppointmentCheckInServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceBlockingStub>() {
        @java.lang.Override
        public AppointmentCheckInServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AppointmentCheckInServiceBlockingStub(channel, callOptions);
        }
      };
    return AppointmentCheckInServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AppointmentCheckInServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AppointmentCheckInServiceFutureStub>() {
        @java.lang.Override
        public AppointmentCheckInServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AppointmentCheckInServiceFutureStub(channel, callOptions);
        }
      };
    return AppointmentCheckInServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class AppointmentCheckInServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public void list(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListMethod(), responseObserver);
    }

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public void listOwn(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListOwnMethod(), responseObserver);
    }

    /**
     * <pre>
     * 是否被预约（直接停诊）
     * </pre>
     */
    public void isAppointmentDirect(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsAppointmentDirectMethod(), responseObserver);
    }

    /**
     * <pre>
     * 是否被预约（修改班次时停诊）
     * </pre>
     */
    public void isAppointmentScheduling(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIsAppointmentSchedulingMethod(), responseObserver);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public void remainingTickets(zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemainingTicketsMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据医生返回医生名下的预约信息
     * </pre>
     */
    public void getByDoctor(zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetByDoctorMethod(), responseObserver);
    }

    /**
     * <pre>
     * 根据范围日期返回已预约的总数
     * </pre>
     */
    public void getTicketByRangeDate(zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTicketByRangeDateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 患者档案信息
     * </pre>
     */
    public void getPatientInfo(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPatientInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public void create(zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public void updateStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateStatusMethod(), responseObserver);
    }

    /**
     * <pre>
     * 修改诊室或诊室的状态
     * </pre>
     */
    public void updateRoomOrStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRoomOrStatusMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_LIST)))
          .addMethod(
            getListOwnMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_LIST_OWN)))
          .addMethod(
            getIsAppointmentDirectMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_IS_APPOINTMENT_DIRECT)))
          .addMethod(
            getIsAppointmentSchedulingMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_IS_APPOINTMENT_SCHEDULING)))
          .addMethod(
            getRemainingTicketsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse>(
                  this, METHODID_REMAINING_TICKETS)))
          .addMethod(
            getGetByDoctorMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_GET_BY_DOCTOR)))
          .addMethod(
            getGetTicketByRangeDateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse>(
                  this, METHODID_GET_TICKET_BY_RANGE_DATE)))
          .addMethod(
            getGetPatientInfoMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse>(
                  this, METHODID_GET_PATIENT_INFO)))
          .addMethod(
            getCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE)))
          .addMethod(
            getUpdateStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest,
                zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>(
                  this, METHODID_UPDATE_STATUS)))
          .addMethod(
            getUpdateRoomOrStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_ROOM_OR_STATUS)))
          .build();
    }
  }

  /**
   */
  public static final class AppointmentCheckInServiceStub extends io.grpc.stub.AbstractAsyncStub<AppointmentCheckInServiceStub> {
    private AppointmentCheckInServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AppointmentCheckInServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AppointmentCheckInServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public void list(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public void listOwn(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListOwnMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 是否被预约（直接停诊）
     * </pre>
     */
    public void isAppointmentDirect(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsAppointmentDirectMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 是否被预约（修改班次时停诊）
     * </pre>
     */
    public void isAppointmentScheduling(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIsAppointmentSchedulingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public void remainingTickets(zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRemainingTicketsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据医生返回医生名下的预约信息
     * </pre>
     */
    public void getByDoctor(zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetByDoctorMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 根据范围日期返回已预约的总数
     * </pre>
     */
    public void getTicketByRangeDate(zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetTicketByRangeDateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 患者档案信息
     * </pre>
     */
    public void getPatientInfo(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPatientInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public void create(zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public void updateStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request,
        io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * 修改诊室或诊室的状态
     * </pre>
     */
    public void updateRoomOrStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRoomOrStatusMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class AppointmentCheckInServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<AppointmentCheckInServiceBlockingStub> {
    private AppointmentCheckInServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AppointmentCheckInServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AppointmentCheckInServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse list(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse listOwn(zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListOwnMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 是否被预约（直接停诊）
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse isAppointmentDirect(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsAppointmentDirectMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 是否被预约（修改班次时停诊）
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse isAppointmentScheduling(zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIsAppointmentSchedulingMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse remainingTickets(zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRemainingTicketsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据医生返回医生名下的预约信息
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse getByDoctor(zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetByDoctorMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 根据范围日期返回已预约的总数
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse getTicketByRangeDate(zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetTicketByRangeDateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 患者档案信息
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse getPatientInfo(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPatientInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public com.google.protobuf.Empty create(zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse updateStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateStatusMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * 修改诊室或诊室的状态
     * </pre>
     */
    public com.google.protobuf.Empty updateRoomOrStatus(zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRoomOrStatusMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class AppointmentCheckInServiceFutureStub extends io.grpc.stub.AbstractFutureStub<AppointmentCheckInServiceFutureStub> {
    private AppointmentCheckInServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AppointmentCheckInServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AppointmentCheckInServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * 查询预约列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> list(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 查询我的预约列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> listOwn(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListOwnMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 是否被预约（直接停诊）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> isAppointmentDirect(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsAppointmentDirectMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 是否被预约（修改班次时停诊）
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> isAppointmentScheduling(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIsAppointmentSchedulingMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 获取余票
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse> remainingTickets(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRemainingTicketsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据医生返回医生名下的预约信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> getByDoctor(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetByDoctorMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 根据范围日期返回已预约的总数
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse> getTicketByRangeDate(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetTicketByRangeDateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 患者档案信息
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse> getPatientInfo(
        data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPatientInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 预约登记
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> create(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改预约的状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse> updateStatus(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateStatusMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * 修改诊室或诊室的状态
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateRoomOrStatus(
        zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRoomOrStatusMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST = 0;
  private static final int METHODID_LIST_OWN = 1;
  private static final int METHODID_IS_APPOINTMENT_DIRECT = 2;
  private static final int METHODID_IS_APPOINTMENT_SCHEDULING = 3;
  private static final int METHODID_REMAINING_TICKETS = 4;
  private static final int METHODID_GET_BY_DOCTOR = 5;
  private static final int METHODID_GET_TICKET_BY_RANGE_DATE = 6;
  private static final int METHODID_GET_PATIENT_INFO = 7;
  private static final int METHODID_CREATE = 8;
  private static final int METHODID_UPDATE_STATUS = 9;
  private static final int METHODID_UPDATE_ROOM_OR_STATUS = 10;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AppointmentCheckInServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(AppointmentCheckInServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST:
          serviceImpl.list((zeus.appointment_check_in.AppointmentCheckInOuterClass.ListRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_LIST_OWN:
          serviceImpl.listOwn((zeus.appointment_check_in.AppointmentCheckInOuterClass.ListOwnRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_IS_APPOINTMENT_DIRECT:
          serviceImpl.isAppointmentDirect((zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentDirectRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_IS_APPOINTMENT_SCHEDULING:
          serviceImpl.isAppointmentScheduling((zeus.appointment_check_in.AppointmentCheckInOuterClass.IsAppointmentSchedulingRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_REMAINING_TICKETS:
          serviceImpl.remainingTickets((zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.RemainingTicketsResponse>) responseObserver);
          break;
        case METHODID_GET_BY_DOCTOR:
          serviceImpl.getByDoctor((zeus.appointment_check_in.AppointmentCheckInOuterClass.GetByDoctorRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_GET_TICKET_BY_RANGE_DATE:
          serviceImpl.getTicketByRangeDate((zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetTicketByRangeDateResponse>) responseObserver);
          break;
        case METHODID_GET_PATIENT_INFO:
          serviceImpl.getPatientInfo((data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.GetPatientInfoResponse>) responseObserver);
          break;
        case METHODID_CREATE:
          serviceImpl.create((zeus.appointment_check_in.AppointmentCheckInOuterClass.CreateRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_STATUS:
          serviceImpl.updateStatus((zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateStatusRequest) request,
              (io.grpc.stub.StreamObserver<zeus.appointment_check_in.AppointmentCheckInOuterClass.ListResponse>) responseObserver);
          break;
        case METHODID_UPDATE_ROOM_OR_STATUS:
          serviceImpl.updateRoomOrStatus((zeus.appointment_check_in.AppointmentCheckInOuterClass.UpdateRoomOrStatusRequest) request,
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

  private static abstract class AppointmentCheckInServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AppointmentCheckInServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return zeus.appointment_check_in.AppointmentCheckInOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AppointmentCheckInService");
    }
  }

  private static final class AppointmentCheckInServiceFileDescriptorSupplier
      extends AppointmentCheckInServiceBaseDescriptorSupplier {
    AppointmentCheckInServiceFileDescriptorSupplier() {}
  }

  private static final class AppointmentCheckInServiceMethodDescriptorSupplier
      extends AppointmentCheckInServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    AppointmentCheckInServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (AppointmentCheckInServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AppointmentCheckInServiceFileDescriptorSupplier())
              .addMethod(getListMethod())
              .addMethod(getListOwnMethod())
              .addMethod(getIsAppointmentDirectMethod())
              .addMethod(getIsAppointmentSchedulingMethod())
              .addMethod(getRemainingTicketsMethod())
              .addMethod(getGetByDoctorMethod())
              .addMethod(getGetTicketByRangeDateMethod())
              .addMethod(getGetPatientInfoMethod())
              .addMethod(getCreateMethod())
              .addMethod(getUpdateStatusMethod())
              .addMethod(getUpdateRoomOrStatusMethod())
              .build();
        }
      }
    }
    return result;
  }
}
