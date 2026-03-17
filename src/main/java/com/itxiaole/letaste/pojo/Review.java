package com.itxiaole.letaste.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("review")
public class Review {
    @TableId(type = IdType.AUTO)
    private Long id;                // 评论 ID，自增主键
    private Long userId;             // 用户 ID，关联 user 表
    private Long dishId;             // 菜品 ID，关联 dish 表
    private Integer rating;          // 评分（1-5分）
    private String content;          // 评论内容
    private Integer likeCount;       // 点赞数，默认为0
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间，插入时自动填充
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 更新时间，插入和更新时自动填充
}