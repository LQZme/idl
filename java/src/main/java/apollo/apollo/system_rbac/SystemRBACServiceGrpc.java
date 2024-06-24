package apollo.system_rbac;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.50.1)",
    comments = "Source: apollo/system_rbac/rbac.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SystemRBACServiceGrpc {

  private SystemRBACServiceGrpc() {}

  public static final String SERVICE_NAME = "apollo.system_rbac.SystemRBACService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateRoleRequest,
      com.google.protobuf.Empty> getCreateRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateRole",
      requestType = apollo.system_rbac.SystemRBACClass.CreateRoleRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateRoleRequest,
      com.google.protobuf.Empty> getCreateRoleMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateRoleRequest, com.google.protobuf.Empty> getCreateRoleMethod;
    if ((getCreateRoleMethod = SystemRBACServiceGrpc.getCreateRoleMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getCreateRoleMethod = SystemRBACServiceGrpc.getCreateRoleMethod) == null) {
          SystemRBACServiceGrpc.getCreateRoleMethod = getCreateRoleMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.CreateRoleRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.CreateRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("CreateRole"))
              .build();
        }
      }
    }
    return getCreateRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.DeleteRoleRequest,
      com.google.protobuf.Empty> getDeleteRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteRole",
      requestType = apollo.system_rbac.SystemRBACClass.DeleteRoleRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.DeleteRoleRequest,
      com.google.protobuf.Empty> getDeleteRoleMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.DeleteRoleRequest, com.google.protobuf.Empty> getDeleteRoleMethod;
    if ((getDeleteRoleMethod = SystemRBACServiceGrpc.getDeleteRoleMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getDeleteRoleMethod = SystemRBACServiceGrpc.getDeleteRoleMethod) == null) {
          SystemRBACServiceGrpc.getDeleteRoleMethod = getDeleteRoleMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.DeleteRoleRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.DeleteRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("DeleteRole"))
              .build();
        }
      }
    }
    return getDeleteRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateRoleRequest,
      com.google.protobuf.Empty> getUpdateRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRole",
      requestType = apollo.system_rbac.SystemRBACClass.CreateRoleRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateRoleRequest,
      com.google.protobuf.Empty> getUpdateRoleMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateRoleRequest, com.google.protobuf.Empty> getUpdateRoleMethod;
    if ((getUpdateRoleMethod = SystemRBACServiceGrpc.getUpdateRoleMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getUpdateRoleMethod = SystemRBACServiceGrpc.getUpdateRoleMethod) == null) {
          SystemRBACServiceGrpc.getUpdateRoleMethod = getUpdateRoleMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.CreateRoleRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.CreateRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("UpdateRole"))
              .build();
        }
      }
    }
    return getUpdateRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest,
      com.google.protobuf.Empty> getUpdateRoleResourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRoleResource",
      requestType = apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest,
      com.google.protobuf.Empty> getUpdateRoleResourceMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest, com.google.protobuf.Empty> getUpdateRoleResourceMethod;
    if ((getUpdateRoleResourceMethod = SystemRBACServiceGrpc.getUpdateRoleResourceMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getUpdateRoleResourceMethod = SystemRBACServiceGrpc.getUpdateRoleResourceMethod) == null) {
          SystemRBACServiceGrpc.getUpdateRoleResourceMethod = getUpdateRoleResourceMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRoleResource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("UpdateRoleResource"))
              .build();
        }
      }
    }
    return getUpdateRoleResourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.EnableRoleRequest,
      com.google.protobuf.Empty> getEnableRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableRole",
      requestType = apollo.system_rbac.SystemRBACClass.EnableRoleRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.EnableRoleRequest,
      com.google.protobuf.Empty> getEnableRoleMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.EnableRoleRequest, com.google.protobuf.Empty> getEnableRoleMethod;
    if ((getEnableRoleMethod = SystemRBACServiceGrpc.getEnableRoleMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getEnableRoleMethod = SystemRBACServiceGrpc.getEnableRoleMethod) == null) {
          SystemRBACServiceGrpc.getEnableRoleMethod = getEnableRoleMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.EnableRoleRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.EnableRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("EnableRole"))
              .build();
        }
      }
    }
    return getEnableRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetRoleRequest,
      apollo.system_rbac.SystemRBACClass.Role> getGetRoleMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRole",
      requestType = apollo.system_rbac.SystemRBACClass.GetRoleRequest.class,
      responseType = apollo.system_rbac.SystemRBACClass.Role.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetRoleRequest,
      apollo.system_rbac.SystemRBACClass.Role> getGetRoleMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetRoleRequest, apollo.system_rbac.SystemRBACClass.Role> getGetRoleMethod;
    if ((getGetRoleMethod = SystemRBACServiceGrpc.getGetRoleMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getGetRoleMethod = SystemRBACServiceGrpc.getGetRoleMethod) == null) {
          SystemRBACServiceGrpc.getGetRoleMethod = getGetRoleMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.GetRoleRequest, apollo.system_rbac.SystemRBACClass.Role>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRole"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.GetRoleRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.Role.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("GetRole"))
              .build();
        }
      }
    }
    return getGetRoleMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListRolesRequest,
      apollo.system_rbac.SystemRBACClass.ListRolesResponse> getListRolesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListRoles",
      requestType = apollo.system_rbac.SystemRBACClass.ListRolesRequest.class,
      responseType = apollo.system_rbac.SystemRBACClass.ListRolesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListRolesRequest,
      apollo.system_rbac.SystemRBACClass.ListRolesResponse> getListRolesMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListRolesRequest, apollo.system_rbac.SystemRBACClass.ListRolesResponse> getListRolesMethod;
    if ((getListRolesMethod = SystemRBACServiceGrpc.getListRolesMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getListRolesMethod = SystemRBACServiceGrpc.getListRolesMethod) == null) {
          SystemRBACServiceGrpc.getListRolesMethod = getListRolesMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.ListRolesRequest, apollo.system_rbac.SystemRBACClass.ListRolesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListRoles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.ListRolesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.ListRolesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("ListRoles"))
              .build();
        }
      }
    }
    return getListRolesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.AssignRolesRequest,
      com.google.protobuf.Empty> getAssignRolesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "AssignRoles",
      requestType = apollo.system_rbac.SystemRBACClass.AssignRolesRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.AssignRolesRequest,
      com.google.protobuf.Empty> getAssignRolesMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.AssignRolesRequest, com.google.protobuf.Empty> getAssignRolesMethod;
    if ((getAssignRolesMethod = SystemRBACServiceGrpc.getAssignRolesMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getAssignRolesMethod = SystemRBACServiceGrpc.getAssignRolesMethod) == null) {
          SystemRBACServiceGrpc.getAssignRolesMethod = getAssignRolesMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.AssignRolesRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "AssignRoles"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.AssignRolesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("AssignRoles"))
              .build();
        }
      }
    }
    return getAssignRolesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateResourceRequest,
      com.google.protobuf.Empty> getCreateResourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateResource",
      requestType = apollo.system_rbac.SystemRBACClass.CreateResourceRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateResourceRequest,
      com.google.protobuf.Empty> getCreateResourceMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateResourceRequest, com.google.protobuf.Empty> getCreateResourceMethod;
    if ((getCreateResourceMethod = SystemRBACServiceGrpc.getCreateResourceMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getCreateResourceMethod = SystemRBACServiceGrpc.getCreateResourceMethod) == null) {
          SystemRBACServiceGrpc.getCreateResourceMethod = getCreateResourceMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.CreateResourceRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateResource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.CreateResourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("CreateResource"))
              .build();
        }
      }
    }
    return getCreateResourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListResourcesRequest,
      apollo.system_rbac.SystemRBACClass.ListResourceResponse> getListResourcesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListResources",
      requestType = apollo.system_rbac.SystemRBACClass.ListResourcesRequest.class,
      responseType = apollo.system_rbac.SystemRBACClass.ListResourceResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListResourcesRequest,
      apollo.system_rbac.SystemRBACClass.ListResourceResponse> getListResourcesMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListResourcesRequest, apollo.system_rbac.SystemRBACClass.ListResourceResponse> getListResourcesMethod;
    if ((getListResourcesMethod = SystemRBACServiceGrpc.getListResourcesMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getListResourcesMethod = SystemRBACServiceGrpc.getListResourcesMethod) == null) {
          SystemRBACServiceGrpc.getListResourcesMethod = getListResourcesMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.ListResourcesRequest, apollo.system_rbac.SystemRBACClass.ListResourceResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListResources"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.ListResourcesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.ListResourceResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("ListResources"))
              .build();
        }
      }
    }
    return getListResourcesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.DeleteResourceRequest,
      com.google.protobuf.Empty> getDeleteResourcesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteResources",
      requestType = apollo.system_rbac.SystemRBACClass.DeleteResourceRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.DeleteResourceRequest,
      com.google.protobuf.Empty> getDeleteResourcesMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.DeleteResourceRequest, com.google.protobuf.Empty> getDeleteResourcesMethod;
    if ((getDeleteResourcesMethod = SystemRBACServiceGrpc.getDeleteResourcesMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getDeleteResourcesMethod = SystemRBACServiceGrpc.getDeleteResourcesMethod) == null) {
          SystemRBACServiceGrpc.getDeleteResourcesMethod = getDeleteResourcesMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.DeleteResourceRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteResources"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.DeleteResourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("DeleteResources"))
              .build();
        }
      }
    }
    return getDeleteResourcesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateResourceRequest,
      com.google.protobuf.Empty> getUpdateResourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateResource",
      requestType = apollo.system_rbac.SystemRBACClass.CreateResourceRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateResourceRequest,
      com.google.protobuf.Empty> getUpdateResourceMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.CreateResourceRequest, com.google.protobuf.Empty> getUpdateResourceMethod;
    if ((getUpdateResourceMethod = SystemRBACServiceGrpc.getUpdateResourceMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getUpdateResourceMethod = SystemRBACServiceGrpc.getUpdateResourceMethod) == null) {
          SystemRBACServiceGrpc.getUpdateResourceMethod = getUpdateResourceMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.CreateResourceRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateResource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.CreateResourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("UpdateResource"))
              .build();
        }
      }
    }
    return getUpdateResourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.EnableResourceRequest,
      com.google.protobuf.Empty> getEnableResourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EnableResource",
      requestType = apollo.system_rbac.SystemRBACClass.EnableResourceRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.EnableResourceRequest,
      com.google.protobuf.Empty> getEnableResourceMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.EnableResourceRequest, com.google.protobuf.Empty> getEnableResourceMethod;
    if ((getEnableResourceMethod = SystemRBACServiceGrpc.getEnableResourceMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getEnableResourceMethod = SystemRBACServiceGrpc.getEnableResourceMethod) == null) {
          SystemRBACServiceGrpc.getEnableResourceMethod = getEnableResourceMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.EnableResourceRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EnableResource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.EnableResourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("EnableResource"))
              .build();
        }
      }
    }
    return getEnableResourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetResourceRequest,
      apollo.system_rbac.SystemRBACClass.Resource> getGetResourceMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetResource",
      requestType = apollo.system_rbac.SystemRBACClass.GetResourceRequest.class,
      responseType = apollo.system_rbac.SystemRBACClass.Resource.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetResourceRequest,
      apollo.system_rbac.SystemRBACClass.Resource> getGetResourceMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetResourceRequest, apollo.system_rbac.SystemRBACClass.Resource> getGetResourceMethod;
    if ((getGetResourceMethod = SystemRBACServiceGrpc.getGetResourceMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getGetResourceMethod = SystemRBACServiceGrpc.getGetResourceMethod) == null) {
          SystemRBACServiceGrpc.getGetResourceMethod = getGetResourceMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.GetResourceRequest, apollo.system_rbac.SystemRBACClass.Resource>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetResource"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.GetResourceRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.Resource.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("GetResource"))
              .build();
        }
      }
    }
    return getGetResourceMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetPermissionsRequest,
      apollo.system_rbac.SystemRBACClass.GetPermissionsResponse> getGetPermissionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPermissions",
      requestType = apollo.system_rbac.SystemRBACClass.GetPermissionsRequest.class,
      responseType = apollo.system_rbac.SystemRBACClass.GetPermissionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetPermissionsRequest,
      apollo.system_rbac.SystemRBACClass.GetPermissionsResponse> getGetPermissionsMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.GetPermissionsRequest, apollo.system_rbac.SystemRBACClass.GetPermissionsResponse> getGetPermissionsMethod;
    if ((getGetPermissionsMethod = SystemRBACServiceGrpc.getGetPermissionsMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getGetPermissionsMethod = SystemRBACServiceGrpc.getGetPermissionsMethod) == null) {
          SystemRBACServiceGrpc.getGetPermissionsMethod = getGetPermissionsMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.GetPermissionsRequest, apollo.system_rbac.SystemRBACClass.GetPermissionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPermissions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.GetPermissionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.GetPermissionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("GetPermissions"))
              .build();
        }
      }
    }
    return getGetPermissionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListUsersRequest,
      apollo.system_rbac.SystemRBACClass.ListUserResponse> getListUsersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListUsers",
      requestType = apollo.system_rbac.SystemRBACClass.ListUsersRequest.class,
      responseType = apollo.system_rbac.SystemRBACClass.ListUserResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListUsersRequest,
      apollo.system_rbac.SystemRBACClass.ListUserResponse> getListUsersMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.ListUsersRequest, apollo.system_rbac.SystemRBACClass.ListUserResponse> getListUsersMethod;
    if ((getListUsersMethod = SystemRBACServiceGrpc.getListUsersMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getListUsersMethod = SystemRBACServiceGrpc.getListUsersMethod) == null) {
          SystemRBACServiceGrpc.getListUsersMethod = getListUsersMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.ListUsersRequest, apollo.system_rbac.SystemRBACClass.ListUserResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListUsers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.ListUsersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.ListUserResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("ListUsers"))
              .build();
        }
      }
    }
    return getListUsersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.FetchUserRequest,
      apollo.system_rbac.SystemRBACClass.User> getFetchUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "FetchUser",
      requestType = apollo.system_rbac.SystemRBACClass.FetchUserRequest.class,
      responseType = apollo.system_rbac.SystemRBACClass.User.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.FetchUserRequest,
      apollo.system_rbac.SystemRBACClass.User> getFetchUserMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.FetchUserRequest, apollo.system_rbac.SystemRBACClass.User> getFetchUserMethod;
    if ((getFetchUserMethod = SystemRBACServiceGrpc.getFetchUserMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getFetchUserMethod = SystemRBACServiceGrpc.getFetchUserMethod) == null) {
          SystemRBACServiceGrpc.getFetchUserMethod = getFetchUserMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.FetchUserRequest, apollo.system_rbac.SystemRBACClass.User>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "FetchUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.FetchUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.User.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("FetchUser"))
              .build();
        }
      }
    }
    return getFetchUserMethod;
  }

  private static volatile io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.UpdateUserRequest,
      com.google.protobuf.Empty> getUpdateUserMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateUser",
      requestType = apollo.system_rbac.SystemRBACClass.UpdateUserRequest.class,
      responseType = com.google.protobuf.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.UpdateUserRequest,
      com.google.protobuf.Empty> getUpdateUserMethod() {
    io.grpc.MethodDescriptor<apollo.system_rbac.SystemRBACClass.UpdateUserRequest, com.google.protobuf.Empty> getUpdateUserMethod;
    if ((getUpdateUserMethod = SystemRBACServiceGrpc.getUpdateUserMethod) == null) {
      synchronized (SystemRBACServiceGrpc.class) {
        if ((getUpdateUserMethod = SystemRBACServiceGrpc.getUpdateUserMethod) == null) {
          SystemRBACServiceGrpc.getUpdateUserMethod = getUpdateUserMethod =
              io.grpc.MethodDescriptor.<apollo.system_rbac.SystemRBACClass.UpdateUserRequest, com.google.protobuf.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateUser"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  apollo.system_rbac.SystemRBACClass.UpdateUserRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.google.protobuf.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new SystemRBACServiceMethodDescriptorSupplier("UpdateUser"))
              .build();
        }
      }
    }
    return getUpdateUserMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SystemRBACServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemRBACServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemRBACServiceStub>() {
        @java.lang.Override
        public SystemRBACServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemRBACServiceStub(channel, callOptions);
        }
      };
    return SystemRBACServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SystemRBACServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemRBACServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemRBACServiceBlockingStub>() {
        @java.lang.Override
        public SystemRBACServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemRBACServiceBlockingStub(channel, callOptions);
        }
      };
    return SystemRBACServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SystemRBACServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SystemRBACServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SystemRBACServiceFutureStub>() {
        @java.lang.Override
        public SystemRBACServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SystemRBACServiceFutureStub(channel, callOptions);
        }
      };
    return SystemRBACServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SystemRBACServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     * CreateRole 创建角色。创建角色的时候可以选择当前角色对应的资源
     * </pre>
     */
    public void createRole(apollo.system_rbac.SystemRBACClass.CreateRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteRole 删除角色
     * </pre>
     */
    public void deleteRole(apollo.system_rbac.SystemRBACClass.DeleteRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateRole 更新角色。和CreateRole接口的参数一致。org_code和role_code将组成唯一索引
     * </pre>
     */
    public void updateRole(apollo.system_rbac.SystemRBACClass.CreateRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateRoleResourceRequest 取消角色和资源的关联
     * </pre>
     */
    public void updateRoleResource(apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRoleResourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * EnableRole 角色启停
     * </pre>
     */
    public void enableRole(apollo.system_rbac.SystemRBACClass.EnableRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableRoleMethod(), responseObserver);
    }

    /**
     */
    public void getRole(apollo.system_rbac.SystemRBACClass.GetRoleRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.Role> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRoleMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListRoles 角色列表。如果不设置page和pageSize默认查询所有的角色
     * </pre>
     */
    public void listRoles(apollo.system_rbac.SystemRBACClass.ListRolesRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListRolesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListRolesMethod(), responseObserver);
    }

    /**
     * <pre>
     * AssignRoles 用户和角色关联
     * </pre>
     */
    public void assignRoles(apollo.system_rbac.SystemRBACClass.AssignRolesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAssignRolesMethod(), responseObserver);
    }

    /**
     * <pre>
     * CreateResource 创建资源
     * </pre>
     */
    public void createResource(apollo.system_rbac.SystemRBACClass.CreateResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateResourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListResources 资源列表
     * </pre>
     */
    public void listResources(apollo.system_rbac.SystemRBACClass.ListResourcesRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListResourceResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListResourcesMethod(), responseObserver);
    }

    /**
     * <pre>
     * DeleteResources 删除资源
     * </pre>
     */
    public void deleteResources(apollo.system_rbac.SystemRBACClass.DeleteResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteResourcesMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateResource 更新资源
     * </pre>
     */
    public void updateResource(apollo.system_rbac.SystemRBACClass.CreateResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateResourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * EnableResource 启停资源
     * </pre>
     */
    public void enableResource(apollo.system_rbac.SystemRBACClass.EnableResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEnableResourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetResource 获取资源详情
     * </pre>
     */
    public void getResource(apollo.system_rbac.SystemRBACClass.GetResourceRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.Resource> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetResourceMethod(), responseObserver);
    }

    /**
     * <pre>
     * GetPermissions 获取用户在指定机构下的资源
     * </pre>
     */
    public void getPermissions(apollo.system_rbac.SystemRBACClass.GetPermissionsRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.GetPermissionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPermissionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ListUsers 用户列表
     * </pre>
     */
    public void listUsers(apollo.system_rbac.SystemRBACClass.ListUsersRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListUserResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListUsersMethod(), responseObserver);
    }

    /**
     * <pre>
     * FetchUser 获取用户详情
     * </pre>
     */
    public void fetchUser(apollo.system_rbac.SystemRBACClass.FetchUserRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.User> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getFetchUserMethod(), responseObserver);
    }

    /**
     * <pre>
     * UpdateUser 更新用户
     * </pre>
     */
    public void updateUser(apollo.system_rbac.SystemRBACClass.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateUserMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.CreateRoleRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_ROLE)))
          .addMethod(
            getDeleteRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.DeleteRoleRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_ROLE)))
          .addMethod(
            getUpdateRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.CreateRoleRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_ROLE)))
          .addMethod(
            getUpdateRoleResourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_ROLE_RESOURCE)))
          .addMethod(
            getEnableRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.EnableRoleRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_ENABLE_ROLE)))
          .addMethod(
            getGetRoleMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.GetRoleRequest,
                apollo.system_rbac.SystemRBACClass.Role>(
                  this, METHODID_GET_ROLE)))
          .addMethod(
            getListRolesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.ListRolesRequest,
                apollo.system_rbac.SystemRBACClass.ListRolesResponse>(
                  this, METHODID_LIST_ROLES)))
          .addMethod(
            getAssignRolesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.AssignRolesRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_ASSIGN_ROLES)))
          .addMethod(
            getCreateResourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.CreateResourceRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_CREATE_RESOURCE)))
          .addMethod(
            getListResourcesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.ListResourcesRequest,
                apollo.system_rbac.SystemRBACClass.ListResourceResponse>(
                  this, METHODID_LIST_RESOURCES)))
          .addMethod(
            getDeleteResourcesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.DeleteResourceRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_DELETE_RESOURCES)))
          .addMethod(
            getUpdateResourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.CreateResourceRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_RESOURCE)))
          .addMethod(
            getEnableResourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.EnableResourceRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_ENABLE_RESOURCE)))
          .addMethod(
            getGetResourceMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.GetResourceRequest,
                apollo.system_rbac.SystemRBACClass.Resource>(
                  this, METHODID_GET_RESOURCE)))
          .addMethod(
            getGetPermissionsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.GetPermissionsRequest,
                apollo.system_rbac.SystemRBACClass.GetPermissionsResponse>(
                  this, METHODID_GET_PERMISSIONS)))
          .addMethod(
            getListUsersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.ListUsersRequest,
                apollo.system_rbac.SystemRBACClass.ListUserResponse>(
                  this, METHODID_LIST_USERS)))
          .addMethod(
            getFetchUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.FetchUserRequest,
                apollo.system_rbac.SystemRBACClass.User>(
                  this, METHODID_FETCH_USER)))
          .addMethod(
            getUpdateUserMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                apollo.system_rbac.SystemRBACClass.UpdateUserRequest,
                com.google.protobuf.Empty>(
                  this, METHODID_UPDATE_USER)))
          .build();
    }
  }

  /**
   */
  public static final class SystemRBACServiceStub extends io.grpc.stub.AbstractAsyncStub<SystemRBACServiceStub> {
    private SystemRBACServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemRBACServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemRBACServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateRole 创建角色。创建角色的时候可以选择当前角色对应的资源
     * </pre>
     */
    public void createRole(apollo.system_rbac.SystemRBACClass.CreateRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteRole 删除角色
     * </pre>
     */
    public void deleteRole(apollo.system_rbac.SystemRBACClass.DeleteRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateRole 更新角色。和CreateRole接口的参数一致。org_code和role_code将组成唯一索引
     * </pre>
     */
    public void updateRole(apollo.system_rbac.SystemRBACClass.CreateRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateRoleResourceRequest 取消角色和资源的关联
     * </pre>
     */
    public void updateRoleResource(apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRoleResourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * EnableRole 角色启停
     * </pre>
     */
    public void enableRole(apollo.system_rbac.SystemRBACClass.EnableRoleRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getRole(apollo.system_rbac.SystemRBACClass.GetRoleRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.Role> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRoleMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListRoles 角色列表。如果不设置page和pageSize默认查询所有的角色
     * </pre>
     */
    public void listRoles(apollo.system_rbac.SystemRBACClass.ListRolesRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListRolesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListRolesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * AssignRoles 用户和角色关联
     * </pre>
     */
    public void assignRoles(apollo.system_rbac.SystemRBACClass.AssignRolesRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAssignRolesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * CreateResource 创建资源
     * </pre>
     */
    public void createResource(apollo.system_rbac.SystemRBACClass.CreateResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateResourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListResources 资源列表
     * </pre>
     */
    public void listResources(apollo.system_rbac.SystemRBACClass.ListResourcesRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListResourceResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListResourcesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * DeleteResources 删除资源
     * </pre>
     */
    public void deleteResources(apollo.system_rbac.SystemRBACClass.DeleteResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteResourcesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateResource 更新资源
     * </pre>
     */
    public void updateResource(apollo.system_rbac.SystemRBACClass.CreateResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateResourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * EnableResource 启停资源
     * </pre>
     */
    public void enableResource(apollo.system_rbac.SystemRBACClass.EnableResourceRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEnableResourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetResource 获取资源详情
     * </pre>
     */
    public void getResource(apollo.system_rbac.SystemRBACClass.GetResourceRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.Resource> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetResourceMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * GetPermissions 获取用户在指定机构下的资源
     * </pre>
     */
    public void getPermissions(apollo.system_rbac.SystemRBACClass.GetPermissionsRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.GetPermissionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPermissionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ListUsers 用户列表
     * </pre>
     */
    public void listUsers(apollo.system_rbac.SystemRBACClass.ListUsersRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListUserResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListUsersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * FetchUser 获取用户详情
     * </pre>
     */
    public void fetchUser(apollo.system_rbac.SystemRBACClass.FetchUserRequest request,
        io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.User> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getFetchUserMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * UpdateUser 更新用户
     * </pre>
     */
    public void updateUser(apollo.system_rbac.SystemRBACClass.UpdateUserRequest request,
        io.grpc.stub.StreamObserver<com.google.protobuf.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SystemRBACServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SystemRBACServiceBlockingStub> {
    private SystemRBACServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemRBACServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemRBACServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateRole 创建角色。创建角色的时候可以选择当前角色对应的资源
     * </pre>
     */
    public com.google.protobuf.Empty createRole(apollo.system_rbac.SystemRBACClass.CreateRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteRole 删除角色
     * </pre>
     */
    public com.google.protobuf.Empty deleteRole(apollo.system_rbac.SystemRBACClass.DeleteRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateRole 更新角色。和CreateRole接口的参数一致。org_code和role_code将组成唯一索引
     * </pre>
     */
    public com.google.protobuf.Empty updateRole(apollo.system_rbac.SystemRBACClass.CreateRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateRoleResourceRequest 取消角色和资源的关联
     * </pre>
     */
    public com.google.protobuf.Empty updateRoleResource(apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRoleResourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * EnableRole 角色启停
     * </pre>
     */
    public com.google.protobuf.Empty enableRole(apollo.system_rbac.SystemRBACClass.EnableRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableRoleMethod(), getCallOptions(), request);
    }

    /**
     */
    public apollo.system_rbac.SystemRBACClass.Role getRole(apollo.system_rbac.SystemRBACClass.GetRoleRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRoleMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListRoles 角色列表。如果不设置page和pageSize默认查询所有的角色
     * </pre>
     */
    public apollo.system_rbac.SystemRBACClass.ListRolesResponse listRoles(apollo.system_rbac.SystemRBACClass.ListRolesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListRolesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * AssignRoles 用户和角色关联
     * </pre>
     */
    public com.google.protobuf.Empty assignRoles(apollo.system_rbac.SystemRBACClass.AssignRolesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAssignRolesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * CreateResource 创建资源
     * </pre>
     */
    public com.google.protobuf.Empty createResource(apollo.system_rbac.SystemRBACClass.CreateResourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateResourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListResources 资源列表
     * </pre>
     */
    public apollo.system_rbac.SystemRBACClass.ListResourceResponse listResources(apollo.system_rbac.SystemRBACClass.ListResourcesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListResourcesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * DeleteResources 删除资源
     * </pre>
     */
    public com.google.protobuf.Empty deleteResources(apollo.system_rbac.SystemRBACClass.DeleteResourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteResourcesMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateResource 更新资源
     * </pre>
     */
    public com.google.protobuf.Empty updateResource(apollo.system_rbac.SystemRBACClass.CreateResourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateResourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * EnableResource 启停资源
     * </pre>
     */
    public com.google.protobuf.Empty enableResource(apollo.system_rbac.SystemRBACClass.EnableResourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEnableResourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetResource 获取资源详情
     * </pre>
     */
    public apollo.system_rbac.SystemRBACClass.Resource getResource(apollo.system_rbac.SystemRBACClass.GetResourceRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetResourceMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * GetPermissions 获取用户在指定机构下的资源
     * </pre>
     */
    public apollo.system_rbac.SystemRBACClass.GetPermissionsResponse getPermissions(apollo.system_rbac.SystemRBACClass.GetPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPermissionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ListUsers 用户列表
     * </pre>
     */
    public apollo.system_rbac.SystemRBACClass.ListUserResponse listUsers(apollo.system_rbac.SystemRBACClass.ListUsersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListUsersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * FetchUser 获取用户详情
     * </pre>
     */
    public apollo.system_rbac.SystemRBACClass.User fetchUser(apollo.system_rbac.SystemRBACClass.FetchUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getFetchUserMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * UpdateUser 更新用户
     * </pre>
     */
    public com.google.protobuf.Empty updateUser(apollo.system_rbac.SystemRBACClass.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateUserMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SystemRBACServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SystemRBACServiceFutureStub> {
    private SystemRBACServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SystemRBACServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SystemRBACServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * CreateRole 创建角色。创建角色的时候可以选择当前角色对应的资源
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createRole(
        apollo.system_rbac.SystemRBACClass.CreateRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteRole 删除角色
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteRole(
        apollo.system_rbac.SystemRBACClass.DeleteRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateRole 更新角色。和CreateRole接口的参数一致。org_code和role_code将组成唯一索引
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateRole(
        apollo.system_rbac.SystemRBACClass.CreateRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateRoleResourceRequest 取消角色和资源的关联
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateRoleResource(
        apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRoleResourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * EnableRole 角色启停
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> enableRole(
        apollo.system_rbac.SystemRBACClass.EnableRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableRoleMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_rbac.SystemRBACClass.Role> getRole(
        apollo.system_rbac.SystemRBACClass.GetRoleRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRoleMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListRoles 角色列表。如果不设置page和pageSize默认查询所有的角色
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_rbac.SystemRBACClass.ListRolesResponse> listRoles(
        apollo.system_rbac.SystemRBACClass.ListRolesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListRolesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * AssignRoles 用户和角色关联
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> assignRoles(
        apollo.system_rbac.SystemRBACClass.AssignRolesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAssignRolesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * CreateResource 创建资源
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> createResource(
        apollo.system_rbac.SystemRBACClass.CreateResourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateResourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListResources 资源列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_rbac.SystemRBACClass.ListResourceResponse> listResources(
        apollo.system_rbac.SystemRBACClass.ListResourcesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListResourcesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * DeleteResources 删除资源
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> deleteResources(
        apollo.system_rbac.SystemRBACClass.DeleteResourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteResourcesMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateResource 更新资源
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateResource(
        apollo.system_rbac.SystemRBACClass.CreateResourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateResourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * EnableResource 启停资源
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> enableResource(
        apollo.system_rbac.SystemRBACClass.EnableResourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEnableResourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetResource 获取资源详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_rbac.SystemRBACClass.Resource> getResource(
        apollo.system_rbac.SystemRBACClass.GetResourceRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetResourceMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * GetPermissions 获取用户在指定机构下的资源
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_rbac.SystemRBACClass.GetPermissionsResponse> getPermissions(
        apollo.system_rbac.SystemRBACClass.GetPermissionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPermissionsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ListUsers 用户列表
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_rbac.SystemRBACClass.ListUserResponse> listUsers(
        apollo.system_rbac.SystemRBACClass.ListUsersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListUsersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * FetchUser 获取用户详情
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<apollo.system_rbac.SystemRBACClass.User> fetchUser(
        apollo.system_rbac.SystemRBACClass.FetchUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getFetchUserMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * UpdateUser 更新用户
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.google.protobuf.Empty> updateUser(
        apollo.system_rbac.SystemRBACClass.UpdateUserRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateUserMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_ROLE = 0;
  private static final int METHODID_DELETE_ROLE = 1;
  private static final int METHODID_UPDATE_ROLE = 2;
  private static final int METHODID_UPDATE_ROLE_RESOURCE = 3;
  private static final int METHODID_ENABLE_ROLE = 4;
  private static final int METHODID_GET_ROLE = 5;
  private static final int METHODID_LIST_ROLES = 6;
  private static final int METHODID_ASSIGN_ROLES = 7;
  private static final int METHODID_CREATE_RESOURCE = 8;
  private static final int METHODID_LIST_RESOURCES = 9;
  private static final int METHODID_DELETE_RESOURCES = 10;
  private static final int METHODID_UPDATE_RESOURCE = 11;
  private static final int METHODID_ENABLE_RESOURCE = 12;
  private static final int METHODID_GET_RESOURCE = 13;
  private static final int METHODID_GET_PERMISSIONS = 14;
  private static final int METHODID_LIST_USERS = 15;
  private static final int METHODID_FETCH_USER = 16;
  private static final int METHODID_UPDATE_USER = 17;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SystemRBACServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SystemRBACServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_ROLE:
          serviceImpl.createRole((apollo.system_rbac.SystemRBACClass.CreateRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_DELETE_ROLE:
          serviceImpl.deleteRole((apollo.system_rbac.SystemRBACClass.DeleteRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_ROLE:
          serviceImpl.updateRole((apollo.system_rbac.SystemRBACClass.CreateRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_ROLE_RESOURCE:
          serviceImpl.updateRoleResource((apollo.system_rbac.SystemRBACClass.UpdateRoleResourceRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_ENABLE_ROLE:
          serviceImpl.enableRole((apollo.system_rbac.SystemRBACClass.EnableRoleRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_ROLE:
          serviceImpl.getRole((apollo.system_rbac.SystemRBACClass.GetRoleRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.Role>) responseObserver);
          break;
        case METHODID_LIST_ROLES:
          serviceImpl.listRoles((apollo.system_rbac.SystemRBACClass.ListRolesRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListRolesResponse>) responseObserver);
          break;
        case METHODID_ASSIGN_ROLES:
          serviceImpl.assignRoles((apollo.system_rbac.SystemRBACClass.AssignRolesRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_CREATE_RESOURCE:
          serviceImpl.createResource((apollo.system_rbac.SystemRBACClass.CreateResourceRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_LIST_RESOURCES:
          serviceImpl.listResources((apollo.system_rbac.SystemRBACClass.ListResourcesRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListResourceResponse>) responseObserver);
          break;
        case METHODID_DELETE_RESOURCES:
          serviceImpl.deleteResources((apollo.system_rbac.SystemRBACClass.DeleteResourceRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_UPDATE_RESOURCE:
          serviceImpl.updateResource((apollo.system_rbac.SystemRBACClass.CreateResourceRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_ENABLE_RESOURCE:
          serviceImpl.enableResource((apollo.system_rbac.SystemRBACClass.EnableResourceRequest) request,
              (io.grpc.stub.StreamObserver<com.google.protobuf.Empty>) responseObserver);
          break;
        case METHODID_GET_RESOURCE:
          serviceImpl.getResource((apollo.system_rbac.SystemRBACClass.GetResourceRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.Resource>) responseObserver);
          break;
        case METHODID_GET_PERMISSIONS:
          serviceImpl.getPermissions((apollo.system_rbac.SystemRBACClass.GetPermissionsRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.GetPermissionsResponse>) responseObserver);
          break;
        case METHODID_LIST_USERS:
          serviceImpl.listUsers((apollo.system_rbac.SystemRBACClass.ListUsersRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.ListUserResponse>) responseObserver);
          break;
        case METHODID_FETCH_USER:
          serviceImpl.fetchUser((apollo.system_rbac.SystemRBACClass.FetchUserRequest) request,
              (io.grpc.stub.StreamObserver<apollo.system_rbac.SystemRBACClass.User>) responseObserver);
          break;
        case METHODID_UPDATE_USER:
          serviceImpl.updateUser((apollo.system_rbac.SystemRBACClass.UpdateUserRequest) request,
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

  private static abstract class SystemRBACServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SystemRBACServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return apollo.system_rbac.SystemRBACClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SystemRBACService");
    }
  }

  private static final class SystemRBACServiceFileDescriptorSupplier
      extends SystemRBACServiceBaseDescriptorSupplier {
    SystemRBACServiceFileDescriptorSupplier() {}
  }

  private static final class SystemRBACServiceMethodDescriptorSupplier
      extends SystemRBACServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SystemRBACServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SystemRBACServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SystemRBACServiceFileDescriptorSupplier())
              .addMethod(getCreateRoleMethod())
              .addMethod(getDeleteRoleMethod())
              .addMethod(getUpdateRoleMethod())
              .addMethod(getUpdateRoleResourceMethod())
              .addMethod(getEnableRoleMethod())
              .addMethod(getGetRoleMethod())
              .addMethod(getListRolesMethod())
              .addMethod(getAssignRolesMethod())
              .addMethod(getCreateResourceMethod())
              .addMethod(getListResourcesMethod())
              .addMethod(getDeleteResourcesMethod())
              .addMethod(getUpdateResourceMethod())
              .addMethod(getEnableResourceMethod())
              .addMethod(getGetResourceMethod())
              .addMethod(getGetPermissionsMethod())
              .addMethod(getListUsersMethod())
              .addMethod(getFetchUserMethod())
              .addMethod(getUpdateUserMethod())
              .build();
        }
      }
    }
    return result;
  }
}
