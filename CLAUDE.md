# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 仓库现状

这是一个**处于初始脚手架阶段的全新项目**。当前仅存在 `SPEC.md`(架构说明)与 `CONVENTIONS.md`(编码规范)两个文件,尚未编写任何源代码、构建文件或测试。两份规范文档均具有权威性——在做任何新增之前务必先阅读。`SPEC.md` 定义模块拓扑与技术栈;`CONVENTIONS.md` 定义所有实现必须遵循的统一返回与异常契约。

## 目标架构(摘自 SPEC.md)

采用集中鉴权、动态路由的 Spring Cloud 微服务拓扑。目标模块结构:

- **`fins-cloud-parent`** —— 顶层聚合父 POM,承担全局依赖版本仲裁(BOM)。所有子模块的版本均在此继承,禁止在各模块中散落声明依赖版本。
- **`fins-cloud-common`** —— 无状态公共二方库。内聚全局异常捕获、统一返回体(`Result<T>`,见 CONVENTIONS §1)、Logback 链路日志配置、Redis 反序列化配置及基础 DTO/VO 基类,无有状态运行时关注点。
- **`fins-cloud-gateway`** —— 统一网关。**独占 Sa-Token 路由拦截**,结合 Redis 承载分布式 Session/Token 校验,在注入解析后的身份请求头后,对内网服务完成无状态透传。
- **`fins-cloud-job`** —— XXL-JOB 执行器(任务调度中心执行器)。
- **`fins-cloud-system`** —— 核心业务模块(系统管理)。后续平行扩展 `fins-cloud-order`、`fins-cloud-user` 等业务微服务时,作为同级兄弟模块新增。

### 安全边界(关键设计规则)

鉴权逻辑**百分之百下沉至 Gateway 网关层**,采用 Sa-Token 的 `SaRouter` 进行路由匹配。业务子服务(如 `system`)**原则上不直接引入安全框架**;而是由网关在请求头中注入解析后的元数据(`User-Id`、`Role` 等),业务服务通过 AOP/拦截器提取,实现"业务纯净"。新增接口或模块时,禁止向业务服务导入 security starter——应在网关层扩展。

### 链路追踪与日志

`spring-cloud-starter-sleuth` 自动在多服务 RPC 间透传标准 B3 文本(`X-B3-TraceId`、`X-B3-SpanId`);Logback 通过 Sleuth MDC 将 `traceId` 织入日志。禁止在服务间调用中手动透传 traceId。

## 技术栈基线

- **JDK 1.8**、**Maven 3.6.3**
- Spring Boot 2.4.13 + Spring Cloud 2020.0.5
- Spring Cloud Alibaba Nacos 2021.1(注册中心 + 配置中心)
- MySQL 5.7 + MyBatis-Plus 3.5.3.1
- Spring Cloud Gateway + Sa-Token 1.34.0(Reactor 异步集成)
- XXL-JOB 2.4.0、Redis(Lettuce 连接池)、Spring Cloud Sleuth(预留 SkyWalking 兼容性)

当需要这些组件的精确 API/配置语法或版本迁移细节时,使用 Context7 MCP(`resolve-library-id` → `query-docs`),不要依赖训练数据——Spring Cloud / Alibaba 体系版本差异较大,既有知识可能已过时。

## 编码规范(摘自 CONVENTIONS.md)

- **所有业务接口必须返回结构化实体 `Result<T>`。** 禁止在 Controller 层直接返回裸数据或 `Map`。`Result<T>` 位于 `com.fins.cloud.common.api.Result`,提供工厂方法 `Result.success(data)` / `Result.failed(code, message)`(code 200 表示成功,message 为 `"操作成功"`),承载 `code`、`message`、`data`、`traceId`。
- 遵循模块结构所隐含的分层职责(Controller → Service → Mapper/MyBatis-Plus),跨切面关注点(异常处理、返回体包装、Redis/链路配置)统一集中在 `fins-cloud-common`。

## 构建与运行(脚手架完成后)

当前尚无 Maven wrapper 或 POM。待父 POM 引入后遵循标准生命周期:在父工程执行 `mvn clean install` 先将 `fins-cloud-common` 安装到本地,依赖模块方可构建;运行单个服务用 `mvn -pl <module> spring-boot:run`;测试用 `mvn test`,单测用 `mvn -pl <module> -Dtest=ClassName#method test`。脚手架落地后请据此更新本节。
