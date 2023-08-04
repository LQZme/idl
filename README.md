# IDL
### 基于proto文件生成go/java的结构于grpc interface，实现interface并启动server即可发起rpc调用

#### 镜像： harbor.yzygs.com/infrastructure/protoc:23.4

```shell
protoc --go_out=. --go-grpc_out=. --java_out=./  --grpc-java_out=./ --proto_path=/usr/local/include
 --proto_path=.  --go_opt=paths=source_relative --go-grpc_opt=paths=source_relative   bar.proto
```