#!/bin/bash
# 生产环境启动脚本

echo "启动生产环境..."
java -jar -Dspring.profiles.active=prod target/personal-blog-0.0.1-SNAPSHOT.jar