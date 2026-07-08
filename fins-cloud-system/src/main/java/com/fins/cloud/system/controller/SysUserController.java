package com.fins.cloud.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fins.cloud.common.api.Result;
import com.fins.cloud.common.context.UserContext;
import com.fins.cloud.common.context.UserContextHolder;
import com.fins.cloud.system.entity.SysUser;
import com.fins.cloud.system.service.SysUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 系统用户接口。统一返回 {@link Result}(CONVENTIONS §1)。
 */
@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class SysUserController {

    private final SysUserService sysUserService;

    /**
     * 分页查询用户。
     */
    @GetMapping("/page")
    public Result<Page<SysUser>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                      @RequestParam(defaultValue = "10") Integer pageSize) {
        return Result.success(sysUserService.pageList(pageNum, pageSize));
    }

    /**
     * 按 ID 查询用户。
     */
    @GetMapping("/{id}")
    public Result<SysUser> get(@PathVariable Long id) {
        return Result.success(((com.fins.cloud.system.service.impl.SysUserServiceImpl) sysUserService).requireById(id));
    }

    /**
     * 新增用户。
     */
    @PostMapping
    public Result<Boolean> save(@Valid @RequestBody SysUser user) {
        return Result.success(sysUserService.save(user));
    }

    /**
     * 演示:从网关透传的请求头中提取当前用户(业务纯净,无安全框架)。
     */
    @GetMapping("/me")
    public Result<UserContext> me() {
        UserContext ctx = UserContextHolder.get();
        return Result.success(ctx);
    }
}
