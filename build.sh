#!/bin/bash

PROTO_DIR=protos
JAVA_OUT_DIR=java/src/main/java
GO_OUT_DIR=go

for PROTOFILE in $(find ${PROTO_DIR} -name *.proto); do

  DIR=${dir#${PROTO_DIR}/}

  mkdir -p ${JAVA_OUT_DIR}/"${DIR}"
  protoc \
    --java_out=${JAVA_OUT_DIR}/${DIR} \
    --grpc-java_out=${JAVA_OUT_DIR}/${DIR} \
    --proto_path=${PROTO_DIR} \
    --proto_path=/usr/local/include \
    "${PROTOFILE}"

  mkdir -p ${GO_OUT_DIR}/"${DIR}"
  protoc \
    --go_out=${GO_OUT_DIR} \
    --go-grpc_out=${GO_OUT_DIR} \
    --proto_path=${PROTO_DIR} \
    --proto_path=/usr/local/include \
    --go_opt=paths=source_relative \
    --go-grpc_opt=paths=source_relative \
    "${PROTOFILE}"

done
