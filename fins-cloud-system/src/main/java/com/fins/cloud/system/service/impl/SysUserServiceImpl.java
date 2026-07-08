package com.fins.cloud.system.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fins.cloud.common.api.ResultCode;
import com.fins.cloud.common.exception.BusinessException;
import com.fins.cloud.system.entity.SysUser;
import com.fins.cloud.system.mapper.SysUserMapper;
import com.fins.cloud.system.service.SysUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 系统用户服务实现。
 */
@Slf4j
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    public Page<SysUser> pageList(Integer pageNum, Integer pageSize) {
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        return this.page(page);
    }

    /**
     * 演示业务异常统一收敛:查询不存在的用户抛 BusinessException,
     * 由 common 的 GlobalExceptionHandler 转 Result。
     */
    public SysUser requireById(Long id) {
        SysUser user = getById(id);
        if (user == null) {
            log.warn("用户不存在, id={}", id);
            throw new BusinessException(ResultCode.NOT_FOUND);
        }
        return user;
    }
}
