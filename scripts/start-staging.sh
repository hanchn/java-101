#!/bin/bash
# 预发布环境启动脚本

echo "启动预发布环境..."
java -jar -Dspring.profiles.active=staging target/personal-blog-0.0.1-SNAPSHOT.jar