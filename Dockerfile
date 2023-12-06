FROM alpine:3.17 as protoc

COPY protoc-23.4-linux-x86_64.zip /home
COPY googleapis-master.zip /home

RUN cd /home \
    && unzip protoc-23.4-linux-x86_64.zip -d /home/protoc \
    && unzip googleapis-master.zip

FROM golang:1.20.5-alpine3.18 as protoc-go

RUN go env -w GOPROXY="https://goproxy.cn,direct"  \
    && go env -w GOBIN="/usr/bin" \
    && go install google.golang.org/protobuf/cmd/protoc-gen-go@v1.28 \
    && go install google.golang.org/grpc/cmd/protoc-gen-go-grpc@v1.2 \
    && go install github.com/grpc-ecosystem/grpc-gateway/v2/protoc-gen-grpc-gateway@v2.16.2  \
    && go install github.com/grpc-ecosystem/grpc-gateway/v2/protoc-gen-openapiv2@v2.16.2 \
    && go install github.com/envoyproxy/protoc-gen-validate@v1.0.2 \
    && go install github.com/favadi/protoc-go-inject-tag@latest

FROM alpine:3.17

COPY --from=protoc /home/protoc/bin/ /usr/bin/
COPY --from=protoc /home/protoc/include/ /usr/local/include/
COPY --from=protoc /home/googleapis-master/google/api /usr/local/include/google/api
COPY --from=protoc /home/googleapis-master/google/rpc /usr/local/include/google/rpc
COPY --from=protoc-go /usr/bin/protoc-gen-go /usr/bin/
COPY --from=protoc-go /usr/bin/protoc-gen-go-grpc /usr/bin/
COPY --from=protoc-go /usr/bin/protoc-gen-openapiv2 /usr/bin/
COPY --from=protoc-go /usr/bin/protoc-gen-grpc-gateway /usr/bin/
COPY --from=protoc-go /usr/bin/protoc-gen-validate /usr/bin/
COPY --from=protoc-go /usr/bin/protoc-go-inject-tag /usr/bin/

RUN sed -i 's/dl-cdn.alpinelinux.org/mirrors.tuna.tsinghua.edu.cn/g' /etc/apk/repositories \
    && apk update \
    && apk add grpc-java tree git
