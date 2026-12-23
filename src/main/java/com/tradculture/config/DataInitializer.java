package com.tradculture.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.sys.SysRoleDao;
import com.tradculture.dao.sys.SysUserDao;
import com.tradculture.dao.sys.SysUserRoleDao;
import com.tradculture.entity.sys.SysRole;
import com.tradculture.entity.sys.SysUser;
import com.tradculture.entity.sys.SysUserRole;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 启动数据初始化：确保默认角色与管理员账号存在，便于首次登录。
 */
@Slf4j
@Component
@Order(1)
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_DEFAULT_PASSWORD = "admin123";

    private final SysRoleDao sysRoleDao;
    private final SysUserDao sysUserDao;
    private final SysUserRoleDao sysUserRoleDao;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        initRoles();
        initAdmin();
    }

    private void initRoles() {
        if (sysRoleDao.count() > 0) {
            return;
        }
        List<SysRole> roles = List.of(
                buildRole("ADMIN", "超级管理员", "拥有平台全部管理权限"),
                buildRole("USER", "普通用户", "平台注册的普通用户"),
                buildRole("EXPERT", "专家用户", "通过认证的文化专家"),
                buildRole("MERCHANT", "商家用户", "入驻文创商城的商家")
        );
        roles.forEach(sysRoleDao::save);
        log.info("初始化默认角色完成，共 {} 个", roles.size());
    }

    private SysRole buildRole(String code, String name, String description) {
        SysRole role = new SysRole();
        role.setRoleCode(code);
        role.setRoleName(name);
        role.setDescription(description);
        role.setStatus(1);
        return role;
    }

    private void initAdmin() {
        SysUser admin = sysUserDao.getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, ADMIN_USERNAME), false);
        if (admin != null) {
            return;
        }
        SysUser user = new SysUser();
        user.setUsername(ADMIN_USERNAME);
        user.setPasswordHash(passwordEncoder.encode(ADMIN_DEFAULT_PASSWORD));
        user.setStatus(1);
        sysUserDao.save(user);

        SysRole adminRole = sysRoleDao.getOne(new LambdaQueryWrapper<SysRole>()
                .eq(SysRole::getRoleCode, "ADMIN"), false);
        if (adminRole != null) {
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(adminRole.getId());
            sysUserRoleDao.save(userRole);
        }
        log.info("初始化管理员账号完成，用户名: {} 密码: {}", ADMIN_USERNAME, ADMIN_DEFAULT_PASSWORD);
    }
}
