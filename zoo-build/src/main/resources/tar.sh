## 可用环境变量见env.properties：
## app_name    默认从pom.xml获取，可以在env.properties中设置覆盖
## app_version 默认从pom.xml获取，可以在env.properties中设置覆盖

## 默认打包内容：
## ${app_name}_${app_version}
##   ├─bin
##   │  └─env.properties
##   │  └─run.sh
##   │  └─setenv.sh
##   ├─lib
##   │  └─${app_name}_${app_version}.jar
##   ├─config
##   │  ├─application.yml
##   │  ├─application-dev.yml
##   │  ├─application-uat.yml
##   │  └─application-prod.yml
##   └─install.sh

## 工作目录为target
build(){
    app_source="$app_name"_"$app_version"
    mkdir -p "$app_source"/lib
    ## bin
    mv bin "$app_source"
    mv "$app_source"/bin/install.sh "$app_source"
    ## lib
    mv "$app_name"-"$app_version".jar "$app_source"/lib
    ## config
    cp -rf classes/config "$app_source"

## 系统服务
cat <<EOF > ${app_name}.service
[Unit]
Description=${app_name} ${app_version}
StartLimitIntervalSec=5min
StartLimitBurst=5

[Service]
ExecStart=/bin/bash ${app_home}/bin/run.sh start
ExecStop=/bin/bash ${app_home}/bin/run.sh stop
Restart=on-failure
Type=forking

[Install]
WantedBy=multi-user.target
EOF

mv ${app_name}.service "$app_source"

    ## 打包
    build_date=$(date "+%Y%m%d")
    build_tar="$app_name"_"$app_version"_"$build_date".tar.gz
    tar zcvf "$build_tar" "$app_source"
    md5sum "$build_tar" > "$build_tar.md5"
}
