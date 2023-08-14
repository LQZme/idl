# IDL
### 基于proto文件生成go/java的结构于grpc interface，实现interface并启动server即可发起rpc调用

#### 镜像： harbor.yzygs.com/infrastructure/protoc:23.4-gateway

#### protoc gen的时候一些依赖的安装 （protoc --proto_path=/usr/local/include ）
- validate(https://github.com/bufbuild/protoc-gen-validate)
- google api(https://github.com/googleapis/googleapis) 
  - 将google目录下的api、rpc等目录复制到/usr/local/include/google目录下
- protoc（https://github.com/protocolbuffers/protobuf/releases）
  - 将include/google目录下内容复制到/usr/local/include/google目录下