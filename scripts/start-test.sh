#!/bin/bash
# 测试环境启动脚本

echo "启动测试环境..."
mvn spring-boot:run -Dspring-boot.run.profiles=test