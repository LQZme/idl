FROM alpine:3.17 as protoc

COPY protoc-23.4-linux-x86_64.zip /home

RUN cd /home \
    && unzip protoc-23.4-linux-x86_64.zip -d /home/protoc

FROM golang:1.20.5-alpine3.18 as protoc-go

RUN go env -w GOPROXY="https://goproxy.cn,direct"  \
    && go env -w GOBIN="/usr/bin" \
    && go install google.golang.org/protobuf/cmd/protoc-gen-go@v1.28 \
    && go install google.golang.org/grpc/cmd/protoc-gen-go-grpc@v1.2

FROM alpine:3.17

COPY --from=protoc /home/protoc/bin/ /usr/bin/
COPY --from=protoc /home/protoc/include/ /usr/local/include/
COPY --from=protoc-go /usr/bin/protoc-gen-go /usr/bin/
COPY --from=protoc-go /usr/bin/protoc-gen-go-grpc /usr/bin/

RUN sed -i 's/dl-cdn.alpinelinux.org/mirrors.tuna.tsinghua.edu.cn/g' /etc/apk/repositories \
    && apk update \
    && apk add grpc-java tree git
