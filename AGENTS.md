# 仓库指南

## 项目结构与模块组织

这是一个基于 Java 8 与 Spring Cloud 的 Maven 多模块项目。根目录 `pom.xml` 是父 POM/BOM，并聚合以下模块：

- `fins-cloud-common`：无状态公共库，提供 `Result<T>`、异常处理、Redis、链路追踪、基础 DTO/VO 类和 Web 拦截器。
- `fins-cloud-gateway`：Spring Cloud Gateway 服务，负责 Sa-Token 鉴权和请求头注入。
- `fins-cloud-system`：系统管理业务服务，使用 Web MVC、MyBatis-Plus、MySQL、Redis 和 Nacos。
- `fins-cloud-job`：XXL-JOB 执行器服务。

源码位于各模块的 `src/main/java`；资源文件位于 `src/main/resources`，包括 `application.yml`、`bootstrap.yml`、Logback 配置和 MyBatis XML 文件。

## 构建、测试与开发命令

- `mvn clean install`：构建所有模块，并将共享构件安装到本地仓库。
- `mvn -pl fins-cloud-system spring-boot:run`：从父工程运行单个服务模块。
- `mvn -pl fins-cloud-gateway package`：打包指定单个模块。
- `mvn test`：在添加测试源码后运行全部测试。

当前没有 Maven wrapper；请使用 Maven 3.6.3 和 JDK 1.8。

## 编码风格与命名约定

包路径以 `com.fins.cloud.<module>` 为根。按现有分层组织代码：`controller`、`service`、`service.impl`、`mapper`、`entity`、`config`，以及适用场景下的 `handler`。使用 4 空格缩进，沿用现有 Lombok 写法，Java 类名使用 PascalCase。

所有业务 Controller 必须通过 `Result.success(...)` 或 `Result.failed(...)` 返回 `com.fins.cloud.common.api.Result<T>`；不要直接返回原始 `Map` 或裸数据对象。

## 测试指南

当前尚无 `src/test` 目录。新增测试时，请放在对应模块的 Maven 标准路径 `src/test/java` 下。单元测试命名为 `*Test`，集成测试命名为 `*IT`。业务行为优先覆盖 service 和 mapper，API 响应结构应补充 controller 测试。提交前运行 `mvn test`。

## 提交与 Pull Request 规范

当前检出目录不包含 Git 历史，因此无法推断本仓库既有提交规范。提交信息使用简洁的祈使句，例如 `Add user pagination endpoint`，并将无关变更拆分提交。Pull Request 应说明行为变更、列出受影响模块、注明所需配置（如 Nacos、Redis、MySQL 或 XXL-JOB），用户可见行为变更需附 API 示例或截图。

## 安全与配置提示

认证和路由授权归 `fins-cloud-gateway` 负责。业务服务不应引入 Sa-Token 或其他安全 starter；它们只消费网关注入的用户元数据，例如 `User-Id` 和 `Role`。不要将环境相关密钥提交到 `application.yml` 或 `bootstrap.yml`。
