package com.tradculture.entity.museum;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.time.LocalDateTime;

/**
 * 线上展览信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("museum_exhibition")
public class MuseumExhibition extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String title;

    private String intro;

    private String theme;

    private Long coverFileId;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private Integer status;
}