# fins-cloud 核心架构设计说明书 (SPEC.md)

## 1. 技术栈基线 (Technology Baseline)
* **JDK**: 1.8
* **Build Tool**: Maven 3.6.3
* **Core Framework**: Spring Boot 2.4.13 + Spring Cloud 2020.0.5
* **Registry & Config**: Spring Cloud Alibaba Nacos 2021.1
* **Database & ORM**: MySQL 5.7 + MyBatis-Plus 3.5.3.1
* **Gateway & Security**: Spring Cloud Gateway + Sa-Token 1.34.0 (Reactor 异步集成)
* **Distributed Job**: XXL-JOB 2.4.0
* **Cache**: Redis (Lettuce 连接池)
* **Trace**: Spring Cloud Sleuth (预留 SkyWalking 兼容性)

## 2. 拓扑与职责划分 (Module Topology)
项目采用集中鉴权、动态路由的微服务拓扑结构：

* `fins-cloud-parent`: 顶层聚合父工程，全局依赖版本仲裁。
* `fins-cloud-common`: 核心公共二方库。无状态，内聚全局异常捕获、统一返回体、Logback 链路日志配置、Redis 反序列化配置及基础 DTO/VO 基类。
* `fins-cloud-gateway`: 统一网关。独占 **Sa-Token** 路由拦截，结合 Redis 承载分布式 Session/Token 校验，对内网服务完成无状态透传。
* `fins-cloud-job`: 任务调度中心执行器。
* `fins-cloud-system`: 核心业务模块（系统管理），后续平行扩展 `fins-cloud-order`、`fins-cloud-user` 等业务微服务。

## 3. 安全与鉴权设计 (Security Architecture)
* **统一拦截**: 鉴权逻辑百分之百下沉至 Gateway 网关层，采用 Sa-Token 的 `SaRouter` 进行路由匹配。
* **微服务鉴权状态**: 业务子服务（如 system）原则上**不直接引入**安全框架，由网关在请求头中注入解析后的 `User-Id` / `Role` 等元数据，业务服务通过 AOP 或拦截器提取，实现真正的“业务纯净”。

## 4. 链路追踪与日志分志 (Trace & Logging)
* 引入 `spring-cloud-starter-sleuth` 自动在多服务 RPC 间透传标准 B3 传播文本（`X-B3-TraceId`、`X-B3-SpanId`）。
* Logback 统一通过 Sleuth MDC 将 `traceId` 织入日志。