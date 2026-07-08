package com.fins.cloud.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fins.cloud.system.entity.SysUser;

/**
 * 系统用户服务接口。
 */
public interface SysUserService extends IService<SysUser> {

    /**
     * 分页查询用户。
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    Page<SysUser> pageList(Integer pageNum, Integer pageSize);
}
