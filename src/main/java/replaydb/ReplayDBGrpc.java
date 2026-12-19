package replaydb;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * Der API-Service: Append/ReadStream/ReadAll/Get/SetStreamMetadata sind unäre
 * bzw. server-streaming RPCs, Subscribe das bidirektionale
 * Subscription-Protokoll (DESIGN.md 7.3). Fehler kommen als gRPC-Status mit
 * maschinell auswertbaren Rich-Error-Details (ErrorDetail unten), kodiert in
 * tonic::Status.details() — siehe crates/replaydb-proto/src/error_details.rs.
 * </pre>
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class ReplayDBGrpc {

  private ReplayDBGrpc() {}

  public static final java.lang.String SERVICE_NAME = "replaydb.ReplayDB";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.AppendRequest,
      replaydb.Replaydb.AppendResponse> getAppendMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Append",
      requestType = replaydb.Replaydb.AppendRequest.class,
      responseType = replaydb.Replaydb.AppendResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.AppendRequest,
      replaydb.Replaydb.AppendResponse> getAppendMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.AppendRequest, replaydb.Replaydb.AppendResponse> getAppendMethod;
    if ((getAppendMethod = ReplayDBGrpc.getAppendMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getAppendMethod = ReplayDBGrpc.getAppendMethod) == null) {
          ReplayDBGrpc.getAppendMethod = getAppendMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.AppendRequest, replaydb.Replaydb.AppendResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Append"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.AppendRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.AppendResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("Append"))
              .build();
        }
      }
    }
    return getAppendMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ReadStreamRequest,
      replaydb.Replaydb.ReadResult> getReadStreamMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReadStream",
      requestType = replaydb.Replaydb.ReadStreamRequest.class,
      responseType = replaydb.Replaydb.ReadResult.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ReadStreamRequest,
      replaydb.Replaydb.ReadResult> getReadStreamMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ReadStreamRequest, replaydb.Replaydb.ReadResult> getReadStreamMethod;
    if ((getReadStreamMethod = ReplayDBGrpc.getReadStreamMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getReadStreamMethod = ReplayDBGrpc.getReadStreamMethod) == null) {
          ReplayDBGrpc.getReadStreamMethod = getReadStreamMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ReadStreamRequest, replaydb.Replaydb.ReadResult>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReadStream"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ReadStreamRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ReadResult.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ReadStream"))
              .build();
        }
      }
    }
    return getReadStreamMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ReadAllRequest,
      replaydb.Replaydb.ReadResult> getReadAllMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReadAll",
      requestType = replaydb.Replaydb.ReadAllRequest.class,
      responseType = replaydb.Replaydb.ReadResult.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ReadAllRequest,
      replaydb.Replaydb.ReadResult> getReadAllMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ReadAllRequest, replaydb.Replaydb.ReadResult> getReadAllMethod;
    if ((getReadAllMethod = ReplayDBGrpc.getReadAllMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getReadAllMethod = ReplayDBGrpc.getReadAllMethod) == null) {
          ReplayDBGrpc.getReadAllMethod = getReadAllMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ReadAllRequest, replaydb.Replaydb.ReadResult>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReadAll"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ReadAllRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ReadResult.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ReadAll"))
              .build();
        }
      }
    }
    return getReadAllMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.SubscribeRequest,
      replaydb.Replaydb.SubMessage> getSubscribeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Subscribe",
      requestType = replaydb.Replaydb.SubscribeRequest.class,
      responseType = replaydb.Replaydb.SubMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.SubscribeRequest,
      replaydb.Replaydb.SubMessage> getSubscribeMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.SubscribeRequest, replaydb.Replaydb.SubMessage> getSubscribeMethod;
    if ((getSubscribeMethod = ReplayDBGrpc.getSubscribeMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getSubscribeMethod = ReplayDBGrpc.getSubscribeMethod) == null) {
          ReplayDBGrpc.getSubscribeMethod = getSubscribeMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.SubscribeRequest, replaydb.Replaydb.SubMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Subscribe"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SubscribeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SubMessage.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("Subscribe"))
              .build();
        }
      }
    }
    return getSubscribeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.GetStreamInfoRequest,
      replaydb.Replaydb.StreamInfo> getGetStreamInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetStreamInfo",
      requestType = replaydb.Replaydb.GetStreamInfoRequest.class,
      responseType = replaydb.Replaydb.StreamInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.GetStreamInfoRequest,
      replaydb.Replaydb.StreamInfo> getGetStreamInfoMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.GetStreamInfoRequest, replaydb.Replaydb.StreamInfo> getGetStreamInfoMethod;
    if ((getGetStreamInfoMethod = ReplayDBGrpc.getGetStreamInfoMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getGetStreamInfoMethod = ReplayDBGrpc.getGetStreamInfoMethod) == null) {
          ReplayDBGrpc.getGetStreamInfoMethod = getGetStreamInfoMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.GetStreamInfoRequest, replaydb.Replaydb.StreamInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetStreamInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetStreamInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.StreamInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("GetStreamInfo"))
              .build();
        }
      }
    }
    return getGetStreamInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.SetStreamMetadataRequest,
      replaydb.Replaydb.StreamInfo> getSetStreamMetadataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetStreamMetadata",
      requestType = replaydb.Replaydb.SetStreamMetadataRequest.class,
      responseType = replaydb.Replaydb.StreamInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.SetStreamMetadataRequest,
      replaydb.Replaydb.StreamInfo> getSetStreamMetadataMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.SetStreamMetadataRequest, replaydb.Replaydb.StreamInfo> getSetStreamMetadataMethod;
    if ((getSetStreamMetadataMethod = ReplayDBGrpc.getSetStreamMetadataMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getSetStreamMetadataMethod = ReplayDBGrpc.getSetStreamMetadataMethod) == null) {
          ReplayDBGrpc.getSetStreamMetadataMethod = getSetStreamMetadataMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.SetStreamMetadataRequest, replaydb.Replaydb.StreamInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetStreamMetadata"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SetStreamMetadataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.StreamInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("SetStreamMetadata"))
              .build();
        }
      }
    }
    return getSetStreamMetadataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.CreateSubscriptionRequest,
      replaydb.Replaydb.SubscriptionInfo> getCreateSubscriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateSubscription",
      requestType = replaydb.Replaydb.CreateSubscriptionRequest.class,
      responseType = replaydb.Replaydb.SubscriptionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.CreateSubscriptionRequest,
      replaydb.Replaydb.SubscriptionInfo> getCreateSubscriptionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.CreateSubscriptionRequest, replaydb.Replaydb.SubscriptionInfo> getCreateSubscriptionMethod;
    if ((getCreateSubscriptionMethod = ReplayDBGrpc.getCreateSubscriptionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getCreateSubscriptionMethod = ReplayDBGrpc.getCreateSubscriptionMethod) == null) {
          ReplayDBGrpc.getCreateSubscriptionMethod = getCreateSubscriptionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.CreateSubscriptionRequest, replaydb.Replaydb.SubscriptionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateSubscription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.CreateSubscriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SubscriptionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("CreateSubscription"))
              .build();
        }
      }
    }
    return getCreateSubscriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.UpdateSubscriptionRequest,
      replaydb.Replaydb.SubscriptionInfo> getUpdateSubscriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateSubscription",
      requestType = replaydb.Replaydb.UpdateSubscriptionRequest.class,
      responseType = replaydb.Replaydb.SubscriptionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.UpdateSubscriptionRequest,
      replaydb.Replaydb.SubscriptionInfo> getUpdateSubscriptionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.UpdateSubscriptionRequest, replaydb.Replaydb.SubscriptionInfo> getUpdateSubscriptionMethod;
    if ((getUpdateSubscriptionMethod = ReplayDBGrpc.getUpdateSubscriptionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getUpdateSubscriptionMethod = ReplayDBGrpc.getUpdateSubscriptionMethod) == null) {
          ReplayDBGrpc.getUpdateSubscriptionMethod = getUpdateSubscriptionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.UpdateSubscriptionRequest, replaydb.Replaydb.SubscriptionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateSubscription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.UpdateSubscriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SubscriptionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("UpdateSubscription"))
              .build();
        }
      }
    }
    return getUpdateSubscriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteSubscriptionRequest,
      replaydb.Replaydb.DeleteSubscriptionResponse> getDeleteSubscriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteSubscription",
      requestType = replaydb.Replaydb.DeleteSubscriptionRequest.class,
      responseType = replaydb.Replaydb.DeleteSubscriptionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteSubscriptionRequest,
      replaydb.Replaydb.DeleteSubscriptionResponse> getDeleteSubscriptionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteSubscriptionRequest, replaydb.Replaydb.DeleteSubscriptionResponse> getDeleteSubscriptionMethod;
    if ((getDeleteSubscriptionMethod = ReplayDBGrpc.getDeleteSubscriptionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getDeleteSubscriptionMethod = ReplayDBGrpc.getDeleteSubscriptionMethod) == null) {
          ReplayDBGrpc.getDeleteSubscriptionMethod = getDeleteSubscriptionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.DeleteSubscriptionRequest, replaydb.Replaydb.DeleteSubscriptionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteSubscription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeleteSubscriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeleteSubscriptionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("DeleteSubscription"))
              .build();
        }
      }
    }
    return getDeleteSubscriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.GetSubscriptionInfoRequest,
      replaydb.Replaydb.SubscriptionInfo> getGetSubscriptionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSubscriptionInfo",
      requestType = replaydb.Replaydb.GetSubscriptionInfoRequest.class,
      responseType = replaydb.Replaydb.SubscriptionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.GetSubscriptionInfoRequest,
      replaydb.Replaydb.SubscriptionInfo> getGetSubscriptionInfoMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.GetSubscriptionInfoRequest, replaydb.Replaydb.SubscriptionInfo> getGetSubscriptionInfoMethod;
    if ((getGetSubscriptionInfoMethod = ReplayDBGrpc.getGetSubscriptionInfoMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getGetSubscriptionInfoMethod = ReplayDBGrpc.getGetSubscriptionInfoMethod) == null) {
          ReplayDBGrpc.getGetSubscriptionInfoMethod = getGetSubscriptionInfoMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.GetSubscriptionInfoRequest, replaydb.Replaydb.SubscriptionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSubscriptionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetSubscriptionInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SubscriptionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("GetSubscriptionInfo"))
              .build();
        }
      }
    }
    return getGetSubscriptionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ResetSubscriptionRequest,
      replaydb.Replaydb.SubscriptionInfo> getResetSubscriptionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetSubscription",
      requestType = replaydb.Replaydb.ResetSubscriptionRequest.class,
      responseType = replaydb.Replaydb.SubscriptionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ResetSubscriptionRequest,
      replaydb.Replaydb.SubscriptionInfo> getResetSubscriptionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ResetSubscriptionRequest, replaydb.Replaydb.SubscriptionInfo> getResetSubscriptionMethod;
    if ((getResetSubscriptionMethod = ReplayDBGrpc.getResetSubscriptionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getResetSubscriptionMethod = ReplayDBGrpc.getResetSubscriptionMethod) == null) {
          ReplayDBGrpc.getResetSubscriptionMethod = getResetSubscriptionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ResetSubscriptionRequest, replaydb.Replaydb.SubscriptionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetSubscription"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ResetSubscriptionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SubscriptionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ResetSubscription"))
              .build();
        }
      }
    }
    return getResetSubscriptionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ReplayDeadLettersRequest,
      replaydb.Replaydb.DeadLetterOpResponse> getReplayDeadLettersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReplayDeadLetters",
      requestType = replaydb.Replaydb.ReplayDeadLettersRequest.class,
      responseType = replaydb.Replaydb.DeadLetterOpResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ReplayDeadLettersRequest,
      replaydb.Replaydb.DeadLetterOpResponse> getReplayDeadLettersMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ReplayDeadLettersRequest, replaydb.Replaydb.DeadLetterOpResponse> getReplayDeadLettersMethod;
    if ((getReplayDeadLettersMethod = ReplayDBGrpc.getReplayDeadLettersMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getReplayDeadLettersMethod = ReplayDBGrpc.getReplayDeadLettersMethod) == null) {
          ReplayDBGrpc.getReplayDeadLettersMethod = getReplayDeadLettersMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ReplayDeadLettersRequest, replaydb.Replaydb.DeadLetterOpResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReplayDeadLetters"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ReplayDeadLettersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeadLetterOpResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ReplayDeadLetters"))
              .build();
        }
      }
    }
    return getReplayDeadLettersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ResolveDeadLettersRequest,
      replaydb.Replaydb.DeadLetterOpResponse> getResolveDeadLettersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResolveDeadLetters",
      requestType = replaydb.Replaydb.ResolveDeadLettersRequest.class,
      responseType = replaydb.Replaydb.DeadLetterOpResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ResolveDeadLettersRequest,
      replaydb.Replaydb.DeadLetterOpResponse> getResolveDeadLettersMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ResolveDeadLettersRequest, replaydb.Replaydb.DeadLetterOpResponse> getResolveDeadLettersMethod;
    if ((getResolveDeadLettersMethod = ReplayDBGrpc.getResolveDeadLettersMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getResolveDeadLettersMethod = ReplayDBGrpc.getResolveDeadLettersMethod) == null) {
          ReplayDBGrpc.getResolveDeadLettersMethod = getResolveDeadLettersMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ResolveDeadLettersRequest, replaydb.Replaydb.DeadLetterOpResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResolveDeadLetters"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ResolveDeadLettersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeadLetterOpResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ResolveDeadLetters"))
              .build();
        }
      }
    }
    return getResolveDeadLettersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.CreateProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getCreateProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateProjection",
      requestType = replaydb.Replaydb.CreateProjectionRequest.class,
      responseType = replaydb.Replaydb.ProjectionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.CreateProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getCreateProjectionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.CreateProjectionRequest, replaydb.Replaydb.ProjectionInfo> getCreateProjectionMethod;
    if ((getCreateProjectionMethod = ReplayDBGrpc.getCreateProjectionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getCreateProjectionMethod = ReplayDBGrpc.getCreateProjectionMethod) == null) {
          ReplayDBGrpc.getCreateProjectionMethod = getCreateProjectionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.CreateProjectionRequest, replaydb.Replaydb.ProjectionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.CreateProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ProjectionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("CreateProjection"))
              .build();
        }
      }
    }
    return getCreateProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.UpdateProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getUpdateProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateProjection",
      requestType = replaydb.Replaydb.UpdateProjectionRequest.class,
      responseType = replaydb.Replaydb.ProjectionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.UpdateProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getUpdateProjectionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.UpdateProjectionRequest, replaydb.Replaydb.ProjectionInfo> getUpdateProjectionMethod;
    if ((getUpdateProjectionMethod = ReplayDBGrpc.getUpdateProjectionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getUpdateProjectionMethod = ReplayDBGrpc.getUpdateProjectionMethod) == null) {
          ReplayDBGrpc.getUpdateProjectionMethod = getUpdateProjectionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.UpdateProjectionRequest, replaydb.Replaydb.ProjectionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.UpdateProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ProjectionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("UpdateProjection"))
              .build();
        }
      }
    }
    return getUpdateProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteProjectionRequest,
      replaydb.Replaydb.DeleteProjectionResponse> getDeleteProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteProjection",
      requestType = replaydb.Replaydb.DeleteProjectionRequest.class,
      responseType = replaydb.Replaydb.DeleteProjectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteProjectionRequest,
      replaydb.Replaydb.DeleteProjectionResponse> getDeleteProjectionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteProjectionRequest, replaydb.Replaydb.DeleteProjectionResponse> getDeleteProjectionMethod;
    if ((getDeleteProjectionMethod = ReplayDBGrpc.getDeleteProjectionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getDeleteProjectionMethod = ReplayDBGrpc.getDeleteProjectionMethod) == null) {
          ReplayDBGrpc.getDeleteProjectionMethod = getDeleteProjectionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.DeleteProjectionRequest, replaydb.Replaydb.DeleteProjectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeleteProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeleteProjectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("DeleteProjection"))
              .build();
        }
      }
    }
    return getDeleteProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.StartProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getStartProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StartProjection",
      requestType = replaydb.Replaydb.StartProjectionRequest.class,
      responseType = replaydb.Replaydb.ProjectionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.StartProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getStartProjectionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.StartProjectionRequest, replaydb.Replaydb.ProjectionInfo> getStartProjectionMethod;
    if ((getStartProjectionMethod = ReplayDBGrpc.getStartProjectionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getStartProjectionMethod = ReplayDBGrpc.getStartProjectionMethod) == null) {
          ReplayDBGrpc.getStartProjectionMethod = getStartProjectionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.StartProjectionRequest, replaydb.Replaydb.ProjectionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StartProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.StartProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ProjectionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("StartProjection"))
              .build();
        }
      }
    }
    return getStartProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.StopProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getStopProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "StopProjection",
      requestType = replaydb.Replaydb.StopProjectionRequest.class,
      responseType = replaydb.Replaydb.ProjectionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.StopProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getStopProjectionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.StopProjectionRequest, replaydb.Replaydb.ProjectionInfo> getStopProjectionMethod;
    if ((getStopProjectionMethod = ReplayDBGrpc.getStopProjectionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getStopProjectionMethod = ReplayDBGrpc.getStopProjectionMethod) == null) {
          ReplayDBGrpc.getStopProjectionMethod = getStopProjectionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.StopProjectionRequest, replaydb.Replaydb.ProjectionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "StopProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.StopProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ProjectionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("StopProjection"))
              .build();
        }
      }
    }
    return getStopProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ResetProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getResetProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ResetProjection",
      requestType = replaydb.Replaydb.ResetProjectionRequest.class,
      responseType = replaydb.Replaydb.ProjectionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ResetProjectionRequest,
      replaydb.Replaydb.ProjectionInfo> getResetProjectionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ResetProjectionRequest, replaydb.Replaydb.ProjectionInfo> getResetProjectionMethod;
    if ((getResetProjectionMethod = ReplayDBGrpc.getResetProjectionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getResetProjectionMethod = ReplayDBGrpc.getResetProjectionMethod) == null) {
          ReplayDBGrpc.getResetProjectionMethod = getResetProjectionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ResetProjectionRequest, replaydb.Replaydb.ProjectionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ResetProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ResetProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ProjectionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ResetProjection"))
              .build();
        }
      }
    }
    return getResetProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.GetProjectionInfoRequest,
      replaydb.Replaydb.ProjectionInfo> getGetProjectionInfoMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProjectionInfo",
      requestType = replaydb.Replaydb.GetProjectionInfoRequest.class,
      responseType = replaydb.Replaydb.ProjectionInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.GetProjectionInfoRequest,
      replaydb.Replaydb.ProjectionInfo> getGetProjectionInfoMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.GetProjectionInfoRequest, replaydb.Replaydb.ProjectionInfo> getGetProjectionInfoMethod;
    if ((getGetProjectionInfoMethod = ReplayDBGrpc.getGetProjectionInfoMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getGetProjectionInfoMethod = ReplayDBGrpc.getGetProjectionInfoMethod) == null) {
          ReplayDBGrpc.getGetProjectionInfoMethod = getGetProjectionInfoMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.GetProjectionInfoRequest, replaydb.Replaydb.ProjectionInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProjectionInfo"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetProjectionInfoRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ProjectionInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("GetProjectionInfo"))
              .build();
        }
      }
    }
    return getGetProjectionInfoMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.GetModelRequest,
      replaydb.Replaydb.GetModelResponse> getGetModelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetModel",
      requestType = replaydb.Replaydb.GetModelRequest.class,
      responseType = replaydb.Replaydb.GetModelResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.GetModelRequest,
      replaydb.Replaydb.GetModelResponse> getGetModelMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.GetModelRequest, replaydb.Replaydb.GetModelResponse> getGetModelMethod;
    if ((getGetModelMethod = ReplayDBGrpc.getGetModelMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getGetModelMethod = ReplayDBGrpc.getGetModelMethod) == null) {
          ReplayDBGrpc.getGetModelMethod = getGetModelMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.GetModelRequest, replaydb.Replaydb.GetModelResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetModel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetModelRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetModelResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("GetModel"))
              .build();
        }
      }
    }
    return getGetModelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ScanModelsRequest,
      replaydb.Replaydb.ModelEntry> getScanModelsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ScanModels",
      requestType = replaydb.Replaydb.ScanModelsRequest.class,
      responseType = replaydb.Replaydb.ModelEntry.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ScanModelsRequest,
      replaydb.Replaydb.ModelEntry> getScanModelsMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ScanModelsRequest, replaydb.Replaydb.ModelEntry> getScanModelsMethod;
    if ((getScanModelsMethod = ReplayDBGrpc.getScanModelsMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getScanModelsMethod = ReplayDBGrpc.getScanModelsMethod) == null) {
          ReplayDBGrpc.getScanModelsMethod = getScanModelsMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ScanModelsRequest, replaydb.Replaydb.ModelEntry>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ScanModels"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ScanModelsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ModelEntry.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ScanModels"))
              .build();
        }
      }
    }
    return getScanModelsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.IndexQueryRequest,
      replaydb.Replaydb.ModelEntry> getIndexQueryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "IndexQuery",
      requestType = replaydb.Replaydb.IndexQueryRequest.class,
      responseType = replaydb.Replaydb.ModelEntry.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.IndexQueryRequest,
      replaydb.Replaydb.ModelEntry> getIndexQueryMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.IndexQueryRequest, replaydb.Replaydb.ModelEntry> getIndexQueryMethod;
    if ((getIndexQueryMethod = ReplayDBGrpc.getIndexQueryMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getIndexQueryMethod = ReplayDBGrpc.getIndexQueryMethod) == null) {
          ReplayDBGrpc.getIndexQueryMethod = getIndexQueryMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.IndexQueryRequest, replaydb.Replaydb.ModelEntry>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "IndexQuery"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.IndexQueryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ModelEntry.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("IndexQuery"))
              .build();
        }
      }
    }
    return getIndexQueryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.WaitForProjectionRequest,
      replaydb.Replaydb.WaitForProjectionResponse> getWaitForProjectionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "WaitForProjection",
      requestType = replaydb.Replaydb.WaitForProjectionRequest.class,
      responseType = replaydb.Replaydb.WaitForProjectionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.WaitForProjectionRequest,
      replaydb.Replaydb.WaitForProjectionResponse> getWaitForProjectionMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.WaitForProjectionRequest, replaydb.Replaydb.WaitForProjectionResponse> getWaitForProjectionMethod;
    if ((getWaitForProjectionMethod = ReplayDBGrpc.getWaitForProjectionMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getWaitForProjectionMethod = ReplayDBGrpc.getWaitForProjectionMethod) == null) {
          ReplayDBGrpc.getWaitForProjectionMethod = getWaitForProjectionMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.WaitForProjectionRequest, replaydb.Replaydb.WaitForProjectionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "WaitForProjection"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.WaitForProjectionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.WaitForProjectionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("WaitForProjection"))
              .build();
        }
      }
    }
    return getWaitForProjectionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.SetSnapshotRequest,
      replaydb.Replaydb.SetSnapshotResponse> getSetSnapshotMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SetSnapshot",
      requestType = replaydb.Replaydb.SetSnapshotRequest.class,
      responseType = replaydb.Replaydb.SetSnapshotResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.SetSnapshotRequest,
      replaydb.Replaydb.SetSnapshotResponse> getSetSnapshotMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.SetSnapshotRequest, replaydb.Replaydb.SetSnapshotResponse> getSetSnapshotMethod;
    if ((getSetSnapshotMethod = ReplayDBGrpc.getSetSnapshotMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getSetSnapshotMethod = ReplayDBGrpc.getSetSnapshotMethod) == null) {
          ReplayDBGrpc.getSetSnapshotMethod = getSetSnapshotMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.SetSnapshotRequest, replaydb.Replaydb.SetSnapshotResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetSnapshot"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SetSnapshotRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SetSnapshotResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("SetSnapshot"))
              .build();
        }
      }
    }
    return getSetSnapshotMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.GetSnapshotRequest,
      replaydb.Replaydb.SnapshotInfo> getGetSnapshotMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSnapshot",
      requestType = replaydb.Replaydb.GetSnapshotRequest.class,
      responseType = replaydb.Replaydb.SnapshotInfo.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.GetSnapshotRequest,
      replaydb.Replaydb.SnapshotInfo> getGetSnapshotMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.GetSnapshotRequest, replaydb.Replaydb.SnapshotInfo> getGetSnapshotMethod;
    if ((getGetSnapshotMethod = ReplayDBGrpc.getGetSnapshotMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getGetSnapshotMethod = ReplayDBGrpc.getGetSnapshotMethod) == null) {
          ReplayDBGrpc.getGetSnapshotMethod = getGetSnapshotMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.GetSnapshotRequest, replaydb.Replaydb.SnapshotInfo>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSnapshot"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetSnapshotRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.SnapshotInfo.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("GetSnapshot"))
              .build();
        }
      }
    }
    return getGetSnapshotMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteSnapshotRequest,
      replaydb.Replaydb.DeleteSnapshotResponse> getDeleteSnapshotMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteSnapshot",
      requestType = replaydb.Replaydb.DeleteSnapshotRequest.class,
      responseType = replaydb.Replaydb.DeleteSnapshotResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteSnapshotRequest,
      replaydb.Replaydb.DeleteSnapshotResponse> getDeleteSnapshotMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.DeleteSnapshotRequest, replaydb.Replaydb.DeleteSnapshotResponse> getDeleteSnapshotMethod;
    if ((getDeleteSnapshotMethod = ReplayDBGrpc.getDeleteSnapshotMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getDeleteSnapshotMethod = ReplayDBGrpc.getDeleteSnapshotMethod) == null) {
          ReplayDBGrpc.getDeleteSnapshotMethod = getDeleteSnapshotMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.DeleteSnapshotRequest, replaydb.Replaydb.DeleteSnapshotResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteSnapshot"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeleteSnapshotRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.DeleteSnapshotResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("DeleteSnapshot"))
              .build();
        }
      }
    }
    return getDeleteSnapshotMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ServerStatsRequest,
      replaydb.Replaydb.ServerStatsResponse> getServerStatsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ServerStats",
      requestType = replaydb.Replaydb.ServerStatsRequest.class,
      responseType = replaydb.Replaydb.ServerStatsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ServerStatsRequest,
      replaydb.Replaydb.ServerStatsResponse> getServerStatsMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ServerStatsRequest, replaydb.Replaydb.ServerStatsResponse> getServerStatsMethod;
    if ((getServerStatsMethod = ReplayDBGrpc.getServerStatsMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getServerStatsMethod = ReplayDBGrpc.getServerStatsMethod) == null) {
          ReplayDBGrpc.getServerStatsMethod = getServerStatsMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ServerStatsRequest, replaydb.Replaydb.ServerStatsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ServerStats"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ServerStatsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ServerStatsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ServerStats"))
              .build();
        }
      }
    }
    return getServerStatsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.ListStreamsRequest,
      replaydb.Replaydb.ListStreamsResponse> getListStreamsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListStreams",
      requestType = replaydb.Replaydb.ListStreamsRequest.class,
      responseType = replaydb.Replaydb.ListStreamsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.ListStreamsRequest,
      replaydb.Replaydb.ListStreamsResponse> getListStreamsMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.ListStreamsRequest, replaydb.Replaydb.ListStreamsResponse> getListStreamsMethod;
    if ((getListStreamsMethod = ReplayDBGrpc.getListStreamsMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getListStreamsMethod = ReplayDBGrpc.getListStreamsMethod) == null) {
          ReplayDBGrpc.getListStreamsMethod = getListStreamsMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.ListStreamsRequest, replaydb.Replaydb.ListStreamsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListStreams"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ListStreamsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.ListStreamsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("ListStreams"))
              .build();
        }
      }
    }
    return getListStreamsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.BackupRequest,
      replaydb.Replaydb.BackupMessage> getBackupMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Backup",
      requestType = replaydb.Replaydb.BackupRequest.class,
      responseType = replaydb.Replaydb.BackupMessage.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.BackupRequest,
      replaydb.Replaydb.BackupMessage> getBackupMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.BackupRequest, replaydb.Replaydb.BackupMessage> getBackupMethod;
    if ((getBackupMethod = ReplayDBGrpc.getBackupMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getBackupMethod = ReplayDBGrpc.getBackupMethod) == null) {
          ReplayDBGrpc.getBackupMethod = getBackupMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.BackupRequest, replaydb.Replaydb.BackupMessage>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Backup"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.BackupRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.BackupMessage.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("Backup"))
              .build();
        }
      }
    }
    return getBackupMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.RestoreMessage,
      replaydb.Replaydb.RestoreResponse> getRestoreMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Restore",
      requestType = replaydb.Replaydb.RestoreMessage.class,
      responseType = replaydb.Replaydb.RestoreResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.RestoreMessage,
      replaydb.Replaydb.RestoreResponse> getRestoreMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.RestoreMessage, replaydb.Replaydb.RestoreResponse> getRestoreMethod;
    if ((getRestoreMethod = ReplayDBGrpc.getRestoreMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getRestoreMethod = ReplayDBGrpc.getRestoreMethod) == null) {
          ReplayDBGrpc.getRestoreMethod = getRestoreMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.RestoreMessage, replaydb.Replaydb.RestoreResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.CLIENT_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Restore"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.RestoreMessage.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.RestoreResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("Restore"))
              .build();
        }
      }
    }
    return getRestoreMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.PutSecretRequest,
      replaydb.Replaydb.PutSecretResponse> getPutSecretMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PutSecret",
      requestType = replaydb.Replaydb.PutSecretRequest.class,
      responseType = replaydb.Replaydb.PutSecretResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.PutSecretRequest,
      replaydb.Replaydb.PutSecretResponse> getPutSecretMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.PutSecretRequest, replaydb.Replaydb.PutSecretResponse> getPutSecretMethod;
    if ((getPutSecretMethod = ReplayDBGrpc.getPutSecretMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getPutSecretMethod = ReplayDBGrpc.getPutSecretMethod) == null) {
          ReplayDBGrpc.getPutSecretMethod = getPutSecretMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.PutSecretRequest, replaydb.Replaydb.PutSecretResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PutSecret"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.PutSecretRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.PutSecretResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("PutSecret"))
              .build();
        }
      }
    }
    return getPutSecretMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.GetSecretRequest,
      replaydb.Replaydb.GetSecretResponse> getGetSecretMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetSecret",
      requestType = replaydb.Replaydb.GetSecretRequest.class,
      responseType = replaydb.Replaydb.GetSecretResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.GetSecretRequest,
      replaydb.Replaydb.GetSecretResponse> getGetSecretMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.GetSecretRequest, replaydb.Replaydb.GetSecretResponse> getGetSecretMethod;
    if ((getGetSecretMethod = ReplayDBGrpc.getGetSecretMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getGetSecretMethod = ReplayDBGrpc.getGetSecretMethod) == null) {
          ReplayDBGrpc.getGetSecretMethod = getGetSecretMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.GetSecretRequest, replaydb.Replaydb.GetSecretResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetSecret"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetSecretRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.GetSecretResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("GetSecret"))
              .build();
        }
      }
    }
    return getGetSecretMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.EraseSecretRequest,
      replaydb.Replaydb.EraseSecretResponse> getEraseSecretMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EraseSecret",
      requestType = replaydb.Replaydb.EraseSecretRequest.class,
      responseType = replaydb.Replaydb.EraseSecretResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.EraseSecretRequest,
      replaydb.Replaydb.EraseSecretResponse> getEraseSecretMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.EraseSecretRequest, replaydb.Replaydb.EraseSecretResponse> getEraseSecretMethod;
    if ((getEraseSecretMethod = ReplayDBGrpc.getEraseSecretMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getEraseSecretMethod = ReplayDBGrpc.getEraseSecretMethod) == null) {
          ReplayDBGrpc.getEraseSecretMethod = getEraseSecretMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.EraseSecretRequest, replaydb.Replaydb.EraseSecretResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EraseSecret"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.EraseSecretRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.EraseSecretResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("EraseSecret"))
              .build();
        }
      }
    }
    return getEraseSecretMethod;
  }

  private static volatile io.grpc.MethodDescriptor<replaydb.Replaydb.EraseSubjectRequest,
      replaydb.Replaydb.EraseSubjectResponse> getEraseSubjectMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EraseSubject",
      requestType = replaydb.Replaydb.EraseSubjectRequest.class,
      responseType = replaydb.Replaydb.EraseSubjectResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<replaydb.Replaydb.EraseSubjectRequest,
      replaydb.Replaydb.EraseSubjectResponse> getEraseSubjectMethod() {
    io.grpc.MethodDescriptor<replaydb.Replaydb.EraseSubjectRequest, replaydb.Replaydb.EraseSubjectResponse> getEraseSubjectMethod;
    if ((getEraseSubjectMethod = ReplayDBGrpc.getEraseSubjectMethod) == null) {
      synchronized (ReplayDBGrpc.class) {
        if ((getEraseSubjectMethod = ReplayDBGrpc.getEraseSubjectMethod) == null) {
          ReplayDBGrpc.getEraseSubjectMethod = getEraseSubjectMethod =
              io.grpc.MethodDescriptor.<replaydb.Replaydb.EraseSubjectRequest, replaydb.Replaydb.EraseSubjectResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EraseSubject"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.EraseSubjectRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  replaydb.Replaydb.EraseSubjectResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ReplayDBMethodDescriptorSupplier("EraseSubject"))
              .build();
        }
      }
    }
    return getEraseSubjectMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ReplayDBStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReplayDBStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReplayDBStub>() {
        @java.lang.Override
        public ReplayDBStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReplayDBStub(channel, callOptions);
        }
      };
    return ReplayDBStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static ReplayDBBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReplayDBBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReplayDBBlockingV2Stub>() {
        @java.lang.Override
        public ReplayDBBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReplayDBBlockingV2Stub(channel, callOptions);
        }
      };
    return ReplayDBBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ReplayDBBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReplayDBBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReplayDBBlockingStub>() {
        @java.lang.Override
        public ReplayDBBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReplayDBBlockingStub(channel, callOptions);
        }
      };
    return ReplayDBBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ReplayDBFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ReplayDBFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ReplayDBFutureStub>() {
        @java.lang.Override
        public ReplayDBFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ReplayDBFutureStub(channel, callOptions);
        }
      };
    return ReplayDBFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * Der API-Service: Append/ReadStream/ReadAll/Get/SetStreamMetadata sind unäre
   * bzw. server-streaming RPCs, Subscribe das bidirektionale
   * Subscription-Protokoll (DESIGN.md 7.3). Fehler kommen als gRPC-Status mit
   * maschinell auswertbaren Rich-Error-Details (ErrorDetail unten), kodiert in
   * tonic::Status.details() — siehe crates/replaydb-proto/src/error_details.rs.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Atomarer Batch-Append: alles-oder-nichts, auch über mehrere Streams
     * hinweg (Transaktion, DESIGN.md 3). Dedup-Treffer innerhalb des Fensters
     * → Ack mit dem ursprünglichen Ergebnis (kein Fehler). Expected-Version-
     * Verstoß → Aborted + WrongExpectedVersionDetail.
     * </pre>
     */
    default void append(replaydb.Replaydb.AppendRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.AppendResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAppendMethod(), responseObserver);
    }

    /**
     * <pre>
     * Vorwärts-Lesen eines Streams ab `from_version`, aufsteigend nach
     * stream_version, max Events. Unbekannter Stream = leerer Stream (kein
     * Fehler). M1 nur vorwärts (Rückwärts-Scans sind M2-Engine-Arbeit).
     * </pre>
     */
    default void readStream(replaydb.Replaydb.ReadStreamRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ReadResult> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReadStreamMethod(), responseObserver);
    }

    /**
     * <pre>
     * Vorwärts-Lesen des globalen Logs ab `from_seq` (0 = vom Anfang, sonst
     * Events mit global_seq &gt;= from_seq), aufsteigend, max Events. Das Log ist
     * strikt append-only; alle geschriebenen Positionen bleiben lesbar.
     * </pre>
     */
    default void readAll(replaydb.Replaydb.ReadAllRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ReadResult> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReadAllMethod(), responseObserver);
    }

    /**
     * <pre>
     * Subscription: Catch-up ab der Startposition, dann nahtlos live im selben
     * Stream. Die ERSTE Client-Nachricht MUSS SubscribeStart sein; danach
     * folgen SubControl-Nachrichten (Credits, Acks). Details zu Named/
     * Ephemeral, Flow Control und Ack-Modi siehe unten bei den Messages.
     * </pre>
     */
    default io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscribeRequest> subscribe(
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubMessage> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getSubscribeMethod(), responseObserver);
    }

    /**
     * <pre>
     * Stream-Info; unbekannter Stream → StreamInfo.exists = false (kein Fehler).
     * </pre>
     */
    default void getStreamInfo(replaydb.Replaydb.GetStreamInfoRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.StreamInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetStreamInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * Setzt die Stream-Metadaten (vollständige Ersetzung) und liefert die neue
     * Stream-Info zurück.
     * </pre>
     */
    default void setStreamMetadata(replaydb.Replaydb.SetStreamMetadataRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.StreamInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetStreamMetadataMethod(), responseObserver);
    }

    /**
     * <pre>
     * ---- Subscription-Management (M2, T6.5) ----
     * Bewusste Konfiguration vor erstem Connect; Auto-Create mit Defaults beim
     * Subscribe bleibt möglich (bestehender Name → AlreadyExists).
     * </pre>
     */
    default void createSubscription(replaydb.Replaydb.CreateSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateSubscriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Ändert Konfiguration (Filter, Ack-Modus, Group, Delivery) — nur wenn
     * inaktiv (kein Member verbunden), sonst FailedPrecondition.
     * </pre>
     */
    default void updateSubscription(replaydb.Replaydb.UpdateSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateSubscriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Löscht ausschließlich Subscription-State; nur wenn inaktiv. Die
     * Dead-Letter-Queue bleibt als strikt append-only Stream erhalten.
     * </pre>
     */
    default void deleteSubscription(replaydb.Replaydb.DeleteSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteSubscriptionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteSubscriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Konfiguration, Checkpoint, DLQ-Größe, verbundene Member.
     * </pre>
     */
    default void getSubscriptionInfo(replaydb.Replaydb.GetSubscriptionInfoRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSubscriptionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * Setzt die Position nachträglich (auch auf frühere) — nur wenn inaktiv.
     * </pre>
     */
    default void resetSubscription(replaydb.Replaydb.ResetSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetSubscriptionMethod(), responseObserver);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters erneut zustellen (und als erledigt führen).
     * </pre>
     */
    default void replayDeadLetters(replaydb.Replaydb.ReplayDeadLettersRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeadLetterOpResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReplayDeadLettersMethod(), responseObserver);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters als erledigt markieren, ohne erneut zuzustellen.
     * </pre>
     */
    default void resolveDeadLetters(replaydb.Replaydb.ResolveDeadLettersRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeadLetterOpResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResolveDeadLettersMethod(), responseObserver);
    }

    /**
     * <pre>
     * ---- Projektions-Management (M3, T7.8/T7.9) ----
     * Projektionen sind bewusste Artefakte: Es gibt KEIN Auto-Create — sie
     * entstehen nur hier (bestehender Name → AlreadyExists). CreateProjection
     * legt die Konfiguration an und STARTET die Projektion sofort (Status
     * RUNNING in der Antwort). Update/Delete/Reset sind nur im inaktiven
     * Zustand (STOPPED/FAILED) erlaubt, sonst FailedPrecondition (M3.6.6);
     * unbekannter Name → NotFound.
     * </pre>
     */
    default void createProjection(replaydb.Replaydb.CreateProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Ändert Modul/Filter/Limits einer Projektion (None = Feld
     * unverändert); start_seq ist nicht änderbar — die Position ändert
     * ResetProjection. Blue/Green (M3.7): läuft in JEDEM Zustand als
     * Hintergrund-Rebuild in einem eigenen Schatten-Namensraum — die
     * aktive Projektion bleibt lesbar und schreibt weiter; der Server
     * schaltet atomar um, sobald der Schatten am Log-Head ist (beide
     * aktuell). Schlägt der Schatten fehl, bleibt die alte Konfiguration
     * aktiv (update_error meldet den Grund). Während des Updates sind
     * Start/Stop/Delete/Reset und ein weiteres Update mit
     * FailedPrecondition abgelehnt; der Stand ist über
     * ProjectionInfo.update_in_progress/update_error sichtbar.
     * </pre>
     */
    default void updateProjection(replaydb.Replaydb.UpdateProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Entfernt Konfiguration UND Read-Model-Staat (State, Index, Checkpoint
     * samt WASM-Modul-Datei); nur wenn inaktiv. Idempotent: unbekannter
     * Name → deleted = false (kein Fehler).
     * </pre>
     */
    default void deleteProjection(replaydb.Replaydb.DeleteProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteProjectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Inaktiv (STOPPED/FAILED) → RUNNING, Resume ab checkpoint + 1 (eine
     * FAILED-Projektion verwirft dabei ihren Fehlertext). Idempotent: auf
     * einer laufenden Projektion ein No-op. Der Server-Startup startet alle
     * als RUNNING markierten Projektionen automatisch.
     * </pre>
     */
    default void startProjection(replaydb.Replaydb.StartProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStartProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * RUNNING → STOPPED (Checkpoint bleibt stehen). Idempotent: auf einer
     * inaktiven Projektion ein No-op.
     * </pre>
     */
    default void stopProjection(replaydb.Replaydb.StopProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getStopProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Setzt den Checkpoint nachträglich (auch auf frühere) — nur wenn
     * inaktiv: Checkpoint = to_seq + Vakuum (Read-Model-Einträge &gt;
     * to_seq werden tombstoned); der Wiederaufbau passiert beim nächsten
     * Start (Resume ab to_seq + 1). to_seq = 0 = voller Rebuild.
     * </pre>
     */
    default void resetProjection(replaydb.Replaydb.ResetProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * Status, Checkpoint, Lag, WASM-Hash, Filter, Limits, Fehlertext,
     * Zähler (M3.6.6).
     * </pre>
     */
    default void getProjectionInfo(replaydb.Replaydb.GetProjectionInfoRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProjectionInfoMethod(), responseObserver);
    }

    /**
     * <pre>
     * ---- Query-API &amp; append-then-wait (M3, T7.8/T7.10/T7.11) ----
     * Liest den Read-Model-Staat einer Projektion live aus der LSM (inkl.
     * Memtable). Clients sehen Eventual Consistency — WaitForProjection
     * ist die read-your-writes-Brücke, GetProjectionInfo.lag die Diagnose
     * (M3.6.5).
     * </pre>
     */
    default void getModel(replaydb.Replaydb.GetModelRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.GetModelResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetModelMethod(), responseObserver);
    }

    /**
     * <pre>
     * Aufsteigender State-Scan; Paging über from_key (EXKLUSIV).
     * </pre>
     */
    default void scanModels(replaydb.Replaydb.ScanModelsRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ModelEntry> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getScanModelsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Index-Abfrage: der Server löst die passenden Index-Einträge zum
     * State-Eintrag auf; fehlende State-Keys werden ÜBERSPRUNGEN
     * (dokumentiert — die Projektion hält ihren Index selbst konsistent).
     * </pre>
     */
    default void indexQuery(replaydb.Replaydb.IndexQueryRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ModelEntry> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIndexQueryMethod(), responseObserver);
    }

    /**
     * <pre>
     * Blockt, bis die Projektion die Position erreicht hat (append-then-
     * wait, M3.6.4): RAM-Checkpoint &gt;= seq → sofort OK mit aktuellem
     * Checkpoint. Timeout → DeadlineExceeded; Projektion bei Aufruf oder
     * während des Wartens FAILED/STOPPED → FailedPrecondition — beides mit
     * projection_status-Rich-Detail.
     * </pre>
     */
    default void waitForProjection(replaydb.Replaydb.WaitForProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.WaitForProjectionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getWaitForProjectionMethod(), responseObserver);
    }

    /**
     * <pre>
     * ---- Snapshots (M3, T7.4/T7.8) ----
     * Client-supplied, opake Bytes (A8 — die DB kennt keine Aggregat-
     * Schemas); pro Stream genau ein Snapshot (überschreibt). Durable bei
     * Ack: synchroner LSM-Flush + fsync (M3.6.3) — Snapshots sind System-
     * State in der LSM, nicht Teil des Append-Logs.
     * </pre>
     */
    default void setSnapshot(replaydb.Replaydb.SetSnapshotRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SetSnapshotResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetSnapshotMethod(), responseObserver);
    }

    /**
     * <pre>
     * Liefert found/version/payload; kein Snapshot → found = false (kein
     * Fehler).
     * </pre>
     */
    default void getSnapshot(replaydb.Replaydb.GetSnapshotRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SnapshotInfo> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSnapshotMethod(), responseObserver);
    }

    /**
     * <pre>
     * Entfernt den Snapshot; idempotent (keiner da → deleted = false).
     * </pre>
     */
    default void deleteSnapshot(replaydb.Replaydb.DeleteSnapshotRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteSnapshotResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteSnapshotMethod(), responseObserver);
    }

    /**
     * <pre>
     * ---- Admin: Stats &amp; Stream-Listing (M4, T8.7) ----
     * Server-Statistik in einem RPC: Engine-Zähler aus `Engine::stats()`
     * (T8.4: Seqs, Index-Lag, Memtable, Tail, Log-Bytes/-Segmente, Runs)
     * plus Server-Aggregate (aktive Subscriptions/Projektionen, Uptime).
     * OTel mappt denselben Stand periodisch auf Metriken (M4.5.3); dieser
     * RPC ist die punktuelle Abfrage (Admin-CLI/REST). Rolle: admin (M4.4).
     * </pre>
     */
    default void serverStats(replaydb.Replaydb.ServerStatsRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ServerStatsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getServerStatsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Listet Streams über die Head-Map-Iteration der Engine (T8.4) mit
     * Präfix-Filter und Cursor-Paging; Antwort: sortierte StreamInfo-Seite.
     * Rolle: admin (M4.4).
     * </pre>
     */
    default void listStreams(replaydb.Replaydb.ListStreamsRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ListStreamsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListStreamsMethod(), responseObserver);
    }

    /**
     * <pre>
     * ---- Admin: Backup/Restore (M4, T8.7; B5/B6, M4.5.2) ----
     * Online-Backup (B5) als Server-Streaming: GENAU EIN BackupMessage mit
     * BackupHeader (fixierter Grenz-Stand + Dateifest), danach BackupChunk
     * je Datei, dateiweise sequenziell in ~1-MiB-Blöcken. Appends, Indexer
     * und Delivery laufen weiter (kurzer Quiesce + Lösch-Pin); nur EINE
     * Session zur Zeit — die zweite → FailedPrecondition mit
     * backup_error-Detail. Rolle: admin (M4.4).
     * </pre>
     */
    default void backup(replaydb.Replaydb.BackupRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.BackupMessage> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBackupMethod(), responseObserver);
    }

    /**
     * <pre>
     * Restore (B6) als Client-Streaming desselben Formats: RestoreMessage
     * mit RestoreStart (Ziel-Verzeichnis + BackupHeader), danach dieselben
     * BackupChunks. Der Server schreibt tmp + rename, verifiziert je Datei
     * SHA-256 und Vollständigkeit gegen den Header, fährt eine Recovery-
     * Probe auf dem Ziel und antwortet mit dem wiederhergestellten Stand.
     * Ziel-Regeln: nie das aktive Datenverzeichnis, nie ein nicht-leeres
     * Verzeichnis (sonst FailedPrecondition + backup_error). Ein laufender
     * Restore blockiert neue Backup-Sessions. Rolle: admin (M4.4).
     * </pre>
     */
    default io.grpc.stub.StreamObserver<replaydb.Replaydb.RestoreMessage> restore(
        io.grpc.stub.StreamObserver<replaydb.Replaydb.RestoreResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getRestoreMethod(), responseObserver);
    }

    /**
     * <pre>
     * Legt ein Secret an (secret_id leer → neue UUID, version = 1) oder
     * aktualisiert es (gesetzte secret_id → version + 1, subject muss
     * übereinstimmen). Antwort: vergebene (secret_id, version) für die
     * Referenz im folgenden Append (Put-vor-Append, Konzept Abschnitt 5A).
     * </pre>
     */
    default void putSecret(replaydb.Replaydb.PutSecretRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.PutSecretResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPutSecretMethod(), responseObserver);
    }

    /**
     * <pre>
     * Löst eine Referenz auf: Klartext nur gegen Authz + Audit-Log.
     * Unbekannt → NotFound; gelöscht → FailedPrecondition + secret_error
     * ("erased"). Rolle: writer.
     * </pre>
     */
    default void getSecret(replaydb.Replaydb.GetSecretRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.GetSecretResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetSecretMethod(), responseObserver);
    }

    /**
     * <pre>
     * Löscht eine einzelne Secret-Version (Tombstone im Vault-Log);
     * Auflösung liefert danach "erased". Der verschlüsselte Wert bleibt
     * physisch liegen (nur Subject-Erase zerstört den Schlüssel).
     * Rolle: admin.
     * </pre>
     */
    default void eraseSecret(replaydb.Replaydb.EraseSecretRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.EraseSecretResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEraseSecretMethod(), responseObserver);
    }

    /**
     * <pre>
     * Crypto-Shredding (DSGVO Art. 17): zerstört den Subject-Schlüssel —
     * ALLE Secrets des Subjects werden unlesbar, auch in alten Backups.
     * Antwort: Anzahl betroffener Secret-Versionen. Rolle: admin.
     * </pre>
     */
    default void eraseSubject(replaydb.Replaydb.EraseSubjectRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.EraseSubjectResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEraseSubjectMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ReplayDB.
   * <pre>
   * Der API-Service: Append/ReadStream/ReadAll/Get/SetStreamMetadata sind unäre
   * bzw. server-streaming RPCs, Subscribe das bidirektionale
   * Subscription-Protokoll (DESIGN.md 7.3). Fehler kommen als gRPC-Status mit
   * maschinell auswertbaren Rich-Error-Details (ErrorDetail unten), kodiert in
   * tonic::Status.details() — siehe crates/replaydb-proto/src/error_details.rs.
   * </pre>
   */
  public static abstract class ReplayDBImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ReplayDBGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ReplayDB.
   * <pre>
   * Der API-Service: Append/ReadStream/ReadAll/Get/SetStreamMetadata sind unäre
   * bzw. server-streaming RPCs, Subscribe das bidirektionale
   * Subscription-Protokoll (DESIGN.md 7.3). Fehler kommen als gRPC-Status mit
   * maschinell auswertbaren Rich-Error-Details (ErrorDetail unten), kodiert in
   * tonic::Status.details() — siehe crates/replaydb-proto/src/error_details.rs.
   * </pre>
   */
  public static final class ReplayDBStub
      extends io.grpc.stub.AbstractAsyncStub<ReplayDBStub> {
    private ReplayDBStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReplayDBStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReplayDBStub(channel, callOptions);
    }

    /**
     * <pre>
     * Atomarer Batch-Append: alles-oder-nichts, auch über mehrere Streams
     * hinweg (Transaktion, DESIGN.md 3). Dedup-Treffer innerhalb des Fensters
     * → Ack mit dem ursprünglichen Ergebnis (kein Fehler). Expected-Version-
     * Verstoß → Aborted + WrongExpectedVersionDetail.
     * </pre>
     */
    public void append(replaydb.Replaydb.AppendRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.AppendResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAppendMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Vorwärts-Lesen eines Streams ab `from_version`, aufsteigend nach
     * stream_version, max Events. Unbekannter Stream = leerer Stream (kein
     * Fehler). M1 nur vorwärts (Rückwärts-Scans sind M2-Engine-Arbeit).
     * </pre>
     */
    public void readStream(replaydb.Replaydb.ReadStreamRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ReadResult> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getReadStreamMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Vorwärts-Lesen des globalen Logs ab `from_seq` (0 = vom Anfang, sonst
     * Events mit global_seq &gt;= from_seq), aufsteigend, max Events. Das Log ist
     * strikt append-only; alle geschriebenen Positionen bleiben lesbar.
     * </pre>
     */
    public void readAll(replaydb.Replaydb.ReadAllRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ReadResult> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getReadAllMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Subscription: Catch-up ab der Startposition, dann nahtlos live im selben
     * Stream. Die ERSTE Client-Nachricht MUSS SubscribeStart sein; danach
     * folgen SubControl-Nachrichten (Credits, Acks). Details zu Named/
     * Ephemeral, Flow Control und Ack-Modi siehe unten bei den Messages.
     * </pre>
     */
    public io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscribeRequest> subscribe(
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubMessage> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getSubscribeMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * Stream-Info; unbekannter Stream → StreamInfo.exists = false (kein Fehler).
     * </pre>
     */
    public void getStreamInfo(replaydb.Replaydb.GetStreamInfoRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.StreamInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetStreamInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Setzt die Stream-Metadaten (vollständige Ersetzung) und liefert die neue
     * Stream-Info zurück.
     * </pre>
     */
    public void setStreamMetadata(replaydb.Replaydb.SetStreamMetadataRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.StreamInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetStreamMetadataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ---- Subscription-Management (M2, T6.5) ----
     * Bewusste Konfiguration vor erstem Connect; Auto-Create mit Defaults beim
     * Subscribe bleibt möglich (bestehender Name → AlreadyExists).
     * </pre>
     */
    public void createSubscription(replaydb.Replaydb.CreateSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateSubscriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Ändert Konfiguration (Filter, Ack-Modus, Group, Delivery) — nur wenn
     * inaktiv (kein Member verbunden), sonst FailedPrecondition.
     * </pre>
     */
    public void updateSubscription(replaydb.Replaydb.UpdateSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateSubscriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Löscht ausschließlich Subscription-State; nur wenn inaktiv. Die
     * Dead-Letter-Queue bleibt als strikt append-only Stream erhalten.
     * </pre>
     */
    public void deleteSubscription(replaydb.Replaydb.DeleteSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteSubscriptionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteSubscriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Konfiguration, Checkpoint, DLQ-Größe, verbundene Member.
     * </pre>
     */
    public void getSubscriptionInfo(replaydb.Replaydb.GetSubscriptionInfoRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSubscriptionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Setzt die Position nachträglich (auch auf frühere) — nur wenn inaktiv.
     * </pre>
     */
    public void resetSubscription(replaydb.Replaydb.ResetSubscriptionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetSubscriptionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters erneut zustellen (und als erledigt führen).
     * </pre>
     */
    public void replayDeadLetters(replaydb.Replaydb.ReplayDeadLettersRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeadLetterOpResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReplayDeadLettersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters als erledigt markieren, ohne erneut zuzustellen.
     * </pre>
     */
    public void resolveDeadLetters(replaydb.Replaydb.ResolveDeadLettersRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeadLetterOpResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResolveDeadLettersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ---- Projektions-Management (M3, T7.8/T7.9) ----
     * Projektionen sind bewusste Artefakte: Es gibt KEIN Auto-Create — sie
     * entstehen nur hier (bestehender Name → AlreadyExists). CreateProjection
     * legt die Konfiguration an und STARTET die Projektion sofort (Status
     * RUNNING in der Antwort). Update/Delete/Reset sind nur im inaktiven
     * Zustand (STOPPED/FAILED) erlaubt, sonst FailedPrecondition (M3.6.6);
     * unbekannter Name → NotFound.
     * </pre>
     */
    public void createProjection(replaydb.Replaydb.CreateProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Ändert Modul/Filter/Limits einer Projektion (None = Feld
     * unverändert); start_seq ist nicht änderbar — die Position ändert
     * ResetProjection. Blue/Green (M3.7): läuft in JEDEM Zustand als
     * Hintergrund-Rebuild in einem eigenen Schatten-Namensraum — die
     * aktive Projektion bleibt lesbar und schreibt weiter; der Server
     * schaltet atomar um, sobald der Schatten am Log-Head ist (beide
     * aktuell). Schlägt der Schatten fehl, bleibt die alte Konfiguration
     * aktiv (update_error meldet den Grund). Während des Updates sind
     * Start/Stop/Delete/Reset und ein weiteres Update mit
     * FailedPrecondition abgelehnt; der Stand ist über
     * ProjectionInfo.update_in_progress/update_error sichtbar.
     * </pre>
     */
    public void updateProjection(replaydb.Replaydb.UpdateProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Entfernt Konfiguration UND Read-Model-Staat (State, Index, Checkpoint
     * samt WASM-Modul-Datei); nur wenn inaktiv. Idempotent: unbekannter
     * Name → deleted = false (kein Fehler).
     * </pre>
     */
    public void deleteProjection(replaydb.Replaydb.DeleteProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteProjectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Inaktiv (STOPPED/FAILED) → RUNNING, Resume ab checkpoint + 1 (eine
     * FAILED-Projektion verwirft dabei ihren Fehlertext). Idempotent: auf
     * einer laufenden Projektion ein No-op. Der Server-Startup startet alle
     * als RUNNING markierten Projektionen automatisch.
     * </pre>
     */
    public void startProjection(replaydb.Replaydb.StartProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStartProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * RUNNING → STOPPED (Checkpoint bleibt stehen). Idempotent: auf einer
     * inaktiven Projektion ein No-op.
     * </pre>
     */
    public void stopProjection(replaydb.Replaydb.StopProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getStopProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Setzt den Checkpoint nachträglich (auch auf frühere) — nur wenn
     * inaktiv: Checkpoint = to_seq + Vakuum (Read-Model-Einträge &gt;
     * to_seq werden tombstoned); der Wiederaufbau passiert beim nächsten
     * Start (Resume ab to_seq + 1). to_seq = 0 = voller Rebuild.
     * </pre>
     */
    public void resetProjection(replaydb.Replaydb.ResetProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Status, Checkpoint, Lag, WASM-Hash, Filter, Limits, Fehlertext,
     * Zähler (M3.6.6).
     * </pre>
     */
    public void getProjectionInfo(replaydb.Replaydb.GetProjectionInfoRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProjectionInfoMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ---- Query-API &amp; append-then-wait (M3, T7.8/T7.10/T7.11) ----
     * Liest den Read-Model-Staat einer Projektion live aus der LSM (inkl.
     * Memtable). Clients sehen Eventual Consistency — WaitForProjection
     * ist die read-your-writes-Brücke, GetProjectionInfo.lag die Diagnose
     * (M3.6.5).
     * </pre>
     */
    public void getModel(replaydb.Replaydb.GetModelRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.GetModelResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetModelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Aufsteigender State-Scan; Paging über from_key (EXKLUSIV).
     * </pre>
     */
    public void scanModels(replaydb.Replaydb.ScanModelsRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ModelEntry> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getScanModelsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Index-Abfrage: der Server löst die passenden Index-Einträge zum
     * State-Eintrag auf; fehlende State-Keys werden ÜBERSPRUNGEN
     * (dokumentiert — die Projektion hält ihren Index selbst konsistent).
     * </pre>
     */
    public void indexQuery(replaydb.Replaydb.IndexQueryRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ModelEntry> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getIndexQueryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Blockt, bis die Projektion die Position erreicht hat (append-then-
     * wait, M3.6.4): RAM-Checkpoint &gt;= seq → sofort OK mit aktuellem
     * Checkpoint. Timeout → DeadlineExceeded; Projektion bei Aufruf oder
     * während des Wartens FAILED/STOPPED → FailedPrecondition — beides mit
     * projection_status-Rich-Detail.
     * </pre>
     */
    public void waitForProjection(replaydb.Replaydb.WaitForProjectionRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.WaitForProjectionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getWaitForProjectionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ---- Snapshots (M3, T7.4/T7.8) ----
     * Client-supplied, opake Bytes (A8 — die DB kennt keine Aggregat-
     * Schemas); pro Stream genau ein Snapshot (überschreibt). Durable bei
     * Ack: synchroner LSM-Flush + fsync (M3.6.3) — Snapshots sind System-
     * State in der LSM, nicht Teil des Append-Logs.
     * </pre>
     */
    public void setSnapshot(replaydb.Replaydb.SetSnapshotRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SetSnapshotResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSetSnapshotMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Liefert found/version/payload; kein Snapshot → found = false (kein
     * Fehler).
     * </pre>
     */
    public void getSnapshot(replaydb.Replaydb.GetSnapshotRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.SnapshotInfo> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSnapshotMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Entfernt den Snapshot; idempotent (keiner da → deleted = false).
     * </pre>
     */
    public void deleteSnapshot(replaydb.Replaydb.DeleteSnapshotRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteSnapshotResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteSnapshotMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ---- Admin: Stats &amp; Stream-Listing (M4, T8.7) ----
     * Server-Statistik in einem RPC: Engine-Zähler aus `Engine::stats()`
     * (T8.4: Seqs, Index-Lag, Memtable, Tail, Log-Bytes/-Segmente, Runs)
     * plus Server-Aggregate (aktive Subscriptions/Projektionen, Uptime).
     * OTel mappt denselben Stand periodisch auf Metriken (M4.5.3); dieser
     * RPC ist die punktuelle Abfrage (Admin-CLI/REST). Rolle: admin (M4.4).
     * </pre>
     */
    public void serverStats(replaydb.Replaydb.ServerStatsRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ServerStatsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getServerStatsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Listet Streams über die Head-Map-Iteration der Engine (T8.4) mit
     * Präfix-Filter und Cursor-Paging; Antwort: sortierte StreamInfo-Seite.
     * Rolle: admin (M4.4).
     * </pre>
     */
    public void listStreams(replaydb.Replaydb.ListStreamsRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.ListStreamsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListStreamsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * ---- Admin: Backup/Restore (M4, T8.7; B5/B6, M4.5.2) ----
     * Online-Backup (B5) als Server-Streaming: GENAU EIN BackupMessage mit
     * BackupHeader (fixierter Grenz-Stand + Dateifest), danach BackupChunk
     * je Datei, dateiweise sequenziell in ~1-MiB-Blöcken. Appends, Indexer
     * und Delivery laufen weiter (kurzer Quiesce + Lösch-Pin); nur EINE
     * Session zur Zeit — die zweite → FailedPrecondition mit
     * backup_error-Detail. Rolle: admin (M4.4).
     * </pre>
     */
    public void backup(replaydb.Replaydb.BackupRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.BackupMessage> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getBackupMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Restore (B6) als Client-Streaming desselben Formats: RestoreMessage
     * mit RestoreStart (Ziel-Verzeichnis + BackupHeader), danach dieselben
     * BackupChunks. Der Server schreibt tmp + rename, verifiziert je Datei
     * SHA-256 und Vollständigkeit gegen den Header, fährt eine Recovery-
     * Probe auf dem Ziel und antwortet mit dem wiederhergestellten Stand.
     * Ziel-Regeln: nie das aktive Datenverzeichnis, nie ein nicht-leeres
     * Verzeichnis (sonst FailedPrecondition + backup_error). Ein laufender
     * Restore blockiert neue Backup-Sessions. Rolle: admin (M4.4).
     * </pre>
     */
    public io.grpc.stub.StreamObserver<replaydb.Replaydb.RestoreMessage> restore(
        io.grpc.stub.StreamObserver<replaydb.Replaydb.RestoreResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncClientStreamingCall(
          getChannel().newCall(getRestoreMethod(), getCallOptions()), responseObserver);
    }

    /**
     * <pre>
     * Legt ein Secret an (secret_id leer → neue UUID, version = 1) oder
     * aktualisiert es (gesetzte secret_id → version + 1, subject muss
     * übereinstimmen). Antwort: vergebene (secret_id, version) für die
     * Referenz im folgenden Append (Put-vor-Append, Konzept Abschnitt 5A).
     * </pre>
     */
    public void putSecret(replaydb.Replaydb.PutSecretRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.PutSecretResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPutSecretMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Löst eine Referenz auf: Klartext nur gegen Authz + Audit-Log.
     * Unbekannt → NotFound; gelöscht → FailedPrecondition + secret_error
     * ("erased"). Rolle: writer.
     * </pre>
     */
    public void getSecret(replaydb.Replaydb.GetSecretRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.GetSecretResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetSecretMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Löscht eine einzelne Secret-Version (Tombstone im Vault-Log);
     * Auflösung liefert danach "erased". Der verschlüsselte Wert bleibt
     * physisch liegen (nur Subject-Erase zerstört den Schlüssel).
     * Rolle: admin.
     * </pre>
     */
    public void eraseSecret(replaydb.Replaydb.EraseSecretRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.EraseSecretResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEraseSecretMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Crypto-Shredding (DSGVO Art. 17): zerstört den Subject-Schlüssel —
     * ALLE Secrets des Subjects werden unlesbar, auch in alten Backups.
     * Antwort: Anzahl betroffener Secret-Versionen. Rolle: admin.
     * </pre>
     */
    public void eraseSubject(replaydb.Replaydb.EraseSubjectRequest request,
        io.grpc.stub.StreamObserver<replaydb.Replaydb.EraseSubjectResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEraseSubjectMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ReplayDB.
   * <pre>
   * Der API-Service: Append/ReadStream/ReadAll/Get/SetStreamMetadata sind unäre
   * bzw. server-streaming RPCs, Subscribe das bidirektionale
   * Subscription-Protokoll (DESIGN.md 7.3). Fehler kommen als gRPC-Status mit
   * maschinell auswertbaren Rich-Error-Details (ErrorDetail unten), kodiert in
   * tonic::Status.details() — siehe crates/replaydb-proto/src/error_details.rs.
   * </pre>
   */
  public static final class ReplayDBBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<ReplayDBBlockingV2Stub> {
    private ReplayDBBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReplayDBBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReplayDBBlockingV2Stub(channel, callOptions);
    }

    /**
     * <pre>
     * Atomarer Batch-Append: alles-oder-nichts, auch über mehrere Streams
     * hinweg (Transaktion, DESIGN.md 3). Dedup-Treffer innerhalb des Fensters
     * → Ack mit dem ursprünglichen Ergebnis (kein Fehler). Expected-Version-
     * Verstoß → Aborted + WrongExpectedVersionDetail.
     * </pre>
     */
    public replaydb.Replaydb.AppendResponse append(replaydb.Replaydb.AppendRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAppendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Vorwärts-Lesen eines Streams ab `from_version`, aufsteigend nach
     * stream_version, max Events. Unbekannter Stream = leerer Stream (kein
     * Fehler). M1 nur vorwärts (Rückwärts-Scans sind M2-Engine-Arbeit).
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, replaydb.Replaydb.ReadResult>
        readStream(replaydb.Replaydb.ReadStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getReadStreamMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Vorwärts-Lesen des globalen Logs ab `from_seq` (0 = vom Anfang, sonst
     * Events mit global_seq &gt;= from_seq), aufsteigend, max Events. Das Log ist
     * strikt append-only; alle geschriebenen Positionen bleiben lesbar.
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, replaydb.Replaydb.ReadResult>
        readAll(replaydb.Replaydb.ReadAllRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getReadAllMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Subscription: Catch-up ab der Startposition, dann nahtlos live im selben
     * Stream. Die ERSTE Client-Nachricht MUSS SubscribeStart sein; danach
     * folgen SubControl-Nachrichten (Credits, Acks). Details zu Named/
     * Ephemeral, Flow Control und Ack-Modi siehe unten bei den Messages.
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<replaydb.Replaydb.SubscribeRequest, replaydb.Replaydb.SubMessage>
        subscribe() {
      return io.grpc.stub.ClientCalls.blockingBidiStreamingCall(
          getChannel(), getSubscribeMethod(), getCallOptions());
    }

    /**
     * <pre>
     * Stream-Info; unbekannter Stream → StreamInfo.exists = false (kein Fehler).
     * </pre>
     */
    public replaydb.Replaydb.StreamInfo getStreamInfo(replaydb.Replaydb.GetStreamInfoRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetStreamInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Setzt die Stream-Metadaten (vollständige Ersetzung) und liefert die neue
     * Stream-Info zurück.
     * </pre>
     */
    public replaydb.Replaydb.StreamInfo setStreamMetadata(replaydb.Replaydb.SetStreamMetadataRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetStreamMetadataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Subscription-Management (M2, T6.5) ----
     * Bewusste Konfiguration vor erstem Connect; Auto-Create mit Defaults beim
     * Subscribe bleibt möglich (bestehender Name → AlreadyExists).
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo createSubscription(replaydb.Replaydb.CreateSubscriptionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Ändert Konfiguration (Filter, Ack-Modus, Group, Delivery) — nur wenn
     * inaktiv (kein Member verbunden), sonst FailedPrecondition.
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo updateSubscription(replaydb.Replaydb.UpdateSubscriptionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Löscht ausschließlich Subscription-State; nur wenn inaktiv. Die
     * Dead-Letter-Queue bleibt als strikt append-only Stream erhalten.
     * </pre>
     */
    public replaydb.Replaydb.DeleteSubscriptionResponse deleteSubscription(replaydb.Replaydb.DeleteSubscriptionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Konfiguration, Checkpoint, DLQ-Größe, verbundene Member.
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo getSubscriptionInfo(replaydb.Replaydb.GetSubscriptionInfoRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetSubscriptionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Setzt die Position nachträglich (auch auf frühere) — nur wenn inaktiv.
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo resetSubscription(replaydb.Replaydb.ResetSubscriptionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getResetSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters erneut zustellen (und als erledigt führen).
     * </pre>
     */
    public replaydb.Replaydb.DeadLetterOpResponse replayDeadLetters(replaydb.Replaydb.ReplayDeadLettersRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getReplayDeadLettersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters als erledigt markieren, ohne erneut zuzustellen.
     * </pre>
     */
    public replaydb.Replaydb.DeadLetterOpResponse resolveDeadLetters(replaydb.Replaydb.ResolveDeadLettersRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getResolveDeadLettersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Projektions-Management (M3, T7.8/T7.9) ----
     * Projektionen sind bewusste Artefakte: Es gibt KEIN Auto-Create — sie
     * entstehen nur hier (bestehender Name → AlreadyExists). CreateProjection
     * legt die Konfiguration an und STARTET die Projektion sofort (Status
     * RUNNING in der Antwort). Update/Delete/Reset sind nur im inaktiven
     * Zustand (STOPPED/FAILED) erlaubt, sonst FailedPrecondition (M3.6.6);
     * unbekannter Name → NotFound.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo createProjection(replaydb.Replaydb.CreateProjectionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Ändert Modul/Filter/Limits einer Projektion (None = Feld
     * unverändert); start_seq ist nicht änderbar — die Position ändert
     * ResetProjection. Blue/Green (M3.7): läuft in JEDEM Zustand als
     * Hintergrund-Rebuild in einem eigenen Schatten-Namensraum — die
     * aktive Projektion bleibt lesbar und schreibt weiter; der Server
     * schaltet atomar um, sobald der Schatten am Log-Head ist (beide
     * aktuell). Schlägt der Schatten fehl, bleibt die alte Konfiguration
     * aktiv (update_error meldet den Grund). Während des Updates sind
     * Start/Stop/Delete/Reset und ein weiteres Update mit
     * FailedPrecondition abgelehnt; der Stand ist über
     * ProjectionInfo.update_in_progress/update_error sichtbar.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo updateProjection(replaydb.Replaydb.UpdateProjectionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getUpdateProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Entfernt Konfiguration UND Read-Model-Staat (State, Index, Checkpoint
     * samt WASM-Modul-Datei); nur wenn inaktiv. Idempotent: unbekannter
     * Name → deleted = false (kein Fehler).
     * </pre>
     */
    public replaydb.Replaydb.DeleteProjectionResponse deleteProjection(replaydb.Replaydb.DeleteProjectionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Inaktiv (STOPPED/FAILED) → RUNNING, Resume ab checkpoint + 1 (eine
     * FAILED-Projektion verwirft dabei ihren Fehlertext). Idempotent: auf
     * einer laufenden Projektion ein No-op. Der Server-Startup startet alle
     * als RUNNING markierten Projektionen automatisch.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo startProjection(replaydb.Replaydb.StartProjectionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getStartProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RUNNING → STOPPED (Checkpoint bleibt stehen). Idempotent: auf einer
     * inaktiven Projektion ein No-op.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo stopProjection(replaydb.Replaydb.StopProjectionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getStopProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Setzt den Checkpoint nachträglich (auch auf frühere) — nur wenn
     * inaktiv: Checkpoint = to_seq + Vakuum (Read-Model-Einträge &gt;
     * to_seq werden tombstoned); der Wiederaufbau passiert beim nächsten
     * Start (Resume ab to_seq + 1). to_seq = 0 = voller Rebuild.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo resetProjection(replaydb.Replaydb.ResetProjectionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getResetProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Status, Checkpoint, Lag, WASM-Hash, Filter, Limits, Fehlertext,
     * Zähler (M3.6.6).
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo getProjectionInfo(replaydb.Replaydb.GetProjectionInfoRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetProjectionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Query-API &amp; append-then-wait (M3, T7.8/T7.10/T7.11) ----
     * Liest den Read-Model-Staat einer Projektion live aus der LSM (inkl.
     * Memtable). Clients sehen Eventual Consistency — WaitForProjection
     * ist die read-your-writes-Brücke, GetProjectionInfo.lag die Diagnose
     * (M3.6.5).
     * </pre>
     */
    public replaydb.Replaydb.GetModelResponse getModel(replaydb.Replaydb.GetModelRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetModelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Aufsteigender State-Scan; Paging über from_key (EXKLUSIV).
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, replaydb.Replaydb.ModelEntry>
        scanModels(replaydb.Replaydb.ScanModelsRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getScanModelsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Index-Abfrage: der Server löst die passenden Index-Einträge zum
     * State-Eintrag auf; fehlende State-Keys werden ÜBERSPRUNGEN
     * (dokumentiert — die Projektion hält ihren Index selbst konsistent).
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, replaydb.Replaydb.ModelEntry>
        indexQuery(replaydb.Replaydb.IndexQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getIndexQueryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Blockt, bis die Projektion die Position erreicht hat (append-then-
     * wait, M3.6.4): RAM-Checkpoint &gt;= seq → sofort OK mit aktuellem
     * Checkpoint. Timeout → DeadlineExceeded; Projektion bei Aufruf oder
     * während des Wartens FAILED/STOPPED → FailedPrecondition — beides mit
     * projection_status-Rich-Detail.
     * </pre>
     */
    public replaydb.Replaydb.WaitForProjectionResponse waitForProjection(replaydb.Replaydb.WaitForProjectionRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getWaitForProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Snapshots (M3, T7.4/T7.8) ----
     * Client-supplied, opake Bytes (A8 — die DB kennt keine Aggregat-
     * Schemas); pro Stream genau ein Snapshot (überschreibt). Durable bei
     * Ack: synchroner LSM-Flush + fsync (M3.6.3) — Snapshots sind System-
     * State in der LSM, nicht Teil des Append-Logs.
     * </pre>
     */
    public replaydb.Replaydb.SetSnapshotResponse setSnapshot(replaydb.Replaydb.SetSnapshotRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSetSnapshotMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Liefert found/version/payload; kein Snapshot → found = false (kein
     * Fehler).
     * </pre>
     */
    public replaydb.Replaydb.SnapshotInfo getSnapshot(replaydb.Replaydb.GetSnapshotRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetSnapshotMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Entfernt den Snapshot; idempotent (keiner da → deleted = false).
     * </pre>
     */
    public replaydb.Replaydb.DeleteSnapshotResponse deleteSnapshot(replaydb.Replaydb.DeleteSnapshotRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDeleteSnapshotMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Admin: Stats &amp; Stream-Listing (M4, T8.7) ----
     * Server-Statistik in einem RPC: Engine-Zähler aus `Engine::stats()`
     * (T8.4: Seqs, Index-Lag, Memtable, Tail, Log-Bytes/-Segmente, Runs)
     * plus Server-Aggregate (aktive Subscriptions/Projektionen, Uptime).
     * OTel mappt denselben Stand periodisch auf Metriken (M4.5.3); dieser
     * RPC ist die punktuelle Abfrage (Admin-CLI/REST). Rolle: admin (M4.4).
     * </pre>
     */
    public replaydb.Replaydb.ServerStatsResponse serverStats(replaydb.Replaydb.ServerStatsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getServerStatsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Listet Streams über die Head-Map-Iteration der Engine (T8.4) mit
     * Präfix-Filter und Cursor-Paging; Antwort: sortierte StreamInfo-Seite.
     * Rolle: admin (M4.4).
     * </pre>
     */
    public replaydb.Replaydb.ListStreamsResponse listStreams(replaydb.Replaydb.ListStreamsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListStreamsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Admin: Backup/Restore (M4, T8.7; B5/B6, M4.5.2) ----
     * Online-Backup (B5) als Server-Streaming: GENAU EIN BackupMessage mit
     * BackupHeader (fixierter Grenz-Stand + Dateifest), danach BackupChunk
     * je Datei, dateiweise sequenziell in ~1-MiB-Blöcken. Appends, Indexer
     * und Delivery laufen weiter (kurzer Quiesce + Lösch-Pin); nur EINE
     * Session zur Zeit — die zweite → FailedPrecondition mit
     * backup_error-Detail. Rolle: admin (M4.4).
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<?, replaydb.Replaydb.BackupMessage>
        backup(replaydb.Replaydb.BackupRequest request) {
      return io.grpc.stub.ClientCalls.blockingV2ServerStreamingCall(
          getChannel(), getBackupMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Restore (B6) als Client-Streaming desselben Formats: RestoreMessage
     * mit RestoreStart (Ziel-Verzeichnis + BackupHeader), danach dieselben
     * BackupChunks. Der Server schreibt tmp + rename, verifiziert je Datei
     * SHA-256 und Vollständigkeit gegen den Header, fährt eine Recovery-
     * Probe auf dem Ziel und antwortet mit dem wiederhergestellten Stand.
     * Ziel-Regeln: nie das aktive Datenverzeichnis, nie ein nicht-leeres
     * Verzeichnis (sonst FailedPrecondition + backup_error). Ein laufender
     * Restore blockiert neue Backup-Sessions. Rolle: admin (M4.4).
     * </pre>
     */
    @io.grpc.ExperimentalApi("https://github.com/grpc/grpc-java/issues/10918")
    public io.grpc.stub.BlockingClientCall<replaydb.Replaydb.RestoreMessage, replaydb.Replaydb.RestoreResponse>
        restore() {
      return io.grpc.stub.ClientCalls.blockingClientStreamingCall(
          getChannel(), getRestoreMethod(), getCallOptions());
    }

    /**
     * <pre>
     * Legt ein Secret an (secret_id leer → neue UUID, version = 1) oder
     * aktualisiert es (gesetzte secret_id → version + 1, subject muss
     * übereinstimmen). Antwort: vergebene (secret_id, version) für die
     * Referenz im folgenden Append (Put-vor-Append, Konzept Abschnitt 5A).
     * </pre>
     */
    public replaydb.Replaydb.PutSecretResponse putSecret(replaydb.Replaydb.PutSecretRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getPutSecretMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Löst eine Referenz auf: Klartext nur gegen Authz + Audit-Log.
     * Unbekannt → NotFound; gelöscht → FailedPrecondition + secret_error
     * ("erased"). Rolle: writer.
     * </pre>
     */
    public replaydb.Replaydb.GetSecretResponse getSecret(replaydb.Replaydb.GetSecretRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetSecretMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Löscht eine einzelne Secret-Version (Tombstone im Vault-Log);
     * Auflösung liefert danach "erased". Der verschlüsselte Wert bleibt
     * physisch liegen (nur Subject-Erase zerstört den Schlüssel).
     * Rolle: admin.
     * </pre>
     */
    public replaydb.Replaydb.EraseSecretResponse eraseSecret(replaydb.Replaydb.EraseSecretRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEraseSecretMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Crypto-Shredding (DSGVO Art. 17): zerstört den Subject-Schlüssel —
     * ALLE Secrets des Subjects werden unlesbar, auch in alten Backups.
     * Antwort: Anzahl betroffener Secret-Versionen. Rolle: admin.
     * </pre>
     */
    public replaydb.Replaydb.EraseSubjectResponse eraseSubject(replaydb.Replaydb.EraseSubjectRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEraseSubjectMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service ReplayDB.
   * <pre>
   * Der API-Service: Append/ReadStream/ReadAll/Get/SetStreamMetadata sind unäre
   * bzw. server-streaming RPCs, Subscribe das bidirektionale
   * Subscription-Protokoll (DESIGN.md 7.3). Fehler kommen als gRPC-Status mit
   * maschinell auswertbaren Rich-Error-Details (ErrorDetail unten), kodiert in
   * tonic::Status.details() — siehe crates/replaydb-proto/src/error_details.rs.
   * </pre>
   */
  public static final class ReplayDBBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ReplayDBBlockingStub> {
    private ReplayDBBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReplayDBBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReplayDBBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Atomarer Batch-Append: alles-oder-nichts, auch über mehrere Streams
     * hinweg (Transaktion, DESIGN.md 3). Dedup-Treffer innerhalb des Fensters
     * → Ack mit dem ursprünglichen Ergebnis (kein Fehler). Expected-Version-
     * Verstoß → Aborted + WrongExpectedVersionDetail.
     * </pre>
     */
    public replaydb.Replaydb.AppendResponse append(replaydb.Replaydb.AppendRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAppendMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Vorwärts-Lesen eines Streams ab `from_version`, aufsteigend nach
     * stream_version, max Events. Unbekannter Stream = leerer Stream (kein
     * Fehler). M1 nur vorwärts (Rückwärts-Scans sind M2-Engine-Arbeit).
     * </pre>
     */
    public java.util.Iterator<replaydb.Replaydb.ReadResult> readStream(
        replaydb.Replaydb.ReadStreamRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getReadStreamMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Vorwärts-Lesen des globalen Logs ab `from_seq` (0 = vom Anfang, sonst
     * Events mit global_seq &gt;= from_seq), aufsteigend, max Events. Das Log ist
     * strikt append-only; alle geschriebenen Positionen bleiben lesbar.
     * </pre>
     */
    public java.util.Iterator<replaydb.Replaydb.ReadResult> readAll(
        replaydb.Replaydb.ReadAllRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getReadAllMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Stream-Info; unbekannter Stream → StreamInfo.exists = false (kein Fehler).
     * </pre>
     */
    public replaydb.Replaydb.StreamInfo getStreamInfo(replaydb.Replaydb.GetStreamInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetStreamInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Setzt die Stream-Metadaten (vollständige Ersetzung) und liefert die neue
     * Stream-Info zurück.
     * </pre>
     */
    public replaydb.Replaydb.StreamInfo setStreamMetadata(replaydb.Replaydb.SetStreamMetadataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetStreamMetadataMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Subscription-Management (M2, T6.5) ----
     * Bewusste Konfiguration vor erstem Connect; Auto-Create mit Defaults beim
     * Subscribe bleibt möglich (bestehender Name → AlreadyExists).
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo createSubscription(replaydb.Replaydb.CreateSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Ändert Konfiguration (Filter, Ack-Modus, Group, Delivery) — nur wenn
     * inaktiv (kein Member verbunden), sonst FailedPrecondition.
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo updateSubscription(replaydb.Replaydb.UpdateSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Löscht ausschließlich Subscription-State; nur wenn inaktiv. Die
     * Dead-Letter-Queue bleibt als strikt append-only Stream erhalten.
     * </pre>
     */
    public replaydb.Replaydb.DeleteSubscriptionResponse deleteSubscription(replaydb.Replaydb.DeleteSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Konfiguration, Checkpoint, DLQ-Größe, verbundene Member.
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo getSubscriptionInfo(replaydb.Replaydb.GetSubscriptionInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSubscriptionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Setzt die Position nachträglich (auch auf frühere) — nur wenn inaktiv.
     * </pre>
     */
    public replaydb.Replaydb.SubscriptionInfo resetSubscription(replaydb.Replaydb.ResetSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetSubscriptionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters erneut zustellen (und als erledigt führen).
     * </pre>
     */
    public replaydb.Replaydb.DeadLetterOpResponse replayDeadLetters(replaydb.Replaydb.ReplayDeadLettersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReplayDeadLettersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters als erledigt markieren, ohne erneut zuzustellen.
     * </pre>
     */
    public replaydb.Replaydb.DeadLetterOpResponse resolveDeadLetters(replaydb.Replaydb.ResolveDeadLettersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResolveDeadLettersMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Projektions-Management (M3, T7.8/T7.9) ----
     * Projektionen sind bewusste Artefakte: Es gibt KEIN Auto-Create — sie
     * entstehen nur hier (bestehender Name → AlreadyExists). CreateProjection
     * legt die Konfiguration an und STARTET die Projektion sofort (Status
     * RUNNING in der Antwort). Update/Delete/Reset sind nur im inaktiven
     * Zustand (STOPPED/FAILED) erlaubt, sonst FailedPrecondition (M3.6.6);
     * unbekannter Name → NotFound.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo createProjection(replaydb.Replaydb.CreateProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Ändert Modul/Filter/Limits einer Projektion (None = Feld
     * unverändert); start_seq ist nicht änderbar — die Position ändert
     * ResetProjection. Blue/Green (M3.7): läuft in JEDEM Zustand als
     * Hintergrund-Rebuild in einem eigenen Schatten-Namensraum — die
     * aktive Projektion bleibt lesbar und schreibt weiter; der Server
     * schaltet atomar um, sobald der Schatten am Log-Head ist (beide
     * aktuell). Schlägt der Schatten fehl, bleibt die alte Konfiguration
     * aktiv (update_error meldet den Grund). Während des Updates sind
     * Start/Stop/Delete/Reset und ein weiteres Update mit
     * FailedPrecondition abgelehnt; der Stand ist über
     * ProjectionInfo.update_in_progress/update_error sichtbar.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo updateProjection(replaydb.Replaydb.UpdateProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Entfernt Konfiguration UND Read-Model-Staat (State, Index, Checkpoint
     * samt WASM-Modul-Datei); nur wenn inaktiv. Idempotent: unbekannter
     * Name → deleted = false (kein Fehler).
     * </pre>
     */
    public replaydb.Replaydb.DeleteProjectionResponse deleteProjection(replaydb.Replaydb.DeleteProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Inaktiv (STOPPED/FAILED) → RUNNING, Resume ab checkpoint + 1 (eine
     * FAILED-Projektion verwirft dabei ihren Fehlertext). Idempotent: auf
     * einer laufenden Projektion ein No-op. Der Server-Startup startet alle
     * als RUNNING markierten Projektionen automatisch.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo startProjection(replaydb.Replaydb.StartProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStartProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * RUNNING → STOPPED (Checkpoint bleibt stehen). Idempotent: auf einer
     * inaktiven Projektion ein No-op.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo stopProjection(replaydb.Replaydb.StopProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getStopProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Setzt den Checkpoint nachträglich (auch auf frühere) — nur wenn
     * inaktiv: Checkpoint = to_seq + Vakuum (Read-Model-Einträge &gt;
     * to_seq werden tombstoned); der Wiederaufbau passiert beim nächsten
     * Start (Resume ab to_seq + 1). to_seq = 0 = voller Rebuild.
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo resetProjection(replaydb.Replaydb.ResetProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Status, Checkpoint, Lag, WASM-Hash, Filter, Limits, Fehlertext,
     * Zähler (M3.6.6).
     * </pre>
     */
    public replaydb.Replaydb.ProjectionInfo getProjectionInfo(replaydb.Replaydb.GetProjectionInfoRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProjectionInfoMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Query-API &amp; append-then-wait (M3, T7.8/T7.10/T7.11) ----
     * Liest den Read-Model-Staat einer Projektion live aus der LSM (inkl.
     * Memtable). Clients sehen Eventual Consistency — WaitForProjection
     * ist die read-your-writes-Brücke, GetProjectionInfo.lag die Diagnose
     * (M3.6.5).
     * </pre>
     */
    public replaydb.Replaydb.GetModelResponse getModel(replaydb.Replaydb.GetModelRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetModelMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Aufsteigender State-Scan; Paging über from_key (EXKLUSIV).
     * </pre>
     */
    public java.util.Iterator<replaydb.Replaydb.ModelEntry> scanModels(
        replaydb.Replaydb.ScanModelsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getScanModelsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Index-Abfrage: der Server löst die passenden Index-Einträge zum
     * State-Eintrag auf; fehlende State-Keys werden ÜBERSPRUNGEN
     * (dokumentiert — die Projektion hält ihren Index selbst konsistent).
     * </pre>
     */
    public java.util.Iterator<replaydb.Replaydb.ModelEntry> indexQuery(
        replaydb.Replaydb.IndexQueryRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getIndexQueryMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Blockt, bis die Projektion die Position erreicht hat (append-then-
     * wait, M3.6.4): RAM-Checkpoint &gt;= seq → sofort OK mit aktuellem
     * Checkpoint. Timeout → DeadlineExceeded; Projektion bei Aufruf oder
     * während des Wartens FAILED/STOPPED → FailedPrecondition — beides mit
     * projection_status-Rich-Detail.
     * </pre>
     */
    public replaydb.Replaydb.WaitForProjectionResponse waitForProjection(replaydb.Replaydb.WaitForProjectionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getWaitForProjectionMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Snapshots (M3, T7.4/T7.8) ----
     * Client-supplied, opake Bytes (A8 — die DB kennt keine Aggregat-
     * Schemas); pro Stream genau ein Snapshot (überschreibt). Durable bei
     * Ack: synchroner LSM-Flush + fsync (M3.6.3) — Snapshots sind System-
     * State in der LSM, nicht Teil des Append-Logs.
     * </pre>
     */
    public replaydb.Replaydb.SetSnapshotResponse setSnapshot(replaydb.Replaydb.SetSnapshotRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSetSnapshotMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Liefert found/version/payload; kein Snapshot → found = false (kein
     * Fehler).
     * </pre>
     */
    public replaydb.Replaydb.SnapshotInfo getSnapshot(replaydb.Replaydb.GetSnapshotRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSnapshotMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Entfernt den Snapshot; idempotent (keiner da → deleted = false).
     * </pre>
     */
    public replaydb.Replaydb.DeleteSnapshotResponse deleteSnapshot(replaydb.Replaydb.DeleteSnapshotRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteSnapshotMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Admin: Stats &amp; Stream-Listing (M4, T8.7) ----
     * Server-Statistik in einem RPC: Engine-Zähler aus `Engine::stats()`
     * (T8.4: Seqs, Index-Lag, Memtable, Tail, Log-Bytes/-Segmente, Runs)
     * plus Server-Aggregate (aktive Subscriptions/Projektionen, Uptime).
     * OTel mappt denselben Stand periodisch auf Metriken (M4.5.3); dieser
     * RPC ist die punktuelle Abfrage (Admin-CLI/REST). Rolle: admin (M4.4).
     * </pre>
     */
    public replaydb.Replaydb.ServerStatsResponse serverStats(replaydb.Replaydb.ServerStatsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getServerStatsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Listet Streams über die Head-Map-Iteration der Engine (T8.4) mit
     * Präfix-Filter und Cursor-Paging; Antwort: sortierte StreamInfo-Seite.
     * Rolle: admin (M4.4).
     * </pre>
     */
    public replaydb.Replaydb.ListStreamsResponse listStreams(replaydb.Replaydb.ListStreamsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListStreamsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * ---- Admin: Backup/Restore (M4, T8.7; B5/B6, M4.5.2) ----
     * Online-Backup (B5) als Server-Streaming: GENAU EIN BackupMessage mit
     * BackupHeader (fixierter Grenz-Stand + Dateifest), danach BackupChunk
     * je Datei, dateiweise sequenziell in ~1-MiB-Blöcken. Appends, Indexer
     * und Delivery laufen weiter (kurzer Quiesce + Lösch-Pin); nur EINE
     * Session zur Zeit — die zweite → FailedPrecondition mit
     * backup_error-Detail. Rolle: admin (M4.4).
     * </pre>
     */
    public java.util.Iterator<replaydb.Replaydb.BackupMessage> backup(
        replaydb.Replaydb.BackupRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getBackupMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Legt ein Secret an (secret_id leer → neue UUID, version = 1) oder
     * aktualisiert es (gesetzte secret_id → version + 1, subject muss
     * übereinstimmen). Antwort: vergebene (secret_id, version) für die
     * Referenz im folgenden Append (Put-vor-Append, Konzept Abschnitt 5A).
     * </pre>
     */
    public replaydb.Replaydb.PutSecretResponse putSecret(replaydb.Replaydb.PutSecretRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPutSecretMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Löst eine Referenz auf: Klartext nur gegen Authz + Audit-Log.
     * Unbekannt → NotFound; gelöscht → FailedPrecondition + secret_error
     * ("erased"). Rolle: writer.
     * </pre>
     */
    public replaydb.Replaydb.GetSecretResponse getSecret(replaydb.Replaydb.GetSecretRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetSecretMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Löscht eine einzelne Secret-Version (Tombstone im Vault-Log);
     * Auflösung liefert danach "erased". Der verschlüsselte Wert bleibt
     * physisch liegen (nur Subject-Erase zerstört den Schlüssel).
     * Rolle: admin.
     * </pre>
     */
    public replaydb.Replaydb.EraseSecretResponse eraseSecret(replaydb.Replaydb.EraseSecretRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEraseSecretMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Crypto-Shredding (DSGVO Art. 17): zerstört den Subject-Schlüssel —
     * ALLE Secrets des Subjects werden unlesbar, auch in alten Backups.
     * Antwort: Anzahl betroffener Secret-Versionen. Rolle: admin.
     * </pre>
     */
    public replaydb.Replaydb.EraseSubjectResponse eraseSubject(replaydb.Replaydb.EraseSubjectRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEraseSubjectMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ReplayDB.
   * <pre>
   * Der API-Service: Append/ReadStream/ReadAll/Get/SetStreamMetadata sind unäre
   * bzw. server-streaming RPCs, Subscribe das bidirektionale
   * Subscription-Protokoll (DESIGN.md 7.3). Fehler kommen als gRPC-Status mit
   * maschinell auswertbaren Rich-Error-Details (ErrorDetail unten), kodiert in
   * tonic::Status.details() — siehe crates/replaydb-proto/src/error_details.rs.
   * </pre>
   */
  public static final class ReplayDBFutureStub
      extends io.grpc.stub.AbstractFutureStub<ReplayDBFutureStub> {
    private ReplayDBFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ReplayDBFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ReplayDBFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     * Atomarer Batch-Append: alles-oder-nichts, auch über mehrere Streams
     * hinweg (Transaktion, DESIGN.md 3). Dedup-Treffer innerhalb des Fensters
     * → Ack mit dem ursprünglichen Ergebnis (kein Fehler). Expected-Version-
     * Verstoß → Aborted + WrongExpectedVersionDetail.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.AppendResponse> append(
        replaydb.Replaydb.AppendRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAppendMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Stream-Info; unbekannter Stream → StreamInfo.exists = false (kein Fehler).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.StreamInfo> getStreamInfo(
        replaydb.Replaydb.GetStreamInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetStreamInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Setzt die Stream-Metadaten (vollständige Ersetzung) und liefert die neue
     * Stream-Info zurück.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.StreamInfo> setStreamMetadata(
        replaydb.Replaydb.SetStreamMetadataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetStreamMetadataMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ---- Subscription-Management (M2, T6.5) ----
     * Bewusste Konfiguration vor erstem Connect; Auto-Create mit Defaults beim
     * Subscribe bleibt möglich (bestehender Name → AlreadyExists).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.SubscriptionInfo> createSubscription(
        replaydb.Replaydb.CreateSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateSubscriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Ändert Konfiguration (Filter, Ack-Modus, Group, Delivery) — nur wenn
     * inaktiv (kein Member verbunden), sonst FailedPrecondition.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.SubscriptionInfo> updateSubscription(
        replaydb.Replaydb.UpdateSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateSubscriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Löscht ausschließlich Subscription-State; nur wenn inaktiv. Die
     * Dead-Letter-Queue bleibt als strikt append-only Stream erhalten.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.DeleteSubscriptionResponse> deleteSubscription(
        replaydb.Replaydb.DeleteSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteSubscriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Konfiguration, Checkpoint, DLQ-Größe, verbundene Member.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.SubscriptionInfo> getSubscriptionInfo(
        replaydb.Replaydb.GetSubscriptionInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSubscriptionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Setzt die Position nachträglich (auch auf frühere) — nur wenn inaktiv.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.SubscriptionInfo> resetSubscription(
        replaydb.Replaydb.ResetSubscriptionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetSubscriptionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters erneut zustellen (und als erledigt führen).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.DeadLetterOpResponse> replayDeadLetters(
        replaydb.Replaydb.ReplayDeadLettersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReplayDeadLettersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * T6.4: Dead-Letters als erledigt markieren, ohne erneut zuzustellen.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.DeadLetterOpResponse> resolveDeadLetters(
        replaydb.Replaydb.ResolveDeadLettersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResolveDeadLettersMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ---- Projektions-Management (M3, T7.8/T7.9) ----
     * Projektionen sind bewusste Artefakte: Es gibt KEIN Auto-Create — sie
     * entstehen nur hier (bestehender Name → AlreadyExists). CreateProjection
     * legt die Konfiguration an und STARTET die Projektion sofort (Status
     * RUNNING in der Antwort). Update/Delete/Reset sind nur im inaktiven
     * Zustand (STOPPED/FAILED) erlaubt, sonst FailedPrecondition (M3.6.6);
     * unbekannter Name → NotFound.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ProjectionInfo> createProjection(
        replaydb.Replaydb.CreateProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Ändert Modul/Filter/Limits einer Projektion (None = Feld
     * unverändert); start_seq ist nicht änderbar — die Position ändert
     * ResetProjection. Blue/Green (M3.7): läuft in JEDEM Zustand als
     * Hintergrund-Rebuild in einem eigenen Schatten-Namensraum — die
     * aktive Projektion bleibt lesbar und schreibt weiter; der Server
     * schaltet atomar um, sobald der Schatten am Log-Head ist (beide
     * aktuell). Schlägt der Schatten fehl, bleibt die alte Konfiguration
     * aktiv (update_error meldet den Grund). Während des Updates sind
     * Start/Stop/Delete/Reset und ein weiteres Update mit
     * FailedPrecondition abgelehnt; der Stand ist über
     * ProjectionInfo.update_in_progress/update_error sichtbar.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ProjectionInfo> updateProjection(
        replaydb.Replaydb.UpdateProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Entfernt Konfiguration UND Read-Model-Staat (State, Index, Checkpoint
     * samt WASM-Modul-Datei); nur wenn inaktiv. Idempotent: unbekannter
     * Name → deleted = false (kein Fehler).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.DeleteProjectionResponse> deleteProjection(
        replaydb.Replaydb.DeleteProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Inaktiv (STOPPED/FAILED) → RUNNING, Resume ab checkpoint + 1 (eine
     * FAILED-Projektion verwirft dabei ihren Fehlertext). Idempotent: auf
     * einer laufenden Projektion ein No-op. Der Server-Startup startet alle
     * als RUNNING markierten Projektionen automatisch.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ProjectionInfo> startProjection(
        replaydb.Replaydb.StartProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStartProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * RUNNING → STOPPED (Checkpoint bleibt stehen). Idempotent: auf einer
     * inaktiven Projektion ein No-op.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ProjectionInfo> stopProjection(
        replaydb.Replaydb.StopProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getStopProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Setzt den Checkpoint nachträglich (auch auf frühere) — nur wenn
     * inaktiv: Checkpoint = to_seq + Vakuum (Read-Model-Einträge &gt;
     * to_seq werden tombstoned); der Wiederaufbau passiert beim nächsten
     * Start (Resume ab to_seq + 1). to_seq = 0 = voller Rebuild.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ProjectionInfo> resetProjection(
        replaydb.Replaydb.ResetProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Status, Checkpoint, Lag, WASM-Hash, Filter, Limits, Fehlertext,
     * Zähler (M3.6.6).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ProjectionInfo> getProjectionInfo(
        replaydb.Replaydb.GetProjectionInfoRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProjectionInfoMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ---- Query-API &amp; append-then-wait (M3, T7.8/T7.10/T7.11) ----
     * Liest den Read-Model-Staat einer Projektion live aus der LSM (inkl.
     * Memtable). Clients sehen Eventual Consistency — WaitForProjection
     * ist die read-your-writes-Brücke, GetProjectionInfo.lag die Diagnose
     * (M3.6.5).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.GetModelResponse> getModel(
        replaydb.Replaydb.GetModelRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetModelMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Blockt, bis die Projektion die Position erreicht hat (append-then-
     * wait, M3.6.4): RAM-Checkpoint &gt;= seq → sofort OK mit aktuellem
     * Checkpoint. Timeout → DeadlineExceeded; Projektion bei Aufruf oder
     * während des Wartens FAILED/STOPPED → FailedPrecondition — beides mit
     * projection_status-Rich-Detail.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.WaitForProjectionResponse> waitForProjection(
        replaydb.Replaydb.WaitForProjectionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getWaitForProjectionMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ---- Snapshots (M3, T7.4/T7.8) ----
     * Client-supplied, opake Bytes (A8 — die DB kennt keine Aggregat-
     * Schemas); pro Stream genau ein Snapshot (überschreibt). Durable bei
     * Ack: synchroner LSM-Flush + fsync (M3.6.3) — Snapshots sind System-
     * State in der LSM, nicht Teil des Append-Logs.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.SetSnapshotResponse> setSnapshot(
        replaydb.Replaydb.SetSnapshotRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSetSnapshotMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Liefert found/version/payload; kein Snapshot → found = false (kein
     * Fehler).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.SnapshotInfo> getSnapshot(
        replaydb.Replaydb.GetSnapshotRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSnapshotMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Entfernt den Snapshot; idempotent (keiner da → deleted = false).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.DeleteSnapshotResponse> deleteSnapshot(
        replaydb.Replaydb.DeleteSnapshotRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteSnapshotMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * ---- Admin: Stats &amp; Stream-Listing (M4, T8.7) ----
     * Server-Statistik in einem RPC: Engine-Zähler aus `Engine::stats()`
     * (T8.4: Seqs, Index-Lag, Memtable, Tail, Log-Bytes/-Segmente, Runs)
     * plus Server-Aggregate (aktive Subscriptions/Projektionen, Uptime).
     * OTel mappt denselben Stand periodisch auf Metriken (M4.5.3); dieser
     * RPC ist die punktuelle Abfrage (Admin-CLI/REST). Rolle: admin (M4.4).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ServerStatsResponse> serverStats(
        replaydb.Replaydb.ServerStatsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getServerStatsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Listet Streams über die Head-Map-Iteration der Engine (T8.4) mit
     * Präfix-Filter und Cursor-Paging; Antwort: sortierte StreamInfo-Seite.
     * Rolle: admin (M4.4).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.ListStreamsResponse> listStreams(
        replaydb.Replaydb.ListStreamsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListStreamsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Legt ein Secret an (secret_id leer → neue UUID, version = 1) oder
     * aktualisiert es (gesetzte secret_id → version + 1, subject muss
     * übereinstimmen). Antwort: vergebene (secret_id, version) für die
     * Referenz im folgenden Append (Put-vor-Append, Konzept Abschnitt 5A).
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.PutSecretResponse> putSecret(
        replaydb.Replaydb.PutSecretRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPutSecretMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Löst eine Referenz auf: Klartext nur gegen Authz + Audit-Log.
     * Unbekannt → NotFound; gelöscht → FailedPrecondition + secret_error
     * ("erased"). Rolle: writer.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.GetSecretResponse> getSecret(
        replaydb.Replaydb.GetSecretRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetSecretMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Löscht eine einzelne Secret-Version (Tombstone im Vault-Log);
     * Auflösung liefert danach "erased". Der verschlüsselte Wert bleibt
     * physisch liegen (nur Subject-Erase zerstört den Schlüssel).
     * Rolle: admin.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.EraseSecretResponse> eraseSecret(
        replaydb.Replaydb.EraseSecretRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEraseSecretMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * Crypto-Shredding (DSGVO Art. 17): zerstört den Subject-Schlüssel —
     * ALLE Secrets des Subjects werden unlesbar, auch in alten Backups.
     * Antwort: Anzahl betroffener Secret-Versionen. Rolle: admin.
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<replaydb.Replaydb.EraseSubjectResponse> eraseSubject(
        replaydb.Replaydb.EraseSubjectRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEraseSubjectMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_APPEND = 0;
  private static final int METHODID_READ_STREAM = 1;
  private static final int METHODID_READ_ALL = 2;
  private static final int METHODID_GET_STREAM_INFO = 3;
  private static final int METHODID_SET_STREAM_METADATA = 4;
  private static final int METHODID_CREATE_SUBSCRIPTION = 5;
  private static final int METHODID_UPDATE_SUBSCRIPTION = 6;
  private static final int METHODID_DELETE_SUBSCRIPTION = 7;
  private static final int METHODID_GET_SUBSCRIPTION_INFO = 8;
  private static final int METHODID_RESET_SUBSCRIPTION = 9;
  private static final int METHODID_REPLAY_DEAD_LETTERS = 10;
  private static final int METHODID_RESOLVE_DEAD_LETTERS = 11;
  private static final int METHODID_CREATE_PROJECTION = 12;
  private static final int METHODID_UPDATE_PROJECTION = 13;
  private static final int METHODID_DELETE_PROJECTION = 14;
  private static final int METHODID_START_PROJECTION = 15;
  private static final int METHODID_STOP_PROJECTION = 16;
  private static final int METHODID_RESET_PROJECTION = 17;
  private static final int METHODID_GET_PROJECTION_INFO = 18;
  private static final int METHODID_GET_MODEL = 19;
  private static final int METHODID_SCAN_MODELS = 20;
  private static final int METHODID_INDEX_QUERY = 21;
  private static final int METHODID_WAIT_FOR_PROJECTION = 22;
  private static final int METHODID_SET_SNAPSHOT = 23;
  private static final int METHODID_GET_SNAPSHOT = 24;
  private static final int METHODID_DELETE_SNAPSHOT = 25;
  private static final int METHODID_SERVER_STATS = 26;
  private static final int METHODID_LIST_STREAMS = 27;
  private static final int METHODID_BACKUP = 28;
  private static final int METHODID_PUT_SECRET = 29;
  private static final int METHODID_GET_SECRET = 30;
  private static final int METHODID_ERASE_SECRET = 31;
  private static final int METHODID_ERASE_SUBJECT = 32;
  private static final int METHODID_SUBSCRIBE = 33;
  private static final int METHODID_RESTORE = 34;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_APPEND:
          serviceImpl.append((replaydb.Replaydb.AppendRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.AppendResponse>) responseObserver);
          break;
        case METHODID_READ_STREAM:
          serviceImpl.readStream((replaydb.Replaydb.ReadStreamRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ReadResult>) responseObserver);
          break;
        case METHODID_READ_ALL:
          serviceImpl.readAll((replaydb.Replaydb.ReadAllRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ReadResult>) responseObserver);
          break;
        case METHODID_GET_STREAM_INFO:
          serviceImpl.getStreamInfo((replaydb.Replaydb.GetStreamInfoRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.StreamInfo>) responseObserver);
          break;
        case METHODID_SET_STREAM_METADATA:
          serviceImpl.setStreamMetadata((replaydb.Replaydb.SetStreamMetadataRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.StreamInfo>) responseObserver);
          break;
        case METHODID_CREATE_SUBSCRIPTION:
          serviceImpl.createSubscription((replaydb.Replaydb.CreateSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo>) responseObserver);
          break;
        case METHODID_UPDATE_SUBSCRIPTION:
          serviceImpl.updateSubscription((replaydb.Replaydb.UpdateSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo>) responseObserver);
          break;
        case METHODID_DELETE_SUBSCRIPTION:
          serviceImpl.deleteSubscription((replaydb.Replaydb.DeleteSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteSubscriptionResponse>) responseObserver);
          break;
        case METHODID_GET_SUBSCRIPTION_INFO:
          serviceImpl.getSubscriptionInfo((replaydb.Replaydb.GetSubscriptionInfoRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo>) responseObserver);
          break;
        case METHODID_RESET_SUBSCRIPTION:
          serviceImpl.resetSubscription((replaydb.Replaydb.ResetSubscriptionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.SubscriptionInfo>) responseObserver);
          break;
        case METHODID_REPLAY_DEAD_LETTERS:
          serviceImpl.replayDeadLetters((replaydb.Replaydb.ReplayDeadLettersRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.DeadLetterOpResponse>) responseObserver);
          break;
        case METHODID_RESOLVE_DEAD_LETTERS:
          serviceImpl.resolveDeadLetters((replaydb.Replaydb.ResolveDeadLettersRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.DeadLetterOpResponse>) responseObserver);
          break;
        case METHODID_CREATE_PROJECTION:
          serviceImpl.createProjection((replaydb.Replaydb.CreateProjectionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo>) responseObserver);
          break;
        case METHODID_UPDATE_PROJECTION:
          serviceImpl.updateProjection((replaydb.Replaydb.UpdateProjectionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo>) responseObserver);
          break;
        case METHODID_DELETE_PROJECTION:
          serviceImpl.deleteProjection((replaydb.Replaydb.DeleteProjectionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteProjectionResponse>) responseObserver);
          break;
        case METHODID_START_PROJECTION:
          serviceImpl.startProjection((replaydb.Replaydb.StartProjectionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo>) responseObserver);
          break;
        case METHODID_STOP_PROJECTION:
          serviceImpl.stopProjection((replaydb.Replaydb.StopProjectionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo>) responseObserver);
          break;
        case METHODID_RESET_PROJECTION:
          serviceImpl.resetProjection((replaydb.Replaydb.ResetProjectionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo>) responseObserver);
          break;
        case METHODID_GET_PROJECTION_INFO:
          serviceImpl.getProjectionInfo((replaydb.Replaydb.GetProjectionInfoRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ProjectionInfo>) responseObserver);
          break;
        case METHODID_GET_MODEL:
          serviceImpl.getModel((replaydb.Replaydb.GetModelRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.GetModelResponse>) responseObserver);
          break;
        case METHODID_SCAN_MODELS:
          serviceImpl.scanModels((replaydb.Replaydb.ScanModelsRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ModelEntry>) responseObserver);
          break;
        case METHODID_INDEX_QUERY:
          serviceImpl.indexQuery((replaydb.Replaydb.IndexQueryRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ModelEntry>) responseObserver);
          break;
        case METHODID_WAIT_FOR_PROJECTION:
          serviceImpl.waitForProjection((replaydb.Replaydb.WaitForProjectionRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.WaitForProjectionResponse>) responseObserver);
          break;
        case METHODID_SET_SNAPSHOT:
          serviceImpl.setSnapshot((replaydb.Replaydb.SetSnapshotRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.SetSnapshotResponse>) responseObserver);
          break;
        case METHODID_GET_SNAPSHOT:
          serviceImpl.getSnapshot((replaydb.Replaydb.GetSnapshotRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.SnapshotInfo>) responseObserver);
          break;
        case METHODID_DELETE_SNAPSHOT:
          serviceImpl.deleteSnapshot((replaydb.Replaydb.DeleteSnapshotRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.DeleteSnapshotResponse>) responseObserver);
          break;
        case METHODID_SERVER_STATS:
          serviceImpl.serverStats((replaydb.Replaydb.ServerStatsRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ServerStatsResponse>) responseObserver);
          break;
        case METHODID_LIST_STREAMS:
          serviceImpl.listStreams((replaydb.Replaydb.ListStreamsRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.ListStreamsResponse>) responseObserver);
          break;
        case METHODID_BACKUP:
          serviceImpl.backup((replaydb.Replaydb.BackupRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.BackupMessage>) responseObserver);
          break;
        case METHODID_PUT_SECRET:
          serviceImpl.putSecret((replaydb.Replaydb.PutSecretRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.PutSecretResponse>) responseObserver);
          break;
        case METHODID_GET_SECRET:
          serviceImpl.getSecret((replaydb.Replaydb.GetSecretRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.GetSecretResponse>) responseObserver);
          break;
        case METHODID_ERASE_SECRET:
          serviceImpl.eraseSecret((replaydb.Replaydb.EraseSecretRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.EraseSecretResponse>) responseObserver);
          break;
        case METHODID_ERASE_SUBJECT:
          serviceImpl.eraseSubject((replaydb.Replaydb.EraseSubjectRequest) request,
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.EraseSubjectResponse>) responseObserver);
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
        case METHODID_SUBSCRIBE:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.subscribe(
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.SubMessage>) responseObserver);
        case METHODID_RESTORE:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.restore(
              (io.grpc.stub.StreamObserver<replaydb.Replaydb.RestoreResponse>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getAppendMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.AppendRequest,
              replaydb.Replaydb.AppendResponse>(
                service, METHODID_APPEND)))
        .addMethod(
          getReadStreamMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              replaydb.Replaydb.ReadStreamRequest,
              replaydb.Replaydb.ReadResult>(
                service, METHODID_READ_STREAM)))
        .addMethod(
          getReadAllMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              replaydb.Replaydb.ReadAllRequest,
              replaydb.Replaydb.ReadResult>(
                service, METHODID_READ_ALL)))
        .addMethod(
          getSubscribeMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              replaydb.Replaydb.SubscribeRequest,
              replaydb.Replaydb.SubMessage>(
                service, METHODID_SUBSCRIBE)))
        .addMethod(
          getGetStreamInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.GetStreamInfoRequest,
              replaydb.Replaydb.StreamInfo>(
                service, METHODID_GET_STREAM_INFO)))
        .addMethod(
          getSetStreamMetadataMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.SetStreamMetadataRequest,
              replaydb.Replaydb.StreamInfo>(
                service, METHODID_SET_STREAM_METADATA)))
        .addMethod(
          getCreateSubscriptionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.CreateSubscriptionRequest,
              replaydb.Replaydb.SubscriptionInfo>(
                service, METHODID_CREATE_SUBSCRIPTION)))
        .addMethod(
          getUpdateSubscriptionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.UpdateSubscriptionRequest,
              replaydb.Replaydb.SubscriptionInfo>(
                service, METHODID_UPDATE_SUBSCRIPTION)))
        .addMethod(
          getDeleteSubscriptionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.DeleteSubscriptionRequest,
              replaydb.Replaydb.DeleteSubscriptionResponse>(
                service, METHODID_DELETE_SUBSCRIPTION)))
        .addMethod(
          getGetSubscriptionInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.GetSubscriptionInfoRequest,
              replaydb.Replaydb.SubscriptionInfo>(
                service, METHODID_GET_SUBSCRIPTION_INFO)))
        .addMethod(
          getResetSubscriptionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.ResetSubscriptionRequest,
              replaydb.Replaydb.SubscriptionInfo>(
                service, METHODID_RESET_SUBSCRIPTION)))
        .addMethod(
          getReplayDeadLettersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.ReplayDeadLettersRequest,
              replaydb.Replaydb.DeadLetterOpResponse>(
                service, METHODID_REPLAY_DEAD_LETTERS)))
        .addMethod(
          getResolveDeadLettersMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.ResolveDeadLettersRequest,
              replaydb.Replaydb.DeadLetterOpResponse>(
                service, METHODID_RESOLVE_DEAD_LETTERS)))
        .addMethod(
          getCreateProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.CreateProjectionRequest,
              replaydb.Replaydb.ProjectionInfo>(
                service, METHODID_CREATE_PROJECTION)))
        .addMethod(
          getUpdateProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.UpdateProjectionRequest,
              replaydb.Replaydb.ProjectionInfo>(
                service, METHODID_UPDATE_PROJECTION)))
        .addMethod(
          getDeleteProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.DeleteProjectionRequest,
              replaydb.Replaydb.DeleteProjectionResponse>(
                service, METHODID_DELETE_PROJECTION)))
        .addMethod(
          getStartProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.StartProjectionRequest,
              replaydb.Replaydb.ProjectionInfo>(
                service, METHODID_START_PROJECTION)))
        .addMethod(
          getStopProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.StopProjectionRequest,
              replaydb.Replaydb.ProjectionInfo>(
                service, METHODID_STOP_PROJECTION)))
        .addMethod(
          getResetProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.ResetProjectionRequest,
              replaydb.Replaydb.ProjectionInfo>(
                service, METHODID_RESET_PROJECTION)))
        .addMethod(
          getGetProjectionInfoMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.GetProjectionInfoRequest,
              replaydb.Replaydb.ProjectionInfo>(
                service, METHODID_GET_PROJECTION_INFO)))
        .addMethod(
          getGetModelMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.GetModelRequest,
              replaydb.Replaydb.GetModelResponse>(
                service, METHODID_GET_MODEL)))
        .addMethod(
          getScanModelsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              replaydb.Replaydb.ScanModelsRequest,
              replaydb.Replaydb.ModelEntry>(
                service, METHODID_SCAN_MODELS)))
        .addMethod(
          getIndexQueryMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              replaydb.Replaydb.IndexQueryRequest,
              replaydb.Replaydb.ModelEntry>(
                service, METHODID_INDEX_QUERY)))
        .addMethod(
          getWaitForProjectionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.WaitForProjectionRequest,
              replaydb.Replaydb.WaitForProjectionResponse>(
                service, METHODID_WAIT_FOR_PROJECTION)))
        .addMethod(
          getSetSnapshotMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.SetSnapshotRequest,
              replaydb.Replaydb.SetSnapshotResponse>(
                service, METHODID_SET_SNAPSHOT)))
        .addMethod(
          getGetSnapshotMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.GetSnapshotRequest,
              replaydb.Replaydb.SnapshotInfo>(
                service, METHODID_GET_SNAPSHOT)))
        .addMethod(
          getDeleteSnapshotMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.DeleteSnapshotRequest,
              replaydb.Replaydb.DeleteSnapshotResponse>(
                service, METHODID_DELETE_SNAPSHOT)))
        .addMethod(
          getServerStatsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.ServerStatsRequest,
              replaydb.Replaydb.ServerStatsResponse>(
                service, METHODID_SERVER_STATS)))
        .addMethod(
          getListStreamsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.ListStreamsRequest,
              replaydb.Replaydb.ListStreamsResponse>(
                service, METHODID_LIST_STREAMS)))
        .addMethod(
          getBackupMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              replaydb.Replaydb.BackupRequest,
              replaydb.Replaydb.BackupMessage>(
                service, METHODID_BACKUP)))
        .addMethod(
          getRestoreMethod(),
          io.grpc.stub.ServerCalls.asyncClientStreamingCall(
            new MethodHandlers<
              replaydb.Replaydb.RestoreMessage,
              replaydb.Replaydb.RestoreResponse>(
                service, METHODID_RESTORE)))
        .addMethod(
          getPutSecretMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.PutSecretRequest,
              replaydb.Replaydb.PutSecretResponse>(
                service, METHODID_PUT_SECRET)))
        .addMethod(
          getGetSecretMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.GetSecretRequest,
              replaydb.Replaydb.GetSecretResponse>(
                service, METHODID_GET_SECRET)))
        .addMethod(
          getEraseSecretMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.EraseSecretRequest,
              replaydb.Replaydb.EraseSecretResponse>(
                service, METHODID_ERASE_SECRET)))
        .addMethod(
          getEraseSubjectMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              replaydb.Replaydb.EraseSubjectRequest,
              replaydb.Replaydb.EraseSubjectResponse>(
                service, METHODID_ERASE_SUBJECT)))
        .build();
  }

  private static abstract class ReplayDBBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ReplayDBBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return replaydb.Replaydb.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ReplayDB");
    }
  }

  private static final class ReplayDBFileDescriptorSupplier
      extends ReplayDBBaseDescriptorSupplier {
    ReplayDBFileDescriptorSupplier() {}
  }

  private static final class ReplayDBMethodDescriptorSupplier
      extends ReplayDBBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ReplayDBMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (ReplayDBGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ReplayDBFileDescriptorSupplier())
              .addMethod(getAppendMethod())
              .addMethod(getReadStreamMethod())
              .addMethod(getReadAllMethod())
              .addMethod(getSubscribeMethod())
              .addMethod(getGetStreamInfoMethod())
              .addMethod(getSetStreamMetadataMethod())
              .addMethod(getCreateSubscriptionMethod())
              .addMethod(getUpdateSubscriptionMethod())
              .addMethod(getDeleteSubscriptionMethod())
              .addMethod(getGetSubscriptionInfoMethod())
              .addMethod(getResetSubscriptionMethod())
              .addMethod(getReplayDeadLettersMethod())
              .addMethod(getResolveDeadLettersMethod())
              .addMethod(getCreateProjectionMethod())
              .addMethod(getUpdateProjectionMethod())
              .addMethod(getDeleteProjectionMethod())
              .addMethod(getStartProjectionMethod())
              .addMethod(getStopProjectionMethod())
              .addMethod(getResetProjectionMethod())
              .addMethod(getGetProjectionInfoMethod())
              .addMethod(getGetModelMethod())
              .addMethod(getScanModelsMethod())
              .addMethod(getIndexQueryMethod())
              .addMethod(getWaitForProjectionMethod())
              .addMethod(getSetSnapshotMethod())
              .addMethod(getGetSnapshotMethod())
              .addMethod(getDeleteSnapshotMethod())
              .addMethod(getServerStatsMethod())
              .addMethod(getListStreamsMethod())
              .addMethod(getBackupMethod())
              .addMethod(getRestoreMethod())
              .addMethod(getPutSecretMethod())
              .addMethod(getGetSecretMethod())
              .addMethod(getEraseSecretMethod())
              .addMethod(getEraseSubjectMethod())
              .build();
        }
      }
    }
    return result;
  }
}
