#!/bin/bash
# ============================================================
# 云服务器（Linux）部署脚本参考（实验七加固工件）
# 基线：JDK 8、Tomcat 9、MySQL 8、JavaEE8（javax.*）。
# 本脚本为部署步骤参考，路径与口令需按实际服务器环境调整。
# 用法：在工程根目录先 mvn clean package -DskipTests 打出 WAR，再执行本脚本。
# ============================================================
set -e

# ---- 按服务器实际情况修改以下变量 ----
APP_NAME="SmartDeviceMonitor"
WAR_FILE="target/${APP_NAME}.war"
TOMCAT_HOME="/opt/apache-tomcat-9.0.124"
DB_NAME="javaee_lab4"
DB_USER="root"
# 数据库口令建议通过环境变量传入，不要写死在脚本里
DB_PASSWORD="${DB_PASSWORD:-}"
# --------------------------------------

echo "[1/5] 检查 WAR 包"
if [ ! -f "${WAR_FILE}" ]; then
    echo "未找到 ${WAR_FILE}，请先执行 mvn clean package -DskipTests"
    exit 1
fi

echo "[2/5] 初始化数据库（脚本内含建库、建表与演示数据）"
mysql -u"${DB_USER}" -p"${DB_PASSWORD}" < sql/init.sql

echo "[3/5] 清理 Tomcat 旧应用"
rm -rf "${TOMCAT_HOME}/webapps/${APP_NAME}" "${TOMCAT_HOME}/webapps/${APP_NAME}.war"

echo "[4/5] 拷贝 WAR 到 webapps"
cp "${WAR_FILE}" "${TOMCAT_HOME}/webapps/${APP_NAME}.war"

echo "[5/5] 启动 Tomcat 9"
"${TOMCAT_HOME}/bin/startup.sh"

echo "部署完成，访问：http://<服务器IP>:8080/${APP_NAME}/login.jsp"
