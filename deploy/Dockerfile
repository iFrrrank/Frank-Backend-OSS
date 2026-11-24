# 通用服务镜像：所有微服务共用，只差打入的 jar 不同
# 构建时通过 JAR_FILE 指定模块 target 下的 jar 路径（相对仓库根目录）
FROM eclipse-temurin:8-jre-alpine
# 验证码图片生成需要字体与 libgcc（Alpine JRE 默认缺失）
RUN apk add --no-cache fontconfig ttf-dejavu libgcc
ARG JAR_FILE
WORKDIR /app
COPY ${JAR_FILE} app.jar
ENV TZ=Asia/Shanghai \
    JAVA_OPTS="-Xms96m -Xmx288m -XX:MaxMetaspaceSize=160m -XX:+UseG1GC -Dfile.encoding=UTF-8"
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
