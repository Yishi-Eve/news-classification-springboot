# 使用OpenJDK 17作为基础镜像（与项目Java版本匹配）
FROM openjdk:17-jdk-slim
# 设置维护者信息（可选）
LABEL authors="Yishi"
# 设置工作目录
WORKDIR /app/news_classification
# 设置时区为亚洲/上海
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
# 复制Maven构建产物到容器
# 注意：需要先运行 mvn clean package -DskipTests 生成jar文件
COPY target/*.jar app.jar
# 暴露端口
EXPOSE 8080
# 启动应用
ENTRYPOINT ["java", "-jar", "app.jar"]