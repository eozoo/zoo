#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
${symbol_pound}${symbol_pound} ${artifactId}

${symbol_pound}${symbol_pound}${symbol_pound} 工程目录

> 目录中标记了（默认）的文件，在mvn compile后，可以在target中目录中找到；

<pre>
${rootArtifactId}
   ├─${rootArtifactId}-rpc       客户端调用，依赖协议模块
   ├─${rootArtifactId}-rpc-proto 协议及共享模型
   ├─${rootArtifactId}-domain    ${symbol_pound}${symbol_pound} 领域模型，定义服务的各种领域模型和对象，infra层的仓储接口，以及沉淀核心的业务逻辑；
   │   ├─biz                           领域业务操作
   │   │  └─impl                       领域业务实现
   │   ├─entity                        领域实体
   │   │  ├─bo                         业务处理过程对象
   │   │  ├─command                    业务写入请求
   │   │  ├─dto                        查询投影模型
   │   │  ├─query                      业务查询请求
   │   │  └─vo                         展示模型
   │   ├─enums                         领域枚举
   │   ├─remote                        领域所需的远程业务能力接口
   │   └─repository                    聚合持久化接口
   │      └─facade                     只读查询接口
   ├─${rootArtifactId}-infra     ${symbol_pound}${symbol_pound} 基础组件，负责领域仓储接口的具体技术实现，比如数据库、缓存、消息中间件等处理，依赖${rootArtifactId}-domain；
   ├─${rootArtifactId}-service   ${symbol_pound}${symbol_pound} 业务处理，负责业务编排和领域能力调用，与${rootArtifactId}-infra完全解耦，只依赖${rootArtifactId}-domain；
   ├─${rootArtifactId}-app       ${symbol_pound}${symbol_pound} 服务入口，定义启动类、controller接口、定时任务触发等，依赖${rootArtifactId}-service 和 ${rootArtifactId}-infra；
   │   ├─bin
   │   │  ├─env.properties                         ${symbol_pound}${symbol_pound} 环境变量定义               （默认，可覆盖）
   │   │  ├─setenv.sh                              ${symbol_pound}${symbol_pound} 运行前设置                （默认，可覆盖）
   │   │  ├─run.sh                                 ${symbol_pound}${symbol_pound} 运行脚本                  （默认，可覆盖）
   │   │  └─install.sh                             ${symbol_pound}${symbol_pound} Tar包安装脚本             （默认，可覆盖）
   │   ├─src    
   │   │  └─main    
   │   │     ├─java    
   │   │     │  └─${package}
   │   │     │     ├─...
   │   │     │     └─Application.java
   │   │     │
   │   │     └─resources
   │   │        ├─smart-doc.json                   ${symbol_pound}${symbol_pound} smart-doc接口文档描述
   │   │        ├─logback-spring.xml               ${symbol_pound}${symbol_pound} logback日志配置           （默认，可覆盖）
   │   │        ├─sql                              ${symbol_pound}${symbol_pound} liquibase数据库版本管理
   │   │        │  ├─changelog.yml
   │   │        │  ├─...
   │   │        ├─config                           ${symbol_pound}${symbol_pound} 应用配置（约定放在config目录中，使用yml格式）
   │   │        │  ├─application.yml
   │   │        │  ├─application-dev.yml
   │   │        │  ├─application-uat.yml
   │   │        │  ├─application-prod.yml
   │   │        └─META-INF    
   │   │           ├─zoo.yml                       ${symbol_pound}${symbol_pound} 默认配置
   │   │           └─i18n                          ${symbol_pound}${symbol_pound} 国际化资源
   │   │              ├─...    
   │   │    
   │   ├─pom.xml
   │   ├─favicon.ico                               ${symbol_pound}${symbol_pound} 网页图标                  （默认，可覆盖）
   │   ├─tar.sh                                    ${symbol_pound}${symbol_pound} Tar构建                  （默认，可覆盖）
   │   ├─deb.sh                                    ${symbol_pound}${symbol_pound} Deb构建                  （默认，可覆盖）
   │   ├─rpm.sh                                    ${symbol_pound}${symbol_pound} Rpm构建                  （默认，可覆盖）
   │   └─docker.sh                                 ${symbol_pound}${symbol_pound} Docker构建               （默认，可覆盖）
   ├─pom.xml
   └─README.md   
</pre>

- 应用打包

打包需要切换到模块${rootArtifactId}-app目录下，然后可以执行以下命令：

`mvn clean install -Dbuild=jar` 打成springboot jar，使用java -jar启动;    
`mvn clean install -Dbuild=tar` 打成Tar包;    
`mvn clean install -Dbuild=deb` 打成Deb包;    
`mvn clean install -Dbuild=rpm` 打成Rpm包;    
`mvn clean install -Dbuild=docker` 打成Docker镜像;

