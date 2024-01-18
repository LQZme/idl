#!/bin/bash

PROTO_DIR=protos
JAVA_OUT_DIR=java/src/main/java
GO_OUT_DIR=go
OPENAPI_V2_OUT_DIR=openapiv2

rm -rf ${JAVA_OUT_DIR}/* ${GO_OUT_DIR}/*
find ./openapiv2 -mindepth 1 -type d -exec rm -r {} +
rm ./openapiv2/merged.swagger.json

mkdir -p "${GO_OUT_DIR}"
mkdir -p ./openapiv2

for PROTOFILE in $(find ${PROTO_DIR} -name *.proto); do

  echo currnet file:"${PROTOFILE}"
  DIR=$(dirname "${PROTOFILE}")
  DIR=${DIR#*/}
  DIR=$(dirname "${DIR}")
  test "${DIR}" == . && DIR=""
  JAVA_CURRENT_OUT_DIR=${JAVA_OUT_DIR}/"${DIR}"
  echo java current out dir:"${JAVA_CURRENT_OUT_DIR}"
  mkdir -p "${JAVA_CURRENT_OUT_DIR}"

  protoc \
    --proto_path=${PROTO_DIR} \
    --proto_path=/usr/local/include \
    --java_out="${JAVA_CURRENT_OUT_DIR}" \
    --grpc-java_out="${JAVA_CURRENT_OUT_DIR}" \
    --grpc-java_opt=paths=source_relative \
    --go_out=${GO_OUT_DIR} \
    --go-grpc_out=${GO_OUT_DIR} \
    --go_opt=paths=source_relative \
    --go-grpc_opt=paths=source_relative \
    --grpc-gateway_out ${GO_OUT_DIR} \
    --grpc-gateway_opt logtostderr=true \
    --grpc-gateway_opt paths=source_relative \
    --grpc-gateway_opt generate_unbound_methods=true \
    --openapiv2_out ${OPENAPI_V2_OUT_DIR} \
    --openapiv2_opt logtostderr=true \
    --openapiv2_opt json_names_for_fields=false \
    --validate_out="lang=go:./${GO_OUT_DIR}" \
    --validate_opt=paths=source_relative \
    "${PROTOFILE}"

   # Check return code, exit if failed
  if [ $? -ne 0 ]; then
    echo "Error generating ${PROTOFILE}"
    exit 1
  fi
  echo gen success

done
