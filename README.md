# IDL
### 基于proto文件生成go/java的结构于grpc interface，实现interface并启动server即可发起rpc调用

![](./images/circulation_mode.png)

#### 镜像： harbor.yzygs.com/infrastructure/protoc:23.4-gateway

#### protoc gen的时候一些依赖的安装 （protoc --proto_path=/usr/local/include ）
- validate(https://github.com/bufbuild/protoc-gen-validate)
- google api(https://github.com/googleapis/googleapis) 
  - 将google目录下的api、rpc等目录复制到/usr/local/include/google目录下
- protoc（https://github.com/protocolbuffers/protobuf/releases）
  - 将include/google目录下内容复制到/usr/local/include/google目录下

#### proto编写
- java、go的package
```protobuf
//go包括之前都是固定的,go后边需要写成protos下的目录层级，这代表了go包的寻址路径
option go_package = "gitlab.yzygs.com/physician/idl/go/data";
option java_package = "data.medical";
option java_outer_classname = "MedicalRecordOutpatient";
```
- import包，可以在protobuf插件中增加/usr/local/include为公共path，可以为import增加代码提示
- service放在最上边，service下边编写message，不要忘记写注释
- validate的用法 https://github.com/bufbuild/protoc-gen-validate
- grpc gateway代理grpc的写法 https://grpc-ecosystem.github.io/grpc-gateway/

### 以下是一个demo,我们假设他在项目中的路径为 protos/example/bar
```protobuf
syntax = "proto3";

package bar;

option go_package = "gitlab.yzygs.com/physician/idl/go/example/bar";
option java_package = "example.bar";
option java_outer_classname = "BarOuterClass";

import "google/protobuf/empty.proto";
import "google/api/annotations.proto";
import "validate/validate.proto";

service BarService {
  //获取 bar
  rpc GetBar(GetBarRequest) returns(Bar){
    option (google.api.http) = {
      get: "/v1/example/bar"//为service设置grpc gateway代理的http接口地址和method
    };
  };
  //设置 bar
  rpc SetBar(Bar) returns(google.protobuf.Empty){
    option (google.api.http) = {
        post: "/v1/example/bar"//为service设置grpc gateway代理的http接口地址和method
        body: "*"//设置入参为全部body，对于form表单，可以指定为表单的某个项，一般是用不到的，因为都是json
     };
  };
  //可以在方法上边编写注释，会生成进文档
  rpc GetBarList(google.protobuf.Empty) returns(BarList){};//可以在方法后边编写注释，会生成进文档
  rpc BarStreamServer(google.protobuf.Empty) returns(stream Bar);//server bar stream //单向stream 由server端控制发送
  rpc BarStreamClient(stream Bar) returns(google.protobuf.Empty);//client bar stream //单向stream 由client端控制发送
  rpc BarStreamServerAndClient(stream Bar) returns(stream Bar);//client bar stream //双向stream server和client端可以全双工控制发送
}

//可以在message上边编写注释，会生成进文档
message GetBarRequest {
  int64 id = 1[(validate.rules).int64.gt = 999];//可以在message的field编写注释，会生成进文档，其中的validate可以定义grpc gateway的校验规则
}

message BarList{
  repeated Bar items = 1;//bar list
  int64 total = 2;//total
}

message Bar{
  int64 id = 1;//bar id
  string name = 2;//bar name
  string email = 3 [(validate.rules).string.email = true];//bar name
}
```