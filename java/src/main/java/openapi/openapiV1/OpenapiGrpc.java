package openapiV1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: openapi/v1/openapi.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class OpenapiGrpc {

  private OpenapiGrpc() {}

  public static final String SERVICE_NAME = "openapi.v1.Openapi";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AuthRequest,
      openapiV1.OpenapiV1Class.AuthResponse> getAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Auth",
      requestType = openapiV1.OpenapiV1Class.AuthRequest.class,
      responseType = openapiV1.OpenapiV1Class.AuthResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AuthRequest,
      openapiV1.OpenapiV1Class.AuthResponse> getAuthMethod() {
    io.grpc.MethodDescriptor<openapiV1.OpenapiV1Class.AuthRequest, openapiV1.OpenapiV1Class.AuthResponse> getAuthMethod;
    if ((getAuthMethod = OpenapiGrpc.getAuthMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getAuthMethod = OpenapiGrpc.getAuthMethod) == null) {
          OpenapiGrpc.getAuthMethod = getAuthMethod =
              io.grpc.MethodDescriptor.<openapiV1.OpenapiV1Class.AuthRequest, openapiV1.OpenapiV1Class.AuthResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Auth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.AuthRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  openapiV1.OpenapiV1Class.AuthResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("Auth"))
              .build();
        }
      }
    }
    return getAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getPatientCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientCreate",
      requestType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getPatientCreateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> getPatientCreateMethod;
    if ((getPatientCreateMethod = OpenapiGrpc.getPatientCreateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientCreateMethod = OpenapiGrpc.getPatientCreateMethod) == null) {
          OpenapiGrpc.getPatientCreateMethod = getPatientCreateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientCreate"))
              .build();
        }
      }
    }
    return getPatientCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getPatientUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientUpdate",
      requestType = data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getPatientUpdateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> getPatientUpdateMethod;
    if ((getPatientUpdateMethod = OpenapiGrpc.getPatientUpdateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientUpdateMethod = OpenapiGrpc.getPatientUpdateMethod) == null) {
          OpenapiGrpc.getPatientUpdateMethod = getPatientUpdateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientUpdate"))
              .build();
        }
      }
    }
    return getPatientUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getPatientGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientGet",
      requestType = data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getPatientGetMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> getPatientGetMethod;
    if ((getPatientGetMethod = OpenapiGrpc.getPatientGetMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientGetMethod = OpenapiGrpc.getPatientGetMethod) == null) {
          OpenapiGrpc.getPatientGetMethod = getPatientGetMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientGet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientGet"))
              .build();
        }
      }
    }
    return getPatientGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getPatientListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientList",
      requestType = data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.class,
      responseType = data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
      data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getPatientListMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> getPatientListMethod;
    if ((getPatientListMethod = OpenapiGrpc.getPatientListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientListMethod = OpenapiGrpc.getPatientListMethod) == null) {
          OpenapiGrpc.getPatientListMethod = getPatientListMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest, data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientList"))
              .build();
        }
      }
    }
    return getPatientListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getPatientMedicalRecordCreateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordCreate",
      requestType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getPatientMedicalRecordCreateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> getPatientMedicalRecordCreateMethod;
    if ((getPatientMedicalRecordCreateMethod = OpenapiGrpc.getPatientMedicalRecordCreateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordCreateMethod = OpenapiGrpc.getPatientMedicalRecordCreateMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordCreateMethod = getPatientMedicalRecordCreateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordCreate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordCreate"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordCreateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getPatientMedicalRecordUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordUpdate",
      requestType = data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getPatientMedicalRecordUpdateMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> getPatientMedicalRecordUpdateMethod;
    if ((getPatientMedicalRecordUpdateMethod = OpenapiGrpc.getPatientMedicalRecordUpdateMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordUpdateMethod = OpenapiGrpc.getPatientMedicalRecordUpdateMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordUpdateMethod = getPatientMedicalRecordUpdateMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordUpdate"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getPatientMedicalRecordGetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordGet",
      requestType = data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getPatientMedicalRecordGetMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> getPatientMedicalRecordGetMethod;
    if ((getPatientMedicalRecordGetMethod = OpenapiGrpc.getPatientMedicalRecordGetMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordGetMethod = OpenapiGrpc.getPatientMedicalRecordGetMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordGetMethod = getPatientMedicalRecordGetMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordGet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordGet"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordGetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getPatientMedicalRecordListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PatientMedicalRecordList",
      requestType = data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.class,
      responseType = data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
      data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getPatientMedicalRecordListMethod() {
    io.grpc.MethodDescriptor<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> getPatientMedicalRecordListMethod;
    if ((getPatientMedicalRecordListMethod = OpenapiGrpc.getPatientMedicalRecordListMethod) == null) {
      synchronized (OpenapiGrpc.class) {
        if ((getPatientMedicalRecordListMethod = OpenapiGrpc.getPatientMedicalRecordListMethod) == null) {
          OpenapiGrpc.getPatientMedicalRecordListMethod = getPatientMedicalRecordListMethod =
              io.grpc.MethodDescriptor.<data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest, data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PatientMedicalRecordList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OpenapiMethodDescriptorSupplier("PatientMedicalRecordList"))
              .build();
        }
      }
    }
    return getPatientMedicalRecordListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OpenapiStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenapiStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenapiStub>() {
        @java.lang.Override
        public OpenapiStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenapiStub(channel, callOptions);
        }
      };
    return OpenapiStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OpenapiBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenapiBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenapiBlockingStub>() {
        @java.lang.Override
        public OpenapiBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenapiBlockingStub(channel, callOptions);
        }
      };
    return OpenapiBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OpenapiFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OpenapiFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OpenapiFutureStub>() {
        @java.lang.Override
        public OpenapiFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OpenapiFutureStub(channel, callOptions);
        }
      };
    return OpenapiFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class OpenapiImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *认证
     * </pre>
     */
    public void auth(openapiV1.OpenapiV1Class.AuthRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AuthResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthMethod(), responseObserver);
    }

    /**
     * <pre>
     *患者
     *创建患者主索引
     * </pre>
     */
    public void patientCreate(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientCreateMethod(), responseObserver);
    }

    /**
     */
    public void patientUpdate(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientUpdateMethod(), responseObserver);
    }

    /**
     */
    public void patientGet(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientGetMethod(), responseObserver);
    }

    /**
     */
    public void patientList(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientListMethod(), responseObserver);
    }

    /**
     * <pre>
     *患者病历
     *创建患者病历
     * </pre>
     */
    public void patientMedicalRecordCreate(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordCreateMethod(), responseObserver);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public void patientMedicalRecordUpdate(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordUpdateMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public void patientMedicalRecordGet(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordGetMethod(), responseObserver);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public void patientMedicalRecordList(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPatientMedicalRecordListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAuthMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                openapiV1.OpenapiV1Class.AuthRequest,
                openapiV1.OpenapiV1Class.AuthResponse>(
                  this, METHODID_AUTH)))
          .addMethod(
            getPatientCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>(
                  this, METHODID_PATIENT_CREATE)))
          .addMethod(
            getPatientUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>(
                  this, METHODID_PATIENT_UPDATE)))
          .addMethod(
            getPatientGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>(
                  this, METHODID_PATIENT_GET)))
          .addMethod(
            getPatientListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest,
                data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>(
                  this, METHODID_PATIENT_LIST)))
          .addMethod(
            getPatientMedicalRecordCreateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_CREATE)))
          .addMethod(
            getPatientMedicalRecordUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_UPDATE)))
          .addMethod(
            getPatientMedicalRecordGetMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_GET)))
          .addMethod(
            getPatientMedicalRecordListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest,
                data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>(
                  this, METHODID_PATIENT_MEDICAL_RECORD_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class OpenapiStub extends io.grpc.stub.AbstractAsyncStub<OpenapiStub> {
    private OpenapiStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenapiStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenapiStub(channel, callOptions);
    }

    /**
     * <pre>
     *认证
     * </pre>
     */
    public void auth(openapiV1.OpenapiV1Class.AuthRequest request,
        io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AuthResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *患者
     *创建患者主索引
     * </pre>
     */
    public void patientCreate(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void patientUpdate(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void patientGet(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void patientList(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *患者病历
     *创建患者病历
     * </pre>
     */
    public void patientMedicalRecordCreate(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordCreateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public void patientMedicalRecordUpdate(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public void patientMedicalRecordGet(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordGetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public void patientMedicalRecordList(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request,
        io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPatientMedicalRecordListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class OpenapiBlockingStub extends io.grpc.stub.AbstractBlockingStub<OpenapiBlockingStub> {
    private OpenapiBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenapiBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenapiBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *认证
     * </pre>
     */
    public openapiV1.OpenapiV1Class.AuthResponse auth(openapiV1.OpenapiV1Class.AuthRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *患者
     *创建患者主索引
     * </pre>
     */
    public data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse patientCreate(data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientCreateMethod(), getCallOptions(), request);
    }

    /**
     */
    public data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse patientUpdate(data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo patientGet(data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientGetMethod(), getCallOptions(), request);
    }

    /**
     */
    public data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse patientList(data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *患者病历
     *创建患者病历
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse patientMedicalRecordCreate(data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordCreateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse patientMedicalRecordUpdate(data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordUpdateMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient patientMedicalRecordGet(data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordGetMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse patientMedicalRecordList(data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPatientMedicalRecordListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class OpenapiFutureStub extends io.grpc.stub.AbstractFutureStub<OpenapiFutureStub> {
    private OpenapiFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OpenapiFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OpenapiFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *认证
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<openapiV1.OpenapiV1Class.AuthResponse> auth(
        openapiV1.OpenapiV1Class.AuthRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *患者
     *创建患者主索引
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse> patientCreate(
        data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientCreateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse> patientUpdate(
        data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo> patientGet(
        data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientGetMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse> patientList(
        data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *患者病历
     *创建患者病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse> patientMedicalRecordCreate(
        data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordCreateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *更新患者病历
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse> patientMedicalRecordUpdate(
        data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordUpdateMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取患者病历详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient> patientMedicalRecordGet(
        data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordGetMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *获取患者历史病例列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse> patientMedicalRecordList(
        data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPatientMedicalRecordListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_AUTH = 0;
  private static final int METHODID_PATIENT_CREATE = 1;
  private static final int METHODID_PATIENT_UPDATE = 2;
  private static final int METHODID_PATIENT_GET = 3;
  private static final int METHODID_PATIENT_LIST = 4;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_CREATE = 5;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_UPDATE = 6;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_GET = 7;
  private static final int METHODID_PATIENT_MEDICAL_RECORD_LIST = 8;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final OpenapiImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(OpenapiImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_AUTH:
          serviceImpl.auth((openapiV1.OpenapiV1Class.AuthRequest) request,
              (io.grpc.stub.StreamObserver<openapiV1.OpenapiV1Class.AuthResponse>) responseObserver);
          break;
        case METHODID_PATIENT_CREATE:
          serviceImpl.patientCreate((data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.CreateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_PATIENT_UPDATE:
          serviceImpl.patientUpdate((data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.UpdateTMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_PATIENT_GET:
          serviceImpl.patientGet((data.medical.MedicalRecordUserInfo.GetTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.TMedicalRecordUserInfo>) responseObserver);
          break;
        case METHODID_PATIENT_LIST:
          serviceImpl.patientList((data.medical.MedicalRecordUserInfo.QueryTMedicalRecordUserInfoRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordUserInfo.ListMedicalRecordUserInfoResponse>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_CREATE:
          serviceImpl.patientMedicalRecordCreate((data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.CreateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_UPDATE:
          serviceImpl.patientMedicalRecordUpdate((data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.UpdateTMedicalRecordOutpatientResponse>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_GET:
          serviceImpl.patientMedicalRecordGet((data.medical.MedicalRecordOutpatient.GetTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.TMedicalRecordOutpatient>) responseObserver);
          break;
        case METHODID_PATIENT_MEDICAL_RECORD_LIST:
          serviceImpl.patientMedicalRecordList((data.medical.MedicalRecordOutpatient.QueryTMedicalRecordOutpatientRequest) request,
              (io.grpc.stub.StreamObserver<data.medical.MedicalRecordOutpatient.ListMedicalRecordOutpatientResponse>) responseObserver);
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

  private static abstract class OpenapiBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OpenapiBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return openapiV1.OpenapiV1Class.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("Openapi");
    }
  }

  private static final class OpenapiFileDescriptorSupplier
      extends OpenapiBaseDescriptorSupplier {
    OpenapiFileDescriptorSupplier() {}
  }

  private static final class OpenapiMethodDescriptorSupplier
      extends OpenapiBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    OpenapiMethodDescriptorSupplier(String methodName) {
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
      synchronized (OpenapiGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OpenapiFileDescriptorSupplier())
              .addMethod(getAuthMethod())
              .addMethod(getPatientCreateMethod())
              .addMethod(getPatientUpdateMethod())
              .addMethod(getPatientGetMethod())
              .addMethod(getPatientListMethod())
              .addMethod(getPatientMedicalRecordCreateMethod())
              .addMethod(getPatientMedicalRecordUpdateMethod())
              .addMethod(getPatientMedicalRecordGetMethod())
              .addMethod(getPatientMedicalRecordListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
