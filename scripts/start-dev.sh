#!/bin/bash
# 开发环境启动脚本

echo "启动开发环境..."
mvn spring-boot:run -Dspring-boot.run.profiles=dev