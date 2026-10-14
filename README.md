[![Build Status](https://github.com/eozoo/zoo/actions/workflows/maven.yml/badge.svg?branch=master)](https://github.com/eozoo/zoo/actions)
![Static Badge](https://img.shields.io/badge/Java-17-brightgreen)
![Static Badge](https://img.shields.io/badge/spring--boot-3.5.16-brightgreen)
![Maven central](https://img.shields.io/badge/maven--central-2.7.6-brightgreen)
[![License](https://img.shields.io/badge/license-Apache--2.0-brightgreen)](http://www.apache.org/licenses/LICENSE-2.0.txt)

## zoo

springboot工程框架

- 文档说明：[wiki](https://github.com/eozoo/zoo/wiki)

## 工程模板

> Windows环境如果cmd执行报错，可以用git bash执行

- 参数说明

```text
-DinteractiveMode       ## 是否交互式创建
-DarchetypeGroupId      ## 固定参数：模板的groupId
-DarchetypeArtifactId   ## 固定参数：模板的artifactId
-DarchetypeVersion      ## 固定参数：模板的version
-DgroupId      ## 必填参数：创建项目的groupId
-DartifactId   ## 必填参数：创建项目的artifactId
-Dversion      ## 必填参数：创建项目的version
-Dpackage      ## 必填参数：创建项目的代码package
-DserverPath   ## 选填参数：应用根路径，默认：/
-DserverPort   ## 选填参数：应用端口，默认：8080
-Dauthor       ## 选填参数：注释作者，默认：zoo
```

### Simple工程

- 创建工程

```text
mvn archetype:generate                  \
-DinteractiveMode=false                 \
-DarchetypeGroupId=com.cowave.zoo       \
-DarchetypeArtifactId=archetype-simple  \
-DarchetypeVersion=3.5.0       \
-DgroupId=org.zoo              \
-DartifactId=demo-simple       \
-Dversion=1.0.0                \
-Dpackage=org.zoo.demo.simple
```

- 目录结构

> DDD简化版，domain只定义实体模型，业务模块按`app → service → infra → domain`单向依赖，rpc直接依赖domain并复用实体模型。

```text
{artifactId}
   ├─{artifactId}-domain    ## 领域模型，定义服务的各种领域模型和对象；
   ├─{artifactId}-infra     ## 基础组件，对基础组件调用的封装，比如数据库、缓存、消息中间件等处理，依赖${rootArtifactId}-domain；
   ├─{artifactId}-service   ## 业务处理，定义具体业务的实现逻辑，依赖${rootArtifactId}-infra；
   ├─{artifactId}-rpc       ## 客户端调用，依赖 domain 并复用领域模型；
   ├─{artifactId}-app       ## 服务入口，定义启动类、controller接口、定时任务触发等，依赖${rootArtifactId}-service；
   │   ├─bin
   │   │  ├─env.properties                         ## 环境变量定义            （默认，可覆盖）
   │   │  ├─setenv.sh                              ## 运行前设置              （默认，可覆盖）
   │   │  ├─run.sh                                 ## 运行脚本               （默认，可覆盖）
   │   │  └─install.sh                             ## Tar包安装脚本           （默认，可覆盖）
   │   ├─src    
   │   │  └─main    
   │   │     ├─java    
   │   │     │  └─{package}
   │   │     │     ├─...
   │   │     │     └─Application.java
   │   │     │
   │   │     └─resources
   │   │        ├─smart-doc.json                   ## smart-doc接口文档描述
   │   │        ├─logback-spring.xml               ## logback日志配置         （默认，可覆盖）
   │   │        ├─sql                              ## liquibase数据库版本管理
   │   │        │  ├─changelog.yml
   │   │        │  ├─...
   │   │        ├─config                           ## 应用配置（约定放在config目录中，使用yml格式）
   │   │        │  ├─application.yml
   │   │        │  ├─application-dev.yml
   │   │        │  ├─application-uat.yml
   │   │        │  ├─application-prod.yml
   │   │        └─META-INF    
   │   │           ├─zoo.yml                       ## 默认配置
   │   │           └─i18n                          ## 国际化资源
   │   │              ├─...    
   │   │    
   │   ├─pom.xml  
   │   ├─favicon.ico                               ## 网页图标                （默认，可覆盖）
   │   ├─tar.sh                                    ## Tar构建                （默认，可覆盖）
   │   ├─deb.sh                                    ## Deb构建                （默认，可覆盖）
   │   ├─rpm.sh                                    ## Rpm构建                （默认，可覆盖）
   │   └─docker.sh                                 ## Docker构建             （默认，可覆盖）
   ├─pom.xml    
   └─README.md   
```

### DDD工程

- 创建工程

```text
mvn archetype:generate                \
-DinteractiveMode=false               \
-DarchetypeGroupId=com.cowave.zoo     \
-DarchetypeArtifactId=archetype-ddd   \
-DarchetypeVersion=3.5.0      \
-DgroupId=org.zoo             \
-DartifactId=demo-ddd         \
-Dversion=1.0.0               \
-Dpackage=org.zoo.demo.ddd
```

- 目录结构

> domain负责定义领域模型、业务规则和所需的接口，service负责编排用例，infra实现持久化及远程调用等接口，app引入service和infra完成装配。

```text
{artifactId}
   ├─{artifactId}-domain    ## 领域模型，定义服务的各种领域模型和对象，infra层的适配接口，以及沉淀核心的biz业务逻辑；
   │   ├─{领域}
   │   │  ├─biz                           ## 负责处理command操作请求，依赖repository接口，提供给上层service模块使用
   │   │  │  ├─xxxBiz
   │   │  │  └─impl
   │   │  │    ├─xxxBizImpl
   │   │  │    └─...
   │   │  ├─entity
   │   │  │  ├─bo                         ## 业务处理过程对象
   │   │  │  ├─command                    ## 业务命令操作对象
   │   │  │  ├─dto                        ## 查询投影模型，承载关联查询等结果
   │   │  │  ├─query                      ## 业务查询请求对象
   │   │  │  ├─vo                         ## 客户端数据视图对象
   │   │  │  └─...                        ## 领域对象直接放在entity根目录下，与持久层库表一致，PO/DO后缀可省略
   │   │  ├─enums                         ## 领域枚举
   │   │  ├─remote                        ## 领域所需的远程业务能力接口
   │   │  ├─repository
   │   │  │  ├─xxxRepository              ## 定义所以持久层操作接口，由infra层的dao实现，提供给biz使用
   │   │  │  └─facade
   │   │  │     ├─xxxRepositoryFacade     ## Repository接口的门面，负责处理query操作请求，提供给上层service模块使用
   │   │  │     └─...
   │   │  └─...   
   │   └─domain_2
   │
   ├─{artifactId}-infra     ## 基础组件，负责领域仓储接口的具体技术实现，比如数据库、缓存、消息中间件等处理，依赖${rootArtifactId}-domain；
   ├─{artifactId}-service   ## 业务处理，负责业务编排和领域能力调用，与${rootArtifactId}-infra完全解耦，只依赖${rootArtifactId}-domain；
   ├─{artifactId}-rpc       ## 客户端调用，依赖协议模块；
   ├─{artifactId}-rpc-proto ## 跨服务通信协议，由 domain 和 rpc 共同依赖
   │   ├─entity
   │   │  └─{领域}                         ## 领域明确时省略这一层
   │   │     ├─command                    ## 写操作请求
   │   │     ├─query                      ## 查询请求
   │   │     └─...                        ## 响应和共用模型直接放在本层
   │   └─enums                            ## 协议枚举
   ├─{artifactId}-app       ## 服务入口，定义启动类、controller接口、定时任务触发等，依赖${rootArtifactId}-service 和 ${rootArtifactId}-infra；
   │   ├─bin
   │   │  ├─env.properties                         ## 环境变量定义            （默认，可覆盖）
   │   │  ├─setenv.sh                              ## 运行前设置              （默认，可覆盖）
   │   │  ├─run.sh                                 ## 运行脚本               （默认，可覆盖）
   │   │  └─install.sh                             ## Tar包安装脚本           （默认，可覆盖）
   │   ├─src    
   │   │  └─main    
   │   │     ├─java    
   │   │     │  └─{package}
   │   │     │     ├─...
   │   │     │     └─Application.java
   │   │     │
   │   │     └─resources
   │   │        ├─smart-doc.json                   ## smart-doc接口文档描述
   │   │        ├─logback-spring.xml               ## logback日志配置         （默认，可覆盖）
   │   │        ├─sql                              ## liquibase数据库版本管理
   │   │        │  ├─changelog.yml
   │   │        │  ├─...
   │   │        ├─config                           ## 应用配置（约定放在config目录中，使用yml格式）
   │   │        │  ├─application.yml
   │   │        │  ├─application-dev.yml
   │   │        │  ├─application-uat.yml
   │   │        │  ├─application-prod.yml
   │   │        └─META-INF    
   │   │           ├─zoo.yml                       ## 默认配置
   │   │           └─i18n                          ## 国际化资源
   │   │              ├─...    
   │   │    
   │   ├─pom.xml  
   │   ├─favicon.ico                               ## 网页图标                （默认，可覆盖）
   │   ├─tar.sh                                    ## Tar构建                （默认，可覆盖）
   │   ├─deb.sh                                    ## Deb构建                （默认，可覆盖）
   │   ├─rpm.sh                                    ## Rpm构建                （默认，可覆盖）
   │   └─docker.sh                                 ## Docker构建             （默认，可覆盖）
   ├─pom.xml    
   └─README.md   
```

### DDD实体对象约定（仅供参考）

  | 对象类型或后缀     | 说明                   | 定义&引用模块                    |
  |-------------|----------------------|----------------------------|
  | PO/DO       | 领域对象，与持久层库表一致（可省略后缀） | domain定义，所有模块引用（除了 rpc）  |
  | DTO         | 查询投影模型，承载关联查询等结果    | domain定义，所有模块引用（除了 rpc）  |
  | Command/Query | 业务入参封装               | domain定义，所有模块引用（除了 rpc）  |
  | VO          | 客户端数据视图对象            | domain定义，仅app/service引用    |
  | BO          | 业务处理过程对象             | domain定义，仅domain/service引用 |
  | rpc 协议模型    | 服务间调用的协议模型 | rpc-proto 定义，服务端与 rpc 客户端共用 |

```text
对象约定的思路：

定义 DTO是考虑到多表联合查询的场景（也可以拆分成简单查询然后在代码中组装数据，方式各有优劣），
这样在一些场景中可以一步到位，与PO/DO对象一样直接从infra层查出来交给上层app模块，不用中间再组装数据对象；
如果需要确实中间处理再出去的，可以在service层转换成VO再交给app模块；

定义Command/Query，也是想省掉中间不必要的数据对象转换，如果用app层的Request直接透传到infra层不是太合适，
所以从domain层的biz角度出发来定义Command/Query，让app和service层使用，这样透传到infra会比较能接受；

其中 DTO/Command/VO允许继承PO/DO，如果字段区别不大的话，这样可以省掉大量重复定义；
查询投影使用 Dto 后缀，放在对应领域的 entity/dto 包。rpc 请求和响应放在 rpc-proto 模块，按协议模型约定命名。
构造时即可确定数据、后续无需修改，且序列化、参数绑定及映射支持的模型，优先考虑使用 record。
依赖可变属性、继承或 JavaBean 访问器的模型使用普通类。
所有手写 record（含嵌套类型）的类 JavaDoc 先说明类型用途，再按声明顺序通过 @param 说明每个组件。
```

### DDD工程代码模块的依赖约定（仅供参考）

```text
app模块：
@Controller组件只依赖@Service组件，应保证入口处尽可能简单干净；
除了@Controller，app模块还包含其它与系统外部打交道的各种方式的入口，比如socketio，kafka等消息队列，
至于这些方式的依赖统一在infra模块引入，然后出口在infra层实现，并将接口定义在domain模块中，类似Repository接口；

service模块：
Service通过domain提供的Biz执行业务写入，通过RepositoryFacade查询，并按用例调用domain定义的各种功能接口，比如远程调用。
@Service组件之间不应该存在相互引用（引起循环依赖），也不应该绕过Biz和RepositoryFacade，去依赖Dao或Mapper；

domain模块：
domain模块中的biz之间不应该存在相互引用（引起循环依赖），应该依赖对应的Repository接口；

infra模块：
@Repository组件之间不应该存在互相引用（引起循环依赖），应该依赖对应的Mapper；

跨服务调用由调用方的 domain 定义所需的业务能力接口，infra 引用提供方的 rpc 模块并实现该接口。

rpc 模块：
提供rpc接口声明及客户端。Simple工程的rpc直接依赖domain并复用领域模型；DDD工程的rpc依赖rpc-proto，独立于服务端的app、service、domain和infra。

rpc-proto 模块：
服务端与rpc客户端共用协议模块，依赖方向为 domain → rpc-proto ← rpc。
写请求放在 entity/<领域>/command，查询请求放在 entity/<领域>/query，响应和共用模型直接放在 entity/<领域>。
领域实体、持久化模型、内部状态和业务逻辑由各自模块维护。调用双方在各自的RPC边界完成协议模型与内部模型之间的转换。

关于聚合根的操作：
对于聚合根下面的子实体，在domain中不应该定义对应的biz/Repository/RepositoryFacade接口，
在infra层也不应该有独立的Dao，只需要定义对应的Mapper，子实体的持久化操作统一通过聚合根的Dao来调用；
```
