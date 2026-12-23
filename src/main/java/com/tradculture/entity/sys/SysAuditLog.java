package com.tradculture.entity.sys;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * 管理员及关键操作审计日志
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("sys_audit_log")
public class SysAuditLog {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long operatorUserId;

    private String operation;

    private String resourceType;

    private Long resourceId;

    private String requestIp;

    private String detailJson;

    private LocalDateTime createdAt;
}